package in.swiggy.android.discovery.usecases;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.ItemPassWrapperUseCase$activatePass$1", f = "ItemPassWrapperUseCase.kt", l = {127}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ItemPassWrapperUseCase$activatePass$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42745a;
    public final /* synthetic */ i1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mndutils.model.h f42746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.discovery.services.t f42747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.discovery.services.s f42748e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemPassWrapperUseCase$activatePass$1(i1 i1Var, in.swiggy.android.mndutils.model.h hVar, in.swiggy.android.discovery.services.t tVar, in.swiggy.android.discovery.services.s sVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i1Var;
        this.f42746c = hVar;
        this.f42747d = tVar;
        this.f42748e = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ItemPassWrapperUseCase$activatePass$1(this.b, this.f42746c, this.f42747d, this.f42748e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ItemPassWrapperUseCase$activatePass$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String errorMessage;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f42745a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.b.d(true);
            i1 i1Var = this.b;
            a aVar = i1Var.f42846a;
            String str = this.f42746c.f57200a;
            List listE0 = CollectionsKt.E0(i1Var.f42851g.values());
            String str2 = this.f42746c.f57206h;
            this.f42745a = 1;
            obj = aVar.a(str, listE0, str2, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        String str3 = "Something went wrong";
        if (fVar instanceof in.swiggy.android.tejas.h) {
            this.b.d(false);
            in.swiggy.android.tejas.im.activatePass.c cVar = (in.swiggy.android.tejas.im.activatePass.c) ((in.swiggy.android.tejas.h) fVar).c();
            if (cVar.getActivatedUserPasses().isEmpty()) {
                in.swiggy.android.discovery.services.s sVar = this.f42748e;
                in.swiggy.android.tejas.im.activatePass.d dVar = (in.swiggy.android.tejas.im.activatePass.d) CollectionsKt.firstOrNull(cVar.getFailedUserPasses());
                if (dVar != null && (errorMessage = dVar.getErrorMessage()) != null) {
                    str3 = errorMessage;
                }
                sVar.invoke(str3);
            } else {
                this.b.b = true;
                this.f42747d.invoke(this.f42746c.f57205g);
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            this.b.d(false);
            this.f42748e.invoke("Something went wrong");
        }
        return Unit.f87273a;
    }
}
