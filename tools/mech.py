# Đổi tên API 1.21.1 -> 26.3 một lượt (an toàn, chỉ thay chuỗi đã biết)
import re, sys, glob
R = [
 ('net.firemuffin303.muffinsmcapi.impl.registration.', 'net.firemuffin303.thaidelight.util.registry.'),
 ('ThaiDelightCommon', 'ThaiDelight'),
 ('net.minecraft.resources.ResourceLocation', 'net.minecraft.resources.Identifier'),
 ('ResourceLocation.fromNamespaceAndPath', 'Identifier.fromNamespaceAndPath'),
 ('ResourceLocation.withDefaultNamespace', 'Identifier.withDefaultNamespace'),
 ('ResourceLocation.parse', 'Identifier.parse'),
 ('ResourceLocation', 'Identifier'),
 ('.isClientSide &&', '.isClientSide() &&'), ('.isClientSide)', '.isClientSide())'), ('.isClientSide ', '.isClientSide() '), ('.isClientSide;', '.isClientSide();'), ('.isClientSide,', '.isClientSide(),'), ('.isClientSide?', '.isClientSide()?'),
 ('noCollission()', 'noCollision()'),
 ('MobEffects.CONFUSION', 'MobEffects.NAUSEA'), ('MobEffects.HEAL', 'MobEffects.INSTANT_HEALTH'), ('MobEffects.MOVEMENT_SPEED', 'MobEffects.SPEED'),
 ('MobEffects.MOVEMENT_SLOWDOWN', 'MobEffects.SLOWNESS'), ('MobEffects.DIG_SPEED', 'MobEffects.HASTE'), ('MobEffects.DIG_SLOWDOWN', 'MobEffects.MINING_FATIGUE'),
 ('MobEffects.DAMAGE_BOOST', 'MobEffects.STRENGTH'), ('MobEffects.DAMAGE_RESISTANCE', 'MobEffects.RESISTANCE'), ('MobEffects.JUMP', 'MobEffects.JUMP_BOOST'), ('MobEffects.HARM', 'MobEffects.INSTANT_DAMAGE'),
 ('net.minecraft.world.level.block.BushBlock', 'net.minecraft.world.level.block.VegetationBlock'), ('extends BushBlock', 'extends VegetationBlock'),
 ('ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION', 'InteractionResult.TRY_WITH_EMPTY_HAND'),
 ('ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION', 'InteractionResult.PASS'),
 ('ItemInteractionResult.SUCCESS', 'InteractionResult.SUCCESS'), ('ItemInteractionResult.CONSUME', 'InteractionResult.CONSUME'), ('ItemInteractionResult.FAIL', 'InteractionResult.FAIL'),
 ('ItemInteractionResult.sidedSuccess(', 'sidedSuccessCompat('),
 ('InteractionResult.sidedSuccess(', 'sidedSuccessCompat('),
 ('protected ItemInteractionResult useItemOn', 'protected InteractionResult useItemOn'), ('public ItemInteractionResult useItemOn', 'public InteractionResult useItemOn'),
 ('import net.minecraft.world.ItemInteractionResult;', ''),
 ('InteractionResult.CONSUME_PARTIAL', 'InteractionResult.CONSUME'),
 ('ItemNameBlockItem', 'BlockItem'), ('import net.minecraft.world.item.BlockItem;\nimport net.minecraft.world.item.BlockItem;', 'import net.minecraft.world.item.BlockItem;'),
 ('SoundEvents.BUCKET_EMPTY_FISH', 'SoundEvents.BUCKET_EMPTY_FISH'),
 ('net.minecraft.world.level.block.state.properties.WoodType', 'net.minecraft.world.level.block.state.properties.WoodType'),
 ('level.random', 'level.getRandom()'),
]
for f in sys.argv[1:]:
    s = open(f).read(); o = s
    for a, b in R: s = s.replace(a, b)
    # sidedSuccess(x) -> SUCCESS (26.x bỏ phân biệt client/server)
    s = re.sub(r'sidedSuccessCompat\([^()]*(?:\([^()]*\))*[^()]*\)', 'InteractionResult.SUCCESS', s)
    if s != o:
        if 'InteractionResult.' in s and 'import net.minecraft.world.InteractionResult;' not in s:
            s = s.replace('\nimport ', '\nimport net.minecraft.world.InteractionResult;\nimport ', 1)
        open(f, 'w').write(s)
