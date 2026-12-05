package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.a1;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends androidx.compose.foundation.lazy.layout.f implements x, androidx.compose.foundation.lazy.grid.t {
    public final /* synthetic */ int p;
    public final androidx.compose.foundation.lazy.layout.g q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.compose.foundation.lazy.layout.l lVar, int i2) {
        super(lVar, true);
        this.p = i2;
        switch (i2) {
            case 1:
                super(lVar, true);
                this.q = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                break;
            default:
                this.q = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(2, false);
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.x, androidx.compose.foundation.lazy.grid.t
    public final void a(a1 a1Var, int i2) {
        int i3 = 0;
        switch (this.p) {
            case 0:
                int i4 = a1Var.f3939a;
                if (i4 == -1) {
                    i4 = 2;
                }
                while (i3 < i4) {
                    a1Var.a(i2 + i3);
                    i3++;
                }
                break;
            default:
                int i5 = a1Var.f3939a;
                while (i3 < i5) {
                    a1Var.a(i2 + i3);
                    i3++;
                }
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.x
    public void b(com.airbnb.lottie.network.d dVar, u uVar) {
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) this.q;
        aVar.b = uVar;
        aVar.f73123c = dVar;
        k(aVar);
    }

    @Override // androidx.compose.foundation.lazy.x
    public void c(com.airbnb.lottie.network.d dVar, float f2, u uVar) {
        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) this.q;
        aVar.b = uVar;
        aVar.f73123c = dVar;
        j(aVar, f2);
    }

    @Override // androidx.compose.foundation.lazy.grid.t
    public void d(com.google.android.gms.auth.api.signin.internal.h hVar, float f2, androidx.compose.foundation.lazy.grid.p pVar) {
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) this.q;
        aVar.f73254a = pVar;
        aVar.b = hVar;
        j(aVar, f2);
    }

    @Override // androidx.compose.foundation.lazy.grid.t
    public void e(com.google.android.gms.auth.api.signin.internal.h hVar, androidx.compose.foundation.lazy.grid.p pVar) {
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) this.q;
        aVar.f73254a = pVar;
        aVar.b = hVar;
        k(aVar);
    }
}
