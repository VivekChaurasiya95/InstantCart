package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.a1;
import androidx.compose.foundation.lazy.layout.b1;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements x, androidx.compose.foundation.lazy.grid.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3725a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f3729f;

    public a(int i2) {
        this.f3725a = i2;
        switch (i2) {
            case 1:
                this.b = -1;
                this.f3729f = new androidx.compose.runtime.collection.c(new b1[16]);
                this.f3727d = -1;
                break;
        }
    }

    public static int f(u uVar, boolean z) {
        return z ? ((v) CollectionsKt.c0(uVar.f4270k)).f4273a + 1 : ((v) CollectionsKt.U(uVar.f4270k)).f4273a - 1;
    }

    public static int g(androidx.compose.foundation.lazy.grid.p pVar, boolean z) {
        if (z) {
            androidx.compose.foundation.lazy.grid.q qVar = (androidx.compose.foundation.lazy.grid.q) CollectionsKt.c0(pVar.f3849m);
            return (pVar.q == Orientation.Vertical ? qVar.u : qVar.v) + 1;
        }
        androidx.compose.foundation.lazy.grid.q qVar2 = (androidx.compose.foundation.lazy.grid.q) CollectionsKt.U(pVar.f3849m);
        return (pVar.q == Orientation.Vertical ? qVar2.u : qVar2.v) - 1;
    }

    @Override // androidx.compose.foundation.lazy.x, androidx.compose.foundation.lazy.grid.t
    public final void a(a1 a1Var, int i2) {
        int i3;
        int i4 = 0;
        switch (this.f3725a) {
            case 0:
                int i5 = a1Var.f3939a;
                i3 = i5 != -1 ? i5 : 2;
                while (i4 < i3) {
                    a1Var.a(i2 + i4);
                    i4++;
                }
                break;
            default:
                int i6 = a1Var.f3939a;
                i3 = i6 != -1 ? i6 : 2;
                while (i4 < i3) {
                    a1Var.a(i2 + i4);
                    i4++;
                }
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.x
    public void b(com.airbnb.lottie.network.d dVar, u uVar) {
        List list = uVar.f4270k;
        int i2 = this.b;
        boolean z = this.f3726c;
        if (i2 != -1 && !list.isEmpty() && i2 != f(uVar, z)) {
            this.b = -1;
            b1 b1Var = (b1) this.f3729f;
            if (b1Var != null) {
                b1Var.cancel();
            }
            this.f3729f = null;
        }
        int i3 = uVar.n;
        int i4 = this.f3727d;
        if (i4 != -1 && this.f3728e != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && i4 != i3 && !list.isEmpty()) {
            int iF = f(uVar, this.f3728e < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            if (iF >= 0 && iF < i3) {
                this.b = iF;
                this.f3729f = dVar.D(iF, null);
            }
        }
        this.f3727d = i3;
    }

    @Override // androidx.compose.foundation.lazy.x
    public void c(com.airbnb.lottie.network.d dVar, float f2, u uVar) {
        b1 b1Var;
        b1 b1Var2;
        if (!uVar.f4270k.isEmpty()) {
            boolean z = f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            int iF = f(uVar, z);
            if (iF >= 0 && iF < uVar.n) {
                if (iF != this.b) {
                    if (this.f3726c != z) {
                        this.b = -1;
                        b1 b1Var3 = (b1) this.f3729f;
                        if (b1Var3 != null) {
                            b1Var3.cancel();
                        }
                        this.f3729f = null;
                    }
                    this.f3726c = z;
                    this.b = iF;
                    this.f3729f = dVar.D(iF, null);
                }
                List list = uVar.f4270k;
                if (z) {
                    v vVar = (v) CollectionsKt.c0(list);
                    if (((vVar.o + vVar.p) + uVar.q) - uVar.f4272m < (-f2) && (b1Var2 = (b1) this.f3729f) != null) {
                        b1Var2.a();
                    }
                } else if (uVar.f4271l - ((v) CollectionsKt.U(list)).o < f2 && (b1Var = (b1) this.f3729f) != null) {
                    b1Var.a();
                }
            }
        }
        this.f3728e = f2;
    }

    @Override // androidx.compose.foundation.lazy.grid.t
    public void d(com.google.android.gms.auth.api.signin.internal.h hVar, float f2, androidx.compose.foundation.lazy.grid.p pVar) {
        androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) this.f3729f;
        List list = pVar.f3849m;
        List list2 = pVar.f3849m;
        Orientation orientation = pVar.q;
        if (!list.isEmpty()) {
            int i2 = 0;
            boolean z = f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            int iG = g(pVar, z);
            int i3 = z ? ((androidx.compose.foundation.lazy.grid.q) CollectionsKt.c0(list2)).f3850a + 1 : ((androidx.compose.foundation.lazy.grid.q) CollectionsKt.U(list2)).f3850a - 1;
            if (i3 >= 0 && i3 < pVar.p) {
                if (iG != this.b && iG >= 0) {
                    if (this.f3726c != z) {
                        Object[] objArr = cVar.f6310a;
                        int i4 = cVar.f6311c;
                        for (int i5 = 0; i5 < i4; i5++) {
                            ((b1) objArr[i5]).cancel();
                        }
                    }
                    this.f3726c = z;
                    this.b = iG;
                    cVar.g();
                    cVar.d(cVar.f6311c, hVar.b0(iG, null));
                }
                if (z) {
                    androidx.compose.foundation.lazy.grid.q qVar = (androidx.compose.foundation.lazy.grid.q) CollectionsKt.c0(list2);
                    if (((in.swiggy.android.feature.home.bookinghud.f.K(qVar, orientation) + in.swiggy.android.feature.home.bookinghud.f.c0(qVar, orientation)) + pVar.s) - pVar.o < (-f2)) {
                        Object[] objArr2 = cVar.f6310a;
                        int i6 = cVar.f6311c;
                        while (i2 < i6) {
                            ((b1) objArr2[i2]).a();
                            i2++;
                        }
                    }
                } else if (pVar.n - in.swiggy.android.feature.home.bookinghud.f.K((androidx.compose.foundation.lazy.grid.q) CollectionsKt.U(list2), orientation) < f2) {
                    Object[] objArr3 = cVar.f6310a;
                    int i7 = cVar.f6311c;
                    while (i2 < i7) {
                        ((b1) objArr3[i2]).a();
                        i2++;
                    }
                }
            }
        }
        this.f3728e = f2;
    }

    @Override // androidx.compose.foundation.lazy.grid.t
    public void e(com.google.android.gms.auth.api.signin.internal.h hVar, androidx.compose.foundation.lazy.grid.p pVar) {
        int i2 = pVar.p;
        List list = pVar.f3849m;
        androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) this.f3729f;
        int i3 = this.b;
        boolean z = this.f3726c;
        if (i3 != -1 && !list.isEmpty() && i3 != g(pVar, z)) {
            this.b = -1;
            Object[] objArr = cVar.f6310a;
            int i4 = cVar.f6311c;
            for (int i5 = 0; i5 < i4; i5++) {
                ((b1) objArr[i5]).cancel();
            }
            cVar.g();
        }
        int i6 = this.f3727d;
        if (i6 != -1 && this.f3728e != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && i6 != i2 && !list.isEmpty()) {
            int iG = g(pVar, this.f3728e < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            int i7 = this.f3728e < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? ((androidx.compose.foundation.lazy.grid.q) CollectionsKt.c0(list)).f3850a + 1 : ((androidx.compose.foundation.lazy.grid.q) CollectionsKt.U(list)).f3850a - 1;
            if (i7 >= 0 && i7 < i2 && iG != this.b && iG >= 0) {
                this.b = iG;
                cVar.g();
                cVar.d(cVar.f6311c, hVar.b0(iG, null));
            }
        }
        this.f3727d = i2;
    }
}
