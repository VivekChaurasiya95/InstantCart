package org.bouncycastle.crypto.engines;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.math.BigInteger;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public class CramerShoupCiphertext {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    BigInteger f89496e;
    BigInteger u1;
    BigInteger u2;
    BigInteger v;

    public CramerShoupCiphertext(byte[] bArr) {
        int iN = u.n(bArr, 0);
        int i2 = 4 + iN;
        this.u1 = new BigInteger(n.p(4, bArr, i2));
        int i3 = iN + 8;
        int iN2 = u.n(bArr, i2) + i3;
        this.u2 = new BigInteger(n.p(i3, bArr, iN2));
        int iN3 = u.n(bArr, iN2);
        int i4 = iN2 + 4;
        int i5 = iN3 + i4;
        this.f89496e = new BigInteger(n.p(i4, bArr, i5));
        int iN4 = u.n(bArr, i5);
        int i6 = i5 + 4;
        this.v = new BigInteger(n.p(i6, bArr, iN4 + i6));
    }

    public BigInteger getE() {
        return this.f89496e;
    }

    public BigInteger getU1() {
        return this.u1;
    }

    public BigInteger getU2() {
        return this.u2;
    }

    public BigInteger getV() {
        return this.v;
    }

    public void setE(BigInteger bigInteger) {
        this.f89496e = bigInteger;
    }

    public void setU1(BigInteger bigInteger) {
        this.u1 = bigInteger;
    }

    public void setU2(BigInteger bigInteger) {
        this.u2 = bigInteger;
    }

    public void setV(BigInteger bigInteger) {
        this.v = bigInteger;
    }

    public byte[] toByteArray() {
        byte[] byteArray = this.u1.toByteArray();
        int length = byteArray.length;
        byte[] byteArray2 = this.u2.toByteArray();
        int length2 = byteArray2.length;
        byte[] byteArray3 = this.f89496e.toByteArray();
        int length3 = byteArray3.length;
        byte[] byteArray4 = this.v.toByteArray();
        int length4 = byteArray4.length;
        byte[] bArr = new byte[length + length2 + length3 + length4 + 16];
        u.B(length, bArr, 0);
        System.arraycopy(byteArray, 0, bArr, 4, length);
        u.B(length2, bArr, 4 + length);
        int i2 = length + 8;
        System.arraycopy(byteArray2, 0, bArr, i2, length2);
        int i3 = i2 + length2;
        u.B(length3, bArr, i3);
        int i4 = i3 + 4;
        System.arraycopy(byteArray3, 0, bArr, i4, length3);
        int i5 = i4 + length3;
        u.B(length4, bArr, i5);
        System.arraycopy(byteArray4, 0, bArr, i5 + 4, length4);
        return bArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("u1: " + this.u1.toString());
        stringBuffer.append("\nu2: " + this.u2.toString());
        stringBuffer.append("\ne: " + this.f89496e.toString());
        stringBuffer.append("\nv: " + this.v.toString());
        return stringBuffer.toString();
    }

    public CramerShoupCiphertext(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.u1 = bigInteger;
        this.u2 = bigInteger2;
        this.f89496e = bigInteger3;
        this.v = bigInteger4;
    }

    public CramerShoupCiphertext() {
    }
}
