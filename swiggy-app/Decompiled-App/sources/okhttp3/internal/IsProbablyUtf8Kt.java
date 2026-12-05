package okhttp3.internal;

import java.io.EOFException;
import kotlin.Metadata;
import okio.BufferedSource;
import okio.f;
import okio.k0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"isProbablyUtf8", "", "Lokio/BufferedSource;", "codePointLimit", "", "okhttp"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class IsProbablyUtf8Kt {
    public static final boolean isProbablyUtf8(@NotNull BufferedSource bufferedSource, long j2) {
        bufferedSource.getClass();
        try {
            k0 k0VarPeek = bufferedSource.peek();
            for (long j3 = 0; j3 < j2 && !k0VarPeek.g(); j3++) {
                k0VarPeek.f(1L);
                f fVar = k0VarPeek.b;
                byte bQ = fVar.q(0L);
                if ((bQ & 224) == 192) {
                    k0VarPeek.f(2L);
                } else if ((bQ & 240) == 224) {
                    k0VarPeek.f(3L);
                } else if ((bQ & 248) == 240) {
                    k0VarPeek.f(4L);
                }
                int iM = fVar.M();
                if (Character.isISOControl(iM) && !Character.isWhitespace(iM)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
