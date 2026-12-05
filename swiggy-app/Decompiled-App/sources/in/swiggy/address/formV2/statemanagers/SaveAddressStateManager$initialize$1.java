package in.swiggy.address.formV2.statemanagers;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.SaveAddressStateManager$initialize$1", f = "SaveAddressStateManager.kt", l = {126}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SaveAddressStateManager$initialize$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27897a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: in.swiggy.address.formV2.statemanagers.SaveAddressStateManager$initialize$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.SaveAddressStateManager$initialize$1$1", f = "SaveAddressStateManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "isReceiverValid", "isLocationDetailValid", "isSaveAsValid", "isDirectionsValid", "isBuildingPhotoValid"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements kotlin.jvm.functions.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f27898a;
        public /* synthetic */ boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ boolean f27899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ boolean f27900d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ boolean f27901e;

        public AnonymousClass1(kotlin.coroutines.d dVar) {
            super(6, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f27898a;
            boolean z2 = this.b;
            boolean z3 = this.f27899c;
            boolean z4 = this.f27900d;
            boolean z5 = this.f27901e;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(z && z2 && z3 && z4 && z5);
        }

        @Override // kotlin.jvm.functions.f
        public final Object z(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
            boolean zBooleanValue5 = ((Boolean) obj5).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((kotlin.coroutines.d) obj6);
            anonymousClass1.f27898a = zBooleanValue;
            anonymousClass1.b = zBooleanValue2;
            anonymousClass1.f27899c = zBooleanValue3;
            anonymousClass1.f27900d = zBooleanValue4;
            anonymousClass1.f27901e = zBooleanValue5;
            return anonymousClass1.invokeSuspend(Unit.f87273a);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.address.formV2.statemanagers.SaveAddressStateManager$initialize$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.formV2.statemanagers.SaveAddressStateManager$initialize$1$2", f = "SaveAddressStateManager.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f27902a;
        public final /* synthetic */ o b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(o oVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = oVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.b, dVar);
            anonymousClass2.f27902a = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f27902a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            com.airbnb.lottie.compose.a.B(z, this.b.u, null);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveAddressStateManager$initialize$1(o oVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = oVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SaveAddressStateManager$initialize$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SaveAddressStateManager$initialize$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f27897a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            o oVar = this.b;
            kotlinx.coroutines.flow.o oVarB = kotlinx.coroutines.flow.m.b(oVar.f28057a.f28036g, oVar.b.f28016g, oVar.f28058c.b, oVar.f28059d.f27960f, oVar.f28063h.n, new AnonymousClass1(null));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(oVar, null);
            this.f27897a = 1;
            if (kotlinx.coroutines.flow.i.h(oVarB, anonymousClass2, this) == coroutineSingletons) {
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
