package in.swiggy.address.formV2.statemanagers;

import in.swiggy.address.formV2.statemanagers.common.UpdateSource;
import in.swiggy.address.formV2.statemanagers.common.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.ReceiverDetailsStateManager$onCheckBoxClick$1", f = "ReceiverDetailsStateManager.kt", l = {316}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReceiverDetailsStateManager$onCheckBoxClick$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27887a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: in.swiggy.address.formV2.statemanagers.ReceiverDetailsStateManager$onCheckBoxClick$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.ReceiverDetailsStateManager$onCheckBoxClick$1$1", f = "ReceiverDetailsStateManager.kt", l = {316}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27888a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f27888a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f27888a = 1;
                if (kotlinx.coroutines.n.l(300L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReceiverDetailsStateManager$onCheckBoxClick$1(j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReceiverDetailsStateManager$onCheckBoxClick$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReceiverDetailsStateManager$onCheckBoxClick$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f27887a;
        j jVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            z zVarR0 = jVar.f28041f.R0();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, null);
            this.f27887a = 1;
            if (kotlinx.coroutines.n.D(zVarR0, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        in.swiggy.android.dataencryption.userdetails.g gVar = jVar.f28039d;
        String strE = gVar.e();
        String strF = gVar.f();
        q0 q0Var = jVar.f28046k;
        in.swiggy.address.formV2.statemanagers.common.a aVar = (in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue();
        UpdateSource updateSource = UpdateSource.AUTO_POPULATION;
        y yVar = y.f27998a;
        q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a(aVar, strE, null, false, false, updateSource, yVar, null, 318));
        q0 q0Var2 = jVar.f28047l;
        q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), strF, null, false, false, updateSource, yVar, null, 318));
        return Unit.f87273a;
    }
}
