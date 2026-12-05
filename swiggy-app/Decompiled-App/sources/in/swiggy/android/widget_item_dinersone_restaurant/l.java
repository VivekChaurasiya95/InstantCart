package in.swiggy.android.widget_item_dinersone_restaurant;

import android.content.SharedPreferences;
import android.view.View;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.RestaurantRibbon;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79310a;
    public final /* synthetic */ m b;

    public /* synthetic */ l(m mVar, int i2) {
        this.f79310a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f79310a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                mVar.onClick();
                return Unit.f87273a;
            case 1:
                mVar.onClick();
                return Unit.f87273a;
            case 2:
                return Integer.valueOf(mVar.T0().n(in.swiggy.android.commonsui.ui.g.margin_16dp));
            case 3:
                return Integer.valueOf(mVar.T0().n(in.swiggy.android.commonsui.ui.g.margin_8dp));
            case 4:
                return Integer.valueOf(mVar.T0().n(in.swiggy.android.commonsui.ui.g.dimen_360dp));
            case 5:
                List<RestaurantRibbon> restaurantRibbonV2 = mVar.N.getData().getRestaurantRibbonV2();
                String str = mVar.o;
                float fS = mVar.T0().s(in.swiggy.android.commonsui.ui.g.dimen_260dp);
                float fS2 = mVar.T0().s(in.swiggy.android.commonsui.ui.g.dimen_110dp);
                SharedPreferences sharedPreferences = mVar.C0;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.j jVarP0 = mVar.P0();
                BusinessLine businessLine = BusinessLine.Dineout;
                IFeatureFlags iFeatureFlags = mVar.p0;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                return new in.swiggy.android.mndutils.tooltip.b(new androidx.compose.foundation.pager.b(restaurantRibbonV2, 7), str, fS, fS2, sharedPreferences, jVarP0, businessLine, new k(mVar, 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, com.facebook.appevents.j.O(iFeatureFlags.getValue("tooltip_interaction_guard_enabled_v2"), false), 15872);
            default:
                in.swiggy.android.widget_item_dinersone_restaurant.view.a aVar = mVar.T1;
                if (aVar != null) {
                    return (View) aVar.invoke();
                }
                return null;
        }
    }
}
