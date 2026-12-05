package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.io.FilenameUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f89321c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f89322a;
    public byte[] b;

    public k(byte[] bArr) {
        boolean z;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z2 = true;
        long j2 = 0;
        BigInteger bigIntegerShiftLeft = null;
        for (int i2 = 0; i2 != bArr.length; i2++) {
            byte b = bArr[i2];
            if (j2 <= 72057594037927808L) {
                z = z2;
                long j3 = j2 + ((long) (b & 127));
                if ((b & 128) == 0) {
                    if (z) {
                        if (j3 < 40) {
                            stringBuffer.append('0');
                        } else if (j3 < 80) {
                            stringBuffer.append('1');
                            j3 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j3 -= 80;
                        }
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    stringBuffer.append(j3);
                    j2 = 0;
                } else {
                    j2 = j3 << 7;
                    z2 = z;
                }
            } else {
                z = z2;
                BigInteger bigIntegerOr = (bigIntegerShiftLeft == null ? BigInteger.valueOf(j2) : bigIntegerShiftLeft).or(BigInteger.valueOf(b & 127));
                if ((b & 128) == 0) {
                    if (z) {
                        stringBuffer.append('2');
                        bigIntegerOr = bigIntegerOr.subtract(BigInteger.valueOf(80L));
                        z2 = false;
                    } else {
                        z2 = z;
                    }
                    stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    stringBuffer.append(bigIntegerOr);
                    j2 = 0;
                    bigIntegerShiftLeft = null;
                } else {
                    bigIntegerShiftLeft = bigIntegerOr.shiftLeft(7);
                    z2 = z;
                }
            }
        }
        this.f89322a = stringBuffer.toString();
        this.b = in.swiggy.android.widget.multisizemxn.item.n.g(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static k r(c cVar) {
        String strConcat;
        if (cVar == 0 || (cVar instanceof k)) {
            return (k) cVar;
        }
        n nVarC = cVar.c();
        if (nVarC instanceof k) {
            return (k) nVarC;
        }
        if (cVar instanceof byte[]) {
            try {
                return (k) n.l((byte[]) cVar);
            } catch (IOException e2) {
                strConcat = com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("failed to construct object identifier from byte[]: "));
            }
        } else {
            strConcat = "illegal object in getInstance: ".concat(cVar.getClass().getName());
        }
        com.google.gson.internal.c.t(strConcat);
        return null;
    }

    public static boolean t(int i2, String str) {
        int length = str.length();
        int i3 = 0;
        while (true) {
            int i4 = length - 1;
            if (i4 < i2) {
                if (i3 == 0 || (i3 > 1 && str.charAt(length) == '0')) {
                    break;
                }
                return true;
            }
            char cCharAt = str.charAt(i4);
            if (cCharAt == '.') {
                if (i3 == 0 || (i3 > 1 && str.charAt(length) == '0')) {
                    break;
                }
                i3 = 0;
                length = i4;
            } else {
                if ('0' > cCharAt || cCharAt > '9') {
                    break;
                }
                i3++;
                length = i4;
            }
        }
        return false;
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, long j2) {
        byte[] bArr = new byte[9];
        int i2 = 8;
        bArr[8] = (byte) (((int) j2) & 127);
        while (j2 >= 128) {
            j2 >>= 7;
            i2--;
            bArr[i2] = (byte) ((((int) j2) & 127) | 128);
        }
        byteArrayOutputStream.write(bArr, i2, 9 - i2);
    }

    public static void v(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int iBitLength = (bigInteger.bitLength() + 6) / 7;
        if (iBitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[iBitLength];
        int i2 = iBitLength - 1;
        for (int i3 = i2; i3 >= 0; i3--) {
            bArr[i3] = (byte) ((bigInteger.intValue() & 127) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i2] = (byte) (bArr[i2] & 127);
        byteArrayOutputStream.write(bArr, 0, iBitLength);
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean h(n nVar) {
        if (nVar == this) {
            return true;
        }
        if (!(nVar instanceof k)) {
            return false;
        }
        return this.f89322a.equals(((k) nVar).f89322a);
    }

    @Override // org.bouncycastle.asn1.n, org.bouncycastle.asn1.i
    public final int hashCode() {
        return this.f89322a.hashCode();
    }

    @Override // org.bouncycastle.asn1.n
    public final void i(in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar, boolean z) {
        dVar.o(6, z, q());
    }

    @Override // org.bouncycastle.asn1.n
    public final int j() {
        int length = q().length;
        return j1.a(length) + 1 + length;
    }

    @Override // org.bouncycastle.asn1.n
    public final boolean m() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x007e A[LOOP:0: B:18:0x0059->B:28:0x007e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0079 -> B:16:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void p(java.io.ByteArrayOutputStream r11) {
        /*
            r10 = this;
            java.lang.String r10 = r10.f89322a
            r0 = 46
            r1 = 0
            int r2 = r10.indexOf(r0, r1)
            r3 = -1
            if (r2 != r3) goto L12
            java.lang.String r1 = r10.substring(r1)
            r2 = r3
            goto L18
        L12:
            java.lang.String r1 = r10.substring(r1, r2)
            int r2 = r2 + 1
        L18:
            int r1 = java.lang.Integer.parseInt(r1)
            int r1 = r1 * 40
            r4 = 0
            if (r2 != r3) goto L24
            r5 = r2
            r2 = r4
            goto L36
        L24:
            int r5 = r10.indexOf(r0, r2)
            if (r5 != r3) goto L30
            java.lang.String r2 = r10.substring(r2)
            r5 = r3
            goto L36
        L30:
            java.lang.String r2 = r10.substring(r2, r5)
            int r5 = r5 + 1
        L36:
            int r6 = r2.length()
            r7 = 18
            if (r6 > r7) goto L48
            long r8 = (long) r1
            long r1 = java.lang.Long.parseLong(r2)
            long r1 = r1 + r8
        L44:
            u(r11, r1)
            goto L59
        L48:
            java.math.BigInteger r6 = new java.math.BigInteger
            r6.<init>(r2)
            long r1 = (long) r1
            java.math.BigInteger r1 = java.math.BigInteger.valueOf(r1)
            java.math.BigInteger r1 = r6.add(r1)
            v(r11, r1)
        L59:
            if (r5 == r3) goto L87
            if (r5 != r3) goto L5f
            r1 = r4
            goto L73
        L5f:
            int r1 = r10.indexOf(r0, r5)
            if (r1 != r3) goto L6b
            java.lang.String r1 = r10.substring(r5)
            r5 = r3
            goto L73
        L6b:
            java.lang.String r2 = r10.substring(r5, r1)
            int r1 = r1 + 1
            r5 = r1
            r1 = r2
        L73:
            int r2 = r1.length()
            if (r2 > r7) goto L7e
            long r1 = java.lang.Long.parseLong(r1)
            goto L44
        L7e:
            java.math.BigInteger r2 = new java.math.BigInteger
            r2.<init>(r1)
            v(r11, r2)
            goto L59
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.k.p(java.io.ByteArrayOutputStream):void");
    }

    public final synchronized byte[] q() {
        try {
            if (this.b == null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                p(byteArrayOutputStream);
                this.b = byteArrayOutputStream.toByteArray();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    public final k s() {
        j jVar = new j(q());
        ConcurrentHashMap concurrentHashMap = f89321c;
        k kVar = (k) concurrentHashMap.get(jVar);
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = (k) concurrentHashMap.putIfAbsent(jVar, this);
        return kVar2 == null ? this : kVar2;
    }

    public final String toString() {
        return this.f89322a;
    }

    public k(String str, k kVar) {
        if (t(0, str)) {
            this.f89322a = defpackage.w.p(new StringBuilder(), kVar.f89322a, CLConstants.DOT_SALT_DELIMETER, str);
        } else {
            com.google.gson.internal.c.t(defpackage.w.D("string ", str, " not a valid OID branch"));
            throw null;
        }
    }

    public k(String str) {
        char cCharAt;
        boolean zT = false;
        if (str.length() >= 3 && str.charAt(1) == '.' && (cCharAt = str.charAt(0)) >= '0' && cCharAt <= '2') {
            zT = t(2, str);
        }
        if (zT) {
            this.f89322a = str;
        } else {
            com.google.gson.internal.c.t(defpackage.w.D("string ", str, " not an OID"));
            throw null;
        }
    }
}
