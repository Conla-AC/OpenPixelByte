package net.ccbluex.liquidbounce.ui.client.clickgui;

import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.ButtonElement;
import net.ccbluex.liquidbounce.utils.EntityUtils;

public class ClickGui$RecoveredAnonymous1$setupItems$Recovered3 extends ButtonElement {
   // $VF: synthetic field
   public final ClickGui$RecoveredAnonymous1 this$1;

   public ClickGui$RecoveredAnonymous1$setupItems$Recovered3(ClickGui$RecoveredAnonymous1 this$1, String displayName) {
      super(displayName);
      this.this$1 = this$1;
   }

   @Override
   public void createButton(String displayName) {
      int var10001;
      if (EntityUtils.targetAnimals) {
         var10001 = ClickGUI.generateColor().getRGB();
         if (((89 + 144 - 163 + 126 ^ 59 + 40 - 73 + 102) & (103 ^ 114 ^ 240 ^ 161 ^ -" ".length())) >= (43 ^ 94 ^ 86 ^ 39)) {
            return;
         }
      } else {
         var10001 = Integer.MAX_VALUE;
      }

      this.color = var10001;
      super.createButton(displayName);
   }

   @Override
   public String getDisplayName() {
      this.displayName = "Animals";
      int var10001;
      if (EntityUtils.targetAnimals) {
         var10001 = ClickGUI.generateColor().getRGB();
         if ("   ".length() < 0) {
            return null;
         }
      } else {
         var10001 = Integer.MAX_VALUE;
      }

      this.color = var10001;
      return super.getDisplayName();
   }

   @Override
   public void mouseClicked(int mouseX, int mouseY, int mouseButton) {
      if (mouseButton == 0 && this.isHovering(mouseX, mouseY) && this.isVisible()) {
         boolean var10000;
         if (!EntityUtils.targetAnimals) {
            var10000 = true;
            if ("  ".length() != "  ".length()) {
               return;
            }
         } else {
            var10000 = false;
         }

         EntityUtils.targetAnimals = var10000;
         this.displayName = "Animals";
         int var10001;
         if (EntityUtils.targetAnimals) {
            var10001 = ClickGUI.generateColor().getRGB();
            if (-"   ".length() > 0) {
               return;
            }
         } else {
            var10001 = Integer.MAX_VALUE;
         }

         this.color = var10001;
         mc.getSoundHandler().playSound("gui.button.press", 1.0F);
      }
   }

   static {}
}
