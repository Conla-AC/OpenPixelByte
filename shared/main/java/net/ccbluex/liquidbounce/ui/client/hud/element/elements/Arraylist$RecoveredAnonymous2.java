package net.ccbluex.liquidbounce.ui.client.hud.element.elements;
import java.util.Comparator;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.api.minecraft.client.gui.IFontRenderer;
public final class Arraylist$RecoveredAnonymous2<T> implements Comparator<T> {
    public final Arraylist this$0;
    public Arraylist$RecoveredAnonymous2(Arraylist owner) { this.this$0 = owner; }
    @Override public int compare(T left, T right) {
        Module a = (Module)left;
        int first = -((IFontRenderer)this$0.fontValue.get()).getStringWidth(this$0.getModName(a));
        Module b = (Module)right;
        int second = -((IFontRenderer)this$0.fontValue.get()).getStringWidth(this$0.getModName(b));
        return kotlin.comparisons.ComparisonsKt.compareValues(Integer.valueOf(first), Integer.valueOf(second));
    }
}
