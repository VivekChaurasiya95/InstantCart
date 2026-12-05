package krrvc;

import android.util.Base64;
import android.util.Pair;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.phonepe.intent.sdk.contracts.DeviceIdListener;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Date;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
@Instrumented
public final class zihjx implements jmjou.rmqfk {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
    public jmjou.jmjou f88752cqqlq;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public jmjou f88753irjuc;

    @Override // jmjou.rmqfk
    public final void init(jmjou.jmjou jmjouVar, jmjou.jmjou.chmha chmhaVar) {
        this.f88752cqqlq = jmjouVar;
        this.f88753irjuc = (jmjou) jmjouVar.irjuc(jmjou.class);
    }

    public final void irjuc(boolean z, DeviceIdListener deviceIdListener) {
        String strIrjuc = this.f88753irjuc.irjuc();
        rcibs.irjuc("MerchantTransaction", "DeviceID" + strIrjuc);
        if (deviceIdListener != null) {
            if (z) {
                this.f88752cqqlq.getClass();
                String strIrjuc2 = jmjou.jmjou.irjuc();
                try {
                    byte[] bytes = (strIrjuc + ":" + new Date().getTime()).getBytes();
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.update(strIrjuc2.getBytes(StandardCharsets.UTF_8));
                    Pair<byte[], byte[]> pairIrjuc = irjuc(bytes, messageDigest.digest());
                    if (pairIrjuc == null) {
                        strIrjuc = null;
                    } else {
                        byte[] bArr = (byte[]) pairIrjuc.first;
                        byte[] bArr2 = (byte[]) pairIrjuc.second;
                        StringBuilder sb = new StringBuilder();
                        for (byte b : bArr) {
                            String hexString = Integer.toHexString(b & 255);
                            if (hexString.length() == 1) {
                                sb.append('0');
                            }
                            sb.append(hexString);
                        }
                        StringBuilder sb2 = new StringBuilder();
                        for (byte b2 : bArr2) {
                            String hexString2 = Integer.toHexString(b2 & 255);
                            if (hexString2.length() == 1) {
                                sb2.append('0');
                            }
                            sb2.append(hexString2);
                        }
                        String string = sb.toString();
                        String string2 = sb2.toString();
                        this.f88752cqqlq.getClass();
                        strIrjuc = Base64.encodeToString(l.p(string2, string, ":", (String) jmjou.jmjou.irjuc("com.phonepe.android.sdk.AppId")).getBytes(StandardCharsets.UTF_8), 2);
                    }
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            deviceIdListener.onDeviceIdAvailable(strIrjuc);
        }
    }

    @Override // jmjou.rmqfk
    public final boolean isCachingAllowed() {
        return true;
    }

    public static Pair<byte[], byte[]> irjuc(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, CLConstants.AES_KEY_VAULT_KEY);
            byte[] bArr3 = new byte[16];
            new SecureRandom().nextBytes(bArr3);
            LogInstrumentation.d("MainActivity", "encrypt: " + bArr3);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return new Pair<>(cipher.doFinal(bArr), bArr3);
        } catch (Exception e2) {
            rcibs.irjuc("MerchantTransaction", "Error in encrypting value", e2);
            return null;
        }
    }
}
