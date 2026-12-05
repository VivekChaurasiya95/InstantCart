package org.bouncycastle.asn1;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements Enumeration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89345a;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f89346c;

    public /* synthetic */ o(n nVar, int i2) {
        this.f89345a = i2;
        this.f89346c = nVar;
    }

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        int i2 = this.f89345a;
        n nVar = this.f89346c;
        switch (i2) {
            case 0:
                return this.b < ((p) nVar).f89352a.length;
            default:
                return this.b < ((q) nVar).f89382a.length;
        }
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        int i2 = this.f89345a;
        n nVar = this.f89346c;
        switch (i2) {
            case 0:
                int i3 = this.b;
                c[] cVarArr = ((p) nVar).f89352a;
                if (i3 < cVarArr.length) {
                    this.b = i3 + 1;
                    return cVarArr[i3];
                }
                retrofit2.b.a();
                return null;
            default:
                int i4 = this.b;
                c[] cVarArr2 = ((q) nVar).f89382a;
                if (i4 < cVarArr2.length) {
                    this.b = i4 + 1;
                    return cVarArr2[i4];
                }
                retrofit2.b.a();
                return null;
        }
    }
}
