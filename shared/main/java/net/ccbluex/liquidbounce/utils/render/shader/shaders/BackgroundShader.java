/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.GL20
 */
package net.ccbluex.liquidbounce.utils.render.shader.shaders;

import net.ccbluex.liquidbounce.recovered.custom.variant2.RenderUtils;
import net.ccbluex.liquidbounce.utils.render.shader.Shader;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL20;

public final class BackgroundShader
extends Shader {
    public static final BackgroundShader BACKGROUND_SHADER = new BackgroundShader();
    public float time;

    public BackgroundShader() {
        super("background.frag");
    }

    @Override
    public void setupUniforms() {
        this.setupUniform("iResolution");
        this.setupUniform("iTime");
    }

    @Override
    public void updateUniforms() {
        int n;
        int n2 = this.getUniform("iResolution");
        if (n2 > -1) {
            GL20.glUniform2f((int)n2, (float)Display.getWidth(), (float)Display.getHeight());
        }
        if ((n = this.getUniform("iTime")) > -1) {
            GL20.glUniform1f((int)n, (float)this.time);
        }
        this.time += 0.003f * (float)RenderUtils.deltaTime;
    }
}

