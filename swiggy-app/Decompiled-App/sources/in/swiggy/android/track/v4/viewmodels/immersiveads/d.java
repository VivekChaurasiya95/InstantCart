package in.swiggy.android.track.v4.viewmodels.immersiveads;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.w;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends e {
    public final in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b o;
    public final in.swiggy.android.commons.utils.contextservice.c p;
    public final in.swiggy.android.mvvm.services.k q;
    public final IFeatureFlags r;
    public final ObservableField s;
    public final ObservableField t;
    public final ObservableField u;
    public final ObservableField v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(in.swiggy.android.tejas.feature.listing.trackImmersiveAds.b bVar, int i2, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, int i3, String str, in.swiggy.android.mxn_common.helpers.d dVar, n nVar, MutableLiveData mutableLiveData, IFeatureFlags iFeatureFlags, boolean z, int i4) {
        Float fG;
        super(i2, bVar, aVar, kVar, i3, str, dVar, nVar, mutableLiveData, z, i4);
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        nVar.getClass();
        iFeatureFlags.getClass();
        this.o = bVar;
        this.p = cVar;
        this.q = kVar;
        this.r = iFeatureFlags;
        this.s = new ObservableField(Boolean.valueOf(bVar.i() == ThemeType.THEME_TYPE_DARK));
        HashMap mapE = p0.e(new Pair("bannerId", bVar.g()));
        this.t = new ObservableField(bVar.j());
        this.u = new ObservableField(in.swiggy.android.commons.utils.contextservice.c.a(cVar, bVar.k(), mapE));
        this.v = new ObservableField(in.swiggy.android.commons.utils.contextservice.c.a(cVar, bVar.e(), mapE));
        CTA ctaA = bVar.a();
        this.w = new ObservableField(ctaA != null ? ctaA.getText() : null);
        this.x = new ObservableField(in.swiggy.android.commons.utils.contextservice.c.a(cVar, bVar.h(), mapE));
        String value = iFeatureFlags.getValue("dynamic_immersive_ads_media_height_v2");
        this.y = new ObservableField(Float.valueOf(in.swiggy.android.utils.k.d((value == null || (fG = w.g(value)) == null) ? Float.parseFloat("310") : fG.floatValue(), cVar)));
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final Integer a() {
        return this.o.d();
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
        Boolean bool = (Boolean) this.s.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final void h(float f2, int i2) {
        if (com.facebook.appevents.j.O(this.r.getValue("dynamic_immersive_ads_height_v2"), false)) {
            return;
        }
        float fD = f2 * ((in.swiggy.android.commons.utils.contextservice.b) this.p).b.d();
        Integer num = (Integer) this.n.b;
        this.y.f(Float.valueOf(((fD - (num != null ? num.intValue() : 0)) - i2) - this.q.n(in.swiggy.android.commonsui.ui.g.dimen_90dp)));
    }
}
