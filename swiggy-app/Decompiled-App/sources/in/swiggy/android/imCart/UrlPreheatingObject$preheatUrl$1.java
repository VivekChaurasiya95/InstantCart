package in.swiggy.android.imCart;

import com.newrelic.agent.android.payload.PayloadController;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.UrlPreheatingObject$preheatUrl$1", f = "UrlPreheatingObject.kt", l = {251}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class UrlPreheatingObject$preheatUrl$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f51996a;
    public int b;

    public UrlPreheatingObject$preheatUrl$1(kotlin.coroutines.d dVar) {
        super(2, dVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new UrlPreheatingObject$preheatUrl$1(2, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UrlPreheatingObject$preheatUrl$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0073 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:12:0x0027, B:14:0x002f, B:16:0x0033, B:18:0x0037, B:20:0x004c, B:22:0x0054, B:25:0x0060, B:26:0x0065, B:27:0x0066, B:29:0x006a, B:34:0x0073, B:36:0x0077, B:37:0x007a, B:40:0x0080, B:42:0x009a, B:43:0x00b2, B:44:0x00b5, B:45:0x00b6, B:46:0x00b9), top: B:51:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0077 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:12:0x0027, B:14:0x002f, B:16:0x0033, B:18:0x0037, B:20:0x004c, B:22:0x0054, B:25:0x0060, B:26:0x0065, B:27:0x0066, B:29:0x006a, B:34:0x0073, B:36:0x0077, B:37:0x007a, B:40:0x0080, B:42:0x009a, B:43:0x00b2, B:44:0x00b5, B:45:0x00b6, B:46:0x00b9), top: B:51:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0080 A[Catch: all -> 0x0071, TRY_ENTER, TryCatch #0 {all -> 0x0071, blocks: (B:12:0x0027, B:14:0x002f, B:16:0x0033, B:18:0x0037, B:20:0x004c, B:22:0x0054, B:25:0x0060, B:26:0x0065, B:27:0x0066, B:29:0x006a, B:34:0x0073, B:36:0x0077, B:37:0x007a, B:40:0x0080, B:42:0x009a, B:43:0x00b2, B:44:0x00b5, B:45:0x00b6, B:46:0x00b9), top: B:51:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x009a A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:12:0x0027, B:14:0x002f, B:16:0x0033, B:18:0x0037, B:20:0x004c, B:22:0x0054, B:25:0x0060, B:26:0x0065, B:27:0x0066, B:29:0x006a, B:34:0x0073, B:36:0x0077, B:37:0x007a, B:40:0x0080, B:42:0x009a, B:43:0x00b2, B:44:0x00b5, B:45:0x00b6, B:46:0x00b9), top: B:51:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:12:0x0027, B:14:0x002f, B:16:0x0033, B:18:0x0037, B:20:0x004c, B:22:0x0054, B:25:0x0060, B:26:0x0065, B:27:0x0066, B:29:0x006a, B:34:0x0073, B:36:0x0077, B:37:0x007a, B:40:0x0080, B:42:0x009a, B:43:0x00b2, B:44:0x00b5, B:45:0x00b6, B:46:0x00b9), top: B:51:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:12:0x0027, B:14:0x002f, B:16:0x0033, B:18:0x0037, B:20:0x004c, B:22:0x0054, B:25:0x0060, B:26:0x0065, B:27:0x0066, B:29:0x006a, B:34:0x0073, B:36:0x0077, B:37:0x007a, B:40:0x0080, B:42:0x009a, B:43:0x00b2, B:44:0x00b5, B:45:0x00b6, B:46:0x00b9), top: B:51:0x0027 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.sync.c cVar;
        u1 u1Var;
        u1 u1Var2;
        dagger.a aVar;
        in.swiggy.android.analytics.gtm.c cVarT;
        dagger.a aVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.sync.c cVar2 = v0.f52496g;
            this.f51996a = cVar2;
            this.b = 1;
            if (cVar2.a(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar = cVar2;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            cVar = this.f51996a;
            kotlin.l.b(obj);
        }
        try {
            dagger.a aVar3 = v0.f52491a;
            if (v0.b()) {
                if (v0.f52497h) {
                    dagger.a aVar4 = v0.f52491a;
                    if (aVar4 == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    Object obj2 = aVar4.get();
                    obj2.getClass();
                    Long lT0 = StringsKt.t0(in.swiggy.android.widget.grid.meals.view.di.a.n((IFeatureFlags) obj2).b);
                    if (System.currentTimeMillis() - v0.f52498i >= (lT0 != null ? lT0.longValue() : PayloadController.PAYLOAD_REQUEUE_PERIOD_MS)) {
                        u1Var = v0.f52499j;
                        if (u1Var != null) {
                            u1Var2 = v0.f52499j;
                            if (u1Var2 != null) {
                                u1Var2.e(null);
                            }
                            aVar = v0.b;
                            if (aVar == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            cVarT = ((in.swiggy.android.analytics.interfaces.a) aVar.get()).t("Instamart", "im_cart_url_preheat_object", "-", 9999);
                            cVarT.f30019e = "im_cart_url_preheat_action";
                            aVar2 = v0.b;
                            if (aVar2 == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            ((in.swiggy.android.analytics.interfaces.a) aVar2.get()).m(cVarT);
                            v0.f52499j = kotlinx.coroutines.n.w(v0.f52495f, null, null, new UrlPreheatingObject$startPreheatingJob$1(null, null), 3);
                        } else {
                            u1Var2 = v0.f52499j;
                            if (u1Var2 != null) {
                                u1Var2.e(null);
                            }
                            aVar = v0.b;
                            if (aVar == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            cVarT = ((in.swiggy.android.analytics.interfaces.a) aVar.get()).t("Instamart", "im_cart_url_preheat_object", "-", 9999);
                            cVarT.f30019e = "im_cart_url_preheat_action";
                            aVar2 = v0.b;
                            if (aVar2 == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            ((in.swiggy.android.analytics.interfaces.a) aVar2.get()).m(cVarT);
                            v0.f52499j = kotlinx.coroutines.n.w(v0.f52495f, null, null, new UrlPreheatingObject$startPreheatingJob$1(null, null), 3);
                        }
                    }
                } else {
                    u1Var = v0.f52499j;
                    if (u1Var != null || !u1Var.a()) {
                        u1Var2 = v0.f52499j;
                        if (u1Var2 != null) {
                            u1Var2.e(null);
                        }
                        aVar = v0.b;
                        if (aVar == null) {
                            Intrinsics.l("eventHandler");
                            throw null;
                        }
                        cVarT = ((in.swiggy.android.analytics.interfaces.a) aVar.get()).t("Instamart", "im_cart_url_preheat_object", "-", 9999);
                        cVarT.f30019e = "im_cart_url_preheat_action";
                        aVar2 = v0.b;
                        if (aVar2 == null) {
                            Intrinsics.l("eventHandler");
                            throw null;
                        }
                        ((in.swiggy.android.analytics.interfaces.a) aVar2.get()).m(cVarT);
                        v0.f52499j = kotlinx.coroutines.n.w(v0.f52495f, null, null, new UrlPreheatingObject$startPreheatingJob$1(null, null), 3);
                    }
                }
            }
            cVar.e(null);
            return Unit.f87273a;
        } catch (Throwable th) {
            cVar.e(null);
            throw th;
        }
    }
}
