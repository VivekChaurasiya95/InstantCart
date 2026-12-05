package in.swiggy.android.feature.bottombar.l1bottombar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.collection.d1;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleOwner;
import defpackage.w;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.bottombar.i;
import in.swiggy.android.bottombar.j;
import in.swiggy.android.bottombar.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.pageviewmodels.m;
import in.swiggy.android.discovery.services.y;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mndutils.enums.L1BottomBarState;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mndutils.interfaces.x;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IndexedValue;
import kotlin.collections.p0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f47791a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f47792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.discovery.services.a f47793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f47794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f47795f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.deeplink.interfaces.b f47796g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f47797h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f47798i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f47799j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.a f47800k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f47801l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d0 f47802m;
    public final BusinessLine n;
    public final AppType o;
    public final in.swiggy.android.apputils.d0 p;
    public final Lazy q;
    public List r;
    public String s;
    public final Lazy t;
    public final Lazy u;

    public e(in.swiggy.android.analytics.interfaces.a aVar, String str, y yVar, in.swiggy.android.discovery.services.a aVar2, String str2, b bVar, in.swiggy.android.deeplink.interfaces.b bVar2, boolean z, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5, in.swiggy.android.commons.utils.contextservice.c cVar, d0 d0Var, BusinessLine businessLine, AppType appType, in.swiggy.android.apputils.d0 d0Var2) {
        bVar.getClass();
        bVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        cVar.getClass();
        d0Var.getClass();
        businessLine.getClass();
        appType.getClass();
        this.f47791a = aVar;
        this.b = str;
        this.f47792c = yVar;
        this.f47793d = aVar2;
        this.f47794e = str2;
        this.f47795f = bVar;
        this.f47796g = bVar2;
        this.f47797h = z;
        this.f47798i = aVar3;
        this.f47799j = aVar4;
        this.f47800k = aVar5;
        this.f47801l = cVar;
        this.f47802m = d0Var;
        this.n = businessLine;
        this.o = appType;
        this.p = d0Var2;
        this.q = LazyKt.lazy(new c(this, 0));
        this.s = "";
        this.t = LazyKt.lazy(new c(this, 1));
        this.u = LazyKt.lazy(new c(this, 2));
    }

    public static final String a(e eVar, String str, String str2) {
        if (d.b[eVar.n.ordinal()] == 1) {
            return (str == null || StringsKt.T(str)) ? w.k("DO-", str2) : str;
        }
        return str2;
    }

    public final void b() {
        in.swiggy.android.mvvm.home.viewmodel.w wVarV1;
        ObservableBoolean observableBoolean;
        this.s = "";
        this.r = null;
        b bVar = this.f47795f;
        String str = bVar.f47787g;
        y yVar = this.f47792c;
        String str2 = this.b;
        if (str != null && !StringsKt.T(str) && !StringsKt.K(str, str2, false)) {
            yVar.u(str2, null);
        }
        yVar.a();
        bVar.f47788h.clear();
        bVar.f47787g = str2;
        x xVarD = yVar.d();
        if (xVarD != null) {
            xVarD.Y(L1BottomBarState.Deactivated, yVar.b());
        }
        t tVar = yVar.f42432a.C0;
        if (tVar != null) {
            AppCompatActivity appCompatActivity = ((o) tVar).f57674a;
            HomeActivity homeActivity = appCompatActivity instanceof HomeActivity ? (HomeActivity) appCompatActivity : null;
            if (homeActivity == null || (wVarV1 = homeActivity.v1()) == null || (observableBoolean = wVarV1.U3) == null) {
                return;
            }
            observableBoolean.f(false);
        }
    }

    public final j c() {
        List list = this.r;
        Object obj = null;
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            j jVar = (j) obj2;
            String str = jVar.r;
            if (str != null && str.length() != 0 && jVar.s == BottomBarType.TYPE_FLICKER) {
                obj = obj2;
                break;
            }
        }
        return (j) obj;
    }

    public final HashMap d(BottomBarType bottomBarType, Map map) {
        HashMap mapE = p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, this.s), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.L0_SOURCE, this.f47794e));
        if (bottomBarType == BottomBarType.TYPE_FLICKER && !map.isEmpty()) {
            mapE.putAll(map);
        }
        if (this.f47797h) {
            mapE.put("bl", "IM");
            mapE.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
            mapE.put("requestId", this.s);
        }
        return mapE;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x0195  */
    public final void e(List list, String str, BusinessLine businessLine) {
        AppType appType;
        e eVar;
        List list2;
        Object obj;
        in.swiggy.android.mvvm.home.services.j jVar;
        in.swiggy.android.mvvm.home.services.j jVar2;
        CTA cta;
        String link;
        List listB;
        AppType appType2;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        e eVar2;
        j jVarB;
        e eVar3 = this;
        BusinessLine businessLine2 = businessLine;
        str.getClass();
        businessLine2.getClass();
        eVar3.s = str;
        BusinessLine businessLine3 = BusinessLine.Dineout;
        in.swiggy.android.apputils.d0 d0Var = eVar3.p;
        boolean z4 = businessLine2 == businessLine3 && d0Var.i();
        boolean z5 = z4 && d0Var.h();
        j jVar3 = null;
        boolean zW = s.w(d0Var.e(businessLine2, null, null));
        ArrayList arrayList2 = new ArrayList();
        String str2 = "";
        AppType appType3 = eVar3.o;
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof in.swiggy.android.tejas.feature.home.transformers.d) {
                    arrayList3.add(obj2);
                }
            }
            in.swiggy.android.tejas.feature.home.transformers.d dVar = (in.swiggy.android.tejas.feature.home.transformers.d) CollectionsKt.firstOrNull(arrayList3);
            if (dVar == null || (listB = dVar.b()) == null) {
                appType = appType3;
                eVar = eVar3;
                list2 = EmptyList.f87280a;
            } else {
                ArrayList<BottomBarEntity> arrayList4 = new ArrayList();
                for (Object obj3 : listB) {
                    if (obj3 instanceof BottomBarEntity) {
                        arrayList4.add(obj3);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = arrayList5;
                for (BottomBarEntity bottomBarEntity : arrayList4) {
                    String link2 = bottomBarEntity.getData().getCta().getLink();
                    if (!com.bumptech.glide.d.Z(appType3)) {
                        if (link2 != null) {
                            link2 = ((in.swiggy.android.deeplinks.a) eVar3.f47796g).e(link2);
                        }
                        BottomBarInfo bottomBarInfoCopy$default = BottomBarInfo.copy$default(bottomBarEntity.getData(), null, null, null, null, null, null, null, CTA.copy$default(bottomBarEntity.getData().getCta(), link2, null, null, null, null, null, null, null, null, null, null, null, 4094, null), null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -129, 3, null);
                        arrayList2.add(bottomBarInfoCopy$default);
                        Lazy lazy = l.f30816a;
                        appType2 = appType3;
                        arrayList = arrayList6;
                        L1BottomBarUseCase$initL1BottomBarValidation$1$1 l1BottomBarUseCase$initL1BottomBarValidation$1$1 = new L1BottomBarUseCase$initL1BottomBarValidation$1$1(3, eVar3, e.class, "switchBottomBarTabOnTabClick", "switchBottomBarTabOnTabClick(Ljava/lang/String;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarInfo;)V", 0);
                        e eVar4 = eVar3;
                        Object obj4 = eVar4.f47798i.get();
                        obj4.getClass();
                        k kVar = (k) obj4;
                        Object obj5 = eVar4.f47799j.get();
                        obj5.getClass();
                        z = z4;
                        BusinessLine businessLine4 = businessLine2;
                        z2 = z5;
                        z3 = zW;
                        eVar2 = eVar4;
                        jVarB = l.b(bottomBarInfoCopy$default, businessLine4, l1BottomBarUseCase$initL1BottomBarValidation$1$1, kVar, (i) obj5, z, z3, z2, new c(eVar4, 3));
                    } else if (StringsKt.K(link2 == null ? "" : link2, "swiggy://home", false)) {
                        appType2 = appType3;
                        z = z4;
                        z2 = z5;
                        jVarB = jVar3;
                        z3 = zW;
                        arrayList = arrayList6;
                        eVar2 = eVar3;
                    } else {
                        if (link2 != null) {
                            link2 = ((in.swiggy.android.deeplinks.a) eVar3.f47796g).e(link2);
                        }
                        BottomBarInfo bottomBarInfoCopy$default2 = BottomBarInfo.copy$default(bottomBarEntity.getData(), null, null, null, null, null, null, null, CTA.copy$default(bottomBarEntity.getData().getCta(), link2, null, null, null, null, null, null, null, null, null, null, null, 4094, null), null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -129, 3, null);
                        arrayList2.add(bottomBarInfoCopy$default2);
                        Lazy lazy2 = l.f30816a;
                        appType2 = appType3;
                        arrayList = arrayList6;
                        L1BottomBarUseCase$initL1BottomBarValidation$1$1 l1BottomBarUseCase$initL1BottomBarValidation$1$2 = new L1BottomBarUseCase$initL1BottomBarValidation$1$1(3, eVar3, e.class, "switchBottomBarTabOnTabClick", "switchBottomBarTabOnTabClick(Ljava/lang/String;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarInfo;)V", 0);
                        e eVar5 = eVar3;
                        Object obj6 = eVar5.f47798i.get();
                        obj6.getClass();
                        k kVar2 = (k) obj6;
                        Object obj7 = eVar5.f47799j.get();
                        obj7.getClass();
                        z = z4;
                        BusinessLine businessLine5 = businessLine2;
                        z2 = z5;
                        z3 = zW;
                        eVar2 = eVar5;
                        jVarB = l.b(bottomBarInfoCopy$default2, businessLine5, l1BottomBarUseCase$initL1BottomBarValidation$1$2, kVar2, (i) obj7, z, z3, z2, new c(eVar5, 3));
                    }
                    if (jVarB != null) {
                        arrayList.add(jVarB);
                    }
                    z4 = z;
                    zW = z3;
                    eVar3 = eVar2;
                    arrayList6 = arrayList;
                    appType3 = appType2;
                    jVar3 = null;
                    z5 = z2;
                    businessLine2 = businessLine;
                }
                appType = appType3;
                eVar = eVar3;
                list2 = arrayList6;
            }
        } else {
            appType = appType3;
            eVar = eVar3;
            list2 = EmptyList.f87280a;
        }
        eVar.r = list2;
        b bVar = eVar.f47795f;
        ArrayList arrayList7 = bVar.f47788h;
        Lazy lazy3 = bVar.f47786f;
        int size = arrayList2.size();
        List listSubList = arrayList2;
        if (size > ((Number) lazy3.getF87262a()).intValue()) {
            listSubList = arrayList2.subList(0, ((Number) lazy3.getF87262a()).intValue());
        }
        arrayList7.clear();
        arrayList7.addAll(listSubList);
        List list3 = eVar.r;
        int size2 = list3 != null ? list3.size() : 0;
        int i2 = d.f47790a[appType.ordinal()];
        int i3 = 2;
        if (size2 < 2) {
            eVar.b();
            return;
        }
        Lazy lazy4 = eVar.q;
        if (size2 > ((Number) lazy4.getF87262a()).intValue()) {
            List list4 = eVar.r;
            eVar.r = list4 != null ? list4.subList(0, ((Number) lazy4.getF87262a()).intValue()) : null;
        }
        List list5 = eVar.r;
        Lazy lazy5 = eVar.t;
        if (list5 != null) {
            if (!((Boolean) lazy5.getF87262a()).booleanValue()) {
                ArrayList arrayList8 = new ArrayList();
                for (Object obj8 : list5) {
                    if (((j) obj8).s != BottomBarType.TYPE_FLICKER) {
                        arrayList8.add(obj8);
                    }
                }
                list5 = arrayList8;
            }
            in.swiggy.android.dochatbot.databinding.b bVar2 = new in.swiggy.android.dochatbot.databinding.b(eVar, i3);
            com.google.android.material.snackbar.e eVar6 = new com.google.android.material.snackbar.e(eVar, 19);
            String value = ((IFeatureFlags) eVar.f47800k.get()).getValue("enable_bottom_bar_scaling");
            if (value == null) {
                value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            in.swiggy.android.bottombar.e eVar7 = new in.swiggy.android.bottombar.e(list5, com.facebook.appevents.j.O(value, false), bVar2, eVar6);
            y yVar = eVar.f47792c;
            DiscoveryWrapperFragment discoveryWrapperFragment = yVar.f42432a;
            x xVarD = yVar.d();
            in.swiggy.android.bottombar.e eVarA0 = xVarD != null ? xVarD.A0(yVar.b()) : null;
            x xVarD2 = yVar.d();
            L1BottomBarState l1BottomBarStateD = xVarD2 != null ? xVarD2.D(yVar.b()) : null;
            b bVarC1 = discoveryWrapperFragment.C1();
            if (bVarC1 != null && (!eVar7.equals(eVarA0) || l1BottomBarStateD == L1BottomBarState.Deactivated)) {
                a aVarE1 = discoveryWrapperFragment.E1();
                String strB4 = ((m) discoveryWrapperFragment.u1()).b4();
                ArrayList arrayList9 = bVarC1.f47788h;
                Iterator it = CollectionsKt.L0(arrayList9).iterator();
                while (true) {
                    d1 d1Var = (d1) it;
                    if (!((Iterator) d1Var.f2116c).hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next = d1Var.next();
                    if (((BottomBarInfo) ((IndexedValue) next).b).getPreSelectedTab()) {
                        obj = next;
                        break;
                    }
                }
                IndexedValue indexedValue = (IndexedValue) obj;
                BottomBarInfo bottomBarInfo = (BottomBarInfo) CollectionsKt.W(indexedValue != null ? indexedValue.f87283a : bVarC1.d(strB4), arrayList9);
                if (bottomBarInfo != null && (cta = bottomBarInfo.getCta()) != null && (link = cta.getLink()) != null) {
                    str2 = link;
                }
                e eVar8 = (e) aVarE1;
                eVar8.getClass();
                int iD = eVar8.f47795f.d(str2);
                x xVarD3 = yVar.d();
                if (xVarD3 != null) {
                    xVarD3.O0(iD, yVar.b(), true);
                }
                t tVar = discoveryWrapperFragment.C0;
                if (tVar != null && (jVar2 = ((o) tVar).b) != null) {
                    String strB5 = ((m) discoveryWrapperFragment.u1()).b4();
                    in.swiggy.android.discovery.helpers.a aVarU4 = jVar2.f57658a.v1().U4();
                    aVarU4.getClass();
                    aVarU4.f41995f.put(in.swiggy.android.discovery.helpers.a.b(strB5), Boolean.TRUE);
                }
                x xVarD4 = yVar.d();
                if (xVarD4 != null) {
                    xVarD4.s0(eVar7, yVar.b(), new in.swiggy.android.compose.search.result.filters.v(bVarC1, yVar, str2, l1BottomBarStateD, aVarE1, 4));
                }
                t tVar2 = discoveryWrapperFragment.C0;
                if (tVar2 != null && (jVar = ((o) tVar2).b) != null) {
                    jVar.g();
                }
            }
        }
        if (((Boolean) lazy5.getF87262a()).booleanValue()) {
            ((in.swiggy.android.feature.botd.a) eVar.u.getF87262a()).a();
        }
    }

    public final void f(String str, Integer num, ArrayList arrayList) {
        t tVar;
        b bVar = this.f47795f;
        int iD = bVar.d(str);
        String str2 = bVar.f47787g;
        Integer numValueOf = str2 != null ? Integer.valueOf(bVar.d(str2)) : null;
        y yVar = this.f47792c;
        if (numValueOf != null && iD != numValueOf.intValue() && (tVar = yVar.f42432a.C0) != null) {
            ((o) tVar).a();
        }
        if (!bVar.a(str)) {
            if (num != null) {
                yVar.t(num.intValue());
            }
            this.f47793d.c(str, arrayList, null);
            yVar.f();
            return;
        }
        LifecycleOwner lifecycleOwnerC = yVar.c();
        if (num == null || iD != num.intValue()) {
            yVar.u(str, arrayList);
        } else if (lifecycleOwnerC instanceof in.swiggy.android.mndutils.interfaces.v) {
            ((in.swiggy.android.mndutils.interfaces.v) lifecycleOwnerC).n0(str);
        }
    }

    public final void g(String str, ArrayList arrayList) {
        str.getClass();
        b bVar = this.f47795f;
        String str2 = bVar.f47787g;
        f(str, str2 != null ? Integer.valueOf(bVar.d(str2)) : null, arrayList);
        this.f47792c.t(bVar.d(str));
    }
}
