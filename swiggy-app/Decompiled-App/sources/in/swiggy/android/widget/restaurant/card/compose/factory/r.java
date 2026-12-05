package in.swiggy.android.widget.restaurant.card.compose.factory;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.j0;
import in.swiggy.android.widget.compose.kit.s1;
import in.swiggy.android.widget.compose.kit.t1;
import in.swiggy.android.widget.restaurant.card.compose.RestaurantCardExtraActionType;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f76908a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f76911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2 f76912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f76913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f76914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.x f76915i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.concurrent.futures.q f76916j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f76917k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e0 f76918l;

    public r(RestaurantEntity restaurantEntity, AnalyticsData analyticsData, String str, int i2, e eVar, b2 b2Var, j0 j0Var, Function0 function0, in.swiggy.android.listingkit.interfaces.x xVar) {
        str.getClass();
        b2Var.getClass();
        j0Var.getClass();
        this.f76908a = restaurantEntity;
        this.b = analyticsData;
        this.f76909c = str;
        this.f76910d = i2;
        this.f76911e = eVar;
        this.f76912f = b2Var;
        this.f76913g = j0Var;
        this.f76914h = function0;
        this.f76915i = xVar;
        w1 w1VarD = kotlinx.coroutines.n.d();
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        this.f76916j = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
        q0 q0VarA = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.f76917k = q0VarA;
        this.f76918l = kotlinx.coroutines.flow.i.d(q0VarA);
    }

    public static final void a(r rVar) {
        in.swiggy.android.mvvm.services.k kVar = rVar.f76911e.f76867i;
        if (rVar.f76913g.c(true) && ((Boolean) rVar.f76914h.invoke()).booleanValue()) {
            int i2 = in.swiggy.android.widget.restaurant.card.compose.t.restaurant_unhide_message;
            String str = rVar.f76908a.getData().mName;
            if (str == null) {
                str = "";
            }
            String strD = kVar.d(i2, str);
            long j2 = ((in.swiggy.android.commons.utils.contextservice.b) rVar.f76911e.f76866h).H() ? 10000L : 4000L;
            String string = kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_hide_undo);
            RestaurantExplicitSignalHandler$removeUnhiddenCard$1 restaurantExplicitSignalHandler$removeUnhiddenCard$1 = new RestaurantExplicitSignalHandler$removeUnhiddenCard$1(0, rVar, r.class, "rehideRemovedCard", "rehideRemovedCard()V", 0);
            p pVar = new p(rVar, 0);
            t1 t1Var = new t1(strD, j2, string, restaurantExplicitSignalHandler$removeUnhiddenCard$1, pVar);
            in.swiggy.android.listingkit.interfaces.x xVar = rVar.f76915i;
            if (xVar != null) {
                xVar.l(strD, j2, string, restaurantExplicitSignalHandler$removeUnhiddenCard$1, pVar);
            } else {
                rVar.f76912f.f69854a.a(t1Var);
            }
        }
    }

    public static final void b(r rVar) {
        RestaurantEntity restaurantEntity = rVar.f76908a;
        String str = rVar.f76909c;
        int i2 = rVar.f76910d;
        e eVar = rVar.f76911e;
        b2 b2Var = rVar.f76912f;
        j0 j0Var = rVar.f76913g;
        Function0 function0 = rVar.f76914h;
        c cVar = new c(restaurantEntity, str, i2, eVar, b2Var, j0Var, rVar, function0);
        cVar.init();
        h0 h0Var = new h0(cVar.f76858m, new RestaurantExplicitSignalHandler$replaceWithHiddenCard$replacement$1(1, cVar, c.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), null, null, null, null, false, null, null, null, null, null, new RestaurantExplicitSignalHandler$replaceWithHiddenCard$replacement$2(0, cVar, c.class, "dispose", "dispose()V", 0), null, null, null, 61436);
        if (!rVar.f76913g.d(h0Var)) {
            h0Var.v.invoke();
            return;
        }
        if (((Boolean) function0.invoke()).booleanValue()) {
            SharedPreferences sharedPreferences = eVar.b;
            in.swiggy.android.mvvm.services.k kVar = eVar.f76867i;
            int i3 = sharedPreferences.getInt("FtuePopupShowCount", 0);
            if (i3 >= 1) {
                return;
            }
            sharedPreferences.edit().putInt("FtuePopupShowCount", i3 + 1).apply();
            in.swiggy.android.listingkit.interfaces.x xVar = rVar.f76915i;
            if (xVar != null) {
                xVar.k(rVar.f76910d, rVar.f76909c);
                return;
            }
            b2 b2Var2 = rVar.f76912f;
            String string = kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_hide_ftue_title);
            List listJ = a0.j(kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_hide_ftue_1), kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_hide_ftue_2), kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_hide_ftue_3));
            b2Var2.f69854a.a(new s1(rVar.f76910d, string, kVar.getString(in.swiggy.android.widget.restaurant.card.compose.t.restaurant_hide_ftue_got_it), rVar.f76909c, listJ));
        }
    }

    public static void d(r rVar, boolean z, Function0 function0, Function0 function1) {
        String requestId;
        rVar.getClass();
        RestaurantEntity restaurantEntity = rVar.f76908a;
        String str = restaurantEntity.getData().parentId;
        if (str == null) {
            str = "";
        }
        String str2 = restaurantEntity.getData().mId;
        str2.getClass();
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        rVar.c(function0, function1, new in.swiggy.android.tejas.feature.menu.explicitsignals.d(str, str2, z, new in.swiggy.android.tejas.feature.menu.explicitsignals.a(requestId, restaurantEntity.getWidgetId(), rVar.f76909c)), new in.swiggy.android.widget.page.section.navigator.compose.factory.a(17));
    }

    public final void c(Function0 function0, Function0 function1, in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar, Function1 function2) {
        q0 q0Var = this.f76917k;
        if (((Boolean) q0Var.getValue()).booleanValue()) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        q0Var.getClass();
        q0Var.l(null, bool);
        kotlinx.coroutines.n.w(this.f76916j, null, null, new RestaurantExplicitSignalHandler$execute$2(this, function0, dVar, function2, function1, null), 3);
    }

    public final void e(RestaurantCardExtraActionType restaurantCardExtraActionType) {
        r rVar;
        Function0 restaurantExplicitSignalHandler$handle$2;
        restaurantCardExtraActionType.getClass();
        Function0 function0 = this.f76914h;
        if (((Boolean) function0.invoke()).booleanValue()) {
            RestaurantCardExtraActionType restaurantCardExtraActionType2 = RestaurantCardExtraActionType.Hide;
            if (restaurantCardExtraActionType == restaurantCardExtraActionType2 || restaurantCardExtraActionType == RestaurantCardExtraActionType.Unhide) {
                e eVar = this.f76911e;
                if (!((in.swiggy.android.repositories.saveablecontexts.f) eVar.f76862d).T()) {
                    in.swiggy.android.listingkit.interfaces.x xVar = this.f76915i;
                    if (xVar != null) {
                        in.swiggy.android.listingkit.interfaces.k.v(xVar, "login", null, null, 6);
                        return;
                    } else {
                        this.f76912f.f69854a.a(new h1("login", null, null, null, null, null, null, function0, 126));
                        return;
                    }
                }
                if (((Boolean) this.f76917k.getValue()).booleanValue()) {
                    return;
                }
                boolean z = restaurantCardExtraActionType == restaurantCardExtraActionType2;
                in.swiggy.android.analytics.interfaces.a aVar = eVar.f76860a;
                RestaurantEntity restaurantEntity = this.f76908a;
                String str = restaurantEntity.getData().mId;
                String str2 = restaurantCardExtraActionType == restaurantCardExtraActionType2 ? "Hide" : "Unhide";
                AnalyticsData analyticsData = this.b;
                aVar.d(aVar.s(this.f76909c, "click-explicit-half-card", str, this.f76910d, str2, analyticsData != null ? analyticsData.getExtraData() : null));
                in.swiggy.android.analytics.interfaces.a aVar2 = eVar.f76860a;
                aVar2.a(aVar2.v(this.f76910d, this.f76909c, z ? "impression-hide-comm" : "impression-unhide-comm", restaurantEntity.getData().mId, analyticsData != null ? analyticsData.getExtraData() : null));
                if (z) {
                    rVar = this;
                    restaurantExplicitSignalHandler$handle$2 = new RestaurantExplicitSignalHandler$handle$1(0, rVar, r.class, "replaceWithHiddenCard", "replaceWithHiddenCard()V", 0);
                } else {
                    rVar = this;
                    restaurantExplicitSignalHandler$handle$2 = new RestaurantExplicitSignalHandler$handle$2(0, this, r.class, "removeUnhiddenCard", "removeUnhiddenCard()V", 0);
                }
                d(rVar, z, restaurantExplicitSignalHandler$handle$2, new androidx.compose.foundation.contextmenu.j(rVar, z, 16));
            }
        }
    }

    public final void f(boolean z) {
        if (((Boolean) this.f76914h.invoke()).booleanValue()) {
            e eVar = this.f76911e;
            in.swiggy.android.analytics.interfaces.a aVar = eVar.f76860a;
            AnalyticsData analyticsData = this.b;
            aVar.a(aVar.v(-1, this.f76909c, "impression-explicit-failure", "-", analyticsData != null ? analyticsData.getExtraData() : null));
            String string = eVar.f76867i.getString(z ? in.swiggy.android.widget.restaurant.card.compose.t.restaurant_hide_error : in.swiggy.android.widget.restaurant.card.compose.t.restaurant_unhide_error);
            long j2 = ((in.swiggy.android.commons.utils.contextservice.b) eVar.f76866h).H() ? 10000L : 4000L;
            t1 t1Var = new t1(string, j2, null, null, null);
            in.swiggy.android.listingkit.interfaces.x xVar = this.f76915i;
            if (xVar != null) {
                xVar.l(string, j2, null, null, null);
            } else {
                this.f76912f.f69854a.a(t1Var);
            }
        }
    }
}
