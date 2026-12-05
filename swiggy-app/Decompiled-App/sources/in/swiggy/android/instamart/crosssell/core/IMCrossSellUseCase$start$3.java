package in.swiggy.android.instamart.crosssell.core;

import in.swiggy.android.imCart.o;
import in.swiggy.android.imCart.p;
import in.swiggy.android.imCart.q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.crosssell.core.IMCrossSellUseCase$start$3", f = "IMCrossSellUseCase.kt", l = {87}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMCrossSellUseCase$start$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53480a;
    public final /* synthetic */ g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f53481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f53482d;

    /* JADX INFO: renamed from: in.swiggy.android.instamart.crosssell.core.IMCrossSellUseCase$start$3$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.crosssell.core.IMCrossSellUseCase$start$3$1", f = "IMCrossSellUseCase.kt", l = {88}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/android/imCart/q;", "operation", "", "<anonymous>", "(Lin/swiggy/android/imCart/q;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<q, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f53483a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ e f53484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function0 f53485d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, Function0 function0, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f53484c = eVar;
            this.f53485d = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f53484c, this.f53485d, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((q) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objB;
            String str;
            q qVar = (q) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f53483a;
            if (i2 == 0) {
                l.b(obj);
                boolean zBooleanValue = ((Boolean) this.f53485d.invoke()).booleanValue();
                this.b = null;
                this.f53483a = 1;
                e eVar = this.f53484c;
                in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = eVar.f53507l;
                if (cVar != null) {
                    cVar.a();
                }
                eVar.f53507l = null;
                eVar.f53508m = null;
                if (qVar instanceof p) {
                    if (zBooleanValue || (str = ((p) qVar).b) == null || str.length() == 0) {
                        objB = Unit.f87273a;
                    } else {
                        u1 u1Var = eVar.f53506k;
                        if (u1Var != null) {
                            u1Var.e(null);
                        }
                        eVar.f53506k = null;
                        eVar.f53506k = n.w((d0) eVar.n.getF87262a(), null, null, new IMCrossSellCoordinator$handleCrossSellOps$2(eVar, str, qVar, null), 3);
                        objB = Unit.f87273a;
                    }
                } else {
                    if (!(qVar instanceof o)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    o oVar = (o) qVar;
                    String str2 = oVar.f52408a;
                    if (str2 == null || str2.length() == 0 || (objB = eVar.b(str2, oVar.b, true, this)) != coroutineSingletons) {
                        objB = Unit.f87273a;
                    }
                }
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCrossSellUseCase$start$3(g gVar, e eVar, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = gVar;
        this.f53481c = eVar;
        this.f53482d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMCrossSellUseCase$start$3(this.b, this.f53481c, this.f53482d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMCrossSellUseCase$start$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53480a;
        if (i2 == 0) {
            l.b(obj);
            j0 j0VarU = this.b.b.u();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f53481c, this.f53482d, null);
            this.f53480a = 1;
            if (i.h(j0VarU, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
