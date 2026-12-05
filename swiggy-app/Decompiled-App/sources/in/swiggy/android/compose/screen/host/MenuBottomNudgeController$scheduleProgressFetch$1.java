package in.swiggy.android.compose.screen.host;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuBottomNudgeController$scheduleProgressFetch$1", f = "MenuBottomNudgeController.kt", l = {436, 438}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuBottomNudgeController$scheduleProgressFetch$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NudgeOfferDetails f34095a;
    public double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f34097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z7 f34098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Restaurant f34099f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBottomNudgeController$scheduleProgressFetch$1(z7 z7Var, Restaurant restaurant, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34098e = z7Var;
        this.f34099f = restaurant;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuBottomNudgeController$scheduleProgressFetch$1 menuBottomNudgeController$scheduleProgressFetch$1 = new MenuBottomNudgeController$scheduleProgressFetch$1(this.f34098e, this.f34099f, dVar);
        menuBottomNudgeController$scheduleProgressFetch$1.f34097d = obj;
        return menuBottomNudgeController$scheduleProgressFetch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuBottomNudgeController$scheduleProgressFetch$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0099  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:56:0x0104  */
    /* JADX WARN: Code duplicated, block: B:58:0x010e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0119  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        double dQ;
        NudgeOfferDetails nudgeOfferDetailsG;
        NudgeOfferDetails nudgeOfferDetails;
        Object obj2;
        Object failure;
        cf cfVar;
        kotlinx.coroutines.flow.q0 q0Var;
        ICartService iCartServiceD;
        g gVar;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        NudgeOfferDetails nudgeOfferDetails2;
        kotlinx.coroutines.d0 d0Var;
        rg rgVar;
        kotlinx.coroutines.u1 u1Var;
        kotlinx.coroutines.d0 d0Var2 = (kotlinx.coroutines.d0) this.f34097d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34096c;
        Restaurant restaurant = this.f34099f;
        z7 z7Var = this.f34098e;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                dQ = com.facebook.appevents.j.Q(z7Var.f35970c.getValue("android_menu_progress_bar_debouncing_value"), Double.parseDouble("1"));
                double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                if (dQ >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    d2 = dQ;
                }
                this.f34097d = d0Var2;
                this.b = dQ;
                this.f34096c = 1;
                if (kotlinx.coroutines.n.l((long) (d2 * 1000.0d), this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                nudgeOfferDetails = this.f34095a;
                try {
                    kotlin.l.b(obj);
                    obj2 = obj;
                    failure = (cf) obj2;
                    kotlin.k kVar = Result.b;
                } catch (Throwable th) {
                    th = th;
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                cfVar = (cf) failure;
                if (cfVar instanceof bf) {
                    nudgeOfferDetails2 = ((bf) cfVar).f34703a;
                    d0Var = z7Var.o;
                    if (d0Var != null) {
                        rgVar = new rg(restaurant, nudgeOfferDetails2, nudgeOfferDetails);
                        u1Var = z7Var.r;
                        if (u1Var == null && u1Var.a()) {
                            z7Var.t = rgVar;
                        } else {
                            z7Var.r = kotlinx.coroutines.n.w(d0Var, null, null, new MenuBottomNudgeController$enqueueProgressResponse$1(rgVar, z7Var, null), 3);
                        }
                    }
                } else if (cfVar instanceof ye) {
                    kotlinx.coroutines.flow.q0 q0Var2 = z7Var.f35980m;
                    Boolean bool = Boolean.FALSE;
                    q0Var2.getClass();
                    q0Var2.l(null, bool);
                    z7Var.b(restaurant, (ye) cfVar);
                } else if (cfVar instanceof ze) {
                    NudgeData nudgeData = ((ze) cfVar).f36012a;
                    iCartServiceD = z7Var.d();
                    gVar = new g(6, restaurant, z7Var, nudgeData);
                    iCartServiceD.getClass();
                    cart = iCartServiceD.getCart();
                    if (cart == null) {
                        iCartServiceD.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartServiceD, new com.moengage.pushbase.internal.action.b(iCartServiceD, gVar, false, 29), 0));
                    } else {
                        gVar.invoke(cart);
                    }
                } else if (Intrinsics.e(cfVar, af.f34652a)) {
                    q0Var = z7Var.f35978k;
                    if (q0Var.getValue() instanceof n9) {
                        q0Var.l(null, p9.f35365a);
                    }
                } else if (cfVar != null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                return Unit.f87273a;
            }
            dQ = this.b;
            kotlin.l.b(obj);
            kotlin.k kVar3 = Result.b;
            in.swiggy.android.dagger.c9 c9Var = z7Var.f35973f;
            this.f34097d = null;
            this.f34095a = nudgeOfferDetailsG;
            this.b = dQ;
            this.f34096c = 2;
            Object objA = c9Var.a(restaurant, nudgeOfferDetailsG, this);
            if (objA != coroutineSingletons) {
                obj2 = objA;
                nudgeOfferDetails = nudgeOfferDetailsG;
                failure = (cf) obj2;
                kotlin.k kVar4 = Result.b;
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                cfVar = (cf) failure;
                if (cfVar instanceof bf) {
                    nudgeOfferDetails2 = ((bf) cfVar).f34703a;
                    d0Var = z7Var.o;
                    if (d0Var != null) {
                        rgVar = new rg(restaurant, nudgeOfferDetails2, nudgeOfferDetails);
                        u1Var = z7Var.r;
                        if (u1Var == null) {
                            z7Var.r = kotlinx.coroutines.n.w(d0Var, null, null, new MenuBottomNudgeController$enqueueProgressResponse$1(rgVar, z7Var, null), 3);
                        } else {
                            z7Var.r = kotlinx.coroutines.n.w(d0Var, null, null, new MenuBottomNudgeController$enqueueProgressResponse$1(rgVar, z7Var, null), 3);
                        }
                    }
                } else if (cfVar instanceof ye) {
                    kotlinx.coroutines.flow.q0 q0Var3 = z7Var.f35980m;
                    Boolean bool2 = Boolean.FALSE;
                    q0Var3.getClass();
                    q0Var3.l(null, bool2);
                    z7Var.b(restaurant, (ye) cfVar);
                } else if (cfVar instanceof ze) {
                    NudgeData nudgeData2 = ((ze) cfVar).f36012a;
                    iCartServiceD = z7Var.d();
                    gVar = new g(6, restaurant, z7Var, nudgeData2);
                    iCartServiceD.getClass();
                    cart = iCartServiceD.getCart();
                    if (cart == null) {
                        iCartServiceD.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartServiceD, new com.moengage.pushbase.internal.action.b(iCartServiceD, gVar, false, 29), 0));
                    } else {
                        gVar.invoke(cart);
                    }
                } else if (Intrinsics.e(cfVar, af.f34652a)) {
                    q0Var = z7Var.f35978k;
                    if (q0Var.getValue() instanceof n9) {
                        q0Var.l(null, p9.f35365a);
                    }
                } else if (cfVar != null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                return Unit.f87273a;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            nudgeOfferDetails = nudgeOfferDetailsG;
            kotlin.k kVar5 = Result.b;
            failure = new Result.Failure(th);
        }
        nudgeOfferDetailsG = z7Var.g();
    }
}
