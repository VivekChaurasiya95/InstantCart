package in.swiggy.dls.componentkit.view.recycler;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.dls.imageloading.f;
import io.ktor.util.j;
import java.io.File;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okio.ByteString;
import okio.e0;
import org.jose4j.jwe.e;
import org.jose4j.keys.AesKey;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f82313a;

    public static final int a(int i2) {
        int i3 = j.f86273i;
        int i4 = i2 - 1;
        int i5 = i4 | (i4 >>> 1);
        int i6 = i5 | (i5 >>> 2);
        int i7 = i6 | (i6 >>> 4);
        int i8 = i7 | (i7 >>> 8);
        int i9 = i8 | (i8 >>> 16);
        if (i9 < 4) {
            return 4;
        }
        return i9 + 1;
    }

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        if (StringsKt.T(str)) {
            return str;
        }
        try {
            return x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(x.t(str, "%20", " ", false), "%21", "!", false), "%22", "\"", false), "%23", ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false), "%24", "$", false), "%25", "%", false), Constants.SessionReplay.URL_ENCODED_AMPERSAND, "&", false), "%27", "'", false), "%28", "(", false), "%29", ")", false), "%2A", ComposeSessionReplayConstants.Masking.MASK_CHARACTER, false), "%2B", "+", false), "%2C", ",", false), "%2F", RemoteSettings.FORWARD_SLASH_STRING, false), "%3A", ":", false), "%3B", ";", false), Constants.SessionReplay.URL_ENCODED_EQUALS, "=", false), "%3F", "?", false), "%40", "@", false), "%5B", "[", false), "%5D", "]", false), "%2a", ComposeSessionReplayConstants.Masking.MASK_CHARACTER, false), "%2b", "+", false), "%2c", ",", false), "%2f", RemoteSettings.FORWARD_SLASH_STRING, false), "%3a", ":", false), "%3b", ";", false), "%3d", "=", false), "%3f", "?", false), "%5b", "[", false), "%5d", "]", false);
        } catch (Exception unused) {
            return str;
        }
    }

    public static byte[] c(byte[] bArr, byte[] bArr2, byte[] bArr3, Cipher cipher) throws JoseException {
        if (bArr3 != null && bArr3.length > 0) {
            cipher.updateAAD(bArr3);
        }
        try {
            return cipher.doFinal(org.jose4j.lang.a.b(bArr, bArr2));
        } catch (BadPaddingException | IllegalBlockSizeException e2) {
            throw new JoseException(e2.toString(), e2);
        }
    }

    public static String d(String str, String str2) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringBuilder sb = null;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2;
            while (i3 < length && i(str2, str.charAt(i3))) {
                i3++;
            }
            if (i3 == length) {
                if (i2 == 0) {
                    return str;
                }
                if (sb != null) {
                    sb.append((CharSequence) str, i2, length);
                }
                return String.valueOf(sb);
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            if (i3 > i2) {
                sb.append((CharSequence) str, i2, i3);
            }
            i2 = i3 + 1;
            while (i2 < length && !i(str2, str.charAt(i2))) {
                i2++;
            }
            try {
                byte[] bArrO = x.o(str.substring(i3, i2));
                int length2 = bArrO.length;
                for (int i4 = 0; i4 < length2; i4++) {
                    sb.append('%');
                    char[] cArr = in.swiggy.kmm.asseturlbuilder.util.a.f84691c;
                    sb.append(cArr[(bArrO[i4] & 240) >> 4]);
                    sb.append(cArr[bArrO[i4] & 15]);
                }
            } catch (Exception e2) {
                kotlinx.io.a.d(e2);
                return null;
            }
        }
        return sb != null ? sb.toString() : str;
    }

    public static e0 f(String str, boolean z) {
        str.getClass();
        ByteString byteString = okio.internal.c.f88843a;
        okio.f fVar = new okio.f();
        fVar.l0(str);
        return okio.internal.c.d(fVar, z);
    }

    public static e0 g(File file) {
        String str = e0.b;
        file.getClass();
        String string = file.toString();
        string.getClass();
        return f(string, false);
    }

    public static boolean i(String str, char c2) {
        if ('A' <= c2 && c2 < '[') {
            return true;
        }
        if ('a' <= c2 && c2 < '{') {
            return true;
        }
        if ('0' <= c2 && c2 < ':') {
            return true;
        }
        int iQ = StringsKt.Q("_-!.~'()*", c2, 0, 6);
        int i2 = in.swiggy.kmm.asseturlbuilder.util.a.b;
        if (iQ == i2) {
            return (str == null || StringsKt.Q(str, c2, 0, 6) == i2) ? false : true;
        }
        return true;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        int i2 = this.f82313a;
    }

    public com.airbnb.lottie.network.f e(Key key, byte[] bArr, byte[] bArr2, byte[] bArr3) throws JoseException {
        Cipher cipherH = h(key, bArr, 1);
        if (bArr3 != null && bArr3.length > 0) {
            cipherH.updateAAD(bArr3);
        }
        try {
            byte[] bArrDoFinal = cipherH.doFinal(bArr2);
            com.airbnb.lottie.network.f fVar = new com.airbnb.lottie.network.f(28);
            int length = bArrDoFinal.length - 16;
            fVar.b = org.jose4j.lang.a.i(bArrDoFinal, 0, length);
            fVar.f14457c = org.jose4j.lang.a.i(bArrDoFinal, length, 16);
            return fVar;
        } catch (BadPaddingException | IllegalBlockSizeException e2) {
            throw new JoseException(e2.toString(), e2);
        }
    }

    public Cipher h(Key key, byte[] bArr, int i2) throws JoseException {
        Cipher cipherN = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.n("AES/GCM/NoPadding");
        try {
            cipherN.init(i2, key, new GCMParameterSpec(org.jose4j.lang.a.a(16), bArr));
            return cipherN;
        } catch (InvalidAlgorithmParameterException e2) {
            throw new JoseException(e2.toString(), e2);
        } catch (InvalidKeyException e3) {
            throw new JoseException("Invalid key for AES/GCM/NoPadding", e3);
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        int i2 = this.f82313a;
    }

    public boolean k(org.slf4j.b bVar, int i2, String str) {
        if (e.a(i2, "AES/GCM/NoPadding")) {
            byte[] bArr = {112, 108, 97, 105, 110, 116, 101, 120, 116};
            byte[] bArr2 = {97, 97, 100};
            byte[] bArrF = org.jose4j.lang.a.f(i2);
            try {
                e(new AesKey(bArrF), org.jose4j.lang.a.f(12), bArr, bArr2);
                return true;
            } catch (Throwable th) {
                bVar.c(str, "{} is not available ({}).", org.jose4j.lang.b.b(th));
            }
        }
        return false;
    }

    private final void A() {
    }

    private final void B() {
    }

    private final void C() {
    }

    private final void D() {
    }

    private final void E() {
    }

    private final void l() {
    }

    private final void m() {
    }

    private final void n() {
    }

    private final void o() {
    }

    private final void p() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void s() {
    }

    private final void t() {
    }

    private final void u() {
    }

    private final void v() {
    }

    private final void w() {
    }

    private final void x() {
    }

    private final void y() {
    }

    private final void z() {
    }
}
