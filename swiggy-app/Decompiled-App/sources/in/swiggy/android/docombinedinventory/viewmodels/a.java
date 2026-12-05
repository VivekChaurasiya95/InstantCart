package in.swiggy.android.docombinedinventory.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dash.tracking.m;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.l;
import in.swiggy.android.doutils.viewmodels.b;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.swiggylynx.utils.f;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.g;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.BuyDealDateSlotWidget;
import in.swiggy.dls.do_component_kit.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ int e1 = 0;
    public String A;
    public final ObservableField A0;
    public boolean B;
    public boolean C;
    public final LinkedHashMap C0;
    public String D;
    public final e E;
    public String F;
    public int G;
    public final MutableLiveData H;
    public final ObservableBoolean I;
    public final ObservableBoolean J;
    public final b K;
    public final ObservableBoolean L;
    public final MutableLiveData M;
    public final ObservableField N;
    public final ObservableField O;
    public final ObservableField P;
    public final ObservableField Q;
    public final ObservableField R;
    public final ObservableField S;
    public final ObservableField T;
    public final ObservableInt U;
    public final ObservableBoolean V;
    public final ObservableArrayList W;
    public final ObservableField X;
    public u1 Y;
    public boolean Z;
    public final HashMap c0;
    public final m c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dobookinglist.usecases.a f45743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f45744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f45745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f45746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d0 f45747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f45748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SharedPreferences f45749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public IFeatureFlags f45750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f45751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.gson.c f45752m;
    public in.swiggy.android.discovery.services.b n;
    public in.swiggy.android.analytics.newrelic.b o;
    public dagger.b p;
    public final in.swiggy.dls.common_component_kit.util.a p0;
    public in.swiggy.android.logging.listing.a q;
    public in.swiggy.android.logging.listing.a r;
    public String s;
    public String t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    public a(in.swiggy.android.dobookinglist.usecases.a aVar, dagger.a aVar2) {
        aVar2.getClass();
        this.f45743d = aVar;
        this.f45744e = aVar2;
        this.s = "";
        this.t = "";
        this.u = "";
        this.v = "";
        this.w = "";
        this.x = "";
        this.y = "";
        this.z = "";
        this.A = "";
        this.D = "";
        this.E = new e(8);
        this.F = "";
        this.G = -1;
        this.H = new MutableLiveData();
        this.I = new ObservableBoolean(false);
        this.J = new ObservableBoolean(false);
        this.K = new b();
        this.L = new ObservableBoolean(false);
        Boolean bool = Boolean.FALSE;
        this.M = new MutableLiveData(bool);
        this.N = new ObservableField("");
        this.O = new ObservableField("");
        this.P = new ObservableField();
        this.Q = new ObservableField(bool);
        this.R = new ObservableField();
        this.S = new ObservableField();
        this.T = new ObservableField();
        this.U = new ObservableInt(this.G);
        this.V = new ObservableBoolean(true);
        this.W = new ObservableArrayList();
        this.X = new ObservableField();
        this.c0 = (HashMap) in.swiggy.android.docombinedinventory.providers.a.f45721a.getF87262a();
        this.p0 = new in.swiggy.dls.common_component_kit.util.a(25, 8);
        this.A0 = new ObservableField(0);
        Boolean bool2 = Boolean.TRUE;
        this.C0 = p0.i(new Pair("ci_ticket_detail_entity_missing", bool2), new Pair("ci_date_slot_entity_missing", bool2), new Pair("ci_offers_entity_missing", bool2), new Pair("ci_action_entity_missing", bool2), new Pair("ci_date_and_guest_entity_missing", bool2));
        this.c1 = new m(this, 2);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        in.swiggy.android.analytics.gtm.b.d(j());
        in.swiggy.android.analytics.interfaces.a aVar = this.f45748i;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        aVar.h(j());
        if (this.C) {
            l lVar = (l) this.X.b;
            if (lVar != null) {
                lVar.f45822i.f(false);
            }
            R3();
            return;
        }
        SharedPreferences sharedPreferences = this.f45749j;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        if (sharedPreferences.getBoolean("deals_screen_refresh_flag", false)) {
            R3();
            SharedPreferences sharedPreferences2 = this.f45749j;
            if (sharedPreferences2 != null) {
                sharedPreferences2.edit().putBoolean("deals_screen_refresh_flag", false).apply();
            } else {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
        }
    }

    public final void R3() {
        Long lS0;
        this.I.f(false);
        this.L.f(true);
        u1 u1Var = this.Y;
        if (u1Var != null) {
            p.c(u1Var);
        }
        if (f.y(this.z)) {
            U3().a("combined_inventory_incorrect_date", T3());
        }
        String str = this.z;
        String strValueOf = this.y;
        boolean z = this.A.length() > 0;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        str.getClass();
        strValueOf.getClass();
        if (!z && (lS0 = StringsKt.s0(10, str)) != null) {
            long jLongValue = lS0.longValue();
            if (jLongValue > jCurrentTimeMillis) {
                int i2 = ((int) ((jLongValue - jCurrentTimeMillis) / 86400)) + 3;
                Integer intOrNull = StringsKt.toIntOrNull(strValueOf);
                strValueOf = String.valueOf(Math.max(intOrNull != null ? intOrNull.intValue() : 5, i2));
            }
        }
        this.Y = n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new CombinedInventoryViewModel$fetchInventory$$inlined$ioScope$1(null, this, strValueOf), 2);
    }

    public final void S3(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar, boolean z) {
        this.B = z;
        u1 u1Var = this.Y;
        if (u1Var != null) {
            p.c(u1Var);
        }
        if (f.y(String.valueOf(aVar.f82516f))) {
            U3().a("combined_inventory_incorrect_date", T3());
        }
        this.Y = n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new CombinedInventoryViewModel$fetchSlotsInternal$$inlined$ioScope$1(null, this, aVar), 2);
    }

    public final LinkedHashMap T3() {
        return p0.i(new Pair("screen_name", "DO-DealSelection"), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.u), new Pair("subPage", this.x), new Pair("date", this.z));
    }

    public final in.swiggy.android.analytics.newrelic.b U3() {
        in.swiggy.android.analytics.newrelic.b bVar = this.o;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicUtils");
        throw null;
    }

    public final k V3() {
        k kVar = this.f45746g;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final dagger.a W3() {
        dagger.a aVar = this.f45751l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("viewModelFactory");
        throw null;
    }

    public final void X3(g gVar, LinkedHashMap linkedHashMap) {
        s sVarA;
        c cVar = this.f45745f;
        Unit unit = null;
        if (cVar == null) {
            Intrinsics.l("mContextService");
            throw null;
        }
        boolean zJ = ((in.swiggy.android.commons.utils.contextservice.b) cVar).J();
        ObservableField observableField = this.T;
        ObservableField observableField2 = this.S;
        b bVar = this.K;
        if (zJ) {
            bVar.R3();
            observableField2.f(V3().getString(in.swiggy.android.docombinedinventory.e.something_went_wrong));
            observableField.f(V3().getString(in.swiggy.android.docombinedinventory.e.something_went_wrong_desc));
        } else {
            d0 d0Var = this.f45747h;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            bVar.T3(d0Var.i(), new in.swiggy.android.dataencryption.c(this, 26));
            observableField2.f(V3().getString(j.dls_ck_connection_error_title));
            observableField.f(V3().getString(j.dls_ck_network_not_available_message));
        }
        this.J.f(true);
        this.I.f(false);
        this.C = false;
        this.D = "";
        if (gVar != null && (sVarA = gVar.a()) != null) {
            in.swiggy.android.logging.listing.a aVar = this.q;
            if (aVar != null) {
                aVar.b(false, sVarA, linkedHashMap);
                unit = Unit.f87273a;
            }
            if (unit != null) {
                return;
            }
        }
        U3().a("combined_inv_page_load_error", linkedHashMap);
    }

    public final void Y3(boolean z, in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar, g gVar) {
        s sVarA;
        Unit unit = null;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVarA = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a.a(aVar, null, 2047);
        aVarA.f82522l = true;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.h(aVarA, null);
        LinkedHashMap linkedHashMapT3 = T3();
        linkedHashMapT3.put("apiSuccess", Boolean.valueOf(z));
        if (gVar != null && (sVarA = gVar.a()) != null) {
            in.swiggy.android.logging.listing.a aVar3 = this.r;
            if (aVar3 != null) {
                aVar3.b(false, sVarA, linkedHashMapT3);
                unit = Unit.f87273a;
            }
            if (unit != null) {
                return;
            }
        }
        U3().a("combined_inv_fetch_slots_error", linkedHashMapT3);
    }

    public final void Z3(String str) {
        str.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.W) {
            if (obj instanceof in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f fVar = (in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f) CollectionsKt.firstOrNull(arrayList);
        if (fVar == null) {
            return;
        }
        if (fVar.n.isEmpty()) {
            fVar.M0();
        }
        List list = fVar.n;
        this.E.getClass();
        list.getClass();
        Long lS0 = StringsKt.s0(10, str);
        Integer num = null;
        if (lS0 != null) {
            long jLongValue = (lS0.longValue() + 19800) / 86400;
            Iterator it = list.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if ((((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) it.next()).f82516f + 19800) / 86400 == jLongValue) {
                    break;
                } else {
                    i2++;
                }
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            int iIntValue = num.intValue();
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) fVar.n.get(iIntValue);
            aVar.getClass();
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.h(aVar, num);
            BuyDealDateSlotWidget buyDealDateSlotWidget = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.p;
            if (buyDealDateSlotWidget != null) {
                buyDealDateSlotWidget.f82624e.w.post(new androidx.camera.camera2.internal.m(buyDealDateSlotWidget, iIntValue, 12));
            } else {
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.q = num;
            }
            if (aVar.f82518h.isEmpty()) {
                S3(aVar, false);
            } else if (this.A.length() > 0) {
                a4(this.A);
                this.A = "";
                S3(aVar, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    public final void a4(String str) {
        String strValueOf;
        Object next;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar;
        str.getClass();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
        if (aVar == null) {
            return;
        }
        this.E.getClass();
        if (str.length() == 0) {
            return;
        }
        Long lS0 = StringsKt.s0(10, str);
        if (lS0 != null) {
            long jLongValue = lS0.longValue();
            if (jLongValue > 9999999999L) {
                jLongValue /= 1000;
            }
            strValueOf = String.valueOf(jLongValue);
            if (strValueOf == null) {
                strValueOf = str;
            }
        } else {
            strValueOf = str;
        }
        for (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar : aVar.f82518h) {
            Iterator it = bVar.f82529h.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                cVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c) next;
                if (Intrinsics.e(cVar.f82533d, str)) {
                    break;
                }
            } while (!Intrinsics.e(cVar.f82533d, strValueOf));
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar2 = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c) next;
            if (cVar2 != null) {
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.l(bVar, false);
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.k(cVar2, null);
                return;
            }
        }
    }

    public final void b4() {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a = null;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b = null;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c = null;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82588e = null;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82587d = null;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82589f = null;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.q = null;
        Iterator it = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82594k.iterator();
        while (it.hasNext()) {
            ((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e) it.next()).i();
        }
        Iterator it2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82595l.iterator();
        while (it2.hasNext()) {
            ((d) it2.next()).J();
        }
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.g();
        ((in.swiggy.android.docart.persistance.a) ((in.swiggy.android.swiggylynx.plugin.dinersCart.g) this.f45744e.get())).a("TABLE_RESERVATION_CART");
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.logging.listing.a aVar = new in.swiggy.android.logging.listing.a();
        aVar.f55574a = "combined_inv_page_load_error";
        this.q = aVar;
        dagger.b bVar = this.p;
        if (bVar == null) {
            Intrinsics.l("errorLoggerMembersInjector");
            throw null;
        }
        bVar.injectMembers(aVar);
        in.swiggy.android.logging.listing.a aVar2 = new in.swiggy.android.logging.listing.a();
        aVar2.f55574a = "combined_inv_fetch_slots_error";
        this.r = aVar2;
        dagger.b bVar2 = this.p;
        if (bVar2 == null) {
            Intrinsics.l("errorLoggerMembersInjector");
            throw null;
        }
        bVar2.injectMembers(aVar2);
        in.swiggy.android.perfmetrics.b bVar3 = h.f62120a;
        h.b(new in.swiggy.android.perfmetrics.g("-", "DO-DealSelection"));
        b4();
        R3();
        d0 d0Var = this.f45747h;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        j();
        this.A0.f(Integer.valueOf(V3().t(in.swiggy.android.dls.f.canvasSecondary, d0Var.b())));
    }

    public final String j() {
        return (this.w.length() == 0 || this.v.length() == 0) ? "DO-DealSelection" : "DO-event-slotselection";
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        u1 u1Var = this.Y;
        if (u1Var != null) {
            p.c(u1Var);
        }
        super.onCleared();
    }
}
