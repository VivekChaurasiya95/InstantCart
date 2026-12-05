package in.swiggy.android.dish.dishviewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.instamart_tooltip_kit.l1;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class y implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43721a;
    public final /* synthetic */ u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AnalyticsData f43722c;

    public /* synthetic */ y(u uVar, AnalyticsData analyticsData, int i2) {
        this.f43721a = i2;
        this.b = uVar;
        this.f43722c = analyticsData;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String screenName;
        String context;
        String screenName2;
        String screenName3;
        String context2;
        int i2 = this.f43721a;
        String str = "menu";
        AnalyticsData analyticsData = this.f43722c;
        u uVar = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = (c0) uVar;
                MenuItem menuItem = c0Var.f43692j;
                d0 d0Var = c0Var.M;
                AnalyticsData analyticsData2 = this.f43722c;
                if (analyticsData2 != null && (screenName = analyticsData2.getScreenName()) != null) {
                    str = screenName;
                }
                v vVar = d0Var.f43522a;
                in.swiggy.android.mvvm.services.k kVarD = vVar.d();
                in.swiggy.android.repositories.interfaces.a aVar = vVar.f43702h;
                if (aVar == null) {
                    Intrinsics.l("mUser");
                    throw null;
                }
                boolean zBooleanValue = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).Q().booleanValue();
                IFeatureFlags iFeatureFlagsD = d0Var.d();
                Double dF = c0Var.s().f();
                dF.getClass();
                double dDoubleValue = dF.doubleValue();
                SharedPreferences sharedPreferencesE = vVar.e();
                in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(d0Var.c(), false, null, null, false, false, 511);
                DishViewModelV4$tooltipDelegateViewModel$2$1 dishViewModelV4$tooltipDelegateViewModel$2$1 = new DishViewModelV4$tooltipDelegateViewModel$2$1(1, c0Var, c0.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/TooltipDelegateViewModel$Companion$TooltipSupportedWidgetEvent;)V", 0);
                in.swiggy.android.apputils.c0 c0Var2 = d0Var.o;
                if (c0Var2 != null) {
                    return new l1(menuItem, str, kVarD, zBooleanValue, iFeatureFlagsD, dDoubleValue, sharedPreferencesE, aVarB, analyticsData2, dishViewModelV4$tooltipDelegateViewModel$2$1, c0Var2.g());
                }
                Intrinsics.l("swiggyDataSourceHandler");
                throw null;
            case 1:
                c0 c0Var3 = (c0) uVar;
                List list = c0Var3.f43692j.widgetBadges;
                if (!c0Var3.v4()) {
                    return null;
                }
                if (list == null) {
                    list = EmptyList.f87280a;
                }
                List list2 = list;
                in.swiggy.android.mxn.feature.dynamicwidget.g gVar = (in.swiggy.android.mxn.feature.dynamicwidget.g) c0Var3.U.getF87262a();
                in.swiggy.android.analytics.interfaces.a aVarK = c0Var3.k();
                String str2 = (analyticsData == null || (screenName2 = analyticsData.getScreenName()) == null) ? "menu" : screenName2;
                String str3 = (analyticsData == null || (context = analyticsData.getContext()) == null) ? "" : context;
                list2.getClass();
                gVar.getClass();
                return new in.swiggy.android.dish.badge.h(list2, gVar, aVarK, str2, str3);
            default:
                d dVar = (d) uVar;
                if (!((Boolean) dVar.Y1.getF87262a()).booleanValue()) {
                    return null;
                }
                List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> list3 = dVar.f43692j.widgetBadges;
                list3.getClass();
                in.swiggy.android.mxn.feature.dynamicwidget.g gVar2 = (in.swiggy.android.mxn.feature.dynamicwidget.g) dVar.g1.getF87262a();
                in.swiggy.android.analytics.interfaces.a aVarK2 = dVar.k();
                if (analyticsData == null || (screenName3 = analyticsData.getScreenName()) == null) {
                    screenName3 = "DO-QR-Menu-Page";
                }
                String str4 = screenName3;
                String str5 = (analyticsData == null || (context2 = analyticsData.getContext()) == null) ? "" : context2;
                gVar2.getClass();
                return new in.swiggy.android.dish.badge.c(list3, gVar2, aVarK2, str4, str5);
        }
    }
}
