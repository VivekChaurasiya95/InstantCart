package in.swiggy.android.dobookinglist.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import dagger.b;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.perfmetrics.g;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.dls.componentkit.l;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {
    public p A;
    public in.swiggy.android.analytics.interfaces.a B;
    public in.swiggy.android.analytics.impl.a C;
    public BusinessLine D;
    public u1 E;
    public in.swiggy.android.repositories.interfaces.a F;
    public String G;
    public String H;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f45360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dobookinglist.usecases.a f45361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f45362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f45363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f45364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f45365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f45366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f45367k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f45368l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f45369m;
    public final ObservableInt n;
    public final HashMap o;
    public boolean p;
    public String q;
    public String r;
    public final LinkedHashMap s;
    public b t;
    public c u;
    public k v;
    public in.swiggy.android.doutils.viewmodels.a w;
    public in.swiggy.android.analytics.newrelic.b x;
    public d0 y;
    public b z;

    public a(String str, in.swiggy.android.dobookinglist.usecases.a aVar) {
        str.getClass();
        this.f45360d = str;
        this.f45361e = aVar;
        this.f45362f = new ObservableField("");
        this.f45363g = new ObservableField("");
        this.f45364h = new ObservableArrayList();
        this.f45365i = new ObservableBoolean(false);
        this.f45366j = new ObservableBoolean(false);
        this.f45367k = new ObservableBoolean(false);
        this.f45368l = new ObservableBoolean(false);
        this.f45369m = new ObservableInt(0);
        this.n = new ObservableInt(0);
        this.o = (HashMap) in.swiggy.android.widget_item_booking_card.providers.a.f79293a.getF87262a();
        this.q = "";
        this.r = "";
        this.s = new LinkedHashMap();
        this.D = BusinessLine.Dineout;
        this.G = "";
        new HashMap();
        this.H = "";
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        in.swiggy.android.analytics.gtm.b.d(this.f45360d);
        in.swiggy.android.analytics.interfaces.a aVar = this.B;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(9999, "DO-UpcomingBookings", "-", "-", this.G);
        cVarF.getClass();
        aVar.p(cVarF);
    }

    public final void R3() {
        in.swiggy.android.repositories.interfaces.a aVar = this.F;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        ((f) aVar).t().getClass();
        this.f45367k.f(true);
        this.f45366j.f(true);
        this.f45364h.clear();
        u1 u1Var = this.E;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.E = n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new BookingCardListViewModel$getBookingListData$$inlined$ioScope$1(null, this), 2);
    }

    public final LinkedHashMap S3() {
        return p0.i(new Pair("screen_name", "DO-UpcomingBookings"), new Pair("subPage", this.H), new Pair("source", this.G), new Pair("dealCategory", this.D.name()));
    }

    public final in.swiggy.android.doutils.viewmodels.a T3() {
        in.swiggy.android.doutils.viewmodels.a aVar = this.w;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dineoutErrorViewModel");
        throw null;
    }

    public final void U3(String str, LinkedHashMap linkedHashMap) {
        c cVar = this.u;
        if (cVar == null) {
            Intrinsics.l("mContextService");
            throw null;
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
            T3().o.f(in.swiggy.android.dodineoutwidgets.c.scene_table_error_edp);
            T3().f47373h.f(in.swiggy.android.foodcartcommons.services.c.N("#201D25", 0));
            ObservableField observableField = T3().f47375j;
            k kVar = this.v;
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            observableField.f(kVar.getString(in.swiggy.android.dodineoutwidgets.f.something_went_wrong));
            ObservableField observableField2 = T3().f47377l;
            k kVar2 = this.v;
            if (kVar2 == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            observableField2.f(kVar2.getString(in.swiggy.android.dodineoutwidgets.f.something_went_wrong_desc));
        } else {
            ObservableField observableField3 = T3().f47375j;
            k kVar3 = this.v;
            if (kVar3 == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            observableField3.f(kVar3.getString(l.dls_ck_connection_error_title));
            ObservableField observableField4 = T3().f47377l;
            k kVar4 = this.v;
            if (kVar4 == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            observableField4.f(kVar4.getString(l.dls_ck_network_not_available_message));
        }
        this.f45365i.f(true);
        this.f45367k.f(false);
        in.swiggy.android.analytics.newrelic.b bVar = this.x;
        if (bVar != null) {
            bVar.a(str, linkedHashMap);
        } else {
            Intrinsics.l("newrelicUtils");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f  */
    public final void V3() {
        boolean z;
        BusinessLine businessLine = this.D;
        if (businessLine != BusinessLine.Events) {
            z = false;
        } else {
            d0 d0Var = this.y;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (s.w(d0Var.e(businessLine, null, "DO-UpcomingBookings"))) {
                z = true;
            } else {
                z = false;
            }
        }
        this.f45368l.f(z);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.doutils.factories.a aVar = new in.swiggy.android.doutils.factories.a(T3(), new in.swiggy.android.dataencryption.c(this, 23), "DO-UpcomingBookings");
        b bVar = this.z;
        if (bVar == null) {
            Intrinsics.l("dineoutScenesErrorViewModelFactoryMembersInjector");
            throw null;
        }
        bVar.injectMembers(aVar);
        V3();
        String str = this.f45360d;
        str.getClass();
        in.swiggy.android.perfmetrics.b bVar2 = h.f62120a;
        h.b(new g("-", str));
        R3();
    }
}
