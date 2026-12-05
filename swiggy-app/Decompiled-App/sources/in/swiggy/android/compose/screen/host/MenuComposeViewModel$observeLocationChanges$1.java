package in.swiggy.android.compose.screen.host;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$observeLocationChanges$1", f = "MenuComposeViewModel.kt", l = {714}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$observeLocationChanges$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34369a;
    public final /* synthetic */ pb b;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuComposeViewModel$observeLocationChanges$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$observeLocationChanges$1$1", f = "MenuComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/koordinates/compass/core/dataModels/j;", FirebaseAnalytics.Param.LOCATION, "", "<anonymous>", "(Lin/swiggy/koordinates/compass/core/dataModels/j;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.koordinates.compass.core.dataModels.j, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f34370a;
        public final /* synthetic */ pb b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(pb pbVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = pbVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f34370a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.koordinates.compass.core.dataModels.j) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Address addressM;
            in.swiggy.android.repositories.cart.interfaces.cart.a cart;
            in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) this.f34370a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.koordinates.core.e eVar = jVar.f84864a;
            double d2 = eVar.f85061a;
            double d3 = eVar.b;
            pb pbVar = this.b;
            in.swiggy.koordinates.core.e eVar2 = pbVar.A3;
            boolean z = d2 == eVar2.f85061a && d3 == eVar2.b;
            if ((d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d3 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) || z) {
                return Unit.f87273a;
            }
            in.swiggy.koordinates.compass.core.b bVar = pbVar.n;
            bVar.getClass();
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
            String str = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null;
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = pbVar.V3().getCart();
            if (cart2 != null && (addressM = cart2.M()) != null) {
                if (Intrinsics.e(addressM.getId(), str)) {
                    addressM = null;
                }
                if (addressM != null && (cart = pbVar.V3().getCart()) != null) {
                    cart.t(null);
                }
            }
            pbVar.A3 = eVar;
            pbVar.r4();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$observeLocationChanges$1(pb pbVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$observeLocationChanges$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$observeLocationChanges$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34369a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            pb pbVar = this.b;
            kotlinx.coroutines.flow.q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) pbVar.n).f85010f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(pbVar, null);
            this.f34369a = 1;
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
