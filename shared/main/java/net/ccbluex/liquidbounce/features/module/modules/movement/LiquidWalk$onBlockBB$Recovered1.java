package net.ccbluex.liquidbounce.features.module.modules.movement;

public final class LiquidWalk$onBlockBB$Recovered1 extends kotlin.jvm.internal.FunctionReference implements kotlin.jvm.functions.Function1 {
    public LiquidWalk$onBlockBB$Recovered1(net.ccbluex.liquidbounce.api.IClassProvider receiver) { super(1, receiver); }
    public Object invoke(Object value) { return Boolean.valueOf(recoveryBooleanInvokePrimitive(value)); }
    public boolean recoveryBooleanInvokePrimitive(Object value) { return ((net.ccbluex.liquidbounce.api.IClassProvider)this.receiver).isBlockLiquid(value); }
    public kotlin.reflect.KDeclarationContainer getOwner() { return kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(net.ccbluex.liquidbounce.api.IClassProvider.class); }
    public String getName() { return "isBlockLiquid"; }
    public String getSignature() { return "isBlockLiquid(Ljava/lang/Object;)Z"; }
}
