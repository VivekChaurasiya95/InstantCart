package org.bouncycastle.asn1.ua;

import java.util.Arrays;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.p0;
import org.bouncycastle.asn1.s0;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f89442d = {-87, -42, -21, 69, -15, 60, 112, -126, -128, -60, -106, 123, 35, 31, 94, -83, -10, 88, -21, -92, -64, 55, 41, 29, 56, -39, 107, -16, 37, -54, 78, 23, -8, -23, 114, 13, -58, 21, -76, 58, 40, -105, 95, 11, -63, -34, -93, 100, 56, -75, 100, -22, 44, 23, -97, -48, 18, 62, 109, -72, -6, -59, 121, 4};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f89443a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f89444c;

    @Override // org.bouncycastle.asn1.i, org.bouncycastle.asn1.c
    public final n c() {
        org.bouncycastle.asn1.d dVar = new org.bouncycastle.asn1.d(2);
        org.bouncycastle.asn1.c cVar = this.f89443a;
        if (cVar == null) {
            cVar = this.b;
        }
        dVar.a(cVar);
        if (!Arrays.equals(this.f89444c, f89442d)) {
            dVar.a(new p0(this.f89444c));
        }
        s0 s0Var = new s0(dVar);
        s0Var.b = -1;
        return s0Var;
    }
}
