/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.ByteStreams
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.ccbluex.liquidbounce.utils.misc;

import com.google.common.io.ByteStreams;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 1, 16}, bv={1, 0, 3}, k=1, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0007J\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004H\u0002J \u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004J\"\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lnet/ccbluex/liquidbounce/utils/misc/HttpUtils;", "", "()V", "DEFAULT_AGENT", "", "download", "", "url", "file", "Ljava/io/File;", "get", "make", "Ljava/net/HttpURLConnection;", "method", "agent", "request", "requestStream", "Ljava/io/InputStream;", "LiquidBounce"})
public final class HttpUtils {
    public static final String DEFAULT_AGENT;
    public static final HttpUtils INSTANCE;

    public final HttpURLConnection make(String string, String string2, String string3) {
        try {
        URLConnection uRLConnection = new URL(string).openConnection();
        if (uRLConnection == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection)uRLConnection;
        httpURLConnection.setRequestMethod(string2);
        httpURLConnection.setConnectTimeout(2000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setRequestProperty("User-Agent", string3);
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setDoOutput(true);
        return httpURLConnection;
    
        } catch (Throwable recoveryFailure) {
            throw HttpUtils.<RuntimeException>recoveryPropagateChecked(recoveryFailure);
        }
    }

    public static HttpURLConnection make$default(HttpUtils httpUtils, String string, String string2, String string3, int n, Object object) {
        if ((n & 4) != 0) {
            string3 = "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0";
        }
        return httpUtils.make(string, string2, string3);
    }

    @NotNull
    public final String request(@NotNull String string, @NotNull String string2, @NotNull String string3) throws IOException {
        Intrinsics.checkParameterIsNotNull(string, "url");
        Intrinsics.checkParameterIsNotNull(string2, "method");
        Intrinsics.checkParameterIsNotNull(string3, "agent");
        HttpURLConnection httpURLConnection = this.make(string, string2, string3);
        InputStream inputStream = httpURLConnection.getInputStream();
        Intrinsics.checkExpressionValueIsNotNull(inputStream, "connection.inputStream");
        InputStream inputStream2 = inputStream;
        Charset charset = Charsets.UTF_8;
        boolean bl = false;
        return TextStreamsKt.readText(new InputStreamReader(inputStream2, charset));
    }

    public static String request$default(HttpUtils httpUtils, String string, String string2, String string3, int n, Object object) throws IOException {
        if ((n & 4) != 0) {
            string3 = "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0";
        }
        return httpUtils.request(string, string2, string3);
    }

    @Nullable
    public final InputStream requestStream(@NotNull String string, @NotNull String string2, @NotNull String string3) throws IOException {
        Intrinsics.checkParameterIsNotNull(string, "url");
        Intrinsics.checkParameterIsNotNull(string2, "method");
        Intrinsics.checkParameterIsNotNull(string3, "agent");
        HttpURLConnection httpURLConnection = this.make(string, string2, string3);
        return httpURLConnection.getInputStream();
    }

    public static InputStream requestStream$default(HttpUtils httpUtils, String string, String string2, String string3, int n, Object object) throws IOException {
        if ((n & 4) != 0) {
            string3 = "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0";
        }
        return httpUtils.requestStream(string, string2, string3);
    }

    @JvmStatic
    @NotNull
    public static final String get(@NotNull String string) throws IOException {
        Intrinsics.checkParameterIsNotNull(string, "url");
        return HttpUtils.request$default(INSTANCE, string, "GET", null, 4, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @JvmStatic
    public static final long download(@NotNull String string, @NotNull File file) throws IOException {
        long l;
        Intrinsics.checkParameterIsNotNull(string, "url");
        Intrinsics.checkParameterIsNotNull(file, "file");
        Closeable closeable = new FileOutputStream(file);
        boolean bl = false;
        Throwable throwable = null;
        try {
            FileOutputStream fileOutputStream = (FileOutputStream)closeable;
            boolean bl2 = false;
            l = ByteStreams.copy((InputStream)HttpUtils.make$default(INSTANCE, string, "GET", null, 4, null).getInputStream(), (OutputStream)fileOutputStream);
            {}
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally(closeable, throwable);
        }
        return l;
    }

    static {
        HttpUtils httpUtils;
        DEFAULT_AGENT = "Mozilla/5.0 (Windows NT 6.1; WOW64; rv:25.0) Gecko/20100101 Firefox/25.0";
        INSTANCE = httpUtils = new HttpUtils();
        HttpURLConnection.setFollowRedirects(true);
    }
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException recoveryPropagateChecked(Throwable error) throws E {
        throw (E)error;
    }
}

