package in.swiggy.android.compose.screen.host;

import android.graphics.RectF;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamart_tooltip_kit.FinalPriceTooltipConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i2 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35031a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i2(Object obj, int i2) {
        this.f35031a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f35031a;
        Object obj = null;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                s2 s2Var = (s2) obj2;
                h3 h3Var = s2Var.f35549a;
                if (((NavigationBackOutcome) h3Var.f34996e.b(new lc(4, h3Var, obj))) == NavigationBackOutcome.AtActivityRoot) {
                    s2Var.b.f34619a.a(u1.f35670a);
                }
                return Unit.f87273a;
            case 1:
                return (androidx.compose.ui.unit.d) obj2;
            case 2:
                androidx.compose.material.pullrefresh.g gVar = (androidx.compose.material.pullrefresh.g) obj2;
                return Boolean.valueOf(gVar.a() / gVar.f5850g.i() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            case 3:
                x7 x7Var = (x7) obj2;
                IFeatureFlags iFeatureFlags = x7Var.b;
                in.swiggy.android.mvvm.services.k kVar = x7Var.f35867c;
                in.swiggy.android.commonsui.utils.dls.j jVar = x7Var.f35868d;
                iFeatureFlags.getClass();
                kVar.getClass();
                jVar.getClass();
                float fS = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_254dp);
                float fS2 = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_110dp);
                String value = iFeatureFlags.getValue("android_final_price_asset_url");
                if (value == null) {
                    value = "/AIP/Tooltip_AIP2.png";
                }
                int i3 = (int) fS;
                int i4 = (int) fS2;
                return new FinalPriceTooltipConfig(fS, fS2, in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, Integer.valueOf(i3), Integer.valueOf(i4), false, false, 505).b(i4, i3, value), true, new RectF(), null, null, null, null, null, null);
            case 4:
                return Integer.valueOf(((m8) obj2).f35242a.size());
            case 5:
                return Integer.valueOf(((androidx.compose.foundation.pager.f0) obj2).q());
            case 6:
                return Float.valueOf(((androidx.compose.runtime.q2) obj2).i());
            case 7:
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) ((ud) obj2).f35725e;
                iFeatureFlags2.getClass();
                if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                    String value2 = iFeatureFlags2.getValue("android_ipl_2025_config");
                    try {
                        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                        if (value2 == null) {
                            value2 = "";
                        }
                        aVar.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar.b(value2, in.swiggy.matchhours.utils.f.Companion.serializer());
                    } catch (Exception unused) {
                        in.swiggy.android.discovery.viewmodels.l.b = null;
                    }
                    break;
                }
                in.swiggy.matchhours.utils.f fVar = in.swiggy.android.discovery.viewmodels.l.b;
                return Boolean.valueOf(fVar != null ? fVar.b : false);
            case 8:
                ig igVar = (ig) obj2;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                return Boolean.valueOf(in.swiggy.android.instamart_tooltip_kit.u.B(igVar.f35070a, igVar.b));
            default:
                ((Function1) obj2).invoke(Boolean.TRUE);
                return Unit.f87273a;
        }
    }
}
