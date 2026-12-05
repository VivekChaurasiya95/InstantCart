package androidx.camera.camera2.internal.compat.workaround;

import android.os.IInterface;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.transition.o;
import androidx.work.multiprocess.l;
import androidx.work.multiprocess.m;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.nimbusds.jose.JOSEException;
import defpackage.w;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.IllegalFormatException;
import java.util.Locale;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1033a;
    public final String b;

    public b(String str, int i2) {
        this.f1033a = i2;
        switch (i2) {
            case 4:
                str.getClass();
                this.b = str;
                break;
            default:
                this.b = w.l("UID: [", "]  PID: [", Process.myUid(), Process.myPid(), "] ").concat(str);
                break;
        }
    }

    public static byte[] c(byte[] bArr) {
        if (bArr == null) {
            bArr = new byte[0];
        }
        return o.n(com.google.android.play.core.splitinstall.o.R(bArr.length), bArr);
    }

    public static String e(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e2) {
                LogInstrumentation.e("PlayCore", "Unable to format ".concat(str2), e2);
                str2 = androidx.camera.camera2.internal.l.p(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return w.m(str, " : ", str2);
    }

    @Override // androidx.work.multiprocess.l
    public void a(IInterface iInterface, m mVar) {
        ((androidx.work.multiprocess.e) iInterface).c(this.b, mVar);
    }

    public SecretKeySpec b(SecretKey secretKey, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) throws JOSEException {
        byte[] bArrN = o.n(bArr, bArr2, bArr3, bArr4, bArr5);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(this.b);
            messageDigest.getDigestLength();
            messageDigest.getDigestLength();
            int digestLength = messageDigest.getDigestLength() * 8;
            int i2 = (digestLength + 255) / digestLength;
            for (int i3 = 1; i3 <= i2; i3++) {
                messageDigest.update(com.google.android.play.core.splitinstall.o.R(i3));
                messageDigest.update(secretKey.getEncoded());
                if (bArrN != null) {
                    messageDigest.update(bArrN);
                }
                try {
                    byteArrayOutputStream.write(messageDigest.digest());
                } catch (IOException e2) {
                    throw new JOSEException(com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("Couldn't write derived key: ")), e2);
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            int length = byteArray.length;
            if (byteArray.length == 32) {
                return new SecretKeySpec(byteArray, CLConstants.AES_KEY_VAULT_KEY);
            }
            byte[] bArr6 = new byte[32];
            System.arraycopy(byteArray, 0, bArr6, 0, 32);
            return new SecretKeySpec(bArr6, CLConstants.AES_KEY_VAULT_KEY);
        } catch (NoSuchAlgorithmException e3) {
            throw new JOSEException("Couldn't get message digest for KDF: " + e3.getMessage(), e3);
        }
    }

    public void d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            LogInstrumentation.i("PlayCore", e(this.b, str, objArr));
        }
    }

    public String toString() {
        switch (this.f1033a) {
            case 4:
                return androidx.camera.camera2.internal.l.v(new StringBuilder("DismissCta(text='"), this.b, "')");
            case 5:
            default:
                return super.toString();
            case 6:
                return androidx.camera.camera2.internal.l.v(new StringBuilder("Phase('"), this.b, "')");
        }
    }

    public /* synthetic */ b(String str, int i2, boolean z) {
        this.f1033a = i2;
        this.b = str;
    }
}
