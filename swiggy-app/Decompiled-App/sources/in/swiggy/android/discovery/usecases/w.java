package in.swiggy.android.discovery.usecases;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42998a;
    public final /* synthetic */ y b;

    public /* synthetic */ w(y yVar, int i2) {
        this.f42998a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String name;
        Integer numValueOf;
        int i2;
        int i3 = this.f42998a;
        int i4 = 0;
        y yVar = this.b;
        switch (i3) {
            case 0:
                y yVar2 = this.b;
                MutableLiveData mutableLiveData = yVar2.f43013e;
                boolean z = true;
                ObservableField observableField = yVar2.p1;
                DiscoveryLandingUseCase$discoverySearchViewModel$2$1 discoveryLandingUseCase$discoverySearchViewModel$2$1 = new DiscoveryLandingUseCase$discoverySearchViewModel$2$1(0, yVar2, y.class, "openVoiceSearchHalfCard", "openVoiceSearchHalfCard()V", 0);
                q qVar = yVar2.f43012d;
                String strS = qVar.s();
                in.swiggy.android.commons.utils.contextservice.c cVar = yVar2.K;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                Map map = (Map) yVar2.A0.getValue();
                if (qVar.o() == LayoutType.DINEOUT || qVar.o() == LayoutType.EVENTS || qVar.o() == LayoutType.GIFTING) {
                    z = false;
                }
                return new in.swiggy.android.discovery.viewmodels.n(mutableLiveData, observableField, null, discoveryLandingUseCase$discoverySearchViewModel$2$1, strS, cVar, map, z, yVar2.b4(), null, null, qVar.c(), yVar2.q, new DiscoveryLandingUseCase$discoverySearchViewModel$2$2(0, yVar2, y.class, "openShoppingListHalfCard", "openShoppingListHalfCard()V", 0), yVar2.u, in.swiggy.android.dish.dishviewmodels.s.O(qVar), false, 67072);
            case 1:
                boolean z2 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                return Integer.valueOf(yVar.c4().getInt("ftue_v2_seen_count", 0));
            case 2:
                String value = yVar.V3().getValue("android_hp_revamp_frequency_count");
                if (value == null) {
                    value = "1";
                }
                return Integer.valueOf(com.facebook.appevents.j.S(-1, value));
            case 3:
                String value2 = yVar.V3().getValue("android_home_revamp_ftue_config");
                return value2 == null ? "android_home_revamp_ftue_config" : value2;
            case 4:
                try {
                    return (in.swiggy.android.discovery.category.p) in.swiggy.android.tejas.commons.utils.a.a().a((String) yVar.q2.getF87262a(), in.swiggy.android.discovery.category.p.class);
                } catch (Exception e2) {
                    if (in.swiggy.android.discovery.viewmodels.l.class.isAnonymousClass()) {
                        name = in.swiggy.android.discovery.viewmodels.l.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = in.swiggy.android.discovery.viewmodels.l.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    in.swiggy.android.commons.utils.w.l(name, e2);
                    return new in.swiggy.android.discovery.category.p(0);
                }
            case 5:
                return Boolean.valueOf((in.swiggy.android.discovery.pageviewmodels.n.f42264a || yVar.d4()) && !in.swiggy.android.discovery.pageviewmodels.n.b);
            case 6:
                return Boolean.valueOf(yVar.A1);
            case 7:
                return new in.swiggy.android.instamart_tooltip_kit.e1(yVar.c4(), yVar.V3());
            case 8:
                boolean z3 = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                in.swiggy.android.discovery.pageviewmodels.f0 f0Var = yVar.s;
                in.swiggy.android.discovery.category.p pVar = (in.swiggy.android.discovery.category.p) yVar.r2.getF87262a();
                boolean zO = com.facebook.appevents.j.O(pVar != null ? pVar.getIsEnabled() : null, false);
                if (yVar.y != null) {
                    return Boolean.valueOf(in.swiggy.android.discovery.pageviewmodels.n.d(f0Var, zO, yVar.c4(), yVar.V3()));
                }
                Intrinsics.l("buildConfigDataProvider");
                throw null;
            case 9:
                MutableLiveData mutableLiveData2 = yVar.f43013e;
                o0 o0Var = yVar.f43015g;
                q qVar2 = yVar.f43012d;
                SharedPreferences sharedPreferencesC4 = yVar.c4();
                in.swiggy.android.mvvm.services.k kVarA4 = yVar.a4();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = yVar.K;
                if (cVar2 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                dagger.a aVar = yVar.L;
                if (aVar == null) {
                    Intrinsics.l("imagePreloader");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                in.swiggy.android.apputils.relevance.a aVar2 = (in.swiggy.android.apputils.relevance.a) obj;
                Object obj2 = yVar.X3().get();
                obj2.getClass();
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) obj2;
                String strS2 = qVar2.s();
                BusinessLine businessLineC = qVar2.c();
                in.swiggy.android.clusterwidget.masthead.i iVar = yVar.f43020l;
                in.swiggy.android.cappingsdk.b bVar = yVar.f43021m;
                if (qVar2.c() == BusinessLine.Dineout) {
                    in.swiggy.android.mvvm.services.k kVarA5 = yVar.a4();
                    int i5 = in.swiggy.android.dls.f.canvasPrimary;
                    ThemeType themeType = o0Var.a5() ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
                    themeType.getClass();
                    int i6 = in.swiggy.android.dlsutils.c.f45336a[themeType.ordinal()];
                    if (i6 != 1) {
                        i2 = i6 != 2 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
                    } else {
                        i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
                    }
                    numValueOf = Integer.valueOf(kVarA5.t(i5, i2));
                } else {
                    numValueOf = null;
                }
                return new in.swiggy.android.clusterwidget.themedrop.c(mutableLiveData2, sharedPreferencesC4, kVarA4, cVar2, aVar2, aVar3, strS2, businessLineC, iVar, bVar, numValueOf, o0Var.w, yVar.Z3());
            case 10:
                return new u(yVar, i4);
            default:
                return com.airbnb.lottie.compose.a.i(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, yVar.V3().getValue("android_enable_video_popup_ad_after_dynamic_widget"), false);
        }
    }
}
