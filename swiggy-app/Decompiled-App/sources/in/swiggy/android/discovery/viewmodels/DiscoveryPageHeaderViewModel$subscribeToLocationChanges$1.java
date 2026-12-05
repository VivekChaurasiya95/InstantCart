package in.swiggy.android.discovery.viewmodels;

import androidx.databinding.ObservableField;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.viewmodels.DiscoveryPageHeaderViewModel$subscribeToLocationChanges$1", f = "DiscoveryPageHeaderViewModel.kt", l = {834}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryPageHeaderViewModel$subscribeToLocationChanges$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43239a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: in.swiggy.android.discovery.viewmodels.DiscoveryPageHeaderViewModel$subscribeToLocationChanges$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.viewmodels.DiscoveryPageHeaderViewModel$subscribeToLocationChanges$1$1", f = "DiscoveryPageHeaderViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/koordinates/compass/core/dataModels/j;", "it", "", "<anonymous>", "(Lin/swiggy/koordinates/compass/core/dataModels/j;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.koordinates.compass.core.dataModels.j, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f43240a;
        public final /* synthetic */ i b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(i iVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f43240a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.koordinates.compass.core.dataModels.j) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) this.f43240a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.koordinates.core.e eVar = jVar.f84864a;
            eVar.getClass();
            if (eVar.f85061a != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || eVar.b != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                in.swiggy.koordinates.core.e eVar2 = jVar.f84864a;
                eVar2.getClass();
                i iVar = this.b;
                ObservableField observableField = iVar.J;
                iVar.P = (in.swiggy.koordinates.core.e) observableField.b;
                observableField.f(eVar2);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryPageHeaderViewModel$subscribeToLocationChanges$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryPageHeaderViewModel$subscribeToLocationChanges$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryPageHeaderViewModel$subscribeToLocationChanges$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f43239a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            i iVar = this.b;
            q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) iVar.b).f85010f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(iVar, null);
            this.f43239a = 1;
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
