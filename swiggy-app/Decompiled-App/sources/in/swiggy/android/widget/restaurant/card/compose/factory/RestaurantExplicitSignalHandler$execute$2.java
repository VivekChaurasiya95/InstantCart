package in.swiggy.android.widget.restaurant.card.compose.factory;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.restaurant.card.compose.factory.RestaurantExplicitSignalHandler$execute$2", f = "RestaurantExplicitSignalHandler.kt", l = {174, 193, 209}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RestaurantExplicitSignalHandler$execute$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76837a;
    public final /* synthetic */ r b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f76838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.menu.explicitsignals.d f76839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f76840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f76841f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantExplicitSignalHandler$execute$2(r rVar, Function0 function0, in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar, Function1 function1, Function0 function2, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = rVar;
        this.f76838c = function0;
        this.f76839d = dVar;
        this.f76840e = function1;
        this.f76841f = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RestaurantExplicitSignalHandler$execute$2(this.b, this.f76838c, this.f76839d, this.f76840e, this.f76841f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestaurantExplicitSignalHandler$execute$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0096, code lost:
    
        if (r0.emit(r13, r12) == r2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        if (r0.emit(r13, r12) == r2) goto L38;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        in.swiggy.android.tejas.f fVarA;
        r rVar = this.b;
        e eVar = rVar.f76911e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f76837a;
        in.swiggy.android.tejas.feature.menu.explicitsignals.d dVar = this.f76839d;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.l.b(obj);
                } else {
                    if (i2 != 2 && i2 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                return Unit.f87273a;
            }
            kotlin.l.b(obj);
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar2 = kotlinx.coroutines.scheduling.d.f88225a;
            RestaurantExplicitSignalHandler$execute$2$response$1 restaurantExplicitSignalHandler$execute$2$response$1 = new RestaurantExplicitSignalHandler$execute$2$response$1(rVar, dVar, null);
            this.f76837a = 1;
            obj = kotlinx.coroutines.n.D(dVar2, restaurantExplicitSignalHandler$execute$2$response$1, this);
            if (obj == coroutineSingletons) {
            }
            return coroutineSingletons;
            fVarA = (in.swiggy.android.tejas.f) obj;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            fVarA = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.tejas.commons.error.r(2, null, e3), null, null, 30);
        }
        if (fVarA == null) {
            fVarA = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.tejas.commons.error.g(7, null, null, null), null, null, 30);
        }
        q0 q0Var = rVar.f76917k;
        Boolean bool = Boolean.FALSE;
        q0Var.getClass();
        q0Var.l(null, bool);
        boolean z = fVarA instanceof in.swiggy.android.tejas.h;
        Function1 function1 = this.f76840e;
        if (z) {
            this.f76838c.invoke();
            in.swiggy.android.tejas.h hVarB = in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.apputils.models.d(dVar.getEntityId(), 2, false, dVar.getMarkDislike()), null, 6);
            function1.invoke(hVarB);
            j0 j0Var = eVar.f76863e.f77251k;
            this.f76837a = 2;
        } else {
            if (!(fVarA instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVarA;
            if (gVar.a() instanceof in.swiggy.android.tejas.commons.error.d) {
                ((in.swiggy.android.repositories.saveablecontexts.f) eVar.f76862d).o0("");
            }
            this.f76841f.invoke();
            in.swiggy.android.tejas.g gVarA = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, gVar.a(), new in.swiggy.android.apputils.models.d(dVar.getEntityId(), 2, false, true ^ dVar.getMarkDislike()), null, 26);
            function1.invoke(gVarA);
            j0 j0Var2 = eVar.f76863e.f77251k;
            this.f76837a = 3;
        }
    }
}
