package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.t0;
import androidx.compose.foundation.lazy.layout.u0;
import androidx.compose.foundation.lazy.layout.v0;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f4176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t0 f4177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.net.cronet.okhttptransport.b f4178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f4179g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, boolean z, e eVar, t0 t0Var, com.google.net.cronet.okhttptransport.b bVar) {
        super(0);
        this.f4179g = lVar;
        this.f4175c = z;
        this.f4176d = eVar;
        this.f4177e = t0Var;
        this.f4178f = bVar;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final u0 B(int i2, int i3, int i4, long j2) {
        e eVar = this.f4176d;
        Object objD = eVar.d(i2);
        Object objG = eVar.b.g(i2);
        List listC = C(this.f4177e, i2, j2);
        l lVar = this.f4179g;
        return new s(i2, objD, listC, lVar.f4184f, lVar.f4190l, i3, i4, lVar.f4188j, lVar.f4189k, objG, lVar.f4180a.t, j2);
    }

    public final s J(int i2, long j2) {
        int i3;
        long jH;
        e eVar = this.f4176d;
        Object objD = eVar.d(i2);
        Object objG = eVar.b.g(i2);
        com.google.net.cronet.okhttptransport.b bVar = this.f4178f;
        int[] iArr = (int[]) bVar.b;
        int length = iArr.length;
        int i4 = (int) (j2 >> 32);
        int i5 = length - 1;
        if (i4 <= i5) {
            i5 = i4;
        }
        int i6 = ((int) (j2 & 4294967295L)) - i4;
        int i7 = length - i5;
        if (i6 > i7) {
            i6 = i7;
        }
        if (i6 == 1) {
            i3 = iArr[i5];
        } else {
            int[] iArr2 = (int[]) bVar.f23455a;
            int i8 = (i5 + i6) - 1;
            i3 = (iArr2[i8] + iArr[i8]) - iArr2[i5];
        }
        if (this.f4175c) {
            if (i3 < 0) {
                androidx.compose.ui.unit.j.a("width must be >= 0");
            }
            jH = androidx.compose.ui.unit.c.h(i3, i3, 0, Integer.MAX_VALUE);
        } else {
            if (i3 < 0) {
                androidx.compose.ui.unit.j.a("height must be >= 0");
            }
            jH = androidx.compose.ui.unit.c.h(0, Integer.MAX_VALUE, i3, i3);
        }
        long j3 = jH;
        List listC = C(this.f4177e, i2, j3);
        l lVar = this.f4179g;
        return new s(i2, objD, listC, lVar.f4184f, lVar.f4190l, i5, i6, lVar.f4188j, lVar.f4189k, objG, lVar.f4180a.t, j3);
    }
}
