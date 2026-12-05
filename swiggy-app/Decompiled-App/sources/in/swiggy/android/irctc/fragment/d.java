package in.swiggy.android.irctc.fragment;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.i1;
import androidx.recyclerview.widget.u;
import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.viewmodels.n;
import in.swiggy.android.feature.collection.k0;
import in.swiggy.android.feature.collection.navigation.t;
import in.swiggy.android.feature.landing.viewmodel.f;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.irctc.IrctcExitState;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.navigation.m1;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.feature.irctc.model.g;
import in.swiggy.android.widget.rxcards.viewmodels.l;
import in.swiggy.koordinates.core.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends k0 {
    public final SharedPreferences L7;
    public in.swiggy.android.tejas.feature.address.v2.usecase.d M7;
    public in.swiggy.android.tejas.feature.irctc.a N7;
    public ICartOperationsService O7;
    public dagger.a P7;
    public in.swiggy.android.irctc.header.b Q7;
    public final ObservableBoolean R7;
    public boolean S7;
    public final b T7;
    public final q0 U7;
    public final ObservableBoolean V7;
    public boolean W7;
    public final ObservableBoolean X7;
    public final ObservableBoolean Y7;
    public final ObservableField Z7;
    public final ObservableField a8;
    public final ObservableField b8;
    public String c8;
    public String d8;
    public String e8;
    public String f8;
    public String g8;
    public String h8;
    public u1 i8;
    public boolean j8;
    public String k8;
    public e l8;
    public in.swiggy.android.discovery.usecases.e m8;
    public final MutableLiveData n8;
    public final in.swiggy.android.logging.listing.a o8;
    public final String p8;
    public dagger.b q8;
    public dagger.a r8;
    public boolean s8;
    public final Lazy t8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r10v2, types: [in.swiggy.android.irctc.fragment.b] */
    public d(SharedPreferences sharedPreferences, com.google.android.play.core.integrity.d dVar, in.swiggy.android.swiggylocation.reverseGeocode.a aVar, in.swiggy.android.feature.address.dormantNudges.a aVar2, in.swiggy.android.nudgeFramework.d dVar2, k kVar, in.swiggy.android.commons.utils.a aVar3) {
        super(sharedPreferences, dVar, aVar, aVar2, dVar2, kVar, in.swiggy.android.discovery.models.a.f42009a, aVar3);
        sharedPreferences.getClass();
        aVar.getClass();
        aVar2.getClass();
        dVar2.getClass();
        kVar.getClass();
        aVar3.getClass();
        this.L7 = sharedPreferences;
        this.R7 = new ObservableBoolean(false);
        this.T7 = new in.swiggy.android.repositories.cart.interfaces.a() { // from class: in.swiggy.android.irctc.fragment.b
            @Override // in.swiggy.android.repositories.cart.interfaces.a
            public final void onCartChanged() {
                d dVar3 = this.f55288a;
                in.swiggy.android.feature.landing.viewmodel.k0 k0Var = dVar3.N3;
                if (k0Var != null) {
                    in.swiggy.android.repositories.cart.interfaces.cart.a aVarU6 = dVar3.u6();
                    k0Var.b0(!(aVarU6 != null && aVarU6.isEmpty()), false);
                }
            }
        };
        this.U7 = i.a(IrctcExitState.IDLE);
        this.V7 = new ObservableBoolean(false);
        this.X7 = new ObservableBoolean(false);
        this.Y7 = new ObservableBoolean(false);
        this.Z7 = new ObservableField("");
        this.a8 = new ObservableField("");
        this.b8 = new ObservableField();
        this.c8 = "";
        this.d8 = "";
        this.e8 = "";
        this.f8 = "";
        this.g8 = "";
        this.h8 = "";
        this.k8 = "";
        this.n8 = new MutableLiveData(p0.c());
        in.swiggy.android.logging.listing.a aVar4 = new in.swiggy.android.logging.listing.a();
        aVar4.f55574a = "collection_listing_error";
        this.o8 = aVar4;
        this.p8 = "irctc-page-proto";
        this.t8 = LazyKt.lazy(new c(this, 0));
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u
    public final void C5(Bundle bundle) {
        Bundle bundle2 = bundle == null ? this.f57508a : bundle;
        if (bundle2 != null) {
            String string = bundle2.getString("widgetId", "");
            if (string == null) {
                string = "";
            }
            this.e8 = string;
            String string2 = bundle2.getString("stationId", "");
            if (string2 == null) {
                string2 = "";
            }
            this.c8 = string2;
            if (string2.length() == 0) {
                String strE = f8().e();
                if (strE == null) {
                    strE = "";
                }
                this.c8 = strE;
            }
            String string3 = bundle2.getString("pnr", "");
            if (string3 == null) {
                string3 = "";
            }
            this.d8 = string3;
            if (string3.length() == 0) {
                String strC = f8().c();
                if (strC == null) {
                    strC = "";
                }
                this.d8 = strC;
            }
            String string4 = bundle2.getString("trainStartDate", "");
            if (string4 == null) {
                string4 = "";
            }
            this.f8 = string4;
            String string5 = bundle2.getString("sourceStationCode", "");
            if (string5 == null) {
                string5 = "";
            }
            this.g8 = string5;
            String string6 = bundle2.getString("trainNumber", "");
            if (string6 == null) {
                string6 = "";
            }
            this.h8 = string6;
            String string7 = bundle2.getString("trainName", "");
            this.k8 = string7 != null ? string7 : "";
            if (bundle != null) {
                ICartService iCartServiceL4 = L4();
                iCartServiceL4.getClass();
                try {
                    kotlin.k kVar = Result.b;
                    if (iCartServiceL4.getCart() == null) {
                        iCartServiceL4.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartServiceL4, new in.swiggy.android.feature.landing.service.a(iCartServiceL4, 2), 1));
                    } else {
                        iCartServiceL4.wipe();
                    }
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    new Result.Failure(th);
                }
                f8().m(new in.swiggy.android.tejas.feature.irctc.b(0));
                this.l8 = null;
                f8().l(null);
                f8().j(null);
                K7();
                f.A4(this, null, 3);
            }
        }
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u
    public final void D5() {
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        h.b(new in.swiggy.android.perfmetrics.f(6, "irctc", (LinkedHashMap) null));
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u
    public final void H4(ApiSource apiSource, String str) {
        String str2;
        apiSource.getClass();
        String strB = Q4().b(this.C0);
        String strC = Q4().c(this.C0);
        in.swiggy.android.clusterwidget.usecase.a aVarQ4 = Q4();
        boolean z = this.C0;
        String str3 = aVarQ4.f31295f;
        if (z) {
            aVarQ4.f31295f = null;
            str2 = str3;
        } else {
            str2 = null;
        }
        super.H4(apiSource, null);
        LinkedHashMap linkedHashMap = !this.V5.isEmpty() ? new LinkedHashMap() : this.Y5;
        String str4 = this.c8;
        String str5 = this.d8;
        in.swiggy.android.pagination.d dVar = this.c0;
        String str6 = dVar.f61615l;
        String str7 = this.W5;
        Map map = dVar.n;
        HashMap map2 = this.V5;
        HashMap mapA = in.swiggy.android.mxn.feature.filters.a.a(linkedHashMap);
        boolean z2 = p7() && !this.j3;
        String str8 = this.f8;
        String str9 = str8.length() == 0 ? null : str8;
        String str10 = this.g8;
        String str11 = str10.length() == 0 ? null : str10;
        String str12 = this.h8;
        String str13 = str12.length() == 0 ? null : str12;
        String str14 = this.k8;
        this.Q3 = new in.swiggy.android.tejas.feature.restaurant.model.e(str4, str5, str6, str7, map, mapA, map2, z2, this.G3, str9, str11, str13, str14.length() == 0 ? null : str14, strB, strC, str2);
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.listingkit.handlers.c
    public final void J1(RestaurantEntity restaurantEntity, Map map, e eVar, Map map2, l lVar) {
        restaurantEntity.getClass();
        eVar.getClass();
        this.c4.setValue(new in.swiggy.android.commons.utils.l(new m1(restaurantEntity, map, eVar, map2, lVar)));
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u
    public final i1 N5() {
        return new u(this, 19);
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        n nVarA;
        n nVarA2;
        super.P3();
        String str = this.e8;
        if (str != null && !StringsKt.T(str)) {
            in.swiggy.android.analytics.gtm.b.c(this.e8);
        }
        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = this.N3;
        if (k0Var != null) {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarU6 = u6();
            k0Var.b0(!(aVarU6 != null && aVarU6.isEmpty()), false);
        }
        if (this.V7.b) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : this.Z) {
                if (obj instanceof in.swiggy.android.irctc.header.b) {
                    arrayList.add(obj);
                }
            }
            in.swiggy.android.irctc.header.b bVar = (in.swiggy.android.irctc.header.b) CollectionsKt.firstOrNull(arrayList);
            this.Q7 = bVar;
            if (bVar != null && (nVarA2 = bVar.a()) != null) {
                dagger.b bVar2 = this.q8;
                if (bVar2 == null) {
                    Intrinsics.l("discoverySearchVmMembersInjector");
                    throw null;
                }
                bVar2.injectMembers(nVarA2);
            }
            in.swiggy.android.irctc.header.b bVar3 = this.Q7;
            if (bVar3 != null && (nVarA = bVar3.a()) != null) {
                nVarA.f4();
            }
            if (this.W7) {
                this.W7 = false;
                e8().f4();
            }
        }
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        super.Q0(listingCardEntity);
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.irctc.model.d) {
            this.U7.k(IrctcExitState.EXIT);
        }
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u
    public final void R5() {
    }

    @Override // in.swiggy.android.feature.collection.k0
    public final SharedPreferences V6() {
        return this.L7;
    }

    @Override // in.swiggy.android.feature.collection.k0
    public final boolean W6() {
        return false;
    }

    public final void d8(ApiSource apiSource) {
        apiSource.getClass();
        in.swiggy.android.viewmodelfactoryutils.error.e eVar = this.X;
        if (eVar != null) {
            in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar, new in.swiggy.android.tejas.commons.error.a(), new in.swiggy.android.logging.error.a(this.Y1, this.Z1), null, false, 12);
        }
        y4(apiSource);
    }

    public final n e8() {
        return (n) this.t8.getF87262a();
    }

    public final in.swiggy.android.tejas.feature.irctc.a f8() {
        in.swiggy.android.tejas.feature.irctc.a aVar = this.N7;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("irctcDataProvider");
        throw null;
    }

    public final void g8(ApiSource apiSource) {
        in.swiggy.android.irctc.header.b bVar;
        apiSource.getClass();
        ObservableBoolean observableBoolean = this.R7;
        if (observableBoolean.b && (bVar = this.Q7) != null) {
            ObservableBoolean observableBoolean2 = bVar.M;
            observableBoolean2.f(true);
            observableBoolean2.b();
            this.Y7.f(true);
            if (observableBoolean.b) {
                ArrayList arrayList = new ArrayList();
                ObservableArrayList observableArrayList = this.Z;
                for (Object obj : observableArrayList) {
                    if (obj instanceof in.swiggy.android.irctc.header.b) {
                        arrayList.add(obj);
                    }
                }
                in.swiggy.android.irctc.header.b bVar2 = (in.swiggy.android.irctc.header.b) CollectionsKt.firstOrNull(arrayList);
                if (bVar2 == null) {
                    bVar2 = this.Q7;
                }
                Iterator<T> it = observableArrayList.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.irctc.header.b) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    int i3 = i2 + 1;
                    if (i3 < observableArrayList.size()) {
                        j4.r(observableArrayList, i3);
                    }
                } else if (bVar2 != null) {
                    observableArrayList.add(0, bVar2);
                }
                observableArrayList.add(new in.swiggy.android.irctc.c());
            }
        }
        u1 u1Var = this.i8;
        if (u1Var != null) {
            u1Var.e(null);
        }
        in.swiggy.android.tejas.feature.address.v2.usecase.d dVar = this.M7;
        if (dVar == null) {
            Intrinsics.l("getAddressIrctcUseCase");
            throw null;
        }
        this.i8 = i.o(new kotlinx.coroutines.flow.n(new q(dVar.b(this.c8), new IrctcFragmentViewModel$makeGetAddressApiCall$1(this, apiSource, null), 3), new IrctcFragmentViewModel$makeGetAddressApiCall$2(3, null), 1), ViewModelKt.getViewModelScope(this));
    }

    public final void h8(ApiSource apiSource) {
        apiSource.getClass();
        e eVar = this.l8;
        if (eVar != null) {
            H4(apiSource, null);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new IrctcFragmentViewModel$makeIrctcLandingApi$lambda$0$$inlined$launch$1(null, this, eVar, apiSource), 2);
        }
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        SearchBarItem searchBarItem;
        super.init();
        this.Y1 = "irctc_food_screen";
        K1(false);
        L4().setOnCartChangedListener(this.T7);
        String value = m4().getValue("android_irctc_search_enable");
        if (value == null) {
            value = "true";
        }
        boolean zO = j.O(value, false);
        ObservableBoolean observableBoolean = this.V7;
        observableBoolean.f(zO);
        dagger.b bVar = this.q8;
        Float height = null;
        if (bVar == null) {
            Intrinsics.l("discoverySearchVmMembersInjector");
            throw null;
        }
        bVar.injectMembers(e8());
        if (observableBoolean.b) {
            n nVarE8 = e8();
            String str = this.Y1;
            nVarE8.getClass();
            str.getClass();
            nVarE8.E = str;
            e8().F.f(true);
            in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2 = this.C;
            if (bVar2 == null) {
                Intrinsics.l("pageSkeletonDataManager");
                throw null;
            }
            Pair pairL = ((in.swiggy.android.discovery.datamanager.c) bVar2).l();
            this.b8.f(pairL != null ? (SearchBarItem) pairL.f87263a : null);
            n nVarE9 = e8();
            if (pairL != null && (searchBarItem = (SearchBarItem) pairL.f87263a) != null) {
                height = searchBarItem.getHeight();
            }
            nVarE9.i4(height);
            e8().g4();
            observableBoolean.b();
        }
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.feature.landing.viewmodel.f
    public final in.swiggy.android.logging.listing.a l4() {
        return this.o8;
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u
    public final String m5() {
        return this.p8;
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        L4().removeOnCartChangedListener(this.T7);
        in.swiggy.android.irctc.header.b bVar = this.Q7;
        if (bVar != null) {
            Lazy lazy = bVar.U;
            if (lazy.isInitialized()) {
                ((n) lazy.getF87262a()).Y3().a();
            }
        }
        Lazy lazy2 = this.t8;
        if (lazy2.isInitialized()) {
            ((n) lazy2.getF87262a()).Y3().a();
        }
        super.onDestroy();
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u
    public final void r5(ListingCardEntity listingCardEntity) {
        super.r5(listingCardEntity);
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.irctc.model.d) {
            o6(new t(true));
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0120  */
    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u
    public final void t5(in.swiggy.android.tejas.feature.listing.l lVar, e eVar, ApiSource apiSource) throws JSONException {
        boolean z;
        in.swiggy.android.irctc.header.b bVar;
        Object next;
        List irctcMetaInfoDataList;
        in.swiggy.android.tejas.feature.irctc.model.e eVar2;
        eVar.getClass();
        apiSource.getClass();
        boolean z2 = this.C0;
        List listF = lVar.f();
        Lazy lazy = this.l7;
        in.swiggy.android.pageconfigs.d dVar = (in.swiggy.android.pageconfigs.d) lazy.getF87262a();
        String strH = lVar.h();
        dVar.getClass();
        if (strH == null) {
            strH = "null";
        }
        dVar.t = strH;
        if (listF != null) {
            List list = listF;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((HomeConfig) it.next()) instanceof in.swiggy.android.tejas.feature.home.model.primaryfilter.h) {
                        }
                    } else if (apiSource == ApiSource.PullToRefresh) {
                        ((in.swiggy.android.pageconfigs.d) lazy.getF87262a()).d();
                    }
                    ((in.swiggy.android.pageconfigs.d) lazy.getF87262a()).b(listF);
                }
            } else if (apiSource == ApiSource.PullToRefresh) {
                ((in.swiggy.android.pageconfigs.d) lazy.getF87262a()).d();
            } else {
                ((in.swiggy.android.pageconfigs.d) lazy.getF87262a()).b(listF);
            }
        } else if (apiSource == ApiSource.PullToRefresh) {
            ((in.swiggy.android.pageconfigs.d) lazy.getF87262a()).d();
        } else {
            ((in.swiggy.android.pageconfigs.d) lazy.getF87262a()).b(listF);
        }
        ((in.swiggy.android.pageconfigs.d) lazy.getF87262a()).e();
        super.t5(lVar, eVar, apiSource);
        r1 r1Var = new r1(11);
        ObservableArrayList observableArrayList = this.Z;
        f0.A(observableArrayList, r1Var);
        in.swiggy.android.irctc.header.b bVar2 = this.Q7;
        if (bVar2 != null) {
            ObservableBoolean observableBoolean = bVar2.M;
            observableBoolean.f(false);
            observableBoolean.b();
        }
        this.Y7.f(false);
        ArrayList<in.swiggy.android.irctc.header.b> arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof in.swiggy.android.irctc.header.b) {
                arrayList.add(obj);
            }
        }
        this.Q7 = (in.swiggy.android.irctc.header.b) CollectionsKt.firstOrNull(arrayList);
        if (arrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (((in.swiggy.android.irctc.header.b) it2.next()).F.b) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        ObservableBoolean observableBoolean2 = this.R7;
        observableBoolean2.f(z);
        in.swiggy.android.irctc.header.b bVar3 = this.Q7;
        ObservableField observableField = this.a8;
        ObservableField observableField2 = this.Z7;
        if (bVar3 != null) {
            in.swiggy.android.tejas.feature.irctc.model.c cVar = bVar3.o;
            ObservableBoolean observableBoolean3 = bVar3.F;
            if (observableBoolean3 == null || !observableBoolean3.b) {
                observableField2.f("");
                observableField.f("");
            } else {
                in.swiggy.android.tejas.feature.irctc.model.a address = cVar.getAddress();
                String title = address != null ? address.getTitle() : null;
                if (title == null) {
                    title = "";
                }
                observableField2.f(title);
                g irctcOrderMetainfo = cVar.getIrctcOrderMetainfo();
                String title2 = (irctcOrderMetainfo == null || (irctcMetaInfoDataList = irctcOrderMetainfo.getIrctcMetaInfoDataList()) == null || (eVar2 = (in.swiggy.android.tejas.feature.irctc.model.e) CollectionsKt.firstOrNull(irctcMetaInfoDataList)) == null) ? null : eVar2.getTitle();
                if (title2 == null) {
                    title2 = "";
                }
                observableField.f(title2);
            }
        } else {
            observableField2.f("");
            observableField.f("");
        }
        for (in.swiggy.android.irctc.header.b bVar4 : arrayList) {
            bVar4.getClass();
            MediatorLiveData mediatorLiveData = this.c4;
            mediatorLiveData.getClass();
            bVar4.f55301l = mediatorLiveData;
            bVar4.f55302m.f((in.swiggy.android.pageconfigs.d) lazy.getF87262a());
            bVar4.P = new IrctcFragmentViewModel$configureHeaderViewModels$2$1(1, this, d.class, "onStationSelected", "onStationSelected$app(Ljava/lang/String;)V", 0);
        }
        in.swiggy.android.tejas.feature.irctc.a aVarF8 = f8();
        String strD = lVar.d();
        dagger.a aVar = this.r8;
        if (aVar == null) {
            Intrinsics.l("userDetailsUseCase");
            throw null;
        }
        in.swiggy.android.tejas.feature.irctc.a.i(aVarF8, strD, ((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).f(), null, null, null, null, 1020);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : observableArrayList) {
            if (obj2 instanceof in.swiggy.android.irctc.header.b) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : observableArrayList) {
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj3;
            if ((aVar2 instanceof in.swiggy.android.pagination.viewmodels.e) || (aVar2 instanceof in.swiggy.android.pagination.viewmodels.f) || (aVar2 instanceof in.swiggy.android.pagination.viewmodels.g) || (aVar2 instanceof in.swiggy.android.pagination.viewmodels.b)) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : observableArrayList) {
            in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj4;
            if (!(aVar3 instanceof in.swiggy.android.irctc.header.b) && !arrayList3.contains(aVar3)) {
                arrayList4.add(obj4);
            }
        }
        if (observableBoolean2.b && z2 && (bVar = (in.swiggy.android.irctc.header.b) CollectionsKt.firstOrNull(arrayList2)) != null) {
            Iterator it3 = observableArrayList.iterator();
            int i2 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it3.next()) instanceof in.swiggy.android.irctc.header.b) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 != -1) {
                int i3 = i2 + 1;
                if (i3 < observableArrayList.size()) {
                    j4.r(observableArrayList, i3);
                }
                Iterator it4 = bVar.N.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!((in.swiggy.android.tejas.feature.irctc.model.h) next).getIsSelected());
                in.swiggy.android.tejas.feature.irctc.model.h hVar = (in.swiggy.android.tejas.feature.irctc.model.h) next;
                in.swiggy.android.tejas.feature.irctc.model.i serviceability = hVar != null ? hVar.getServiceability() : null;
                bVar.E.f((serviceability == null || serviceability.getIsServiceable()) && !arrayList4.isEmpty());
                if (serviceability == null || !(!serviceability.getIsServiceable())) {
                    if (!arrayList4.isEmpty()) {
                        observableArrayList.addAll(arrayList4);
                        observableArrayList.addAll(arrayList3);
                        return;
                    }
                    this.j8 = true;
                    in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
                    String str = this.Y1;
                    JSONObject jSONObjectPut = new JSONObject().put("error-title", "Oops! Something went wrong").put("error-description", "Please give it another try.");
                    String string = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
                    string.getClass();
                    b4().a(aVarB4.f(9999, str, "impression-fot-error", "food-api-failed", string));
                    String value = m4().getValue("irctc_food_error_image_url");
                    observableArrayList.add(new in.swiggy.android.irctc.a(value != null ? value : "https://instamart-media-assets.swiggy.com/food-on-train/coffe%20machine%20error@3x.png", new c(this, 1)));
                    return;
                }
                this.j8 = true;
                String title3 = serviceability.getTitle();
                if (title3 == null) {
                    title3 = "";
                }
                String str2 = StringsKt.K(title3, "order window", true) ? "order-window-not-open" : "unserviceable-station";
                String title4 = serviceability.getTitle();
                if (title4 == null) {
                    title4 = "";
                }
                String subtitle = serviceability.getSubtitle();
                if (subtitle == null) {
                    subtitle = "";
                }
                in.swiggy.android.analytics.interfaces.a aVarB5 = b4();
                String str3 = this.Y1;
                JSONObject jSONObjectPut2 = new JSONObject().put("error-title", title4).put("error-description", subtitle);
                String string2 = jSONObjectPut2 == null ? jSONObjectPut2.toString() : JSONObjectInstrumentation.toString(jSONObjectPut2);
                string2.getClass();
                b4().a(aVarB5.f(9999, str3, "impression-fot-error", str2, string2));
                String title5 = serviceability.getTitle();
                if (title5 == null) {
                    title5 = "";
                }
                String subtitle2 = serviceability.getSubtitle();
                String str4 = subtitle2 != null ? subtitle2 : "";
                String value2 = m4().getValue("irctc_food_error_image_url");
                observableArrayList.add(new in.swiggy.android.irctc.b(title5, str4, value2 != null ? value2 : "https://instamart-media-assets.swiggy.com/food-on-train/coffe%20machine%20error@3x.png"));
            }
        }
    }

    @Override // in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.feature.landing.viewmodel.f
    public final void v4(e eVar, ApiSource apiSource, String str) {
        eVar.getClass();
        apiSource.getClass();
        if (this.j8) {
            return;
        }
        if (this.l8 == null) {
            g8(apiSource);
        } else {
            h8(apiSource);
        }
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.listingkit.handlers.c
    public final void x0(String str, RequestMode requestMode) {
        requestMode.getClass();
        if (requestMode.equals(RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE)) {
            this.S7 = true;
            in.swiggy.android.vegmode.e.f68136e.set(true);
        }
        super.x0(str, requestMode);
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.f
    public final void x4(s sVar, ApiSource apiSource) {
        sVar.getClass();
        apiSource.getClass();
        in.swiggy.android.irctc.header.b bVar = this.Q7;
        if (bVar != null) {
            ObservableBoolean observableBoolean = bVar.M;
            observableBoolean.f(false);
            observableBoolean.b();
        }
        this.Y7.f(false);
        f0.A(this.Z, new r1(11));
        j6();
        super.x4(sVar, apiSource);
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.f
    public final void y4(ApiSource apiSource) {
        apiSource.getClass();
        in.swiggy.android.irctc.header.b bVar = this.Q7;
        if (bVar != null) {
            ObservableBoolean observableBoolean = bVar.M;
            observableBoolean.f(false);
            observableBoolean.b();
        }
        this.Y7.f(false);
        f0.A(this.Z, new r1(11));
        j6();
        super.y4(apiSource);
    }

    @Override // in.swiggy.android.feature.collection.k0, in.swiggy.android.feature.landing.viewmodel.u, in.swiggy.android.feature.landing.viewmodel.f
    public final void z4(ApiSource apiSource, String str) {
        apiSource.getClass();
        this.j8 = false;
        super.z4(apiSource, str);
    }

    @Override // in.swiggy.android.feature.collection.k0
    public final void Q7() {
    }
}
