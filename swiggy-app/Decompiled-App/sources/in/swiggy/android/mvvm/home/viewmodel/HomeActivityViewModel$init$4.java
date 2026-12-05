package in.swiggy.android.mvvm.home.viewmodel;

import androidx.activity.f0;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigValue;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$init$4", f = "HomeActivityViewModel.kt", l = {1399, 1415, 1418, 1421}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$init$4 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57747a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$init$4$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$init$4$1", f = "HomeActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w f57748a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(w wVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f57748a = wVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f57748a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            this.f57748a.w4.invoke();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$init$4(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$init$4(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$init$4) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:103:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:108:0x0316  */
    /* JADX WARN: Code duplicated, block: B:110:0x031c  */
    /* JADX WARN: Code duplicated, block: B:74:0x027b A[Catch: NumberFormatException -> 0x0280, TryCatch #0 {NumberFormatException -> 0x0280, blocks: (B:72:0x026d, B:74:0x027b, B:78:0x0284, B:81:0x028d), top: B:118:0x026d }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0282  */
    /* JADX WARN: Code duplicated, block: B:80:0x028c  */
    /* JADX WARN: Code duplicated, block: B:81:0x028d A[Catch: NumberFormatException -> 0x0280, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x0280, blocks: (B:72:0x026d, B:74:0x027b, B:78:0x0284, B:81:0x028d), top: B:118:0x026d }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0299  */
    /* JADX WARN: Code duplicated, block: B:89:0x02b4 A[Catch: all -> 0x02bc, TRY_LEAVE, TryCatch #1 {all -> 0x02bc, blocks: (B:87:0x02a8, B:89:0x02b4), top: B:120:0x02a8 }] */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0310, code lost:
    
        if (kotlinx.coroutines.n.D(r0, r4, r17) == r3) goto L105;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Map<String, FirebaseRemoteConfigValue> linkedHashMap;
        Object objD;
        Task<Boolean> taskFetchAndActivate;
        long jCurrentTimeMillis;
        long j2;
        dagger.a aVar;
        in.swiggy.android.analytics.impl.a aVar2;
        HashMap mapH;
        String string;
        long j3;
        dagger.a aVar3;
        w wVar = this.b;
        io.reactivex.disposables.a aVar4 = wVar.V3;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57747a;
        int i3 = 4;
        int i4 = 3;
        int i5 = 2;
        int i6 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            dagger.a aVar5 = wVar.O4;
            if (aVar5 == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            ((in.swiggy.android.analytics.impl.a) aVar5.get()).k("swiggy_app_launch", null);
            in.swiggy.android.commons.utils.contextservice.c cVarD4 = wVar.D4();
            this.f57747a = 1;
            if (((in.swiggy.android.commons.utils.contextservice.b) cVarD4).n(this) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 == 2) {
                kotlin.l.b(obj);
                jCurrentTimeMillis = System.currentTimeMillis();
                j2 = wVar.Z4().getLong("item_added_to_cart", jCurrentTimeMillis);
                try {
                    string = wVar.Z4().getString("android_view_cart_expiry", "7200000");
                    if (string != null) {
                        j3 = Long.parseLong(string);
                    } else {
                        j3 = 0;
                    }
                    wVar.G4();
                    if (jCurrentTimeMillis - j2 >= j3) {
                        wVar.C4 = true;
                    }
                } catch (NumberFormatException e2) {
                    in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e2);
                }
                aVar = wVar.O4;
                if (aVar != null) {
                    Intrinsics.l("mSwiggyEventLogger");
                    throw null;
                }
                aVar2 = (in.swiggy.android.analytics.impl.a) aVar.get();
                mapH = wVar.f57861g.h();
                aVar2.getClass();
                try {
                    if (aVar2.a().f29959f.b()) {
                        aVar2.a().b(mapH);
                    }
                } catch (Throwable th) {
                    in.swiggy.android.analytics.impl.a.i(th);
                }
                this.f57747a = 3;
                if (((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).T() && !in.swiggy.android.mxn.utils.b.c()) {
                    in.swiggy.android.mxn.utils.b.d(wVar.D4(), wVar.k5());
                }
                if (Unit.f87273a != obj2) {
                    wVar.Z4().edit().putString("splash_config_map", null).apply();
                    aVar3 = wVar.o2;
                    if (aVar3 == null) {
                        Intrinsics.l("appIconController");
                        throw null;
                    }
                    ((in.swiggy.android.feature.dynamicAppIcon.d) aVar3.get()).v();
                    kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(wVar, null);
                    this.f57747a = 4;
                }
                return obj2;
            }
            if (i2 == 3) {
                kotlin.l.b(obj);
                wVar.Z4().edit().putString("splash_config_map", null).apply();
                aVar3 = wVar.o2;
                if (aVar3 == null) {
                    Intrinsics.l("appIconController");
                    throw null;
                }
                ((in.swiggy.android.feature.dynamicAppIcon.d) aVar3.get()).v();
                kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
                AnonymousClass1 anonymousClass2 = new AnonymousClass1(wVar, null);
                this.f57747a = 4;
            } else {
                if (i2 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        }
        return Unit.f87273a;
        in.swiggy.android.commonsui.glide.b.x = wVar.Z4().getString("cached_current_allotment", "");
        in.swiggy.android.mvvm.viewmodels.a0 a0VarI5 = wVar.i5();
        a0VarI5.getClass();
        aVar4.getClass();
        int i7 = 0;
        aVar4.b(a0VarI5.a().k(new in.swiggy.android.mvvm.viewmodels.y(new in.swiggy.android.mvvm.viewmodels.z(a0VarI5, i7), i6)));
        aVar4.b(a0VarI5.d().k(new in.swiggy.android.mvvm.viewmodels.y(new in.swiggy.android.mvvm.viewmodels.z(a0VarI5, i6), i5)));
        aVar4.b(a0VarI5.c().k(new in.swiggy.android.mvvm.viewmodels.y(new in.swiggy.android.mvvm.viewmodels.z(a0VarI5, i5), i7)));
        in.swiggy.android.launchApi.consumers.b bVar = (in.swiggy.android.launchApi.consumers.b) wVar.M4().get();
        Object obj3 = wVar.f57866l.get();
        obj3.getClass();
        in.swiggy.android.overlays.groupOrderCrouton.store.d dVar3 = (in.swiggy.android.overlays.groupOrderCrouton.store.d) obj3;
        e eVar = wVar.x4;
        dagger.a aVar6 = wVar.S4;
        if (aVar6 == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        Object obj4 = aVar6.get();
        obj4.getClass();
        bVar.getClass();
        eVar.getClass();
        bVar.C = dVar3;
        bVar.E = (in.swiggy.android.listingkit.interfaces.k) obj4;
        wVar.E5();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(wVar), in.swiggy.android.commons.utils.f.b().R0(), null, new HomeActivityViewModel$initHeaderWidgetLocationObserver$1(wVar, null), 2);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(wVar), in.swiggy.android.commons.utils.f.b().getDefault(), null, new HomeActivityViewModel$initOverlayApiLogs$1(wVar, null), 2);
        if (((Boolean) wVar.h3.getF87262a()).booleanValue()) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(wVar), in.swiggy.android.commons.utils.f.b().getDefault(), null, new HomeActivityViewModel$refreshOverlaysOnStateChange$1(wVar, null), 2);
        }
        wVar.j4();
        wVar.A5();
        in.swiggy.android.config.c cVar = (in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) wVar.C4().get());
        FirebaseRemoteConfig firebaseRemoteConfig = cVar.f39045f;
        if (firebaseRemoteConfig == null || (linkedHashMap = firebaseRemoteConfig.getAll()) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        cVar.f39047h = linkedHashMap;
        Iterator it = cVar.f39046g.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            defpackage.e.c();
            return null;
        }
        if (firebaseRemoteConfig != null) {
            firebaseRemoteConfig.setConfigSettingsAsync(new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(720L).build());
        }
        if (firebaseRemoteConfig != null) {
            firebaseRemoteConfig.addOnConfigUpdateListener(new in.swiggy.android.config.b(cVar));
        }
        if (firebaseRemoteConfig != null && (taskFetchAndActivate = firebaseRemoteConfig.fetchAndActivate()) != null) {
            int i8 = 21;
            taskFetchAndActivate.d(new f0(cVar, i8)).g(new f0(new androidx.compose.foundation.w(cVar, i8), 22));
        }
        wVar.v5().L();
        this.f57747a = 2;
        String value = wVar.L4().getValue("order_confirmed_pending_cart_clear_enabled");
        if (value == null) {
            value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        boolean zO = com.facebook.appevents.j.O(value, false);
        String string2 = wVar.Z4().getString("order_confirmed_pending_cart_clear", null);
        i7 = (string2 == null || StringsKt.T(string2)) ? 1 : 0;
        if (!zO || i7 != 0) {
            objD = Unit.f87273a;
        } else if (Intrinsics.e(string2, "gifting")) {
            dagger.a aVar7 = wVar.I4;
            if (aVar7 == null) {
                Intrinsics.l("giftingCartService");
                throw null;
            }
            Object obj5 = aVar7.get();
            obj5.getClass();
            ICartService iCartService = (ICartService) obj5;
            if (iCartService.getCart() != null) {
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                objD = kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new HomeActivityViewModel$clearOrderConfirmedPendingCartOnLaunchIfNeeded$3(wVar, null), this);
                if (objD != obj2) {
                    objD = Unit.f87273a;
                }
            } else {
                io.reactivex.d<CartType> dVarSubscribeCartSwitch = iCartService.subscribeCartSwitch();
                f fVar = new f(i4, new androidx.compose.foundation.y(10, iCartService, wVar));
                dVarSubscribeCartSwitch.getClass();
                aVar4.b(new io.reactivex.internal.operators.flowable.c0(dVarSubscribeCartSwitch, fVar, i5).i(io.reactivex.android.schedulers.b.a()).l(new f(i3, new e(wVar, i5)), new f(5, new in.swiggy.android.analytics.newrelic.h(25))));
                objD = Unit.f87273a;
            }
        } else {
            kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
            objD = kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new HomeActivityViewModel$clearOrderConfirmedPendingCartOnLaunchIfNeeded$2(wVar, null), this);
            if (objD != obj2) {
                objD = Unit.f87273a;
            }
        }
        if (objD != obj2) {
            jCurrentTimeMillis = System.currentTimeMillis();
            j2 = wVar.Z4().getLong("item_added_to_cart", jCurrentTimeMillis);
            string = wVar.Z4().getString("android_view_cart_expiry", "7200000");
            if (string != null) {
                j3 = Long.parseLong(string);
            } else {
                j3 = 0;
            }
            wVar.G4();
            if (jCurrentTimeMillis - j2 >= j3) {
                wVar.C4 = true;
            }
            aVar = wVar.O4;
            if (aVar != null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            aVar2 = (in.swiggy.android.analytics.impl.a) aVar.get();
            mapH = wVar.f57861g.h();
            aVar2.getClass();
            if (aVar2.a().f29959f.b()) {
                aVar2.a().b(mapH);
            }
            this.f57747a = 3;
            if (((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).T()) {
                in.swiggy.android.mxn.utils.b.d(wVar.D4(), wVar.k5());
            }
            if (Unit.f87273a != obj2) {
                wVar.Z4().edit().putString("splash_config_map", null).apply();
                aVar3 = wVar.o2;
                if (aVar3 == null) {
                    Intrinsics.l("appIconController");
                    throw null;
                }
                ((in.swiggy.android.feature.dynamicAppIcon.d) aVar3.get()).v();
                kotlinx.coroutines.android.d dVar4 = kotlinx.coroutines.internal.m.f88127a;
                AnonymousClass1 anonymousClass3 = new AnonymousClass1(wVar, null);
                this.f57747a = 4;
            }
        }
        return obj2;
    }
}
