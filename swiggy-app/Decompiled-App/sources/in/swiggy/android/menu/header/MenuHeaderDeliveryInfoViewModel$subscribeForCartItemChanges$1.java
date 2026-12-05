package in.swiggy.android.menu.header;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menu.header.MenuHeaderDeliveryInfoViewModel$subscribeForCartItemChanges$1", f = "MenuHeaderDeliveryInfoViewModel.kt", l = {725}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuHeaderDeliveryInfoViewModel$subscribeForCartItemChanges$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55817a;
    public final /* synthetic */ t b;

    /* JADX INFO: renamed from: in.swiggy.android.menu.header.MenuHeaderDeliveryInfoViewModel$subscribeForCartItemChanges$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menu.header.MenuHeaderDeliveryInfoViewModel$subscribeForCartItemChanges$1$1", f = "MenuHeaderDeliveryInfoViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/koordinates/compass/core/dataModels/j;", "it", "", "<anonymous>", "(Lin/swiggy/koordinates/compass/core/dataModels/j;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.koordinates.compass.core.dataModels.j, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f55818a;
        public final /* synthetic */ t b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(t tVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = tVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f55818a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.koordinates.compass.core.dataModels.j) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0072  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) this.f55818a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.koordinates.core.e eVar = jVar.f84864a;
            eVar.getClass();
            if (eVar.f85061a != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || eVar.b != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                in.swiggy.koordinates.core.e eVar2 = jVar.f84864a;
                eVar2.getClass();
                t tVar = this.b;
                ICartOperationsService iCartOperationsService = tVar.W1;
                if (iCartOperationsService == null) {
                    Intrinsics.l("cartOperationsService");
                    throw null;
                }
                in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f.getValue()).b;
                iCartOperationsService.clearStaleFoodCartDeliveryAddress(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null);
                double d2 = eVar2.f85061a;
                in.swiggy.koordinates.core.e eVar3 = tVar.Z;
                if (Intrinsics.a(d2, eVar3 != null ? Double.valueOf(eVar3.f85061a) : null)) {
                    double d3 = eVar2.b;
                    in.swiggy.koordinates.core.e eVar4 = tVar.Z;
                    if (Intrinsics.a(d3, eVar4 != null ? Double.valueOf(eVar4.b) : null)) {
                        tVar.Z3(null);
                    } else {
                        tVar.Z = eVar2;
                        String str = tVar.f55997d.mId;
                        str.getClass();
                        tVar.a4(str, null);
                    }
                } else {
                    tVar.Z = eVar2;
                    String str2 = tVar.f55997d.mId;
                    str2.getClass();
                    tVar.a4(str2, null);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHeaderDeliveryInfoViewModel$subscribeForCartItemChanges$1(t tVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = tVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuHeaderDeliveryInfoViewModel$subscribeForCartItemChanges$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuHeaderDeliveryInfoViewModel$subscribeForCartItemChanges$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55817a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            t tVar = this.b;
            kotlinx.coroutines.flow.q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) tVar.V3()).f85010f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(tVar, null);
            this.f55817a = 1;
            if (kotlinx.coroutines.flow.i.h(q0Var, anonymousClass1, this) == coroutineSingletons) {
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
