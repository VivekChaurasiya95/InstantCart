package in.swiggy.android.feature.logout;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import com.facebook.internal.x;
import com.newrelic.agent.android.NewRelic;
import defpackage.e;
import in.swiggy.android.commons.exceptions.SwiggyExpiredTokenException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.v1;
import in.swiggy.android.dataencryption.userdetails.g;
import in.swiggy.android.feature.bottombar.c;
import in.swiggy.android.ondevicellm.food.i;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.screenshotcapture.internal.recording.d;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import okhttp3.Cache;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static volatile u1 t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f49549a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f49550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f49551d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f49552e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ICartOperationsService f49553f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final javax.inject.a f49554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f49555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f49556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.feature.address.dormantNudges.a f49557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Application f49558k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a f49559l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.feature.ozone.a f49560m;
    public final dagger.a n;
    public final IFeatureFlags o;
    public final dagger.a p;
    public final dagger.a q;
    public final String r;
    public final Lazy s;

    public b(in.swiggy.android.repositories.interfaces.a aVar, SharedPreferences sharedPreferences, dagger.a aVar2, dagger.a aVar3, in.swiggy.android.analytics.impl.a aVar4, ICartOperationsService iCartOperationsService, v1 v1Var, dagger.a aVar5, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.feature.address.dormantNudges.a aVar6, Application application, in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a aVar7, in.swiggy.android.feature.ozone.a aVar8, dagger.a aVar9, IFeatureFlags iFeatureFlags, dagger.a aVar10, dagger.a aVar11) {
        aVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        iCartOperationsService.getClass();
        v1Var.getClass();
        aVar5.getClass();
        bVar.getClass();
        aVar6.getClass();
        application.getClass();
        aVar7.getClass();
        aVar8.getClass();
        aVar9.getClass();
        iFeatureFlags.getClass();
        aVar10.getClass();
        aVar11.getClass();
        this.f49549a = aVar;
        this.b = sharedPreferences;
        this.f49550c = aVar2;
        this.f49551d = aVar3;
        this.f49552e = aVar4;
        this.f49553f = iCartOperationsService;
        this.f49554g = v1Var;
        this.f49555h = aVar5;
        this.f49556i = bVar;
        this.f49557j = aVar6;
        this.f49558k = application;
        this.f49559l = aVar7;
        this.f49560m = aVar8;
        this.n = aVar9;
        this.o = iFeatureFlags;
        this.p = aVar10;
        this.q = aVar11;
        this.r = b.class.getSimpleName();
        this.s = LazyKt.lazy(new c(this, 5));
    }

    public final f0 a(Context context) {
        context.getClass();
        return new f0(new LogoutUseCase$logoutFlow$1(context, this, null));
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(Context context, ContinuationImpl continuationImpl) {
        LogoutUseCase$logoutInternal$1 logoutUseCase$logoutInternal$1;
        Object failure;
        Object failure2;
        Function0 function0;
        String name;
        Object next;
        String city;
        String name2;
        Function0 function1;
        String name3;
        Context context2 = context;
        if (continuationImpl instanceof LogoutUseCase$logoutInternal$1) {
            logoutUseCase$logoutInternal$1 = (LogoutUseCase$logoutInternal$1) continuationImpl;
            int i2 = logoutUseCase$logoutInternal$1.f49543e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                logoutUseCase$logoutInternal$1.f49543e = i2 - Integer.MIN_VALUE;
            } else {
                logoutUseCase$logoutInternal$1 = new LogoutUseCase$logoutInternal$1(this, continuationImpl);
            }
        } else {
            logoutUseCase$logoutInternal$1 = new LogoutUseCase$logoutInternal$1(this, continuationImpl);
        }
        Object obj = logoutUseCase$logoutInternal$1.f49541c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = logoutUseCase$logoutInternal$1.f49543e;
        if (i3 != 0) {
            if (i3 == 1) {
                Function0 function2 = logoutUseCase$logoutInternal$1.b;
                Context context3 = logoutUseCase$logoutInternal$1.f49540a;
                l.b(obj);
                function0 = function2;
                context2 = context3;
            } else {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function1 = logoutUseCase$logoutInternal$1.b;
                l.b(obj);
            }
            in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a.a();
            this.f49559l.b();
            if (function1 != null) {
                function1.invoke();
            }
            SharedPreferences.Editor editorEdit = this.b.edit();
            editorEdit.remove("android_in_app_upi_gst_hash");
            editorEdit.remove("in_app_upi_halfcard_frequency");
            editorEdit.apply();
            Object obj2 = this.f49550c.get();
            obj2.getClass();
            SharedPreferences.Editor editorEdit2 = ((SharedPreferences) obj2).edit();
            editorEdit2.remove("iau_half_card_count");
            editorEdit2.apply();
            try {
                ((Cache) this.f49551d.get()).flush();
            } catch (Throwable th) {
                if (b.class.isAnonymousClass()) {
                    name3 = b.class.getName();
                    if (name3.length() > 23) {
                        name3 = name3.substring(name3.length() - 23, name3.length());
                    }
                } else {
                    name3 = b.class.getSimpleName();
                    if (name3.length() > 23) {
                        name3 = name3.substring(0, 23);
                    }
                }
                w.l(name3, th);
            }
            in.swiggy.android.discovery.viewmodels.l.F();
            in.swiggy.android.widget.list.expandable.cta.di.a.M();
            return Unit.f87273a;
        }
        l.b(obj);
        in.swiggy.android.notificationkit.utils.e eVar = in.swiggy.android.notificationkit.utils.e.f60449a;
        in.swiggy.android.notificationkit.utils.e.a(context2);
        this.f49560m.a();
        androidx.compose.ui.unit.a.s(this.f49557j.f47631a, "dormant_address_nudge_timestamps");
        in.swiggy.android.analytics.impl.a aVar = this.f49552e;
        aVar.getClass();
        try {
            if (aVar.a().f29959f.b()) {
                aVar.a().getClass();
            }
        } catch (Throwable th2) {
            in.swiggy.android.analytics.impl.a.i(th2);
        }
        try {
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).getClass();
            ((in.swiggy.android.analytics.thirdparty.a) aVar.b()).z();
        } catch (Throwable th3) {
            in.swiggy.android.analytics.impl.a.i(th3);
        }
        a.f49548f = null;
        try {
            k kVar = Result.b;
            ((d) this.q.get()).f();
            failure = Unit.f87273a;
        } catch (Throwable th4) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th4);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            if (b.class.isAnonymousClass()) {
                name2 = b.class.getName();
                if (name2.length() > 23) {
                    name2 = name2.substring(name2.length() - 23, name2.length());
                }
            } else {
                name2 = b.class.getSimpleName();
                if (name2.length() > 23) {
                    name2 = name2.substring(0, 23);
                }
            }
            w.l(name2, thA);
        }
        in.swiggy.koordinates.compass.core.b bVar = this.f49556i;
        q qVar = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
        if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            List listP = ((f) this.f49549a).p();
            listP.getClass();
            Iterator it = listP.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Address) next).getId(), ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).a()));
            Address address = (Address) next;
            bVar.getClass();
            if (address != null) {
                Location locationY = address.Y();
                in.swiggy.koordinates.core.e eVar2 = new in.swiggy.koordinates.core.e(locationY.getLatitude(), locationY.getLongitude());
                String addressString = address.getAddressString();
                if (addressString == null) {
                    addressString = "";
                }
                String city2 = address.getCity();
                if (city2 == null) {
                    city2 = "Other";
                }
                if (address.getSubLocality() != null) {
                    city = address.getSubLocality();
                } else if (address.getArea() != null) {
                    city = address.getArea();
                } else {
                    city = address.getCity() != null ? address.getCity() : "";
                }
                ((in.swiggy.koordinates.compass.impl.c) bVar).h(eVar2, new in.swiggy.koordinates.compass.core.dataModels.k(city2, addressString, city2, city != null ? city : ""));
            } else {
                ((in.swiggy.koordinates.compass.impl.c) bVar).f(x.X(this.b).f84864a);
            }
        }
        ((f) this.f49549a).s0();
        try {
            k kVar3 = Result.b;
            failure2 = Boolean.valueOf(NewRelic.setUserId("0"));
        } catch (Throwable th5) {
            k kVar4 = Result.b;
            failure2 = new Result.Failure(th5);
        }
        Throwable thA2 = Result.a(failure2);
        if (thA2 != null) {
            if (b.class.isAnonymousClass()) {
                name = b.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = b.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, thA2);
        }
        ((g) this.n.get()).j(null);
        Lazy lazy = i.f61146c;
        in.swiggy.android.menupage.fragment.g.t().a();
        this.f49553f.clearAllFoodCartsForAllScopes();
        ((in.swiggy.android.repositories.cart.interfaces.c) this.f49554g.get()).b();
        ((in.swiggy.android.menupage.utils.cart.k) ((in.swiggy.android.repositories.cart.interfaces.f) this.f49555h.get())).b();
        SharedPreferences.Editor editorEdit3 = this.b.edit();
        editorEdit3.remove("last_placed_order");
        editorEdit3.remove("paytmSSOToken");
        editorEdit3.remove("paytmWalletBalance");
        editorEdit3.remove("paytmWalletNumber");
        editorEdit3.remove("paytmWalletStatus");
        editorEdit3.remove("paytmWalletAddMoneyAllowed");
        editorEdit3.remove("paytmPostPaidNumber");
        editorEdit3.remove("mobiKwikLinked");
        editorEdit3.remove("mobikwikBalance");
        editorEdit3.remove("mobikwikNumber");
        editorEdit3.remove("phonePeLinked");
        editorEdit3.remove("phonepeBalance");
        editorEdit3.remove("phonepeNumber");
        editorEdit3.remove("saved_corporate_ids");
        editorEdit3.remove("dm_taste_profile_cache");
        editorEdit3.remove("amazonPayLinked");
        editorEdit3.remove("amazonPayBalance");
        editorEdit3.remove("gps_off_location_attributes");
        editorEdit3.remove("bottom_bar_popup_last_shown_details");
        editorEdit3.remove("food_bl_pathways_lastSelectedDeeplink");
        editorEdit3.remove("food_bl_pathways_lastSelectedTabType");
        editorEdit3.remove("food_bl_pathways_lastSelectedTabValue");
        editorEdit3.remove("food_bl_pathways_lastSelectedTimestamp");
        editorEdit3.apply();
        ((in.swiggy.android.blpathways.b) this.p.get()).a();
        com.facebook.appevents.internal.e.P(this.b, "home_screen_force_refresh_flag", Boolean.TRUE);
        in.swiggy.android.utils.j jVar = in.swiggy.android.utils.j.f68037a;
        SharedPreferences sharedPreferences = this.b;
        logoutUseCase$logoutInternal$1.f49540a = context2;
        logoutUseCase$logoutInternal$1.b = null;
        logoutUseCase$logoutInternal$1.f49543e = 1;
        if (in.swiggy.android.utils.j.m(context2, sharedPreferences, logoutUseCase$logoutInternal$1) != coroutineSingletons) {
            function0 = null;
        }
        return coroutineSingletons;
        in.swiggy.android.utils.j jVar2 = in.swiggy.android.utils.j.f68037a;
        logoutUseCase$logoutInternal$1.f49540a = null;
        logoutUseCase$logoutInternal$1.b = function0;
        logoutUseCase$logoutInternal$1.f49543e = 2;
        if (in.swiggy.android.utils.j.g(context2, logoutUseCase$logoutInternal$1) != coroutineSingletons) {
            function1 = function0;
            in.swiggy.android.feature.chatbubble.v2.manager.b.f47904a.a();
            this.f49559l.b();
            if (function1 != null) {
                function1.invoke();
            }
            SharedPreferences.Editor editorEdit4 = this.b.edit();
            editorEdit4.remove("android_in_app_upi_gst_hash");
            editorEdit4.remove("in_app_upi_halfcard_frequency");
            editorEdit4.apply();
            Object obj3 = this.f49550c.get();
            obj3.getClass();
            SharedPreferences.Editor editorEdit5 = ((SharedPreferences) obj3).edit();
            editorEdit5.remove("iau_half_card_count");
            editorEdit5.apply();
            ((Cache) this.f49551d.get()).flush();
            in.swiggy.android.discovery.viewmodels.l.F();
            in.swiggy.android.widget.list.expandable.cta.di.a.M();
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }

    public final void c(Integer num, String str) throws SwiggyExpiredTokenException {
        SwiggyExpiredTokenException swiggyExpiredTokenException;
        str.getClass();
        if (num != null && num.intValue() == 999) {
            if (((f) this.f49549a).T()) {
                swiggyExpiredTokenException = new SwiggyExpiredTokenException("Session expiry from api : ".concat(str));
                if (((Boolean) this.s.getF87262a()).booleanValue()) {
                    androidx.concurrent.futures.q qVarC = n.c();
                    Application application = this.f49558k;
                    in.swiggy.android.feature.ozone.a aVar = this.f49560m;
                    application.getClass();
                    aVar.getClass();
                    u1 u1Var = t;
                    if (u1Var != null) {
                        p.c(u1Var);
                    }
                    application.getApplicationContext().getClass();
                    f0 f0VarA = a(this.f49558k);
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    u1 u1VarO = kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(kotlinx.coroutines.flow.i.n(f0VarA, kotlinx.coroutines.scheduling.d.f88225a), new LogoutUseCase$Companion$performLogout$nextJob$1(), 1), qVarC);
                    t = u1VarO;
                    u1VarO.E(new in.swiggy.android.dls.compose.filterchip.dropdown.a(3, u1VarO, aVar, application));
                }
                ((f) this.f49549a).U.onNext(str);
                try {
                    k kVar = Result.b;
                    ((Cache) this.f49551d.get()).flush();
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    new Result.Failure(th);
                }
            } else {
                swiggyExpiredTokenException = new SwiggyExpiredTokenException("Session already expired, api : ".concat(str));
            }
            w.l(this.r, swiggyExpiredTokenException);
            throw swiggyExpiredTokenException;
        }
    }
}
