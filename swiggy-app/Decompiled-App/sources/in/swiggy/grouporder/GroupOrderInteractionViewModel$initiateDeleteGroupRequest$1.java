package in.swiggy.grouporder;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.grouporder.data.config.o;
import in.swiggy.grouporder.data.config.u;
import in.swiggy.grouporder.states.InteractionType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderInteractionViewModel$initiateDeleteGroupRequest$1", f = "GroupOrderInteractionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupOrderInteractionViewModel$initiateDeleteGroupRequest$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f84362a;

    /* JADX INFO: renamed from: in.swiggy.grouporder.GroupOrderInteractionViewModel$initiateDeleteGroupRequest$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderInteractionViewModel$initiateDeleteGroupRequest$1$1", f = "GroupOrderInteractionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f84363a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f84363a = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f84363a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.grouporder.data.config.l lVar;
            String str;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            k kVar = this.f84363a;
            in.swiggy.grouporder.analytics.a aVar = kVar.f84520i;
            String str2 = kVar.f84518g.s;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            aVar.getClass();
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
            aVar2.a(aVar2.i("menu", "impression-end-grp-cart-error-half-card", "please-wait", "-", in.swiggy.grouporder.analytics.a.b(aVar, str2), aVar.c()));
            m mVar = kVar.f84518g;
            String str4 = mVar.n;
            if (str4 == null) {
                str4 = "";
            }
            u uVarE = mVar.e();
            if (uVarE != null && (lVar = uVarE.f84463d) != null && (str = lVar.f84435a) != null) {
                str3 = str;
            }
            kVar.a4(str4, str3, new e(kVar, 12));
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.grouporder.GroupOrderInteractionViewModel$initiateDeleteGroupRequest$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderInteractionViewModel$initiateDeleteGroupRequest$1$2", f = "GroupOrderInteractionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f84364a;
        public final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(k kVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.b, dVar);
            anonymousClass2.f84364a = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((in.swiggy.android.tejas.f) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            o oVar;
            o oVar2;
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f84364a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            InteractionType interactionType = InteractionType.DELETE;
            k kVar = this.b;
            m mVar = kVar.f84518g;
            u uVarE = mVar.e();
            if (uVarE != null && (oVar2 = uVarE.f84464e) != null) {
                String str = oVar2.f84445d;
            }
            u uVarE2 = mVar.e();
            if (uVarE2 != null && (oVar = uVarE2.f84464e) != null) {
                String str2 = oVar.f84443a;
            }
            k.K3(kVar, fVar, interactionType);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupOrderInteractionViewModel$initiateDeleteGroupRequest$1(k kVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f84362a = kVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GroupOrderInteractionViewModel$initiateDeleteGroupRequest$1(this.f84362a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupOrderInteractionViewModel$initiateDeleteGroupRequest$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        k kVar = this.f84362a;
        in.swiggy.grouporder.data.usecase.a aVar = kVar.f84515d;
        String str = kVar.f84524m;
        if (str == null) {
            str = "";
        }
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) kVar.R3()).t();
        strT.getClass();
        kotlinx.coroutines.flow.i.o(new q(new q(new AnonymousClass1(kVar, null), aVar.b(new in.swiggy.grouporder.data.models.a(str, strT))), new AnonymousClass2(kVar, null), 3), ViewModelKt.getViewModelScope(kVar));
        return Unit.f87273a;
    }
}
