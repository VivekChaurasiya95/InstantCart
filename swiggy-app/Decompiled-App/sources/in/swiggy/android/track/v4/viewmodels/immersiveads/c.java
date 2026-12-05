package in.swiggy.android.track.v4.viewmodels.immersiveads;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mndutils.n;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends e {
    public final in.swiggy.android.dynamicwidget.common.b A;
    public final in.swiggy.android.tejas.feature.dynamicwidget.network.a B;
    public final in.swiggy.android.mxn.feature.dynamicwidget.h C;
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.c D;
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a E;
    public final ObservableField F;
    public final q0 G;
    public final in.swiggy.dls.componentkit.tabs.b H;
    public final int I;
    public final Lazy J;
    public final ObservableField K;
    public final ObservableField L;
    public final ObservableField M;
    public final ObservableField N;
    public final in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a o;
    public final String p;
    public final in.swiggy.android.track.v4.navigation.a q;
    public final in.swiggy.android.mvvm.services.k r;
    public final int s;
    public final String t;
    public final in.swiggy.android.commonsui.utils.dls.i u;
    public final in.swiggy.android.analytics.interfaces.a v;
    public final in.swiggy.android.analytics.newrelic.b w;
    public final IFeatureFlags x;
    public final in.swiggy.android.dynamicwidget.common.d y;
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.b z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(in.swiggy.android.tejas.feature.listing.trackImmersiveAds.a aVar, String str, int i2, in.swiggy.android.track.v4.navigation.a aVar2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, int i3, String str2, in.swiggy.android.mxn_common.helpers.d dVar, n nVar, in.swiggy.android.commonsui.utils.dls.i iVar, MutableLiveData mutableLiveData, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.analytics.newrelic.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.dynamicwidget.common.d dVar2, in.swiggy.android.mxn.feature.dynamicwidget.utils.b bVar2, in.swiggy.android.dynamicwidget.common.b bVar3, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar4, in.swiggy.android.mxn.feature.dynamicwidget.h hVar, in.swiggy.android.mxn.feature.dynamicwidget.utils.c cVar2, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar5, boolean z, int i4) {
        super(i2, aVar, aVar2, kVar, i3, str2, dVar, nVar, mutableLiveData, z, i4);
        str.getClass();
        aVar2.getClass();
        cVar.getClass();
        kVar.getClass();
        nVar.getClass();
        iVar.getClass();
        aVar3.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        dVar2.getClass();
        bVar2.getClass();
        bVar3.getClass();
        aVar4.getClass();
        hVar.getClass();
        cVar2.getClass();
        aVar5.getClass();
        this.o = aVar;
        this.p = str;
        this.q = aVar2;
        this.r = kVar;
        this.s = i3;
        this.t = str2;
        this.u = iVar;
        this.v = aVar3;
        this.w = bVar;
        this.x = iFeatureFlags;
        this.y = dVar2;
        this.z = bVar2;
        this.A = bVar3;
        this.B = aVar4;
        this.C = hVar;
        this.D = cVar2;
        this.E = aVar5;
        int i5 = 0;
        this.F = new ObservableField(Boolean.valueOf(aVar.g() == ThemeType.THEME_TYPE_DARK));
        this.G = kotlinx.coroutines.flow.i.a(com.swiggy.android.dw.renderer.view.utils.analytics.n.f25807a);
        this.H = new in.swiggy.dls.componentkit.tabs.b(500L);
        String value = iFeatureFlags.getValue("dynamic_immersive_ads_media_height_v2");
        this.I = com.google.android.play.core.appupdate.b.Q(value != null ? Float.parseFloat(value) : Float.parseFloat("310"), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        this.J = LazyKt.lazy(new b(this, i5));
        HashMap mapE = p0.e(new Pair("bannerId", b()));
        this.K = new ObservableField(aVar.h());
        this.L = new ObservableField(in.swiggy.android.commons.utils.contextservice.c.a(cVar, aVar.i(), mapE));
        this.M = new ObservableField(in.swiggy.android.commons.utils.contextservice.c.a(cVar, aVar.d(), mapE));
        CTA ctaA = aVar.a();
        this.N = new ObservableField(ctaA != null ? ctaA.getText() : null);
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final Integer a() {
        return this.o.c();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final String b() {
        DynamicWidgetConfig dynamicWidgetConfigE = this.o.e();
        dynamicWidgetConfigE.getClass();
        m1 m1Var = dynamicWidgetConfigE.getTemplatingConfig().get("bannerId");
        a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
        String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var != null ? a1Var.f25993d : null);
        return strM == null ? "" : strM;
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final String c() {
        return this.o.i();
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final boolean d() {
        Boolean bool = (Boolean) this.F.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // in.swiggy.android.track.v4.viewmodels.immersiveads.e
    public final void j(int i2) {
        in.swiggy.android.mvvm.services.k kVar = this.r;
        this.n.f(Integer.valueOf((kVar.p() + i2) - kVar.n(in.swiggy.android.commonsui.ui.g.dimen_14dp)));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        ((in.swiggy.android.mxn.feature.dynamicwidget.i) this.J.getF87262a()).getClass();
    }
}
