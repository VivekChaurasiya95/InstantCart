package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import in.swiggy.android.widget.menu.header.compose.kit.MenuClosingTimerSeverity;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.d0 f34633a;
    public final in.swiggy.android.repositories.interfaces.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f34634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f34635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f34636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f34637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f34638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f34639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f34640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f34641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public kotlinx.coroutines.u1 f34642k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public kotlinx.coroutines.u1 f34643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x9 f34644m;
    public x9 n;
    public z9 o;
    public boolean p;
    public long q;
    public long r;
    public final LinkedHashSet s;
    public final LinkedHashSet t;
    public final LinkedHashSet u;
    public boolean v;
    public boolean w;

    public aa(kotlinx.coroutines.d0 d0Var, in.swiggy.android.repositories.interfaces.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, Function0 function0) {
        r1 r1Var = new r1(15);
        MenuClosingTimerController$2 menuClosingTimerController$2 = MenuClosingTimerController$2.b;
        d0Var.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f34633a = d0Var;
        this.b = bVar;
        this.f34634c = sharedPreferences;
        this.f34635d = kVar;
        this.f34636e = aVar;
        this.f34637f = function0;
        this.f34638g = r1Var;
        this.f34639h = menuClosingTimerController$2;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.menu.header.compose.kit.a(null, null, null, null, 0L, 0L, false, 1023));
        this.f34640i = q0VarA;
        this.f34641j = kotlinx.coroutines.flow.i.d(q0VarA);
        this.s = new LinkedHashSet();
        this.t = new LinkedHashSet();
        this.u = new LinkedHashSet();
    }

    public static String g(long j2) {
        StringBuilder sb;
        String str;
        if (j2 == 1) {
            sb = new StringBuilder();
            sb.append(j2);
            str = " min";
        } else {
            sb = new StringBuilder();
            sb.append(j2);
            str = " mins";
        }
        sb.append(str);
        return sb.toString();
    }

    public final void a(x9 x9Var) {
        kotlinx.coroutines.u1 u1Var = this.f34642k;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.u1 u1Var2 = this.f34643l;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.f34642k = null;
        this.f34643l = null;
        this.f34644m = x9Var;
        this.v = false;
        this.w = false;
        kotlinx.coroutines.flow.q0 q0Var = this.f34640i;
        if (x9Var == null) {
            in.swiggy.android.widget.menu.header.compose.kit.a aVar = new in.swiggy.android.widget.menu.header.compose.kit.a(null, null, null, null, 0L, 0L, false, 1023);
            q0Var.getClass();
            q0Var.l(null, aVar);
            return;
        }
        h(x9Var);
        if (x9Var.f35891l != null || this.s.add(x9Var.f35881a)) {
            String strJ = androidx.camera.camera2.internal.l.j((int) (x9Var.f35883d - (((((Number) x9Var.f35890k.invoke()).longValue() - x9Var.f35885f) / 1000) + x9Var.f35884e)), "{\"outlet_closes_in_seconds\":", "}");
            String str = x9Var.b;
            Map mapG = kotlin.collections.p0.g(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, x9Var.f35882c), new Pair("type", x9Var.f35889j));
            in.swiggy.android.analytics.interfaces.a aVar2 = this.f34636e;
            aVar2.a(aVar2.s("menu", "impression-restaurant-closing-timer", str, 9999, strJ, mapG));
        }
        if (this.p && ((in.swiggy.android.widget.menu.header.compose.kit.a) q0Var.getValue()).b) {
            f();
        }
    }

    public final void b() {
        x9 x9Var = this.f34644m;
        if ((x9Var != null ? x9Var.f35891l : null) != null || this.w) {
            a(this.n);
        }
    }

    public final int c() {
        String strB = ((in.swiggy.android.repositories.saveablecontexts.h) this.b).b("Serviceability_timer_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        int iS = 10;
        if (!StringsKt.T(strB) && !strB.equals(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            iS = com.facebook.appevents.j.S(10, strB);
        }
        return iS * 60;
    }

    public final in.swiggy.android.widget.menu.header.compose.kit.a d() {
        z9 z9Var = this.o;
        if (z9Var == null) {
            return new in.swiggy.android.widget.menu.header.compose.kit.a(null, null, null, null, 0L, 0L, false, 1023);
        }
        long jLongValue = z9Var.f35989c - (((((Number) z9Var.f35998l.invoke()).longValue() - z9Var.f35992f) / 1000) + z9Var.f35991e);
        if (1 > jLongValue || jLongValue > c()) {
            return new in.swiggy.android.widget.menu.header.compose.kit.a(null, null, null, null, 0L, 0L, false, 1023);
        }
        boolean z = z9Var.f35996j;
        long j2 = ((jLongValue % 3600) / 60) + 1;
        in.swiggy.android.mvvm.services.k kVar = this.f34635d;
        return new in.swiggy.android.widget.menu.header.compose.kit.a(z ? kVar.d(in.swiggy.android.compose.menu.c.menu_header_closing_timer_irctc, g(j2)) : kVar.d(in.swiggy.android.compose.menu.c.menu_header_closing_timer, g(j2)), null, null, null, 0L, 0L, z9Var.f35997k, 762);
    }

    public final void e(x9 x9Var) {
        String str = x9Var.b;
        Map mapQ = androidx.compose.ui.unit.a.q("type", x9Var.f35889j);
        in.swiggy.android.analytics.interfaces.a aVar = this.f34636e;
        aVar.a(aVar.s("menu", "impression-restaurant-closing-timer-expired", str, 9999, "-", mapQ));
    }

    public final void f() {
        kotlinx.coroutines.u1 u1Var = this.f34642k;
        if (u1Var == null || !u1Var.a()) {
            this.f34642k = kotlinx.coroutines.n.w(this.f34633a, null, null, new MenuClosingTimerController$startTicker$1(this, null), 3);
        }
    }

    public final void h(x9 x9Var) {
        long j2 = x9Var.f35883d;
        boolean z = x9Var.f35887h;
        String str = x9Var.f35881a;
        long jLongValue = j2 - (((((Number) x9Var.f35890k.invoke()).longValue() - x9Var.f35885f) / 1000) + x9Var.f35884e);
        y9 y9Var = x9Var.f35891l;
        in.swiggy.android.mvvm.services.k kVar = this.f34635d;
        kotlinx.coroutines.flow.q0 q0Var = this.f34640i;
        if (jLongValue <= 0) {
            LinkedHashSet linkedHashSet = this.t;
            if (y9Var == null) {
                kotlinx.coroutines.u1 u1Var = this.f34642k;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.f34642k = null;
                this.f34644m = null;
                this.n = null;
                this.v = true;
                in.swiggy.android.widget.menu.header.compose.kit.a aVar = new in.swiggy.android.widget.menu.header.compose.kit.a(kVar.getString(in.swiggy.android.compose.menu.c.timer_end_time_message), null, null, MenuClosingTimerSeverity.Error, this.q, this.r, x9Var.f35888i, 538);
                q0Var.getClass();
                q0Var.l(null, aVar);
                if (linkedHashSet.add(str)) {
                    e(x9Var);
                    ((MenuComposeViewModel$closingTimerController$1) this.f34637f).invoke();
                    return;
                }
                return;
            }
            List list = y9Var.b;
            if (this.w) {
                return;
            }
            kotlinx.coroutines.u1 u1Var2 = this.f34642k;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.f34642k = null;
            this.w = true;
            in.swiggy.android.widget.menu.header.compose.kit.a aVarD = d();
            boolean z2 = !list.isEmpty();
            String str2 = (String) CollectionsKt.firstOrNull(list);
            in.swiggy.android.widget.menu.header.compose.kit.a aVarA = in.swiggy.android.widget.menu.header.compose.kit.a.a(aVarD, z2, str2 != null ? str2 : "", "0m 0s", null, 0L, 0L, new in.swiggy.android.widget.menu.header.compose.kit.o1(list, y9Var.f35936c, y9Var.f35938e, y9Var.f35939f), 485);
            q0Var.getClass();
            q0Var.l(null, aVarA);
            if (linkedHashSet.add(str)) {
                e(x9Var);
                ((MenuMatchHourCoordinator$showMatchHour$1) y9Var.f35940g).invoke();
            }
            this.f34643l = kotlinx.coroutines.n.w(this.f34633a, null, null, new MenuClosingTimerController$expireMatchHour$1(y9Var, this, null), 3);
            return;
        }
        long j3 = x9Var.f35886g;
        Function0 function0 = this.f34639h;
        LinkedHashSet linkedHashSet2 = this.u;
        if (y9Var != null) {
            long j4 = j3 * 60;
            MenuClosingTimerSeverity menuClosingTimerSeverity = jLongValue <= j4 ? MenuClosingTimerSeverity.Error : MenuClosingTimerSeverity.Warning;
            if (jLongValue == j4 && linkedHashSet2.add(str)) {
                this.q++;
                this.r = ((Number) function0.invoke()).longValue();
            }
            long j5 = (jLongValue % 3600) / 60;
            long j6 = jLongValue % 60;
            in.swiggy.android.widget.menu.header.compose.kit.a aVarD2 = d();
            String str3 = (String) CollectionsKt.firstOrNull(y9Var.f35935a);
            in.swiggy.android.widget.menu.header.compose.kit.a aVarA2 = in.swiggy.android.widget.menu.header.compose.kit.a.a(aVarD2, true, str3 == null ? "" : str3, j5 + "m " + j6 + "s", menuClosingTimerSeverity, this.q, this.r, new in.swiggy.android.widget.menu.header.compose.kit.o1(y9Var.f35935a, y9Var.f35936c, y9Var.f35938e, y9Var.f35939f), 261);
            q0Var.getClass();
            q0Var.l(null, aVarA2);
            return;
        }
        long j7 = j3 * 60;
        MenuClosingTimerSeverity menuClosingTimerSeverity2 = ((in.swiggy.android.widget.menu.header.compose.kit.a) q0Var.getValue()).f75480f;
        MenuClosingTimerSeverity menuClosingTimerSeverity3 = jLongValue <= j7 ? MenuClosingTimerSeverity.Error : MenuClosingTimerSeverity.Warning;
        boolean z3 = menuClosingTimerSeverity2 == MenuClosingTimerSeverity.Warning && menuClosingTimerSeverity3 == MenuClosingTimerSeverity.Error && ((in.swiggy.android.widget.menu.header.compose.kit.a) q0Var.getValue()).b;
        boolean z4 = !((in.swiggy.android.widget.menu.header.compose.kit.a) q0Var.getValue()).b && jLongValue == j7;
        if ((z3 || z4) && linkedHashSet2.add(str)) {
            this.q++;
            this.r = ((Number) function0.invoke()).longValue();
        }
        long j8 = (jLongValue % 3600) / 60;
        long j9 = jLongValue % 60;
        long j10 = j8 + 1;
        in.swiggy.android.widget.menu.header.compose.kit.a aVar2 = new in.swiggy.android.widget.menu.header.compose.kit.a(z ? kVar.d(in.swiggy.android.compose.menu.c.menu_header_closing_timer_irctc, g(j10)) : kVar.d(in.swiggy.android.compose.menu.c.menu_header_closing_timer, g(j10)), z ? kVar.getString(in.swiggy.android.compose.menu.c.menu_fragment_closing_timer_irctc) : kVar.getString(in.swiggy.android.compose.menu.c.menu_fragment_closing_timer), j8 + "m " + j9 + "s", menuClosingTimerSeverity3, this.q, this.r, x9Var.f35888i, 512);
        q0Var.getClass();
        q0Var.l(null, aVar2);
    }
}
