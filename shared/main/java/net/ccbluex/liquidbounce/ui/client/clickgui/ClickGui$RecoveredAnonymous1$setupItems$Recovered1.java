package net.ccbluex.liquidbounce.ui.client.clickgui;

import net.ccbluex.liquidbounce.features.module.modules.render.ClickGUI;
import net.ccbluex.liquidbounce.ui.client.clickgui.elements.ButtonElement;
import net.ccbluex.liquidbounce.utils.EntityUtils;

public class ClickGui$RecoveredAnonymous1$setupItems$Recovered1 extends ButtonElement {
   // $VF: synthetic field
   public final ClickGui$RecoveredAnonymous1 this$1;

   public ClickGui$RecoveredAnonymous1$setupItems$Recovered1(ClickGui$RecoveredAnonymous1 this$1, String displayName) {
      super(displayName);
      this.this$1 = this$1;
   }

   @Override
   public void createButton(String displayName) {
      int var10001;
      if (EntityUtils.targetInvisible) {
         var10001 = ClickGUI.generateColor().getRGB();
         if (null != null) {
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
      this.displayName = "Invisible";
      int var10001;
      if (EntityUtils.targetInvisible) {
         var10001 = ClickGUI.generateColor().getRGB();
         if (null != null) {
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
         if (!EntityUtils.targetInvisible) {
            var10000 = true;
            if ("   ".length() >= (161 ^ 128 ^ 102 ^ 67)) {
               return;
            }
         } else {
            var10000 = false;
         }

         EntityUtils.targetInvisible = var10000;
         this.displayName = "Invisible";
         int var10001;
         if (EntityUtils.targetInvisible) {
            var10001 = ClickGUI.generateColor().getRGB();
            if ("   ".length() != "   ".length()) {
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
