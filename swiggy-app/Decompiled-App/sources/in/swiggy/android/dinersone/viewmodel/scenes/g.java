package in.swiggy.android.dinersone.viewmodel.scenes;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import com.facebook.appevents.j;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.discovery.usecases.q;
import in.swiggy.android.discovery.viewmodels.n;
import in.swiggy.android.discovery.viewmodels.o;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.mndutils.navigation.a4;
import in.swiggy.android.mvvm.home.viewmodel.c0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.network.interceptors.v;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41617a;
    public final /* synthetic */ i b;

    public /* synthetic */ g(i iVar, int i2) {
        this.f41617a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f41617a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                i iVar2 = this.b;
                String strT = j.T(iVar2.n4().getString("search_bar_item_events", "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Party'\",\"'Live events'\",\"'Workshop'\",\"'Comedy'\",\"Venues\"],\"staticPlaceholder\":\"Search for Scenes around you\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=events\"}"), "{\"placeHolder\":{\"initialPlaceHolder\":\"Search for\",\"tokens\":[\"'Party'\",\"'Live events'\",\"'Workshop'\",\"'Comedy'\",\"Venues\"],\"staticPlaceholder\":\"Search for Scenes around you\"},\"height\":56,\"searchLink\":\"swiggy://explore?screenSource=events\"}");
                MediatorLiveData mediatorLiveData = iVar2.y;
                ObservableField observableField = iVar2.g2;
                DineoutScenesViewModel$discoverySearchViewModel$2$1 dineoutScenesViewModel$discoverySearchViewModel$2$1 = new DineoutScenesViewModel$discoverySearchViewModel$2$1(0, iVar2, i.class, "openVoiceSearchHalfCard", "openVoiceSearchHalfCard()V", 0);
                q qVar = iVar2.f41621f;
                return new n(mediatorLiveData, observableField, null, dineoutScenesViewModel$discoverySearchViewModel$2$1, qVar.s(), iVar2.Y3(), null, false, strT, null, null, qVar.c(), null, null, null, false, false, 128576);
            case 1:
                dagger.a aVarH4 = iVar.h4();
                d0 viewModelScope = ViewModelKt.getViewModelScope(iVar);
                io.reactivex.disposables.a aVar = iVar.h2;
                in.swiggy.android.deeplink.interfaces.b bVar = iVar.Y1;
                if (bVar == null) {
                    Intrinsics.l("deeplinkPreProcessor");
                    throw null;
                }
                c0 c0Var = new c0(aVarH4, viewModelScope, aVar, bVar, iVar.C, iVar.f41628m, iVar.p4(), iVar.d4(), new in.swiggy.android.cappingsdk.periodic.module.b(15));
                dagger.a aVar2 = iVar.R;
                if (aVar2 != null) {
                    ((dagger.b) aVar2.get()).injectMembers(c0Var);
                    return c0Var;
                }
                Intrinsics.l("homePageRevampStaticLayoutViewModelInjector");
                throw null;
            case 2:
                dagger.a aVar3 = iVar.Y;
                if (aVar3 == null) {
                    Intrinsics.l("widgetRegistry");
                    throw null;
                }
                HashMap map = ((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d;
                dagger.a aVar4 = iVar.c2;
                if (aVar4 != null) {
                    map.putAll(((j0) aVar4.get()).b());
                    return map;
                }
                Intrinsics.l("searchViewProvider");
                throw null;
            case 3:
                return Integer.valueOf(j.S(j.S(1, "1"), iVar.f41626k.getValue("android_hard_refresh_retry_count")));
            case 4:
                return Boolean.valueOf(v.t(iVar.n4(), "vertical_offset_kill_switch", "true"));
            case 5:
                iVar.y.setValue(new l(a4.f57229a));
                iVar.w2.f(true);
                iVar.A4();
                return Unit.f87273a;
            case 6:
                return iVar.f41621f.q();
            case 7:
                return iVar.f41621f.q();
            case 8:
                return iVar.f41621f.q();
            case 9:
                return iVar.f41621f.q();
            case 10:
                return new in.swiggy.android.clusterwidget.themedCluster.b(iVar.Y3(), iVar.f41621f.c());
            case 11:
                return (in.swiggy.android.clusterwidget.usecase.a) iVar.f3.getF87262a();
            case 12:
                return Boolean.valueOf(iVar.f41622g.c());
            case 13:
                if (iVar.A1 == null) {
                    Intrinsics.l("differentialAppExperienceProvider");
                    throw null;
                }
                in.swiggy.android.commons.utils.contextservice.c cVarY3 = iVar.Y3();
                BusinessLine businessLineC = iVar.f41621f.c();
                dagger.a aVar5 = iVar.V1;
                if (aVar5 == null) {
                    Intrinsics.l("lazyAppBarLayoutConfig");
                    throw null;
                }
                k kVarL4 = iVar.l4();
                ObservableArrayList observableArrayList = iVar.x2;
                SharedPreferences sharedPreferencesN4 = iVar.n4();
                in.swiggy.android.analytics.newrelic.b bVar2 = iVar.V;
                if (bVar2 == null) {
                    Intrinsics.l("newrelicPerformanceUtils");
                    throw null;
                }
                return new in.swiggy.android.clusterwidget.masthead.i(cVarY3, businessLineC, kVarL4, aVar5, new g(iVar, 11), observableArrayList, new in.swiggy.android.dagger.generated.c(22), null, sharedPreferencesN4, bVar2, new g(iVar, 12), iVar.e4(), iVar.k4(), null, null, null, null, 122880);
            case 14:
                Object obj = iVar.h4().get();
                obj.getClass();
                in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) obj;
                k kVarL5 = iVar.l4();
                in.swiggy.android.commons.utils.contextservice.c cVar = iVar.T;
                if (cVar != null) {
                    return new o(aVar6, kVarL5, cVar, false);
                }
                Intrinsics.l("mContextService");
                throw null;
            case 15:
                return Integer.valueOf(iVar.l4().n(in.swiggy.dls.componentkit.e.dls_ck_dimen_16dp));
            case 16:
                return new in.swiggy.android.mndutils.theming.f(iVar.y, null);
            case 17:
                MediatorLiveData mediatorLiveData2 = iVar.y;
                SharedPreferences sharedPreferencesN5 = iVar.n4();
                k kVarL6 = iVar.l4();
                in.swiggy.android.commons.utils.contextservice.c cVarY4 = iVar.Y3();
                in.swiggy.android.apputils.relevance.a aVar7 = iVar.T1;
                if (aVar7 == null) {
                    Intrinsics.l("imagePreloader");
                    throw null;
                }
                Object obj2 = iVar.h4().get();
                obj2.getClass();
                in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) obj2;
                String str = iVar.f41619d;
                BusinessLine businessLine = BusinessLine.Food;
                in.swiggy.android.clusterwidget.masthead.i iVarI4 = iVar.i4();
                in.swiggy.android.cappingsdk.b bVar3 = iVar.A0;
                if (bVar3 != null) {
                    return new in.swiggy.android.clusterwidget.themedrop.c(mediatorLiveData2, sharedPreferencesN5, kVarL6, cVarY4, aVar7, aVar8, str, businessLine, iVarI4, bVar3, iVar.e4(), iVar.k4(), 1024);
                }
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            default:
                return new ObservableInt(com.google.android.play.core.appupdate.b.Q(22.0f, ((in.swiggy.android.commons.utils.contextservice.b) iVar.Y3()).f31949a));
        }
    }
}
