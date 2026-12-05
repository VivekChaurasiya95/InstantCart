package in.swiggy.android.track.v4.viewmodels.immersiveads;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends e {
    public final ObservableField A;
    public final ObservableField B;
    public final Lazy C;
    public final ObservableField D;
    public final in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c o;
    public final int p;
    public final in.swiggy.android.track.v4.navigation.a q;
    public final in.swiggy.android.mvvm.services.k r;
    public final int s;
    public final String t;
    public final n u;
    public final ObservableField v;
    public final ObservableField w;
    public final ObservableField x;
    public boolean y;
    public final in.swiggy.dls.componentkit.tabs.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c cVar, int i2, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.mvvm.services.k kVar, int i3, String str, in.swiggy.android.mxn_common.helpers.d dVar, n nVar, MutableLiveData mutableLiveData, boolean z, int i4) {
        super(i2, cVar, aVar, kVar, i3, str, dVar, nVar, mutableLiveData, z, i4);
        aVar.getClass();
        cVar2.getClass();
        kVar.getClass();
        nVar.getClass();
        this.o = cVar;
        this.p = i2;
        this.q = aVar;
        this.r = kVar;
        this.s = i3;
        this.t = str;
        this.u = nVar;
        int i5 = 1;
        this.v = new ObservableField(Boolean.valueOf(cVar.i() == ThemeType.THEME_TYPE_DARK));
        this.w = new ObservableField(Boolean.FALSE);
        this.x = new ObservableField("");
        this.z = new in.swiggy.dls.componentkit.tabs.b(300L);
        this.A = new ObservableField(cVar.j());
        this.B = new ObservableField(in.swiggy.android.commons.utils.contextservice.c.a(cVar2, cVar.k(), p0.e(new Pair("id", cVar.g()))));
        this.C = LazyKt.lazy(new b(this, i5));
        CTA ctaA = cVar.a();
        this.D = new ObservableField(ctaA != null ? ctaA.getText() : null);
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final Integer a() {
        return Integer.valueOf(this.o.c());
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final String b() {
        return this.o.g();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final String c() {
        return this.o.k();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final boolean d() {
        Boolean bool = (Boolean) this.v.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c cVar = this.o;
        String strH = cVar.h();
        if (strH == null || strH.length() == 0) {
            return;
        }
        this.x.f(cVar.h());
    }
}
