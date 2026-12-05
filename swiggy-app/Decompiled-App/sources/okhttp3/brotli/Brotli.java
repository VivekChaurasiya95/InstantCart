package okhttp3.brotli;

import com.facebook.internal.x;
import kotlin.Metadata;
import okhttp3.CompressionInterceptor;
import okio.BufferedSource;
import okio.p0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.brotli.dec.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lokhttp3/brotli/Brotli;", "Lokhttp3/CompressionInterceptor$DecompressionAlgorithm;", "<init>", "()V", "Lokio/BufferedSource;", "compressedSource", "Lokio/p0;", "decompress", "(Lokio/BufferedSource;)Lokio/p0;", "", "getEncoding", "()Ljava/lang/String;", "encoding", "okhttp-brotli"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Brotli implements CompressionInterceptor.DecompressionAlgorithm {

    @NotNull
    public static final Brotli INSTANCE = new Brotli();

    private Brotli() {
    }

    @Override // okhttp3.CompressionInterceptor.DecompressionAlgorithm
    @NotNull
    public p0 decompress(@NotNull BufferedSource compressedSource) {
        compressedSource.getClass();
        return x.G0(new b(compressedSource.v1()));
    }

    @Override // okhttp3.CompressionInterceptor.DecompressionAlgorithm
    @NotNull
    public String getEncoding() {
        return "br";
    }
}
