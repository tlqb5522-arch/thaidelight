# Chuyển worldgen 1.21.1 -> 26.3 (chạy từ gốc repo, một lần)
import json, os, glob, shutil
W = 'src/main/resources/data/muffins_thaidelight/worldgen/'
def state(s):
    if 'Properties' in s: return {"id": s['Name'], "properties": s['Properties']}
    return s['Name']
def conv(o):
    if isinstance(o, list): return [conv(x) for x in o]
    if not isinstance(o, dict): return o
    if set(o) >= {'Name'} and set(o) <= {'Name', 'Properties'}: return state(o)
    t = o.get('type')
    if t == 'minecraft:simple_state_provider': return conv(o['state'])
    if t == 'minecraft:randomized_int_state_provider':
        o = dict(o, type='minecraft:randomized_int')
    o = {k: conv(v) for k, v in o.items()}
    if 'config' in o and isinstance(o['config'], dict) and 'type' in o:
        c = o.pop('config'); o.update(c)
    if o.get('type') == 'minecraft:tree':
        o.pop('dirt_provider', None); o.pop('force_dirt', None)
        o['below_trunk_provider'] = 'minecraft:soil_beneath_tree'
    return o
tri = lambda n: {"type": "minecraft:trapezoid", "max": n, "min": -n, "plateau": 0}
os.makedirs(W + 'feature', exist_ok=True)
patches = {}
for f in glob.glob(W + 'configured_feature/*.json'):
    name = os.path.basename(f)[:-5]
    d = json.load(open(f))
    if d['type'] == 'minecraft:random_patch':
        c = d['config']; inner = conv(c['feature'])
        patches[name] = (c.get('tries', 128), c.get('xz_spread', 7), c.get('y_spread', 3), inner)
        continue
    json.dump(conv(d), open(W + 'feature/' + name + '.json', 'w'), indent=2)
shutil.rmtree(W + 'configured_feature')
for f in glob.glob(W + 'placed_feature/*.json'):
    d = conv(json.load(open(f)))
    fid = d['feature'].split(':')[1]
    if fid in patches:
        tries, xz, y, inner = patches[fid]
        # khối đặt ra thành feature riêng, phần rải của random_patch chuyển vào placement
        json.dump(inner['feature'], open(W + 'feature/' + fid + '.json', 'w'), indent=2)
        d['placement'] = d['placement'] + [{"type": "minecraft:count", "count": tries},
            {"type": "minecraft:offset", "x": tri(xz), "y": tri(y), "z": tri(xz)}] + inner.get('placement', [])
    json.dump(d, open(f, 'w'), indent=2)
print('patches', list(patches))
