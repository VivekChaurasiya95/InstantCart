package okhttp3.brotli;

import kotlin.Metadata;
import okhttp3.CompressionInterceptor;
import okhttp3.Gzip;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lokhttp3/brotli/BrotliInterceptor;", "Lokhttp3/CompressionInterceptor;", "<init>", "()V", "okhttp-brotli"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BrotliInterceptor extends CompressionInterceptor {

    @NotNull
    public static final BrotliInterceptor INSTANCE = new BrotliInterceptor();

    private BrotliInterceptor() {
        super(Brotli.INSTANCE, Gzip.INSTANCE);
    }
}
