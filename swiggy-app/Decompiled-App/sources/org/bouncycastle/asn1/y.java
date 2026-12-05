package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89480a = 1;
    public Object b;

    public y(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        this.b = jVar;
    }

    @Override // org.bouncycastle.asn1.m
    public final InputStream a() {
        switch (this.f89480a) {
            case 0:
                return new f0((androidx.compose.foundation.lazy.staggeredgrid.j) this.b);
            default:
                return (d1) this.b;
        }
    }

    @Override // org.bouncycastle.asn1.e1
    public final n b() {
        switch (this.f89480a) {
            case 0:
                return new x(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.D(a()), null);
            default:
                return new p0(((d1) this.b).d());
        }
    }

    @Override // org.bouncycastle.asn1.c
    public final n c() {
        switch (this.f89480a) {
            case 0:
                try {
                    return b();
                } catch (IOException e2) {
                    throw new ASN1ParsingException(com.google.android.gms.internal.ads.a.e(e2, new StringBuilder("IOException converting stream to byte array: ")), e2);
                }
            default:
                try {
                    return b();
                } catch (IOException e3) {
                    throw new ASN1ParsingException(com.google.android.gms.internal.ads.a.e(e3, new StringBuilder("IOException converting stream to byte array: ")), e3);
                }
        }
    }

    public /* synthetic */ y() {
    }
}
