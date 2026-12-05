package in.swiggy.android.track.v4.viewmodels.immersiveads;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.gms.ads.nativead.NativeAd;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends e {
    public final d o;
    public final String p;
    public final dagger.a q;
    public final ObservableField r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public final ObservableField u;
    public u1 v;
    public u1 w;
    public boolean x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, String str, dagger.a aVar, ObservableField observableField) {
        super(dVar.f67535a, dVar.b, dVar.f67536c, dVar.f67537d, dVar.f67538e, dVar.f67539f, dVar.f67540g, dVar.f67541h, dVar.f67542i, dVar.f67544k.b, dVar.f67543j);
        aVar.getClass();
        observableField.getClass();
        this.o = dVar;
        this.p = str;
        this.q = aVar;
        this.r = observableField;
        this.s = new ObservableBoolean(true);
        this.t = new ObservableBoolean(false);
        this.u = new ObservableField(new in.swiggy.dls.componentkit.ads.ui.a(null));
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final Integer a() {
        return this.o.o.d();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final String b() {
        return this.o.o.g();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final String c() {
        return this.o.o.k();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final boolean d() {
        return this.o.d();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final void h(float f2, int i2) {
        this.o.h(f2, i2);
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final void i(int i2) {
        super.i(i2);
        this.o.i(i2);
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.o.getClass();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final void j(int i2) {
        super.j(i2);
        this.o.j(i2);
    }

    public final void k(NativeAd nativeAd) {
        NativeAd nativeAd2;
        ObservableField observableField = this.u;
        in.swiggy.dls.componentkit.ads.ui.a aVar = (in.swiggy.dls.componentkit.ads.ui.a) observableField.b;
        if (aVar != null && (nativeAd2 = aVar.f79980a) != null) {
            if (nativeAd2 == nativeAd) {
                nativeAd2 = null;
            }
            if (nativeAd2 != null) {
                nativeAd2.destroy();
            }
        }
        observableField.f(new in.swiggy.dls.componentkit.ads.ui.a(nativeAd));
        this.s.f(false);
        this.t.f(true);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        NativeAd nativeAd;
        u1 u1Var = this.v;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.w;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.v = null;
        this.w = null;
        this.x = false;
        ObservableField observableField = this.u;
        in.swiggy.dls.componentkit.ads.ui.a aVar = (in.swiggy.dls.componentkit.ads.ui.a) observableField.b;
        if (aVar != null && (nativeAd = aVar.f79980a) != null) {
            nativeAd.destroy();
        }
        observableField.f(new in.swiggy.dls.componentkit.ads.ui.a(null));
        this.s.f(true);
        this.t.f(false);
        this.o.getClass();
    }
}
