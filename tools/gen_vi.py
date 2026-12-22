#!/usr/bin/env python3
"""Sinh lang/vi_vn.json cho Muffin's Thai's Delight từ en_us.json (bộ gỗ theo mẫu, phần còn lại dịch tay)."""
import json, re, sys
L = sys.argv[1] + '/src/main/resources/assets/muffins_thaidelight/lang'
en = json.load(open(f'{L}/en_us.json'))
N = 'muffins_thaidelight'
WOOD = {'coconut': 'dừa', 'durian': 'sầu riêng', 'mango': 'xoài', 'papaya': 'đu đủ'}
WP = {'log': 'Gỗ {}', 'wood': 'Gỗ {} nguyên khối', 'planks': 'Ván gỗ {}', 'stairs': 'Cầu thang gỗ {}', 'slab': 'Phiến gỗ {}',
      'fence': 'Hàng rào gỗ {}', 'fence_gate': 'Cổng rào gỗ {}', 'door': 'Cửa gỗ {}', 'trapdoor': 'Cửa sập gỗ {}',
      'pressure_plate': 'Bàn đạp gỗ {}', 'button': 'Nút gỗ {}', 'sign': 'Bảng gỗ {}', 'wall_sign': 'Bảng gỗ {}',
      'hanging_sign': 'Bảng treo gỗ {}', 'wall_hanging_sign': 'Bảng treo gỗ {}', 'cabinet': 'Tủ gỗ {}',
      'boat': 'Thuyền gỗ {}', 'chest_boat': 'Thuyền gỗ {} có rương', 'leaves': 'Lá {}', 'sapling': 'Cây {} non', 'crate': 'Thùng {}'}
CANDLE = {'white': 'trắng', 'orange': 'cam', 'magenta': 'đỏ tươi', 'light_blue': 'xanh nhạt', 'yellow': 'vàng', 'lime': 'xanh lá mạ',
          'pink': 'hồng', 'gray': 'xám', 'light_gray': 'xám nhạt', 'cyan': 'xanh lơ', 'purple': 'tím', 'blue': 'xanh dương',
          'brown': 'nâu', 'green': 'xanh lá', 'red': 'đỏ', 'black': 'đen'}
B, I = f'block.{N}.', f'item.{N}.'
T = {
 # vật phẩm, khối riêng
 B+'bamboo_shoot_crate': 'Thùng măng tre', B+'basil': 'Húng quế Thái', B+'basil_crate': 'Thùng húng quế Thái', B+'holy_basil_crate': 'Thùng hương nhu',
 B+'basil_omelette': 'Trứng chiên húng quế', B+'basil_omelette_feast': 'Trứng chiên húng quế', B+'omelette': 'Trứng chiên', B+'omelette_feast': 'Trứng chiên',
 B+'budding_coconut_leaf': 'Lá dừa đang ra quả', B+'butterfly_pea_crate': 'Thùng đậu biếc', B+'coconut': 'Quả dừa', B+'coconut_leaf': 'Lá dừa',
 B+'coconut_leaf_block': 'Khối lá dừa', B+'coconut_leaf_carpet': 'Thảm lá dừa', B+'coconut_leaf_mat': 'Thảm lá dừa', B+'coconut_pie': 'Bánh dừa',
 B+'honey_coconut_pie': 'Bánh dừa mật ong', B+'crab_fried_rice_feast': 'Cơm chiên cua', B+'durian': 'Quả sầu riêng', B+'small_durian': 'Sầu riêng non',
 B+'durian_cake': 'Bánh sầu riêng', B+'candle_durian_cake': 'Bánh sầu riêng cắm nến', B+'durian_flower': 'Hoa sầu riêng',
 B+'durian_peel_block': 'Khối vỏ sầu riêng', B+'durian_slice_feast': 'Mâm sầu riêng', B+'flower_crab_egg': 'Trứng cua hoa',
 B+'larb_feast': 'Gỏi thịt Larb', B+'lime_sapling': 'Cây chanh non', B+'lime_crate': 'Thùng chanh', B+'mango_cheesecake': 'Bánh phô mai xoài',
 B+'mango_sticky_rice_feast': 'Xôi xoài', B+'mortar': 'Cối giã', B+'papaya_flower': 'Hoa đu đủ', B+'raw_papaya_crate': 'Thùng đu đủ xanh',
 B+'pepper_crate': 'Thùng ớt hiểm', B+'phat_kaphrao_feast': 'Thịt xào húng quế (Phat Kaphrao)', B+'pineapple_fried_rice_feast': 'Cơm chiên dứa kiểu Thái',
 B+'somtam_feast': 'Gỏi đu đủ (Som Tam)', B+'stripped_coconut': 'Quả dừa đã gọt', B+'wild_basil': 'Húng quế Thái dại', B+'wild_pepper': 'Ớt hiểm dại',
 I+'bamboo_shoot': 'Măng tre', I+'bamboo_shoot_soup': 'Canh măng', I+'banana_in_coconut_milk': 'Chuối nước cốt dừa',
 I+'basil_omelette': 'Đĩa trứng chiên húng quế', I+'omelette': 'Đĩa trứng chiên', I+'butterfly_pea': 'Hoa đậu biếc', I+'butterfly_pea_seeds': 'Hạt đậu biếc',
 I+'butterfly_pea_tea': 'Trà hoa đậu biếc', I+'coconut': 'Quả dừa', I+'coconut_jelly': 'Thạch dừa', I+'coconut_milk_bottle': 'Chai nước cốt dừa',
 I+'coconut_milk_ice_cream': 'Kem nước cốt dừa', I+'coconut_pie_slice': 'Miếng bánh dừa', I+'honey_coconut_pie_slice': 'Miếng bánh dừa mật ong',
 I+'coconut_slice': 'Cùi dừa', I+'coconut_water': 'Nước dừa', I+'cooked_dragonfly': 'Chuồn chuồn nướng', I+'cooked_flower_crab': 'Cua hoa chín',
 I+'crab_fried_rice': 'Đĩa cơm chiên cua', I+'dragonfly': 'Chuồn chuồn', I+'dragonfly_bottle': 'Chai chuồn chuồn', I+'dragonfly_spawn_egg': 'Trứng sinh sản chuồn chuồn',
 I+'durian_cake_slice': 'Miếng bánh sầu riêng', I+'durian_curry': 'Cà ri sầu riêng', I+'durian_helmet': 'Mũ sầu riêng', I+'durian_peel': 'Vỏ sầu riêng',
 I+'durian_pulp': 'Múi sầu riêng', I+'fried_durian': 'Sầu riêng chiên', I+'fermented_fish': 'Cá lên men', I+'fish_sauce_bottle': 'Chai nước mắm',
 I+'flower_crab': 'Cua hoa sống', I+'flower_crab_bucket': 'Xô cua hoa', I+'flower_crab_spawn_egg': 'Trứng sinh sản cua hoa',
 I+'honey_lime_juice': 'Nước chanh mật ong', I+'khanom_babin': 'Bánh dừa nướng (Khanom Babin)', I+'khanom_chan': 'Bánh da lợn (Khanom Chan)',
 I+'larb': 'Đĩa gỏi thịt Larb', I+'lime': 'Chanh', I+'lime_juice': 'Nước chanh', I+'lime_slice': 'Lát chanh', I+'mango': 'Xoài',
 I+'mango_cheesecake_slice': 'Miếng bánh phô mai xoài', I+'mango_slice': 'Lát xoài', I+'mango_sticky_rice': 'Đĩa xôi xoài',
 I+'papaya': 'Đu đủ chín', I+'papaya_juice': 'Nước ép đu đủ', I+'papaya_seeds': 'Hạt đu đủ', I+'papaya_slice': 'Lát đu đủ', I+'papaya_flower': 'Hoa đu đủ',
 I+'raw_papaya': 'Đu đủ xanh', I+'raw_papaya_slice': 'Lát đu đủ xanh', I+'pepper': 'Ớt hiểm', I+'pepper_seeds': 'Hạt ớt hiểm',
 I+'pesto_sauce': 'Sốt pesto', I+'phat_kaphrao': 'Đĩa thịt xào húng quế', I+'pineapple_fried_rice': 'Đĩa cơm chiên dứa kiểu Thái',
 I+'somtam': 'Đĩa gỏi đu đủ', I+'steamed_bamboo_shoot': 'Măng hấp', I+'stir_fried_noodle': 'Mì xào', I+'tasty': 'Ngon',
 # tiến trình
 f'advancement.{N}.being_stinky': 'Ối, hôi quá', f'advancement.{N}.being_stinky.description': 'Bị hiệu ứng Hôi hám. Đi tắm đi.',
 f'advancement.{N}.cooked_dragonfly': 'Không ăn được đâu!', f'advancement.{N}.cooked_dragonfly.description': 'Có Chuồn chuồn nướng. Ăn được thật à?',
 f'advancement.{N}.got_mortar': "Thai's Delight", f'advancement.{N}.got_mortar.description': 'Đến lúc nếm món Thái rồi!',
 f'advancement.{N}.got_pepper': 'Nguyên liệu đích thực', f'advancement.{N}.got_pepper.description': 'Có Ớt hiểm.',
 f'advancement.{N}.got_somtam': 'Cho thêm ớt đi', f'advancement.{N}.got_somtam.description': 'Có Gỏi đu đủ. Một quả ớt liệu có đủ?',
 f'advancement.{N}.got_spicy_meat_salad': 'Larb ngon tuyệt', f'advancement.{N}.got_spicy_meat_salad.description': 'Có Gỏi thịt Larb. Ngon!',
 f'advancement.{N}.gravity_not_invent': 'Chưa ai phát minh ra trọng lực', f'advancement.{N}.gravity_not_invent.description': 'Bị quả sầu riêng rơi trúng đầu. Đây đâu phải cây táo.',
 f'advancement.{N}.sauce_bowl': 'Nước chấm đâu rồi?', f'advancement.{N}.sauce_bowl.description': 'Có Bát nước chấm',
 f'advancement.{N}.sliced_lime': 'Hôm nay ra bản snapshot à?', f'advancement.{N}.sliced_lime.description': 'Có Lát chanh. Lần này sửa lỗi gì thế?',
 f'advancement.{N}.susie_prize': 'Giải thưởng Susie', f'advancement.{N}.susie_prize.description': 'Làm sáng hoa đu đủ bằng túi mực phát sáng. Bạn xứng đáng nhận một cái.',
 # lệnh, thông báo, hiệu ứng
 f'commands.{N}.durian_heat.clear': 'Đã xóa Nóng trong người của %s.', f'commands.{N}.durian_heat.set_heat': 'Đã đặt độ nóng sầu riêng cho %s.',
 f'commands.{N}.durian_heat.set_timer': 'Đã gây Nóng trong người cho %s trong %s giây.', f'commands.{N}.spicy.clear': 'Đã xóa Cay của %s',
 f'commands.{N}.spicy.set_timer': 'Đã gây Cay cho %s trong %s giây.', f'container.{N}.mortar': 'Cối giã',
 'death.attack.durian': '%1$s bị quả sầu riêng rơi trúng đầu.', 'death.attack.durian.player': '%1$s bị quả sầu riêng rơi trúng đầu khi đang đánh nhau với %2$s.',
 f'dragonfly.variant.{N}.blue': 'Xanh dương', f'dragonfly.variant.{N}.green': 'Xanh lá', f'dragonfly.variant.{N}.red': 'Đỏ', f'dragonfly.variant.{N}.yellow': 'Vàng',
 f'effect.{N}.appetite_loss': 'Chán ăn', f'effect.{N}.stinky': 'Hôi hám',
 f'emi.category.{N}.cauldron_crafting': 'Vạc', f'emi.category.{N}.mortar': 'Cối giã',
 f'itemGroup.{N}.main': "Muffin's Thai's Delight", 'jei.info.papaya_log': 'Dùng bột xương nhấp chuột phải vào thân đu đủ để ra quả.',
 f'{N}.consume.durian_fermented_drinks': 'Người bạn nóng bừng lên.', f'{N}.custom_effect_render.durian_consumed': 'Đã ăn sầu riêng',
 f'{N}.custom_effect_render.heated_up': 'Nóng trong người', f'{N}.custom_effect_render.spicy': 'Cay',
 f'{N}.jei.cauldron.coconut_milk_bottle': 'Đổ nước vào vạc dừa đầy', f'{N}.jei.cauldron.fermented_fish1': 'Thả một con cá vào vạc nước',
 f'{N}.jei.cauldron.fermented_fish2': 'rồi đợi 6 - 15 phút', f'{N}.jei.cauldron.fermented_fish3': 'cho cá lên men hoàn toàn.',
 'tooltip.farmersdelight.butterfly_pea_tea': 'Xóa Chậm chạp', 'tooltip.farmersdelight.coconut_water': 'Xóa hiệu ứng Suy nhược',
 'tooltip.farmersdelight.honey_lime_juice': 'Xóa hiệu ứng Mù và Độc', 'tooltip.farmersdelight.lime_juice': 'Xóa hiệu ứng Mù',
 'tooltip.farmersdelight.papaya_juice': 'Xóa hiệu ứng Đói',
 # cấu hình
 f'{N}.midnightconfig.title': "Cấu hình Muffin's Thai's Delight", f'text.autoconfig.{N}.title': "Cấu hình Muffin's Thai's Delight",
 f'{N}.midnightconfig.coconutTreeType': 'Kiểu sinh cây dừa', f'{N}.midnightconfig.concept_artist': '------ Họa sĩ ý tưởng ------',
 f'{N}.midnightconfig.developer': '------ Lập trình ------', f'{N}.midnightconfig.translator': '------ Dịch thuật ------',
 f'{N}.midnightconfig.en_us': '--- Tiếng Anh ---', f'{N}.midnightconfig.th_th': '--- Tiếng Thái ---', f'{N}.midnightconfig.uk_ua': '--- Tiếng Ukraina ---',
 f'{N}.midnightconfig.zh_cn': '--- Tiếng Trung giản thể ---', f'{N}.midnightconfig.fishofthieves': 'Tương thích Fish Of Thieves',
 f'{N}.midnightconfig.gameplay': 'Lối chơi', f'{N}.midnightconfig.worldGen': 'Tạo thế giới',
 f'{N}.midnightconfig.shouldMangoTreeSpawn': "Cho cây xoài của Thai's Delight mọc tự nhiên", f'{N}.midnightconfig.shouldThaiHouseSpawn': 'Cho nhà Thái xuất hiện trong làng',
 f'{N}.midnightconfig.stinkyShouldTriggerNeutral': 'Hôi hám khiến sinh vật trung lập nổi giận', f'text.autoconfig.{N}.option.stinkyShouldTriggerNeutral': 'Hôi hám khiến sinh vật trung lập nổi giận',
 f'{N}.midnightconfig.villagerShouldTradeTDItem': "Dân làng bán đồ Thai's Delight", f'text.autoconfig.{N}.option.villagerShouldTradeTDItem': "Dân làng bán đồ Thai's Delight",
 f'{N}.midnightconfig.wanderingTraderShouldTradeTDItem': "Thương nhân lang thang bán đồ Thai's Delight", f'text.autoconfig.{N}.option.wanderingTraderShouldTradeTDItem': "Thương nhân lang thang bán đồ Thai's Delight",
}
POT = {'stench': 'Hôi thối'}
vi, miss = {}, []
for k, v in en.items():
    if k in T: vi[k] = T[k]; continue
    if k.endswith('.tooltip') and 'midnightconfig' in k: vi[k] = 'Cần khởi động lại game/máy chủ' if 'Game' in v else 'Cần khởi động lại máy chủ'; continue
    m = re.fullmatch(r'(?:block|item)\.' + N + r'\.(stripped_)?(coconut|durian|mango|papaya)_(' + '|'.join(sorted(WP, key=len, reverse=True)) + ')', k)
    if m:
        s = WP[m.group(3)].format(WOOD[m.group(2)])
        if m.group(1): s += ' đã tước vỏ'
        vi[k] = s; continue
    m = re.fullmatch(r'block\.' + N + r'\.(\w+?)_candle_durian_cake', k)
    if m and m.group(1) in CANDLE: vi[k] = f'Bánh sầu riêng cắm nến {CANDLE[m.group(1)]}'; continue
    m = re.fullmatch(r'item\.minecraft\.(potion|splash_potion|lingering_potion|tipped_arrow)\.effect\.(?:long_|strong_)?stench', k)
    if m: vi[k] = {'potion': 'Thuốc hôi thối', 'splash_potion': 'Thuốc ném hôi thối', 'lingering_potion': 'Thuốc lưu hương hôi thối', 'tipped_arrow': 'Mũi tên hôi thối'}[m.group(1)]; continue
    if 'midnightconfig' in k and not re.search(r'[a-z]{4,} [a-z]', v): vi[k] = v; continue  # tên người, giữ nguyên
    miss.append(k)
json.dump(vi, open(f'{L}/vi_vn.json', 'w'), indent=2, ensure_ascii=False)
print(len(vi), '/', len(en), 'thiếu:', miss)
