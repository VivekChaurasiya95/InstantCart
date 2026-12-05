package in.swiggy.android.tejas.network.retrofit.interceptors;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.text.x;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Interceptor {

    @NotNull
    public static final h Companion = new h(0);
    private static final Charset UTF8 = Charset.forName("UTF-8");

    @NotNull
    private final in.swiggy.android.commons.utils.a appBuildDetails;
    private String curlOptions;

    public i(in.swiggy.android.commons.utils.a aVar) {
        aVar.getClass();
        this.appBuildDetails = aVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        Charset charset;
        chain.getClass();
        Request request = chain.request();
        if (((in.swiggy.android.dependencyconfig.d) this.appBuildDetails).f()) {
            HttpLoggingInterceptor.Logger logger = HttpLoggingInterceptor.Logger.DEFAULT;
            String str = this.curlOptions;
            String strConcat = str != null ? "curl ".concat(str) : "curl";
            String str2 = ((Object) strConcat) + " -X " + request.getMethod();
            Headers headers = request.getHeaders();
            int size = headers.size();
            boolean z = false;
            for (int i2 = 0; i2 < size; i2++) {
                String strName = headers.name(i2);
                String strValue = headers.value(i2);
                int length = strValue.length() - 1;
                if (strValue.length() > 0) {
                    if (strValue.charAt(0) == '\"' && strValue.charAt(length) == '\"') {
                        strValue = w.D("\\\"", strValue.substring(1, length), "\\\"");
                    }
                    if ("Accept-Encoding".equalsIgnoreCase(strName) && "gzip".equalsIgnoreCase(strValue)) {
                        z = true;
                    }
                    str2 = ((Object) str2) + " -H \"" + strName + ComposeSessionReplayConstants.Formats.COLON_SPACE + strValue + "\"";
                }
            }
            RequestBody body = request.getBody();
            if (body != null) {
                okio.f fVar = new okio.f();
                body.writeTo(fVar);
                MediaType contentType = body.getContentType();
                if (contentType == null || (charset = contentType.charset(UTF8)) == null) {
                    charset = UTF8;
                }
                charset.getClass();
                str2 = ((Object) str2) + " --data $'" + x.t(fVar.H(fVar.b, charset), "\n", "\\n", false) + "'";
            }
            String str3 = z ? " --compressed " : " ";
            String str4 = ((Object) str2) + str3 + "\"" + request.getUrl() + "\"";
            logger.log("╭--- cURL (" + request.getUrl() + ")");
            logger.log(str4);
            logger.log("╰--- (copy and paste the above line to a terminal)");
        }
        return chain.proceed(request);
    }
}
