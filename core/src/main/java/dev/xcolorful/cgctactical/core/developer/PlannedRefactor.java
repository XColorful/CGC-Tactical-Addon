package dev.xcolorful.cgctactical.core.developer;

public class PlannedRefactor {

    // 物品冷却开始事件
    public static final boolean ITEM_COOLDOWN_EVENT = false;
    // 物品冷却结束事件
    public static final boolean ITEM_COOLDOWN_FINISH_EVENT = false;
    // 一次只能丢一个？创造模式不扣物品？
    public static final boolean THROWABLE_COUNT = false;
    // 重构投掷物弹跳逻辑
    public static final boolean TRUE_THROWABLE_BOUNCE = false;
    // 投掷物碰撞时提前爆炸的逻辑
    public static final boolean THROWABLE_EARLY_EXPLODE = true;
    // 爆炸的随机偏移移到服务端计算
    public static final boolean EXPLOSION_SHAKE_OFFSET = false;
}
