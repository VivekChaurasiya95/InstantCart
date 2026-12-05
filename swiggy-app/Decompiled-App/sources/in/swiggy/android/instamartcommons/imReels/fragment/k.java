package in.swiggy.android.instamartcommons.imReels.fragment;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamartcommons.imReels.model.ImReelsFragmentBundle;
import in.swiggy.android.tejas.feature.home.model.m;
import in.swiggy.android.tejas.im.configs.n;
import in.swiggy.android.tejas.im.reels.ImReelWidgetEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.handlers.c, in.swiggy.android.instamart_widgets_kit.pdp.a, in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a {
    public static final /* synthetic */ kotlin.reflect.k[] U;
    public in.swiggy.android.mxn.instamart.pdp.a A;
    public final ObservableArrayList B;
    public final ObservableBoolean C;
    public final ObservableBoolean D;
    public final ObservableInt E;
    public final ObservableInt F;
    public boolean G;
    public boolean H;
    public final ObservableInt I;
    public final ObservableInt J;
    public final ObservableFloat K;
    public final ObservableBoolean L;
    public String M;
    public boolean N;
    public boolean O;
    public boolean P;
    public final MutableLiveData Q;
    public final MutableLiveData R;
    public final Lazy S;
    public final Lazy T;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.d f55166d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.e f55167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f55168f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f55169g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f55170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f55171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f55172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f55173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f55174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f55175m;
    public dagger.a n;
    public dagger.a o;
    public IFeatureFlags p;
    public dagger.a q;
    public final Lazy r;
    public u1 s;
    public final ObservableBoolean t;
    public final ObservableField u;
    public final com.google.android.gms.dynamic.d v;
    public final LinkedHashMap w;
    public final Lazy x;
    public final MutableLiveData y;
    public dagger.a z;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(k.class, "bundle", "getBundle()Lin/swiggy/android/instamartcommons/imReels/model/ImReelsFragmentBundle;", 0);
        q.f87457a.getClass();
        U = new kotlin.reflect.k[]{mutablePropertyReference1Impl};
    }

    public k(in.swiggy.android.instamart.repository.d dVar) {
        dVar.getClass();
        this.f55166d = dVar;
        this.f55167e = new in.swiggy.android.commonapp.navigator.e(28);
        this.r = LazyKt.lazy(new i(this, 0));
        this.t = new ObservableBoolean(false);
        this.u = new ObservableField();
        this.v = new com.google.android.gms.dynamic.d((byte) 0, 17);
        this.w = new LinkedHashMap();
        this.x = LazyKt.lazy(new i(this, 1));
        this.y = new MutableLiveData();
        this.B = new ObservableArrayList();
        this.C = new ObservableBoolean(false);
        this.D = new ObservableBoolean(false);
        this.E = new ObservableInt();
        this.F = new ObservableInt();
        this.I = new ObservableInt(0);
        this.J = new ObservableInt(0);
        this.K = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.L = new ObservableBoolean(false);
        this.N = true;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.Q = mutableLiveData;
        this.R = mutableLiveData;
        this.S = LazyKt.lazy(new i(this, 2));
        this.T = LazyKt.lazy(new i(this, 3));
    }

    public static final in.swiggy.android.instamart.models.f R3(k kVar) {
        dagger.a aVar = kVar.f55170h;
        if (aVar == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
        Object obj = kVar.Y3().get();
        obj.getClass();
        String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
        String strF2 = ((in.swiggy.android.instamart.repository.k) kVar.Y3().get()).f(StoreType.SECONDARY);
        String strC = ((in.swiggy.android.instamart.repository.k) kVar.Y3().get()).c();
        String str = strC == null ? "" : strC;
        double d2 = eVar.f85061a;
        double d3 = eVar.b;
        String str2 = kVar.M;
        ImReelsFragmentBundle imReelsFragmentBundleV3 = kVar.V3();
        String str3 = imReelsFragmentBundleV3 != null ? imReelsFragmentBundleV3.b : null;
        return new in.swiggy.android.instamart.models.f("reels", d2, d3, str2, strF, strF2, "instamart-reels", androidx.compose.ui.unit.a.q("reels.landing_reel_id", str3 != null ? str3 : ""), false, str, 3392);
    }

    public static final void S3(k kVar) {
        ArrayList arrayList;
        LinkedHashMap linkedHashMapI = p0.i(new Pair("bl", "IM"));
        ImReelsFragmentBundle imReelsFragmentBundleV3 = kVar.V3();
        if (imReelsFragmentBundleV3 != null && (arrayList = imReelsFragmentBundleV3.f55176a) != null) {
            linkedHashMapI.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.utils.a.a().c(arrayList));
        }
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) kVar.W3().get();
        aVar.a(aVar.v(kVar.J.b + 1, "instamart-reels", "impression-banner-video-error", "", linkedHashMapI));
        if (kVar.B.isEmpty()) {
            kVar.D.f(true);
        } else {
            kVar.Q.setValue(new l(in.swiggy.android.instamartcommons.imReels.model.e.f55184a));
        }
    }

    public static final void T3(k kVar, in.swiggy.android.tejas.feature.listing.l lVar, boolean z) {
        Integer numC;
        ObservableArrayList observableArrayList = kVar.B;
        boolean z2 = false;
        kVar.D.f(false);
        List listI = lVar.i();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (obj instanceof ImReelWidgetEntity) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            Integer num = null;
            in.swiggy.android.dls.imageloading.e eVar = null;
            num = null;
            num = null;
            if (!it.hasNext()) {
                m mVarG = lVar.g();
                if (mVarG != null) {
                    kVar.M = mVarG.b();
                }
                kVar.N = mVarG != null ? mVarG.f() : false;
                List listF = lVar.f();
                n nVar = listF != null ? (n) s.h(s.f(new w(listF, 1), j.f55165a)) : null;
                if (nVar != null && (numC = nVar.c()) != null && numC.intValue() > 0) {
                    num = numC;
                }
                int iIntValue = num != null ? num.intValue() : arrayList2.size();
                boolean z3 = kVar.N;
                observableArrayList.addAll(arrayList2);
                kVar.N = z3;
                ObservableInt observableInt = kVar.I;
                int size = observableArrayList.size();
                int iMax = z ? iIntValue > 0 ? Math.max(iIntValue, size) : size : Math.max(observableInt.b, Math.max(size, iIntValue));
                if (iMax != observableInt.b) {
                    observableInt.f(iMax);
                }
                ObservableBoolean observableBoolean = kVar.L;
                if (observableInt.b > 1 && size > 0) {
                    z2 = true;
                }
                observableBoolean.f(z2);
                MutableLiveData mutableLiveData = kVar.Q;
                if (z) {
                    mutableLiveData.setValue(new l(new in.swiggy.android.instamartcommons.imReels.model.b(nVar)));
                    return;
                } else {
                    mutableLiveData.setValue(new l(in.swiggy.android.instamartcommons.imReels.model.f.f55185a));
                    return;
                }
            }
            ImReelWidgetEntity imReelWidgetEntity = (ImReelWidgetEntity) it.next();
            in.swiggy.android.tejas.im.reels.a data = imReelWidgetEntity.getData();
            String strD = data.d();
            if (StringsKt.T(strD)) {
                strD = data.f();
            }
            String str = strD;
            String strE = data.e();
            if (strE == null || StringsKt.T(strE)) {
                dagger.a aVar = kVar.q;
                if (aVar == null) {
                    Intrinsics.l("newrelic");
                    throw null;
                }
                Object obj2 = aVar.get();
                obj2.getClass();
                in.swiggy.android.analytics.newrelic.d.c((in.swiggy.android.analytics.newrelic.b) obj2, "im_reels_video", data.f(), null, "instamart-reels", "Instamart", str);
            }
            String strF = data.f();
            String strE2 = data.e();
            if (!StringsKt.T(strE2)) {
                dagger.a aVar2 = kVar.f55168f;
                if (aVar2 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                in.swiggy.android.commons.utils.j jVar = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar2.get())).b;
                dagger.a aVar3 = kVar.f55172j;
                if (aVar3 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                Object obj3 = aVar3.get();
                obj3.getClass();
                in.swiggy.android.commonsui.utils.dls.a aVarA = in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) obj3, BusinessLine.Instamart, Integer.valueOf(jVar.d()), Integer.valueOf(jVar.c()), false, false, 898);
                dagger.a aVar4 = kVar.f55173k;
                if (aVar4 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                Object obj4 = aVar4.get();
                obj4.getClass();
                eVar = new in.swiggy.android.dls.imageloading.e(strE2, aVarA, in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj4, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 30));
            }
            arrayList2.add(new in.swiggy.android.instamartcommons.imReels.model.a(str, strF, eVar, imReelWidgetEntity));
        }
    }

    public static void a4(k kVar, boolean z, int i2) {
        boolean z2 = (i2 & 1) == 0;
        if ((i2 & 2) != 0) {
            z = false;
        }
        u1 u1Var = kVar.s;
        if (u1Var == null || u1Var.a() || z) {
            long j2 = z2 ? 4500L : UIConstant.DOUBLE_CLICK_TIME_INTERVAL;
            u1 u1Var2 = kVar.s;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            kVar.s = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(kVar), null, null, new ImReelsViewModel$updateCroutonVisibilityTimer$1(j2, kVar, null), 3);
        }
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableField H3() {
        return this.u;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        dagger.a aVar = this.f55168f;
        if (aVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.E.f(((Number) this.S.getF87262a()).intValue() + ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar.get())).u().z().intValue());
        dagger.a aVar2 = this.f55171i;
        if (aVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        this.F.f(((in.swiggy.android.mvvm.services.k) aVar2.get()).e());
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void U1(List list, boolean z, int i2, int i3, ObservableInt observableInt, int[] iArr, ObservableInt observableInt2, boolean z2) {
        list.getClass();
        observableInt.getClass();
        if (i2 >= list.size() || i2 < 0) {
            return;
        }
        in.swiggy.android.mxn.instamart.pdp.a aVar = this.A;
        if (aVar != null) {
            aVar.j();
        }
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) list.get(i2);
        if (z) {
            in.swiggy.android.mxn.instamart.pdp.a aVar3 = new in.swiggy.android.mxn.instamart.pdp.a(list);
            dagger.a aVar4 = this.z;
            if (aVar4 == null) {
                Intrinsics.l("imPdpRendererMembersInjector");
                throw null;
            }
            ((dagger.b) aVar4.get()).injectMembers(aVar3);
            aVar3.h(observableInt, new ObservableInt(), iArr, i2, aVar2, observableInt2, z2);
            this.A = aVar3;
        }
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableBoolean U2() {
        return this.t;
    }

    public final boolean U3(String str, ImReelsViewModel$ReelAnalyticsEvent imReelsViewModel$ReelAnalyticsEvent) {
        LinkedHashMap linkedHashMap = this.w;
        Object linkedHashSet = linkedHashMap.get(str);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            linkedHashMap.put(str, linkedHashSet);
        }
        return ((Set) linkedHashSet).add(imReelsViewModel$ReelAnalyticsEvent);
    }

    public final ImReelsFragmentBundle V3() {
        return (ImReelsFragmentBundle) this.f55167e.getValue(this, U[0]);
    }

    public final dagger.a W3() {
        dagger.a aVar = this.o;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final dagger.a X3() {
        dagger.a aVar = this.f55175m;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("instamartNativeCart");
        throw null;
    }

    public final dagger.a Y3() {
        dagger.a aVar = this.f55174l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    public final void Z3() {
        if (this.O) {
            return;
        }
        this.O = true;
        boolean z = this.M == null;
        boolean zIsEmpty = this.B.isEmpty();
        MutableLiveData mutableLiveData = this.Q;
        if (zIsEmpty) {
            this.C.f(true);
            mutableLiveData.setValue(new l(in.swiggy.android.instamartcommons.imReels.model.c.f55182a));
        } else {
            mutableLiveData.setValue(new l(in.swiggy.android.instamartcommons.imReels.model.g.f55186a));
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ImReelsViewModel$loadFeed$1(this, z, null), 3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Z3();
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final com.google.android.gms.dynamic.d o3() {
        return this.v;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.w.entrySet()) {
            if (((Set) entry.getValue()).contains(ImReelsViewModel$ReelAnalyticsEvent.HALFWAY_WATCHED)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        List listE0 = CollectionsKt.E0(linkedHashMap.keySet());
        if (listE0.isEmpty()) {
            return;
        }
        dagger.a aVar = this.f55170h;
        if (aVar == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(kotlinx.coroutines.scheduling.d.f88225a.plus(kotlinx.coroutines.n.d())), null, null, new ImReelsViewModel$onCleared$1(this, listE0, eVar, null), 3);
    }
}
