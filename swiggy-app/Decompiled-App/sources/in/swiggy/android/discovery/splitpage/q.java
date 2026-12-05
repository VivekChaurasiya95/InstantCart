package in.swiggy.android.discovery.splitpage;

import androidx.databinding.ObservableInt;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.splitcard.model.TabType;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42588a;
    public final /* synthetic */ s b;

    public /* synthetic */ q(s sVar, int i2) {
        this.f42588a = i2;
        this.b = sVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String screenName;
        ArrayList arrayList;
        int i2 = this.f42588a;
        boolean zO = false;
        s sVar = this.b;
        switch (i2) {
            case 0:
                s sVar2 = this.b;
                AnalyticsData analyticsData = sVar2.f42591e;
                if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = "";
                }
                in.swiggy.android.viewmodelfactoryutils.error.j jVar = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.connection_error, "", null, new SplitCardViewModel$instamartErrorViewModelFactory$2$1(0, sVar2, s.class, "refreshPage", "refreshPage()V", 0), new in.swiggy.android.dash.tracking.cards.viewmodels.l(14, sVar2, screenName));
                dagger.b bVar = sVar2.A;
                if (bVar != null) {
                    bVar.injectMembers(jVar);
                    return jVar;
                }
                Intrinsics.l("instamartErrorVmFactoryMembersInjector");
                throw null;
            case 1:
                return sVar.W3();
            case 2:
                sVar.f4(ApiSource.Others);
                return Unit.f87273a;
            case 3:
                ApiSource apiSource = ApiSource.Others;
                apiSource.getClass();
                sVar.f4(apiSource);
                return Unit.f87273a;
            case 4:
                dagger.a aVar = sVar.v;
                if (aVar != null) {
                    return new b(aVar, sVar.Y3(), sVar.p1, false);
                }
                Intrinsics.l("imCart");
                throw null;
            case 5:
                return Integer.valueOf(sVar.Y3().m(in.swiggy.android.commonsui.ui.g.dimen_14dp));
            case 6:
                return sVar.W3();
            case 7:
                return sVar.W3();
            case 8:
                return sVar.W3();
            case 9:
                IFeatureFlags iFeatureFlags = sVar.f42596j;
                if (iFeatureFlags != null) {
                    String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                    if (value == null) {
                        value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    }
                    zO = com.facebook.appevents.j.O(value, false);
                }
                return Boolean.valueOf(zO);
            case 10:
                ArrayList arrayList2 = new ArrayList();
                Function0 function0 = sVar.f42594h;
                if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
                    arrayList2.addAll(arrayList);
                }
                HashMap map = sVar.f42595i;
                if (map != null) {
                    arrayList2.add(map);
                }
                return arrayList2;
            case 11:
                in.swiggy.android.widget.multisizemxn.item.d dVar = new in.swiggy.android.widget.multisizemxn.item.d(null, "", sVar.Y3(), sVar.f42590d.b(), null, null, null, 225);
                dVar.c();
                return dVar;
            case 12:
                d0 d0Var = sVar.C;
                if (d0Var == null) {
                    Intrinsics.l("themeManager");
                    throw null;
                }
                ThemeType themeTypeF = d0.f(d0Var, sVar.X, sVar.f42593g, null, 4);
                if (sVar.f42590d.e() == TabType.TAB_TYPE_IMAGE_WITH_TEXT_ADJACENT_TRAPEZIUM) {
                    return new ObservableInt(TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE.getColorAttr());
                }
                return themeTypeF == ThemeType.DARK ? new ObservableInt(TextColor.TEXT_COLOR_HIGH_EMPHASIS.getColorAttr()) : new ObservableInt(TextColor.TEXT_COLOR_MED_EMPHASIS.getColorAttr());
            case 13:
                return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(sVar.f42596j).f69592a);
            case 14:
                return new in.swiggy.android.listingkit.b(sVar.y1, sVar.X, sVar.K, ((Boolean) sVar.Y.getF87262a()).booleanValue());
            default:
                dagger.a aVar2 = sVar.G;
                if (aVar2 != null) {
                    return ((j0) aVar2.get()).b();
                }
                Intrinsics.l("searchViewProvider");
                throw null;
        }
    }
}
