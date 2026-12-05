package org.bouncycastle.asn1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f89257c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f89258a;
    public final int b;

    public a(byte[] bArr, int i2) {
        if (bArr == null) {
            com.google.gson.internal.c.s("'data' cannot be null");
            throw null;
        }
        if (bArr.length == 0 && i2 != 0) {
            com.google.gson.internal.c.t("zero length data with non-zero pad bits");
            throw null;
        }
        if (i2 > 7 || i2 < 0) {
            com.google.gson.internal.c.t("pad bits cannot be greater than 7 or less than 0");
            throw null;
        }
        this.f89258a = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
        this.b = i2;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (!(nVar instanceof a)) {
            return false;
        }
        a aVar = (a) nVar;
        int i2 = aVar.b;
        int i3 = this.b;
        if (i3 != i2) {
            return false;
        }
        byte[] bArr = aVar.f89258a;
        byte[] bArr2 = this.f89258a;
        int length = bArr2.length;
        if (length != bArr.length) {
            return false;
        }
        int i4 = length - 1;
        if (i4 < 0) {
            return true;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr2[i5] != bArr[i5]) {
                return false;
            }
        }
        return ((byte) (bArr2[i4] & (255 << i3))) == ((byte) (bArr[i4] & (255 << i3)));
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        int i2;
        byte[] bArr = this.f89258a;
        int length = bArr.length;
        int i3 = length - 1;
        if (i3 < 0) {
            return 1;
        }
        byte b = bArr[i3];
        int i4 = this.b;
        byte b2 = (byte) (b & (255 << i4));
        if (bArr == null) {
            i2 = 0;
        } else {
            while (true) {
                i3--;
                if (i3 < 0) {
                    break;
                }
                length = (length * 257) ^ bArr[i3];
            }
            i2 = length;
        }
        return i4 ^ ((i2 * 257) ^ b2);
    }

    @Override // org.bouncycastle.asn1.n
    public n n() {
        return new h0(this.f89258a, this.b);
    }

    public final byte[] p() {
        byte[] bArr = this.f89258a;
        if (bArr.length == 0) {
            return bArr;
        }
        byte[] bArrG = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
        int length = bArr.length - 1;
        bArrG[length] = (byte) ((255 << this.b) & bArrG[length]);
        return bArrG;
    }

    public final byte[] q() {
        if (this.b == 0) {
            return in.swiggy.android.widget.multisizemxn.item.n.g(this.f89258a);
        }
        defpackage.e.f("attempt to get non-octet aligned data from BIT STRING");
        return null;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
        try {
            byte[] encoded = getEncoded();
            for (int i2 = 0; i2 != encoded.length; i2++) {
                int i3 = (encoded[i2] >>> 4) & 15;
                char[] cArr = f89257c;
                stringBuffer.append(cArr[i3]);
                stringBuffer.append(cArr[encoded[i2] & 15]);
            }
            return stringBuffer.toString();
        } catch (IOException e2) {
            throw new ASN1ParsingException(com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("Internal error encoding BitString: ")), e2);
        }
    }
}
