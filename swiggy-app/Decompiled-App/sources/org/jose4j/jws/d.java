package org.jose4j.jws;

import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.math.BigInteger;
import java.security.Key;
import java.security.PublicKey;
import java.security.interfaces.ECKey;
import java.security.spec.ECParameterSpec;
import org.jose4j.lang.InvalidKeyException;
import org.jose4j.lang.JoseException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f90240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f90241g;

    public d(String str, String str2, String str3, int i2) {
        super(str, str2);
        this.f90240f = str3;
        this.f90241g = i2;
    }

    public static byte[] q(byte[] bArr) throws IOException {
        int i2;
        byte[] bArr2;
        int length = bArr.length / 2;
        int i3 = length;
        while (true) {
            i2 = 1;
            if (i3 <= 1 || bArr[length - i3] != 0) {
                break;
            }
            i3--;
        }
        int i4 = length - i3;
        int i5 = bArr[i4] < 0 ? i3 + 1 : i3;
        int i6 = length;
        while (i6 > 1 && bArr[(length * 2) - i6] == 0) {
            i6--;
        }
        int i7 = (length * 2) - i6;
        int i8 = bArr[i7] < 0 ? i6 + 1 : i6;
        int i9 = i5 + 4 + i8;
        if (i9 > 255) {
            kotlinx.io.a.B("Invalid format of ECDSA signature");
            return null;
        }
        if (i9 < 128) {
            bArr2 = new byte[i5 + 6 + i8];
        } else {
            bArr2 = new byte[i5 + 7 + i8];
            bArr2[1] = -127;
            i2 = 2;
        }
        bArr2[0] = 48;
        bArr2[i2] = (byte) i9;
        bArr2[i2 + 1] = 2;
        bArr2[i2 + 2] = (byte) i5;
        int i10 = i2 + 3 + i5;
        System.arraycopy(bArr, i4, bArr2, i10 - i3, i3);
        bArr2[i10] = 2;
        bArr2[i10 + 1] = (byte) i8;
        System.arraycopy(bArr, i7, bArr2, ((i10 + 2) + i8) - i6, i6);
        return bArr2;
    }

    public static byte[] r(int i2, byte[] bArr) throws IOException {
        int i3;
        if (bArr.length < 8 || bArr[0] != 48) {
            kotlinx.io.a.B("Invalid format of ECDSA signature");
            return null;
        }
        byte b = bArr[1];
        if (b > 0) {
            i3 = 2;
        } else {
            if (b != -127) {
                kotlinx.io.a.B("Invalid format of ECDSA signature");
                return null;
            }
            i3 = 3;
        }
        int i4 = bArr[i3 + 1];
        int i5 = i4;
        while (i5 > 0 && bArr[((i3 + 2) + i4) - i5] == 0) {
            i5--;
        }
        int i6 = i3 + 2 + i4;
        int i7 = bArr[i6 + 1];
        int i8 = i7;
        while (i8 > 0 && bArr[((i6 + 2) + i7) - i8] == 0) {
            i8--;
        }
        int iMax = Math.max(Math.max(i5, i8), i2 / 2);
        int i9 = bArr[i3 - 1] & 255;
        if (i9 != bArr.length - i3 || i9 != i4 + 4 + i7 || bArr[i3] != 2 || bArr[i6] != 2) {
            kotlinx.io.a.B("Invalid format of ECDSA signature");
            return null;
        }
        int i10 = iMax * 2;
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, i6 - i5, bArr2, iMax - i5, i5);
        System.arraycopy(bArr, ((i6 + 2) + i7) - i8, bArr2, i10 - i8, i8);
        return bArr2;
    }

    @Override // org.jose4j.jws.a, org.jose4j.jws.h
    public final boolean i(byte[] bArr, Key key, byte[] bArr2, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar) throws JoseException {
        if (bArr.length <= this.f90241g) {
            BigInteger bigInteger = new BigInteger(1, org.jose4j.lang.a.i(bArr, 0, bArr.length / 2));
            int length = bArr.length / 2;
            BigInteger bigInteger2 = new BigInteger(1, org.jose4j.lang.a.i(bArr, length, length));
            BigInteger order = ((ECParameterSpec) org.jose4j.keys.d.f90258a.get(this.f90240f)).getOrder();
            BigInteger bigIntegerMod = bigInteger.mod(order);
            BigInteger bigInteger3 = BigInteger.ZERO;
            if (!bigIntegerMod.equals(bigInteger3) && !bigInteger2.mod(order).equals(bigInteger3)) {
                try {
                    return super.i(q(bArr), key, bArr2, aVar);
                } catch (IOException e2) {
                    throw new JoseException("Unable to convert R and S as a concatenated byte array to DER encoding.", e2);
                }
            }
        }
        return false;
    }

    @Override // org.jose4j.jws.a
    public final void p(PublicKey publicKey) throws InvalidKeyException {
        if (publicKey instanceof ECKey) {
            String str = (String) org.jose4j.keys.d.b.get(((ECKey) publicKey).getParams().getCurve());
            String str2 = this.f90240f;
            if (str2.equals(str)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.b);
            sb.append(RemoteSettings.FORWARD_SLASH_STRING);
            androidx.compose.ui.unit.a.z(sb, this.f90193c, " expects a key using ", str2, " but was ");
            sb.append(str);
            throw new InvalidKeyException(sb.toString());
        }
    }
}
