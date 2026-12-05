package in.swiggy.android.discovery.category;

import android.content.SharedPreferences;
import androidx.activity.f0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.categoryTab.CategoryTabTheme;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.q;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemsOrientation;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarLottieDynamicConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.d0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c extends in.swiggy.android.commonsui.ui.base.b {
    public ObservableBoolean A;
    public final ObservableBoolean B;
    public final ObservableBoolean C;
    public final ObservableBoolean D;
    public String E;
    public final ObservableField F;
    public final f0 G;
    public final b H;
    public final ObservableFloat I;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f41663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f41664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f41665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f41666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f41667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f41669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.b f41670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f41671m;
    public boolean n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public boolean t;
    public final Lazy u;
    public final ObservableArrayList v;
    public final ObservableInt w;
    public final ObservableInt x;
    public final ObservableBoolean y;
    public final ObservableField z;

    public c(dagger.a aVar, dagger.a aVar2, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, Function0 function0, in.swiggy.android.deeplink.interfaces.b bVar, MutableLiveData mutableLiveData) {
        aVar.getClass();
        bVar.getClass();
        mutableLiveData.getClass();
        this.f41663e = aVar;
        this.f41664f = aVar2;
        this.f41665g = iFeatureFlags;
        this.f41666h = sharedPreferences;
        this.f41667i = kVar;
        this.f41668j = cVar;
        this.f41669k = function0;
        this.f41670l = bVar;
        this.f41671m = mutableLiveData;
        final int i2 = 1;
        this.n = true;
        final int i3 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.category.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iS;
                int i4 = i3;
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        iS = cVar2.f41666h.getInt("category_tab_ftue_seen_count", 0);
                        break;
                    case 1:
                        boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                        SharedPreferences sharedPreferences2 = cVar2.f41666h;
                        sharedPreferences2.getClass();
                        iS = sharedPreferences2.getInt("ftue_v2_seen_count", 0);
                        break;
                    case 2:
                        iS = com.facebook.appevents.j.S(com.facebook.appevents.j.S(3, LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), cVar2.f41665g.getValue("category_bar_ftue_threshold"));
                        break;
                    case 3:
                        int iS2 = com.facebook.appevents.j.S(1, "1");
                        String value = cVar2.f41665g.getValue("android_hp_revamp_frequency_count");
                        iS = com.facebook.appevents.j.S(iS2, value != null ? value : "1");
                        break;
                    default:
                        return Boolean.valueOf(((Number) cVar2.o.getF87262a()).intValue() < ((Number) cVar2.q.getF87262a()).intValue());
                }
                return Integer.valueOf(iS);
            }
        });
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.category.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iS;
                int i4 = i2;
                c cVar2 = this.b;
                switch (i4) {
                    case 0:
                        iS = cVar2.f41666h.getInt("category_tab_ftue_seen_count", 0);
                        break;
                    case 1:
                        boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                        SharedPreferences sharedPreferences2 = cVar2.f41666h;
                        sharedPreferences2.getClass();
                        iS = sharedPreferences2.getInt("ftue_v2_seen_count", 0);
                        break;
                    case 2:
                        iS = com.facebook.appevents.j.S(com.facebook.appevents.j.S(3, LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), cVar2.f41665g.getValue("category_bar_ftue_threshold"));
                        break;
                    case 3:
                        int iS2 = com.facebook.appevents.j.S(1, "1");
                        String value = cVar2.f41665g.getValue("android_hp_revamp_frequency_count");
                        iS = com.facebook.appevents.j.S(iS2, value != null ? value : "1");
                        break;
                    default:
                        return Boolean.valueOf(((Number) cVar2.o.getF87262a()).intValue() < ((Number) cVar2.q.getF87262a()).intValue());
                }
                return Integer.valueOf(iS);
            }
        });
        final int i4 = 2;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.category.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iS;
                int i5 = i4;
                c cVar2 = this.b;
                switch (i5) {
                    case 0:
                        iS = cVar2.f41666h.getInt("category_tab_ftue_seen_count", 0);
                        break;
                    case 1:
                        boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                        SharedPreferences sharedPreferences2 = cVar2.f41666h;
                        sharedPreferences2.getClass();
                        iS = sharedPreferences2.getInt("ftue_v2_seen_count", 0);
                        break;
                    case 2:
                        iS = com.facebook.appevents.j.S(com.facebook.appevents.j.S(3, LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), cVar2.f41665g.getValue("category_bar_ftue_threshold"));
                        break;
                    case 3:
                        int iS2 = com.facebook.appevents.j.S(1, "1");
                        String value = cVar2.f41665g.getValue("android_hp_revamp_frequency_count");
                        iS = com.facebook.appevents.j.S(iS2, value != null ? value : "1");
                        break;
                    default:
                        return Boolean.valueOf(((Number) cVar2.o.getF87262a()).intValue() < ((Number) cVar2.q.getF87262a()).intValue());
                }
                return Integer.valueOf(iS);
            }
        });
        final int i5 = 3;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.category.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iS;
                int i6 = i5;
                c cVar2 = this.b;
                switch (i6) {
                    case 0:
                        iS = cVar2.f41666h.getInt("category_tab_ftue_seen_count", 0);
                        break;
                    case 1:
                        boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                        SharedPreferences sharedPreferences2 = cVar2.f41666h;
                        sharedPreferences2.getClass();
                        iS = sharedPreferences2.getInt("ftue_v2_seen_count", 0);
                        break;
                    case 2:
                        iS = com.facebook.appevents.j.S(com.facebook.appevents.j.S(3, LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), cVar2.f41665g.getValue("category_bar_ftue_threshold"));
                        break;
                    case 3:
                        int iS2 = com.facebook.appevents.j.S(1, "1");
                        String value = cVar2.f41665g.getValue("android_hp_revamp_frequency_count");
                        iS = com.facebook.appevents.j.S(iS2, value != null ? value : "1");
                        break;
                    default:
                        return Boolean.valueOf(((Number) cVar2.o.getF87262a()).intValue() < ((Number) cVar2.q.getF87262a()).intValue());
                }
                return Integer.valueOf(iS);
            }
        });
        this.s = LazyKt.lazy(new q(17));
        final int i6 = 4;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.category.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iS;
                int i7 = i6;
                c cVar2 = this.b;
                switch (i7) {
                    case 0:
                        iS = cVar2.f41666h.getInt("category_tab_ftue_seen_count", 0);
                        break;
                    case 1:
                        boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
                        SharedPreferences sharedPreferences2 = cVar2.f41666h;
                        sharedPreferences2.getClass();
                        iS = sharedPreferences2.getInt("ftue_v2_seen_count", 0);
                        break;
                    case 2:
                        iS = com.facebook.appevents.j.S(com.facebook.appevents.j.S(3, LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), cVar2.f41665g.getValue("category_bar_ftue_threshold"));
                        break;
                    case 3:
                        int iS2 = com.facebook.appevents.j.S(1, "1");
                        String value = cVar2.f41665g.getValue("android_hp_revamp_frequency_count");
                        iS = com.facebook.appevents.j.S(iS2, value != null ? value : "1");
                        break;
                    default:
                        return Boolean.valueOf(((Number) cVar2.o.getF87262a()).intValue() < ((Number) cVar2.q.getF87262a()).intValue());
                }
                return Integer.valueOf(iS);
            }
        });
        this.v = new ObservableArrayList();
        this.w = new ObservableInt(-1);
        this.x = new ObservableInt(-1);
        this.y = new ObservableBoolean(false);
        this.z = new ObservableField();
        this.A = new ObservableBoolean(false);
        this.B = new ObservableBoolean(false);
        this.C = new ObservableBoolean(false);
        this.D = new ObservableBoolean(false);
        this.E = "";
        this.F = new ObservableField();
        this.G = new f0(this, 26);
        this.H = new b(this);
        this.I = new ObservableFloat(1.0f);
    }

    public static String U3(String str) {
        if (str == null) {
            return null;
        }
        return StringsKt.K(str, "\n", false) ? x.t(str, "\n", "", false) : str;
    }

    public final HashMap V3(int i2) throws JSONException {
        ArrayList arrayList;
        String widgetId;
        String id;
        BottomBarEntity bottomBarEntity;
        BottomBarInfo data;
        BottomBarEntity bottomBarEntity2;
        BottomBarInfo data2;
        BottomBarEntity bottomBarEntity3;
        dagger.a aVar = this.f41664f;
        String strF = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).j().f();
        List listG = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).j().g();
        List<BottomBarLottieDynamicConfig> dynamicInfoV2 = null;
        if (listG != null) {
            arrayList = new ArrayList();
            for (Object obj : listG) {
                if (obj instanceof BottomBarEntity) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        String string = "";
        if (arrayList == null || (bottomBarEntity3 = (BottomBarEntity) CollectionsKt.W(0, arrayList)) == null || (widgetId = bottomBarEntity3.getWidgetId()) == null) {
            widgetId = "";
        }
        if (arrayList == null || (bottomBarEntity2 = (BottomBarEntity) CollectionsKt.W(i2, arrayList)) == null || (data2 = bottomBarEntity2.getData()) == null || (id = data2.getId()) == null) {
            id = "";
        }
        if (arrayList != null && (bottomBarEntity = (BottomBarEntity) CollectionsKt.W(i2, arrayList)) != null && (data = bottomBarEntity.getData()) != null) {
            dynamicInfoV2 = data.getDynamicInfoV2();
        }
        List<BottomBarLottieDynamicConfig> list = dynamicInfoV2;
        if (list != null && !list.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            for (BottomBarLottieDynamicConfig bottomBarLottieDynamicConfig : dynamicInfoV2) {
                jSONObject.put(bottomBarLottieDynamicConfig.getKey(), bottomBarLottieDynamicConfig.getValue());
            }
            string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
        }
        HashMap mapS = com.airbnb.lottie.compose.a.s(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, strF, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, widgetId);
        mapS.put("banner_id", id);
        if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).D()) {
            mapS.put("ui_version", "v2");
        }
        if (string.length() > 0) {
            mapS.put("tile_metadata", string);
        }
        return mapS;
    }

    public final void W3(int i2) {
        kotlinx.coroutines.n.w((d0) this.s.getF87262a(), null, null, new CategoryTabViewModel$persistSelectedTabV2$1(this, i2, null), 3);
    }

    public final void X3(String str, String str2) {
        str.getClass();
        str2.getClass();
        ObservableField observableField = this.F;
        List list = (List) observableField.b;
        if (list != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list == null) {
                return;
            }
            List<in.swiggy.android.bottombar.j> list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            boolean z = false;
            for (in.swiggy.android.bottombar.j jVarA : list2) {
                List listD = jVarA.d();
                if (listD != null) {
                    List<BottomBarLottieDynamicConfig> list3 = listD;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.e(((BottomBarLottieDynamicConfig) it.next()).getKey(), str)) {
                                ArrayList arrayList2 = new ArrayList(b0.q(list3, 10));
                                for (BottomBarLottieDynamicConfig bottomBarLottieDynamicConfigCopy$default : list3) {
                                    if (Intrinsics.e(bottomBarLottieDynamicConfigCopy$default.getKey(), str)) {
                                        bottomBarLottieDynamicConfigCopy$default = BottomBarLottieDynamicConfig.copy$default(bottomBarLottieDynamicConfigCopy$default, null, str2, 1, null);
                                    }
                                    arrayList2.add(bottomBarLottieDynamicConfigCopy$default);
                                }
                                jVarA = in.swiggy.android.bottombar.j.a(jVarA, arrayList2);
                                z = true;
                                break;
                            }
                        }
                    }
                }
                arrayList.add(jVarA);
            }
            if (z) {
                observableField.f(arrayList);
            }
        }
    }

    public void Y3(List list, CategoryTabTheme categoryTabTheme) throws JSONException {
        String strF;
        String widgetId;
        list.getClass();
        categoryTabTheme.getClass();
        this.F.f(list);
        ObservableArrayList observableArrayList = this.v;
        observableArrayList.clear();
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((in.swiggy.android.bottombar.j) it.next()).e()) {
                break;
            } else {
                i2++;
            }
        }
        int iMax = Math.max(0, i2);
        ObservableInt observableInt = this.w;
        if (observableInt.b == -1) {
            observableInt.f(iMax);
        }
        observableArrayList.addAll(list);
        in.swiggy.android.bottombar.j jVar = (in.swiggy.android.bottombar.j) CollectionsKt.W(observableInt.b, observableArrayList);
        String str = "";
        if (jVar == null || (strF = jVar.f()) == null) {
            strF = "";
        }
        this.E = strF;
        this.y.f(list.size() > 1);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new CategoryTabViewModel$updateList$1(this, null), 3);
        boolean zBooleanValue = ((Boolean) this.u.getF87262a()).booleanValue();
        dagger.a aVar = this.f41664f;
        if (zBooleanValue && !this.t && ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).a() == BottomBarItemsOrientation.VERTICAL && observableArrayList.size() > 1 && ((Number) this.p.getF87262a()).intValue() >= ((Number) this.r.getF87262a()).intValue()) {
            this.t = true;
            kotlinx.coroutines.n.w((d0) this.s.getF87262a(), null, null, new CategoryTabViewModel$handleFTUE$1(this, null), 3);
        }
        in.swiggy.android.bottombar.j jVar2 = (in.swiggy.android.bottombar.j) CollectionsKt.W(observableInt.b, observableArrayList);
        String strU3 = U3(jVar2 != null ? jVar2.f() : null);
        if (strU3 == null || StringsKt.T(strU3)) {
            return;
        }
        dagger.a aVar2 = this.f41663e;
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) aVar2.get();
        in.swiggy.android.bottombar.j jVar3 = (in.swiggy.android.bottombar.j) CollectionsKt.W(observableInt.b, observableArrayList);
        String strU4 = U3(jVar3 != null ? jVar3.f() : null);
        List listG = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).j().g();
        if (listG != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listG) {
                if (obj instanceof BottomBarEntity) {
                    arrayList.add(obj);
                }
            }
            BottomBarEntity bottomBarEntity = (BottomBarEntity) CollectionsKt.W(0, arrayList);
            if (bottomBarEntity != null && (widgetId = bottomBarEntity.getWidgetId()) != null) {
                str = widgetId;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        HashMap map = new HashMap();
        if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar.get())).D()) {
            map.put("ui_version", "v2");
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar3.s(strU4, "impression-bottom-bar-widget", "category_bar", 0, string, map);
        cVarS.getClass();
        ((in.swiggy.android.analytics.interfaces.a) aVar2.get()).a(cVarS);
    }
}
