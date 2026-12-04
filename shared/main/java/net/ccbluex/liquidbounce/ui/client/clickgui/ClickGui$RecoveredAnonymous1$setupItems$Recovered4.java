package net.ccbluex.liquidbounce.ui.client.clickgui;

import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.ButtonElement;
import net.ccbluex.liquidbounce.utils.EntityUtils;

public class ClickGui$RecoveredAnonymous1$setupItems$Recovered4 extends ButtonElement {
   // $VF: synthetic field
   public final ClickGui$RecoveredAnonymous1 this$1;

   public ClickGui$RecoveredAnonymous1$setupItems$Recovered4(ClickGui$RecoveredAnonymous1 this$1, String displayName) {
      super(displayName);
      this.this$1 = this$1;
   }

   @Override
   public void createButton(String displayName) {
      int var10001;
      if (EntityUtils.targetPlayer) {
         var10001 = ClickGUI.generateColor().getRGB();
         if (((247 ^ 182 ^ 97 ^ 49) & (47 + 91 - 10 + 33 ^ 42 + 156 - 50 + 28 ^ -" ".length())) != 0) {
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
      this.displayName = "Players";
      int var10001;
      if (EntityUtils.targetPlayer) {
         var10001 = ClickGUI.generateColor().getRGB();
         if (-" ".length() > "  ".length()) {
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
         if (!EntityUtils.targetPlayer) {
            var10000 = true;
            if (((25 ^ 18 ^ 160 ^ 178) & (155 ^ 157 ^ 17 ^ 14 ^ -" ".length())) != 0) {
               return;
            }
         } else {
            var10000 = false;
         }

         EntityUtils.targetPlayer = var10000;
         this.displayName = "Players";
         int var10001;
         if (EntityUtils.targetPlayer) {
            var10001 = ClickGUI.generateColor().getRGB();
            if ((176 ^ 181) <= 0) {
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
