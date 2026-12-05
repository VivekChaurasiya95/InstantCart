package in.swiggy.grouporder;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.grouporder.data.config.m0;
import in.swiggy.grouporder.data.config.u;
import in.swiggy.grouporder.states.InteractionType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final /* synthetic */ int w = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f84526a;
    public final in.swiggy.android.repositories.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IMroCartService f84527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f84528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f84529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f84530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f84531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f84532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.tejas.commons.oldapi.models.restaurant.e f84533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f84534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f84535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f84536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f84537m;
    public String n;
    public String o;
    public String p;
    public String q;
    public final q0 r;
    public String s;
    public String t;
    public final Lazy u;
    public String v;

    public m(dagger.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, IMroCartService iMroCartService, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.mvvm.services.k kVar, SharedPreferences sharedPreferences, a aVar3, dagger.a aVar4) {
        aVar.getClass();
        aVar2.getClass();
        iMroCartService.getClass();
        bVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        aVar3.getClass();
        aVar4.getClass();
        this.f84526a = aVar;
        this.b = aVar2;
        this.f84527c = iMroCartService;
        this.f84528d = bVar;
        this.f84529e = kVar;
        this.f84530f = sharedPreferences;
        this.f84531g = aVar3;
        this.f84532h = aVar4;
        this.f84534j = new ObservableBoolean(false);
        this.f84535k = new ObservableBoolean(false);
        this.f84536l = new ObservableBoolean(false);
        this.f84537m = new ObservableBoolean(false);
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = kotlinx.coroutines.flow.i.a(InteractionType.IDLE);
        this.u = LazyKt.lazy(new in.swiggy.android.swiggylytics.eventHandlers.a(this, 4));
    }

    public final boolean a(String str) {
        List list;
        in.swiggy.grouporder.data.config.c cVarA;
        u uVarE = e();
        int iA = (uVarE == null || (cVarA = uVarE.a()) == null) ? 5 : cVarA.a();
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.f84527c.getCartService(new MroCartContext(string, null, 2, null)).getCart();
        in.swiggy.android.repositories.cart.impl.c cVar = cart instanceof in.swiggy.android.repositories.cart.impl.c ? (in.swiggy.android.repositories.cart.impl.c) cart : null;
        if (cVar == null || (list = cVar.I0().mCartItems) == null) {
            list = EmptyList.f87280a;
        }
        return list.size() >= iA && !this.f84534j.b && com.facebook.appevents.j.O(((IFeatureFlags) this.f84526a.get()).getValue("enable_group_order_show_cart_nudge_half_card"), false) && ((in.swiggy.android.repositories.saveablecontexts.f) this.b).T() && k();
    }

    public final boolean b() {
        m0 m0VarC;
        int iS = com.facebook.appevents.j.S(-1, this.f84530f.getString("group_cart_menu_header_ftue", "0"));
        u uVarE = e();
        int iA = (uVarE == null || (m0VarC = uVarE.c()) == null) ? -1 : m0VarC.a();
        if (k()) {
            return (iA == -1 || iA > iS) && !this.f84534j.b && ((in.swiggy.android.repositories.saveablecontexts.f) this.b).T();
        }
        return false;
    }

    public final void c() {
        String str = this.t;
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            String string = this.f84530f.getString("active_group_cart_id", "");
            str = string != null ? string : "";
        }
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) this.b).t();
        n();
        m();
        this.f84531g.a();
        this.f84537m.f(false);
        if (str.length() <= 0) {
            this.r.k(InteractionType.DELETE);
        } else {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            n.w(n.a(kotlinx.coroutines.scheduling.d.f88225a), null, null, new GroupOrderingSessionHandler$endGroupOrderSession$1(this, str, strT, null), 3);
        }
    }

    public final Pair d() {
        SharedPreferences sharedPreferences = this.f84530f;
        String string = sharedPreferences.getString("active_group_cart_id", "");
        if (string == null) {
            string = "";
        }
        String string2 = sharedPreferences.getString("active_group_cart_restaurant_id", "");
        return new Pair(string, string2 != null ? string2 : "");
    }

    public final u e() {
        return (u) this.u.getF87262a();
    }

    public final String f() {
        String str = this.s;
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str != null || (str = this.f84531g.f84376e) != null) {
            return str;
        }
        String string = this.f84530f.getString("active_group_cart_restaurant_id", "");
        if (string == null || string.length() <= 0) {
            return null;
        }
        return string;
    }

    public final String g() {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO;
        String strF;
        String string = this.v;
        if (string == null || string.length() == 0) {
            string = null;
        }
        if (string == null) {
            String str = "";
            string = this.f84530f.getString("active_group_cart_restaurant_name", "");
            if (string == null || string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                try {
                    String strF2 = f();
                    if (strF2 != null) {
                        str = strF2;
                    }
                    if (str.length() <= 0 || (cart = this.f84527c.getCartService(new MroCartContext(str, null, 2, null)).getCart()) == null || (m0VarO = cart.o()) == null || (strF = m0VarO.f()) == null || strF.length() <= 0) {
                        return null;
                    }
                    return strF;
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        return string;
    }

    public final in.swiggy.grouporder.data.models.f h(List list) {
        list.getClass();
        String strO = com.bumptech.glide.e.o(this.f84528d);
        String str = strO == null ? "" : strO;
        String str2 = this.s;
        String str3 = str2 == null ? "" : str2;
        String str4 = this.t;
        String str5 = str4 == null ? "" : str4;
        boolean z = this.f84535k.b;
        in.swiggy.android.repositories.interfaces.a aVar = this.b;
        String strT = z ? ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t() : this.q;
        strT.getClass();
        String strT2 = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t();
        strT2.getClass();
        return new in.swiggy.grouporder.data.models.f(str3, str, str5, strT, strT2, list);
    }

    public final boolean i() {
        return com.facebook.appevents.j.O(((IFeatureFlags) this.f84526a.get()).getValue("group_order_critical_path_kill_switch"), false);
    }

    public final ObservableBoolean j() {
        return this.f84534j;
    }

    public final boolean k() {
        return com.facebook.appevents.j.O(((IFeatureFlags) this.f84526a.get()).getValue("should_show_group_order"), false);
    }

    public final void l(String str) {
        if (str == null || str.length() == 0) {
            str = null;
        }
        if (str == null) {
            str = this.v;
        }
        if (str == null || str.length() == 0) {
            return;
        }
        this.v = str;
        SharedPreferences.Editor editorEdit = this.f84530f.edit();
        editorEdit.putString("active_group_cart_restaurant_name", str);
        editorEdit.apply();
    }

    public final void m() {
        SharedPreferences.Editor editorEdit = this.f84530f.edit();
        editorEdit.putString("active_group_cart_id", "");
        editorEdit.putString("active_group_cart_restaurant_id", "");
        editorEdit.putString("active_group_cart_restaurant_name", "");
        editorEdit.apply();
        this.f84534j.f(false);
        this.f84535k.f(false);
        this.f84536l.f(false);
        this.n = null;
        this.o = "";
        this.p = "";
        this.t = "";
        this.s = "";
        this.v = null;
    }

    public final void n() {
        String strF = f();
        String string = strF != null ? StringsKt.u0(strF).toString() : null;
        if (string == null) {
            string = "";
        }
        this.f84527c.getCartService(new MroCartContext(string, null, 2, null)).wipe();
    }
}
