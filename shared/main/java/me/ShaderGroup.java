/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.google.gson.JsonSyntaxException
 *  net.minecraft.client.renderer.texture.ITextureObject
 *  net.minecraft.client.renderer.texture.TextureManager
 *  net.minecraft.client.resources.IResource
 *  net.minecraft.client.resources.IResourceManager
 *  net.minecraft.client.shader.Framebuffer
 *  net.minecraft.client.shader.Shader
 *  net.minecraft.client.shader.ShaderUniform
 *  net.minecraft.client.util.JsonException
 *  net.minecraft.util.JsonUtils
 *  net.minecraft.util.ResourceLocation
 *  org.apache.commons.io.IOUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.vector.Matrix4f
 */
package me;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.client.util.JsonException;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;

public class ShaderGroup {
    public Framebuffer mainFramebuffer;
    public IResourceManager resourceManager;
    public String shaderGroupName;
    public final List<Shader> listShaders = Lists.newArrayList();
    public final Map<String, Framebuffer> mapFramebuffers = Maps.newHashMap();
    public final List<Framebuffer> listFramebuffers = Lists.newArrayList();
    public Matrix4f projectionMatrix;
    public int mainFramebufferWidth;
    public int mainFramebufferHeight;
    public float field_148036_j;
    public float field_148037_k;
    public float time;
    public float lastStamp;

    public ShaderGroup(TextureManager textureManager, IResourceManager iResourceManager, Framebuffer framebuffer, ResourceLocation resourceLocation) throws JsonException, IOException, JsonSyntaxException {
        this.resourceManager = iResourceManager;
        this.mainFramebuffer = framebuffer;
        this.field_148036_j = 0.0f;
        this.field_148037_k = 0.0f;
        this.mainFramebufferWidth = framebuffer.field_147621_c;
        this.mainFramebufferHeight = framebuffer.field_147618_d;
        this.shaderGroupName = resourceLocation.toString();
        this.resetProjectionMatrix();
        this.parseGroup(textureManager, resourceLocation);
    }

    public void parseGroup(TextureManager textureManager, ResourceLocation resourceLocation) throws JsonException, IOException, JsonSyntaxException {
        InputStream inputStream;
        block13: {
            JsonParser jsonParser = new JsonParser();
            inputStream = null;
            try {
                int n;
                JsonArray jsonArray;
                JsonObject jsonObject;
                block14: {
                    IResource iResource = this.resourceManager.func_110536_a(resourceLocation);
                    inputStream = iResource.func_110527_b();
                    jsonObject = jsonParser.parse(IOUtils.toString((InputStream)inputStream, (Charset)Charsets.UTF_8)).getAsJsonObject();
                    if (!JsonUtils.func_151202_d((JsonObject)jsonObject, (String)"targets")) break block14;
                    jsonArray = jsonObject.getAsJsonArray("targets");
                    n = 0;
                    for (JsonElement jsonElement : jsonArray) {
                        try {
                            this.initTarget(jsonElement);
                        }
                        catch (Exception exception) {
                            JsonException jsonException = JsonException.func_151379_a((Exception)exception);
                            jsonException.func_151380_a("targets[" + n + "]");
                            throw jsonException;
                        }
                        {}
                        ++n;
                        if ((0x61 & (0x61 ^ -" ".length())) > -" ".length()) continue;
                        return;
                    }
                }
                if (!JsonUtils.func_151202_d((JsonObject)jsonObject, (String)"passes")) break block13;
                jsonArray = jsonObject.getAsJsonArray("passes");
                n = 0;
                for (JsonElement jsonElement : jsonArray) {
                    try {
                        this.parsePass(textureManager, jsonElement);
                        {}
                    }
                    catch (Exception exception) {
                        JsonException jsonException = JsonException.func_151379_a((Exception)exception);
                        jsonException.func_151380_a("passes[" + n + "]");
                        throw jsonException;
                    }
                    ++n;
                    if (4 >= 0) continue;
                    return;
                }
            }
            catch (Exception exception) {
                try {
                    JsonException jsonException = JsonException.func_151379_a((Exception)exception);
                    jsonException.func_151381_b(resourceLocation.func_110623_a());
                    throw jsonException;
                }
                catch (Throwable throwable) {
                    IOUtils.closeQuietly(inputStream);
                    throw throwable;
                }
            }
        }
        IOUtils.closeQuietly((InputStream)inputStream);
        {}
    }

    public void initTarget(JsonElement jsonElement) throws JsonException {
        if (JsonUtils.func_151211_a((JsonElement)jsonElement)) {
            this.addFramebuffer(jsonElement.getAsString(), this.mainFramebufferWidth, this.mainFramebufferHeight);
            {}
        } else {
            JsonObject jsonObject = JsonUtils.func_151210_l((JsonElement)jsonElement, (String)"target");
            String string = JsonUtils.func_151200_h((JsonObject)jsonObject, (String)"name");
            int n = JsonUtils.func_151208_a((JsonObject)jsonObject, (String)"width", (int)this.mainFramebufferWidth);
            int n2 = JsonUtils.func_151208_a((JsonObject)jsonObject, (String)"height", (int)this.mainFramebufferHeight);
            if (this.mapFramebuffers.containsKey(string)) {
                throw new JsonException(string + " is already defined");
            }
            this.addFramebuffer(string, n, n2);
        }
    }

    public void parsePass(TextureManager textureManager, JsonElement jsonElement) throws JsonException, IOException {
        JsonArray jsonArray;
        String string;
        JsonObject jsonObject;
        block19: {
            jsonObject = JsonUtils.func_151210_l((JsonElement)jsonElement, (String)"pass");
            String string2 = JsonUtils.func_151200_h((JsonObject)jsonObject, (String)"name");
            String string3 = JsonUtils.func_151200_h((JsonObject)jsonObject, (String)"intarget");
            String string4 = JsonUtils.func_151200_h((JsonObject)jsonObject, (String)"outtarget");
            Framebuffer framebuffer = this.getFramebuffer(string3);
            Framebuffer framebuffer2 = this.getFramebuffer(string4);
            if (framebuffer == null) {
                throw new JsonException("Input target '" + string3 + "' does not exist");
            }
            if (framebuffer2 == null) {
                throw new JsonException("Output target '" + string4 + "' does not exist");
            }
            Shader shader = this.addShader(string2, framebuffer, framebuffer2);
            JsonArray jsonArray2 = JsonUtils.func_151213_a((JsonObject)jsonObject, (String)"auxtargets", (JsonArray)null);
            if (jsonArray2 == null) break block19;
            int n = 0;
            for (Object object : jsonArray2) {
                block18: {
                    Object object2;
                    try {
                        Framebuffer framebuffer3;
                        block20: {
                            JsonObject jsonObject2 = JsonUtils.func_151210_l((JsonElement)object, (String)"auxtarget");
                            object2 = JsonUtils.func_151200_h((JsonObject)jsonObject2, (String)"name");
                            string = JsonUtils.func_151200_h((JsonObject)jsonObject2, (String)"id");
                            framebuffer3 = this.getFramebuffer(string);
                            if (framebuffer3 != null) break block20;
                            ResourceLocation resourceLocation = new ResourceLocation("textures/effect/" + string + ".png");
                            try {
                                this.resourceManager.func_110536_a(resourceLocation);
                            }
                            catch (FileNotFoundException fileNotFoundException) {
                                throw new JsonException("Render target or texture '" + string + "' does not exist");
                            }
                            {}
                            textureManager.func_110577_a(resourceLocation);
                            ITextureObject iTextureObject = textureManager.func_110581_b(resourceLocation);
                            int n2 = JsonUtils.func_151203_m((JsonObject)jsonObject2, (String)"width");
                            int n3 = JsonUtils.func_151203_m((JsonObject)jsonObject2, (String)"height");
                            boolean bl = JsonUtils.func_151212_i((JsonObject)jsonObject2, (String)"bilinear");
                            if (bl) {
                                GL11.glTexParameteri(3553, 10241, 9729);
                                GL11.glTexParameteri(3553, 10240, 9729);
                                {}
                            } else {
                                GL11.glTexParameteri(3553, 10241, 9728);
                                GL11.glTexParameteri(3553, 10240, 9728);
                            }
                            shader.func_148041_a((String)object2, (Object)iTextureObject.func_110552_b(), n2, n3);
                            {}
                            break block18;
                        }
                        shader.func_148041_a((String)object2, (Object)framebuffer3, framebuffer3.field_147622_a, framebuffer3.field_147620_b);
                    }
                    catch (Exception exception) {
                        JsonException auxiliaryError = JsonException.func_151379_a(exception);
                        auxiliaryError.func_151380_a("auxtargets[" + n + "]");
                        throw auxiliaryError;
                    }
                }
                {}
                ++n;
                if (4 >= " ".length()) continue;
                return;
            }
        }
        if ((jsonArray = JsonUtils.func_151213_a((JsonObject)jsonObject, (String)"uniforms", (JsonArray)null)) != null) {
            int n = 0;
            for (JsonElement jsonObject2 : jsonArray) {
                try {
                    this.initUniform((JsonElement)jsonObject2);
                    {}
                }
                catch (Exception exception) {
                    JsonException uniformError = JsonException.func_151379_a(exception);
                    uniformError.func_151380_a("uniforms[" + n + "]");
                    throw uniformError;
                }
                ++n;
                if (null == null) continue;
                return;
            }
        }
    }

    public void initUniform(JsonElement jsonElement) throws JsonException {
        JsonObject jsonObject = JsonUtils.func_151210_l((JsonElement)jsonElement, (String)"uniform");
        String string = JsonUtils.func_151200_h((JsonObject)jsonObject, (String)"name");
        ShaderUniform shaderUniform = this.listShaders.get(this.listShaders.size() - 1).func_148043_c().func_147991_a(string);
        if (shaderUniform == null) {
            throw new JsonException("Uniform '" + string + "' does not exist");
        }
        float[] fArray = new float[4];
        int n = 0;
        for (JsonElement jsonElement2 : JsonUtils.func_151214_t((JsonObject)jsonObject, (String)"values")) {
            try {
                fArray[n] = JsonUtils.func_151220_d((JsonElement)jsonElement2, (String)"value");
                {}
            }
            catch (Exception exception) {
                JsonException jsonException = JsonException.func_151379_a((Exception)exception);
                jsonException.func_151380_a("values[" + n + "]");
                throw jsonException;
            }
            ++n;
            if (-" ".length() <= 4) continue;
            return;
        }
        switch (n) {
            default: {
                if (4 >= 0) break;
                return;
            }
            case 1: {
                shaderUniform.func_148090_a(fArray[0]);
                if ("   ".length() != 4) break;
                return;
            }
            case 2: {
                shaderUniform.func_148087_a(fArray[0], fArray[1]);
                if (-" ".length() <= " ".length()) break;
                return;
            }
            case 3: {
                shaderUniform.func_148095_a(fArray[0], fArray[1], fArray[2]);
                if (4 <= 4) break;
                return;
            }
            case 4: {
                shaderUniform.func_148081_a(fArray[0], fArray[1], fArray[2], fArray[3]);
            }
        }
    }

    public Framebuffer getFramebufferRaw(String string) {
        return this.mapFramebuffers.get(string);
    }

    public void addFramebuffer(String string, int n, int n2) {
        Framebuffer framebuffer = new Framebuffer(n, n2, true);
        framebuffer.func_147604_a(0.0f, 0.0f, 0.0f, 0.0f);
        this.mapFramebuffers.put(string, framebuffer);
        if (n == this.mainFramebufferWidth && n2 == this.mainFramebufferHeight) {
            this.listFramebuffers.add(framebuffer);
        }
    }

    public void render(float f) {
        if (ShaderGroup.MXlrNeiDtGRZkPQsLab(f, this.lastStamp) < 0) {
            this.time += 1.0f - this.lastStamp;
            this.time += f;
            {}
        } else {
            this.time += f - this.lastStamp;
        }
        this.lastStamp = f;
        while (ShaderGroup.UhbMYEBOKkumUfpwcSB(this.time, 20.0f) > 0) {
            this.time -= 20.0f;
            if (4 != -" ".length()) continue;
            return;
        }
        for (Shader shader : this.listShaders) {
            shader.func_148042_a(this.time / 20.0f);
            if (0 < "  ".length()) continue;
            return;
        }
    }

    public void deleteShaderGroup() {
        for (Framebuffer framebuffer : this.mapFramebuffers.values()) {
            framebuffer.func_147608_a();
            if ("   ".length() != 4) continue;
            return;
        }
        for (Shader shader : this.listShaders) {
            shader.func_148044_b();
            if ("   ".length() >= "  ".length()) continue;
            return;
        }
        this.listShaders.clear();
    }

    public Shader addShader(String string, Framebuffer framebuffer, Framebuffer framebuffer2) throws JsonException, IOException {
        Shader shader = new Shader(this.resourceManager, string, framebuffer, framebuffer2);
        this.listShaders.add(this.listShaders.size(), shader);
        return shader;
    }

    public void resetProjectionMatrix() {
        this.projectionMatrix = new Matrix4f();
        this.projectionMatrix.setIdentity();
        this.projectionMatrix.m00 = 2.0f / (float)this.mainFramebuffer.field_147622_a;
        this.projectionMatrix.m11 = 2.0f / (float)(-this.mainFramebuffer.field_147620_b);
        this.projectionMatrix.m22 = -0.0020001999f;
        this.projectionMatrix.m33 = 1.0f;
        this.projectionMatrix.m03 = -1.0f;
        this.projectionMatrix.m13 = 1.0f;
        this.projectionMatrix.m23 = -1.0001999f;
    }

    public void createBindFramebuffers(int n, int n2) {
        this.mainFramebufferWidth = this.mainFramebuffer.field_147622_a;
        this.mainFramebufferHeight = this.mainFramebuffer.field_147620_b;
        this.resetProjectionMatrix();
        for (Shader shader : this.listShaders) {
            shader.func_148045_a(this.projectionMatrix);
            if (-" ".length() <= 4) continue;
            return;
        }
        for (Framebuffer framebuffer : this.listFramebuffers) {
            framebuffer.func_147613_a(n, n2);
            if ("   ".length() > 0) continue;
            return;
        }
    }

    public void loadShaderGroup(float f) {
        if (ShaderGroup.SKokdYhOIlsXxMbnWdAn(f, this.field_148037_k) < 0) {
            this.field_148036_j += 1.0f - this.field_148037_k;
            this.field_148036_j += f;
            {}
        } else {
            this.field_148036_j += f - this.field_148037_k;
        }
        this.field_148037_k = f;
        while (ShaderGroup.YWxVxjUzUty(this.field_148036_j, 20.0f) > 0) {
            this.field_148036_j -= 20.0f;
            if (-" ".length() < " ".length()) continue;
            return;
        }
        for (Shader shader : this.listShaders) {
            shader.func_148042_a(this.field_148036_j / 20.0f);
            if (0 == 0) continue;
            return;
        }
    }

    public final String getShaderGroupName() {
        return this.shaderGroupName;
    }

    public Framebuffer getFramebuffer(String string) {
        Framebuffer framebuffer;
        if (string == null) {
            framebuffer = null;
            {}
        } else if (string.equals("minecraft:main")) {
            framebuffer = this.mainFramebuffer;
            {}
        } else {
            framebuffer = this.mapFramebuffers.get(string);
        }
        return framebuffer;
    }

    private static int UhbMYEBOKkumUfpwcSB(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int MXlrNeiDtGRZkPQsLab(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }

    private static int YWxVxjUzUty(float f, float f2) { return f > f2 ? 1 : (f == f2 ? 0 : -1); }

    private static int SKokdYhOIlsXxMbnWdAn(float f, float f2) { return f < f2 ? -1 : (f == f2 ? 0 : 1); }
}

