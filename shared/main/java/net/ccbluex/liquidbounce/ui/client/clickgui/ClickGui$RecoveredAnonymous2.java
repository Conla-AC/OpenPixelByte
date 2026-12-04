package net.ccbluex.liquidbounce.ui.client.clickgui;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.ModuleElement;

public class ClickGui$RecoveredAnonymous2 extends Panel {
   // $VF: synthetic field
   public final ModuleCategory val$category;
   // $VF: synthetic field
   public final ClickGui this$0;

   public ClickGui$RecoveredAnonymous2(ClickGui this$0, String name, int x, int y, int width, int height, boolean open, ModuleCategory var8) {
      super(name, x, y, width, height, open);
      this.this$0 = this$0;
      this.val$category = var8;
   }

   @Override
   public void setupItems() {
      for (Module module : LiquidBounce.moduleManager.getModules()) {
         if (module.getCategory() == this.val$category) {
            this.getElements().add(new ModuleElement(module));
         }

         if (((153 ^ 185 ^ 161 ^ 167) & (248 ^ 145 ^ 249 ^ 182 ^ -" ".length())) != 0) {
            return;
         }
      }
   }

   static {}
}
