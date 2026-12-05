package org.bouncycastle.asn1.x9;

import org.bouncycastle.asn1.h0;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;
import org.bouncycastle.math.ec.m;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends org.bouncycastle.asn1.i implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.bouncycastle.math.ec.h f89469a;
    public byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public org.bouncycastle.asn1.k f89470c;

    /* JADX WARN: Code duplicated, block: B:13:0x005a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0063  */
    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9  */
    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        byte[] bArr;
        int iF;
        byte[] byteArray;
        byte[] bArr2;
        p0 p0Var;
        byte[] bArr3;
        byte[] bArr4;
        int iF2;
        byte[] byteArray2;
        byte[] bArr5;
        org.bouncycastle.math.ec.h hVar = this.f89469a;
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(3);
        if (!this.f89470c.k(l.k1)) {
            if (this.f89470c.k(l.l1)) {
                m mVar = hVar.b;
                int iF3 = (mVar.f() + 7) / 8;
                byte[] byteArray3 = mVar.t().toByteArray();
                if (iF3 < byteArray3.length) {
                    bArr = new byte[iF3];
                    System.arraycopy(byteArray3, byteArray3.length - iF3, bArr, 0, iF3);
                } else {
                    if (iF3 > byteArray3.length) {
                        bArr = new byte[iF3];
                        System.arraycopy(byteArray3, 0, bArr, iF3 - byteArray3.length, byteArray3.length);
                    }
                    dVar.a(new p0(byteArray3));
                    m mVar2 = hVar.f89735c;
                    iF = (mVar2.f() + 7) / 8;
                    byteArray = mVar2.t().toByteArray();
                    if (iF < byteArray.length) {
                        bArr2 = new byte[iF];
                        System.arraycopy(byteArray, byteArray.length - iF, bArr2, 0, iF);
                    } else {
                        if (iF > byteArray.length) {
                            bArr2 = new byte[iF];
                            System.arraycopy(byteArray, 0, bArr2, iF - byteArray.length, byteArray.length);
                        }
                        p0Var = new p0(byteArray);
                    }
                    byteArray = bArr2;
                    p0Var = new p0(byteArray);
                }
                byteArray3 = bArr;
                dVar.a(new p0(byteArray3));
                m mVar3 = hVar.f89735c;
                iF = (mVar3.f() + 7) / 8;
                byteArray = mVar3.t().toByteArray();
                if (iF < byteArray.length) {
                    bArr2 = new byte[iF];
                    System.arraycopy(byteArray, byteArray.length - iF, bArr2, 0, iF);
                } else {
                    if (iF > byteArray.length) {
                        bArr2 = new byte[iF];
                        System.arraycopy(byteArray, 0, bArr2, iF - byteArray.length, byteArray.length);
                    }
                    p0Var = new p0(byteArray);
                }
                byteArray = bArr2;
                p0Var = new p0(byteArray);
            }
            bArr3 = this.b;
            if (bArr3 != null) {
                dVar.a(new h0(bArr3, 0));
            }
            s0 s0Var = new s0(dVar);
            s0Var.b = -1;
            return s0Var;
        }
        m mVar4 = hVar.b;
        int iF4 = (mVar4.f() + 7) / 8;
        byte[] byteArray4 = mVar4.t().toByteArray();
        if (iF4 < byteArray4.length) {
            bArr4 = new byte[iF4];
            System.arraycopy(byteArray4, byteArray4.length - iF4, bArr4, 0, iF4);
        } else {
            if (iF4 > byteArray4.length) {
                bArr4 = new byte[iF4];
                System.arraycopy(byteArray4, 0, bArr4, iF4 - byteArray4.length, byteArray4.length);
            }
            dVar.a(new p0(byteArray4));
            m mVar5 = hVar.f89735c;
            iF2 = (mVar5.f() + 7) / 8;
            byteArray2 = mVar5.t().toByteArray();
            if (iF2 < byteArray2.length) {
                bArr5 = new byte[iF2];
                System.arraycopy(byteArray2, byteArray2.length - iF2, bArr5, 0, iF2);
            } else {
                if (iF2 > byteArray2.length) {
                    bArr5 = new byte[iF2];
                    System.arraycopy(byteArray2, 0, bArr5, iF2 - byteArray2.length, byteArray2.length);
                }
                p0Var = new p0(byteArray2);
            }
            byteArray2 = bArr5;
            p0Var = new p0(byteArray2);
        }
        byteArray4 = bArr4;
        dVar.a(new p0(byteArray4));
        m mVar6 = hVar.f89735c;
        iF2 = (mVar6.f() + 7) / 8;
        byteArray2 = mVar6.t().toByteArray();
        if (iF2 < byteArray2.length) {
            bArr5 = new byte[iF2];
            System.arraycopy(byteArray2, byteArray2.length - iF2, bArr5, 0, iF2);
        } else {
            if (iF2 > byteArray2.length) {
                bArr5 = new byte[iF2];
                System.arraycopy(byteArray2, 0, bArr5, iF2 - byteArray2.length, byteArray2.length);
            }
            p0Var = new p0(byteArray2);
        }
        byteArray2 = bArr5;
        p0Var = new p0(byteArray2);
        dVar.a(p0Var);
        bArr3 = this.b;
        if (bArr3 != null) {
            dVar.a(new h0(bArr3, 0));
        }
        s0 s0Var2 = new s0(dVar);
        s0Var2.b = -1;
        return s0Var2;
    }
}
