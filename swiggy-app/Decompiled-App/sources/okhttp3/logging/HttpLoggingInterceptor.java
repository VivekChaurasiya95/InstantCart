package okhttp3.logging;

import androidx.camera.camera2.internal.l;
import com.facebook.appevents.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import defpackage.w;
import in.juspay.hypersdk.core.PaymentConstants;
import java.nio.charset.Charset;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import kotlin.enums.a;
import kotlin.enums.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Internal;
import okhttp3.internal.IsProbablyUtf8Kt;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import okio.BufferedSource;
import okio.f;
import okio.u;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u000b\u0018\u0000 +2\u00020\u0001:\u0003,-+B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010!\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010'\u001a\u0004\b(\u0010)\"\u0004\b\u0015\u0010*¨\u0006."}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor;", "Lokhttp3/Interceptor;", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "logger", "<init>", "(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V", "Lokhttp3/Headers;", "headers", "", "i", "", "logHeader", "(Lokhttp3/Headers;I)V", "", "bodyHasUnknownEncoding", "(Lokhttp3/Headers;)Z", "Lokhttp3/Response;", "response", "bodyIsStreaming", "(Lokhttp3/Response;)Z", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", FirebaseAnalytics.Param.LEVEL, "setLevel", "(Lokhttp3/logging/HttpLoggingInterceptor$Level;)Lokhttp3/logging/HttpLoggingInterceptor;", "Lokhttp3/Interceptor$Chain;", "chain", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lokhttp3/HttpUrl;", PaymentConstants.URL, "", "redactUrl$logging_interceptor", "(Lokhttp3/HttpUrl;)Ljava/lang/String;", "redactUrl", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "", "headersToRedact", "Ljava/util/Set;", "queryParamsNameToRedact", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "getLevel", "()Lokhttp3/logging/HttpLoggingInterceptor$Level;", "(Lokhttp3/logging/HttpLoggingInterceptor$Level;)V", "Companion", "Level", "Logger", "logging-interceptor"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HttpLoggingInterceptor implements Interceptor {

    @NotNull
    private volatile Set<String> headersToRedact;

    @NotNull
    private volatile Level level;

    @NotNull
    private final Logger logger;

    @NotNull
    private volatile Set<String> queryParamsNameToRedact;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Level;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "logging-interceptor"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY;

        private static final /* synthetic */ a $ENTRIES = b.a(values());

        @NotNull
        public static a getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "", "log", "", "message", "", "Companion", "logging-interceptor"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface Logger {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.$$INSTANCE;

        @NotNull
        public static final Logger DEFAULT = new Companion.DefaultLogger();

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0007"}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Logger$Companion;", "", "<init>", "()V", "DEFAULT", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "DefaultLogger", "logging-interceptor"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Logger$Companion$DefaultLogger;", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "<init>", "()V", "log", "", "message", "", "logging-interceptor"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final class DefaultLogger implements Logger {
                @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
                public void log(@NotNull String message) {
                    message.getClass();
                    Platform.log$default(Platform.INSTANCE.get(), message, 0, null, 6, null);
                }
            }

            private Companion() {
            }
        }

        void log(@NotNull String message);
    }

    public HttpLoggingInterceptor(@NotNull Logger logger) {
        logger.getClass();
        this.logger = logger;
        EmptySet emptySet = EmptySet.f87282a;
        this.headersToRedact = emptySet;
        this.queryParamsNameToRedact = emptySet;
        this.level = Level.NONE;
    }

    private final boolean bodyHasUnknownEncoding(Headers headers) {
        String str = headers.get("Content-Encoding");
        return (str == null || str.equalsIgnoreCase("identity") || str.equalsIgnoreCase("gzip")) ? false : true;
    }

    private final boolean bodyIsStreaming(Response response) {
        MediaType mediaType = response.getBody().getMediaType();
        return mediaType != null && Intrinsics.e(mediaType.getType(), ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT) && Intrinsics.e(mediaType.getSubtype(), "event-stream");
    }

    private final void logHeader(Headers headers, int i2) {
        String strValue = this.headersToRedact.contains(headers.name(i2)) ? "██" : headers.value(i2);
        this.logger.log(headers.name(i2) + ComposeSessionReplayConstants.Formats.COLON_SPACE + strValue);
    }

    /* JADX WARN: Code duplicated, block: B:81:0x0280  */
    /* JADX WARN: Code duplicated, block: B:83:0x0292  */
    /* JADX WARN: Code duplicated, block: B:86:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:89:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x031e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0329 A[LOOP:1: B:93:0x0327->B:94:0x0329, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x0280, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x02bf, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x02fc, please report this as an issue */
    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws Exception {
        String str;
        String str2;
        long jNanoTime;
        Response responseProceed;
        long j2;
        String str3;
        StringBuilder sb;
        Headers headers;
        int size;
        int i2;
        Long lValueOf;
        chain.getClass();
        Level level = this.level;
        Request request = chain.request();
        if (level == Level.NONE) {
            return chain.proceed(request);
        }
        boolean z = true;
        boolean z2 = level == Level.BODY;
        if (!z2 && level != Level.HEADERS) {
            z = false;
        }
        RequestBody body = request.getBody();
        Connection connection = chain.connection();
        StringBuilder sb2 = new StringBuilder("--> ");
        sb2.append(request.getMethod());
        sb2.append(SafeJsonPrimitive.NULL_CHAR);
        sb2.append(redactUrl$logging_interceptor(request.getUrl()));
        sb2.append(connection != null ? " " + connection.getProtocol() : "");
        String string = sb2.toString();
        if (!z && body != null) {
            StringBuilder sbZ = l.z(string, " (");
            sbZ.append(body.contentLength());
            sbZ.append("-byte body)");
            string = sbZ.toString();
        }
        this.logger.log(string);
        Long lValueOf2 = null;
        try {
            if (z) {
                Headers headers2 = request.getHeaders();
                if (body != null) {
                    MediaType mediaType = body.getContentType();
                    if (mediaType != null && headers2.get(Constants.Network.CONTENT_TYPE_HEADER) == null) {
                        this.logger.log("Content-Type: " + mediaType);
                    }
                    if (body.contentLength() != -1 && headers2.get(Constants.Network.CONTENT_LENGTH_HEADER) == null) {
                        this.logger.log("Content-Length: " + body.contentLength());
                    }
                } else {
                    z2 = z2;
                    z = z;
                }
                int size2 = headers2.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    logHeader(headers2, i3);
                }
                if (!z2 || body == null) {
                    str = "Content-Encoding";
                    str2 = "";
                    this.logger.log("--> END " + request.getMethod());
                } else if (bodyHasUnknownEncoding(request.getHeaders())) {
                    this.logger.log("--> END " + request.getMethod() + " (encoded body omitted)");
                } else if (body.isDuplex()) {
                    this.logger.log("--> END " + request.getMethod() + " (duplex request body omitted)");
                } else if (body.isOneShot()) {
                    this.logger.log("--> END " + request.getMethod() + " (one-shot body omitted)");
                } else {
                    f fVar = new f();
                    body.writeTo(fVar);
                    if ("gzip".equalsIgnoreCase(headers2.get("Content-Encoding"))) {
                        lValueOf = Long.valueOf(fVar.b);
                        u uVar = new u(fVar);
                        try {
                            fVar = new f();
                            fVar.T(uVar);
                            uVar.close();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                c.j(uVar, th);
                                throw th2;
                            }
                        }
                    } else {
                        lValueOf = null;
                    }
                    Charset charsetCharsetOrUtf8 = Internal.charsetOrUtf8(body.getContentType());
                    this.logger.log("");
                    str = "Content-Encoding";
                    boolean zIsProbablyUtf8 = IsProbablyUtf8Kt.isProbablyUtf8(fVar, 16L);
                    Logger logger = this.logger;
                    if (zIsProbablyUtf8) {
                        str2 = "";
                        if (lValueOf != null) {
                            logger.log("--> END " + request.getMethod() + " (" + fVar.b + "-byte, " + lValueOf.longValue() + "-gzipped-byte body)");
                        } else {
                            logger.log(fVar.L0(charsetCharsetOrUtf8));
                            this.logger.log("--> END " + request.getMethod() + " (" + body.contentLength() + "-byte body)");
                        }
                    } else {
                        StringBuilder sb3 = new StringBuilder("--> END ");
                        sb3.append(request.getMethod());
                        sb3.append(" (binary ");
                        str2 = "";
                        sb3.append(body.contentLength());
                        sb3.append("-byte body omitted)");
                        logger.log(sb3.toString());
                    }
                }
                jNanoTime = System.nanoTime();
                responseProceed = chain.proceed(request);
                long jNanoTime2 = (System.nanoTime() - jNanoTime) / Constants.Network.MAX_PAYLOAD_SIZE;
                ResponseBody body2 = responseProceed.getBody();
                body2.getClass();
                j2 = body2.getContentLength();
                if (j2 != -1) {
                    str3 = j2 + "-byte";
                } else {
                    str3 = "unknown-length";
                }
                Logger logger2 = this.logger;
                sb = new StringBuilder();
                sb.append("<-- " + responseProceed.getCode());
                if (responseProceed.getMessage().length() > 0) {
                    sb.append(" " + responseProceed.getMessage());
                }
                sb.append(" " + redactUrl$logging_interceptor(responseProceed.getRequest().getUrl()) + " (" + jNanoTime2 + "ms");
                if (!z) {
                    sb.append(", " + str3 + " body");
                }
                sb.append(")");
                logger2.log(sb.toString());
                if (z) {
                    headers = responseProceed.getHeaders();
                    size = headers.size();
                    for (i2 = 0; i2 < size; i2++) {
                        logHeader(headers, i2);
                    }
                    if (!z2 && HttpHeaders.promisesBody(responseProceed)) {
                        if (bodyHasUnknownEncoding(responseProceed.getHeaders())) {
                            this.logger.log("<-- END HTTP (encoded body omitted)");
                            return responseProceed;
                        }
                        if (bodyIsStreaming(responseProceed)) {
                            this.logger.log("<-- END HTTP (streaming)");
                            return responseProceed;
                        }
                        BufferedSource bodySource = body2.getSource();
                        bodySource.request(Long.MAX_VALUE);
                        long jNanoTime3 = (System.nanoTime() - jNanoTime) / Constants.Network.MAX_PAYLOAD_SIZE;
                        f fVarC = bodySource.c();
                        if ("gzip".equalsIgnoreCase(headers.get(str))) {
                            lValueOf2 = Long.valueOf(fVarC.b);
                            u uVar2 = new u(fVarC.clone());
                            try {
                                fVarC = new f();
                                fVarC.T(uVar2);
                                uVar2.close();
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    c.j(uVar2, th3);
                                    throw th4;
                                }
                            }
                        }
                        Charset charsetCharsetOrUtf9 = Internal.charsetOrUtf8(body2.getMediaType());
                        if (!IsProbablyUtf8Kt.isProbablyUtf8(fVarC, 16L)) {
                            this.logger.log(str2);
                            Logger logger3 = this.logger;
                            StringBuilder sbS = w.s(jNanoTime3, "<-- END HTTP (", "ms, binary ");
                            sbS.append(fVarC.b);
                            sbS.append("-byte body omitted)");
                            logger3.log(sbS.toString());
                            return responseProceed;
                        }
                        if (j2 != 0) {
                            this.logger.log(str2);
                            this.logger.log(fVarC.clone().L0(charsetCharsetOrUtf9));
                        }
                        Logger logger4 = this.logger;
                        StringBuilder sb4 = new StringBuilder();
                        StringBuilder sbS2 = w.s(jNanoTime3, "<-- END HTTP (", "ms, ");
                        sbS2.append(fVarC.b);
                        sbS2.append("-byte");
                        sb4.append(sbS2.toString());
                        if (lValueOf2 != null) {
                            sb4.append(", " + lValueOf2.longValue() + "-gzipped-byte");
                        }
                        sb4.append(" body)");
                        logger4.log(sb4.toString());
                        return responseProceed;
                    }
                    this.logger.log("<-- END HTTP");
                }
                return responseProceed;
            }
            z2 = z2;
            z = z;
            responseProceed = chain.proceed(request);
            long jNanoTime4 = (System.nanoTime() - jNanoTime) / Constants.Network.MAX_PAYLOAD_SIZE;
            ResponseBody body3 = responseProceed.getBody();
            body3.getClass();
            j2 = body3.getContentLength();
            if (j2 != -1) {
                str3 = j2 + "-byte";
            } else {
                str3 = "unknown-length";
            }
            Logger logger5 = this.logger;
            sb = new StringBuilder();
            sb.append("<-- " + responseProceed.getCode());
            if (responseProceed.getMessage().length() > 0) {
                sb.append(" " + responseProceed.getMessage());
            }
            sb.append(" " + redactUrl$logging_interceptor(responseProceed.getRequest().getUrl()) + " (" + jNanoTime4 + "ms");
            if (!z) {
                sb.append(", " + str3 + " body");
            }
            sb.append(")");
            logger5.log(sb.toString());
            if (z) {
                headers = responseProceed.getHeaders();
                size = headers.size();
                while (i2 < size) {
                    logHeader(headers, i2);
                }
                if (!z2) {
                }
                this.logger.log("<-- END HTTP");
            }
            return responseProceed;
        } catch (Exception e2) {
            this.logger.log(("<-- HTTP FAILED: " + e2 + FilenameUtils.EXTENSION_SEPARATOR).concat(" " + redactUrl$logging_interceptor(request.getUrl()) + " (" + ((System.nanoTime() - jNanoTime) / Constants.Network.MAX_PAYLOAD_SIZE) + "ms)"));
            throw e2;
        }
        str = "Content-Encoding";
        str2 = "";
        jNanoTime = System.nanoTime();
    }

    public final void level(@NotNull Level level) {
        level.getClass();
        this.level = level;
    }

    @NotNull
    public final String redactUrl$logging_interceptor(@NotNull HttpUrl url) {
        url.getClass();
        if (this.queryParamsNameToRedact.isEmpty() || url.querySize() == 0) {
            return url.getUrl();
        }
        HttpUrl.Builder builderQuery = url.newBuilder().query(null);
        int iQuerySize = url.querySize();
        for (int i2 = 0; i2 < iQuerySize; i2++) {
            String strQueryParameterName = url.queryParameterName(i2);
            builderQuery.addEncodedQueryParameter(strQueryParameterName, this.queryParamsNameToRedact.contains(strQueryParameterName) ? "██" : url.queryParameterValue(i2));
        }
        return builderQuery.toString();
    }

    @NotNull
    public final HttpLoggingInterceptor setLevel(@NotNull Level level) {
        level.getClass();
        this.level = level;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HttpLoggingInterceptor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public /* synthetic */ HttpLoggingInterceptor(Logger logger, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Logger.DEFAULT : logger);
    }
}
