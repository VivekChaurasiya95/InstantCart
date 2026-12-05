package in.swiggy.android.track.databinding;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66269a;
    public in.swiggy.android.track.v4.viewmodels.immersiveads.k b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String link;
        String link2;
        String str = "";
        switch (this.f66269a) {
            case 0:
                in.swiggy.android.track.v4.viewmodels.immersiveads.k kVar = this.b;
                in.swiggy.android.tejas.feature.listing.trackImmersiveAds.c cVar = kVar.o;
                if (!kVar.z.a()) {
                    in.swiggy.android.track.v4.navigation.a aVar = kVar.q;
                    CTA ctaD = cVar.d();
                    if (ctaD != null && (link = ctaD.getLink()) != null) {
                        str = link;
                    }
                    in.swiggy.android.track.v4.navigation.a.b(aVar, str, null, 6);
                    in.swiggy.android.mndutils.n nVar = kVar.u;
                    int i2 = kVar.p;
                    int i3 = kVar.s;
                    String str2 = kVar.t;
                    nVar.getClass();
                    str2.getClass();
                    ((in.swiggy.android.analytics.interfaces.a) nVar.b).d(nVar.p("click-immersive-banner", cVar, i2, i3, str2, null));
                }
                break;
            default:
                in.swiggy.android.track.v4.viewmodels.immersiveads.k kVar2 = this.b;
                CTA ctaA = kVar2.o.a();
                if (ctaA != null && (link2 = ctaA.getLink()) != null) {
                    str = link2;
                }
                kVar2.e(str);
                break;
        }
        return null;
    }
}
