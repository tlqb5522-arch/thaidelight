# Giao dịch dân làng dạng data (26.3), theo ModVillagerTrades gốc
import json, os
R = 'src/main/resources/data/'
N = 'muffins_thaidelight'
def w(p, d):
    os.makedirs(os.path.dirname(R + p), exist_ok=True)
    json.dump(d, open(R + p, 'w'), indent=2)
tags = {}
def add(tag, tid, d):
    w(f'{N}/villager_trade/{tid}.json', d)
    tags.setdefault(tag, []).append(f'{N}:{tid}')
for item in ['pepper', 'lime', 'papaya', 'raw_papaya']:
    add('farmer/level_1', f'farmer/1/{item}_emerald', {"gives": {"id": "minecraft:emerald"}, "max_uses": 16, "reputation_discount": 0.05,
        "wants": {"count": 16, "id": f"{N}:{item}"}, "xp": 2})
for item in ['papaya_sapling', 'lime_sapling']:
    add('farmer/level_1', f'farmer/1/emerald_{item}', {"gives": {"id": f"{N}:{item}"}, "max_uses": 8, "reputation_discount": 0.05,
        "wants": {"id": "minecraft:emerald"}, "xp": 2})
for item, price in [('papaya_sapling', 1), ('lime_sapling', 1), ('pepper_seeds', 1), ('durian_sapling', 5), ('mango_sapling', 5), ('coconut_sapling', 5)]:
    wants = {"id": "minecraft:emerald"} if price == 1 else {"count": price, "id": "minecraft:emerald"}
    add('wandering_trader/common', f'wandering_trader/{item}', {"gives": {"id": f"{N}:{item}"}, "max_uses": 16, "reputation_discount": 0.05,
        "wants": wants, "xp": 2})
for t, v in tags.items():
    w(f'minecraft/tags/villager_trade/{t}.json', {"values": [{"id": x, "required": False} for x in v]})
