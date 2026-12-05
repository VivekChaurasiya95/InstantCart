package okhttp3.internal.ws;

import androidx.camera.camera2.internal.l;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import kotlin.Metadata;
import okio.e;
import okio.f;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/ws/WebSocketProtocol;", "", "<init>", "()V", "Lokio/e;", "cursor", "", PayU3DS2Constants.KEY, "", "toggleMask", "(Lokio/e;[B)V", "", "code", "", "closeCodeExceptionMessage", "(I)Ljava/lang/String;", "validateCloseCode", "(I)V", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WebSocketProtocol {

    @NotNull
    public static final WebSocketProtocol INSTANCE = new WebSocketProtocol();

    private WebSocketProtocol() {
    }

    public final String closeCodeExceptionMessage(int code) {
        if (code < 1000 || code >= 5000) {
            return l.i(code, "Code must be in range [1000,5000): ");
        }
        if ((1004 > code || code >= 1007) && (1015 > code || code >= 3000)) {
            return null;
        }
        return l.j(code, "Code ", " is reserved and may not be used.");
    }

    public final void toggleMask(@NotNull e cursor, @NotNull byte[] key) {
        long j2;
        cursor.getClass();
        key.getClass();
        int length = key.length;
        int i2 = 0;
        do {
            byte[] bArr = cursor.f88823e;
            int i3 = cursor.f88824f;
            int i4 = cursor.f88825g;
            if (bArr != null) {
                while (i3 < i4) {
                    int i5 = i2 % length;
                    bArr[i3] = (byte) (bArr[i3] ^ key[i5]);
                    i3++;
                    i2 = i5 + 1;
                }
            }
            long j3 = cursor.f88822d;
            f fVar = cursor.f88820a;
            fVar.getClass();
            if (j3 == fVar.b) {
                defpackage.e.f("no more bytes");
                return;
            }
            j2 = cursor.f88822d;
        } while (cursor.d(j2 == -1 ? 0L : j2 + ((long) (cursor.f88825g - cursor.f88824f))) != -1);
    }

    public final void validateCloseCode(int code) {
        String strCloseCodeExceptionMessage = closeCodeExceptionMessage(code);
        if (strCloseCodeExceptionMessage == null) {
            return;
        }
        strCloseCodeExceptionMessage.getClass();
        kotlinx.io.a.q(strCloseCodeExceptionMessage);
    }
}
