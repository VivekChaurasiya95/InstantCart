package in.swiggy.grouporder;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.grouporder.data.config.o;
import in.swiggy.grouporder.data.config.u;
import in.swiggy.grouporder.data.models.CreateGroupCartRequest;
import in.swiggy.grouporder.states.InteractionType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderInteractionViewModel$initiateCreateGroupRequest$1", f = "GroupOrderInteractionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupOrderInteractionViewModel$initiateCreateGroupRequest$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f84357a;
    public final /* synthetic */ CreateGroupCartRequest b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f84358c;

    /* JADX INFO: renamed from: in.swiggy.grouporder.GroupOrderInteractionViewModel$initiateCreateGroupRequest$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderInteractionViewModel$initiateCreateGroupRequest$1$1", f = "GroupOrderInteractionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.flow.h, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f84359a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, String str, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f84359a = kVar;
            this.b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f84359a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.flow.h) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            in.swiggy.grouporder.data.config.i iVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            k kVar = this.f84359a;
            in.swiggy.grouporder.analytics.a aVar = kVar.f84520i;
            aVar.getClass();
            in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f84381a;
            String str2 = this.b;
            aVar2.a(aVar2.q("menu", "impression-grp-order-half-card", "loading-qr-code", "-", in.swiggy.grouporder.analytics.a.b(aVar, str2)));
            String strP3 = kVar.P3();
            u uVarE = kVar.f84518g.e();
            if (uVarE == null || (iVar = uVarE.f84462c) == null || (str = iVar.f84428c) == null) {
                str = "";
            }
            kVar.a4(strP3, str, new g(kVar, str2, 1));
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.grouporder.GroupOrderInteractionViewModel$initiateCreateGroupRequest$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderInteractionViewModel$initiateCreateGroupRequest$1$2", f = "GroupOrderInteractionViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/commons/api/models/a;", "Lin/swiggy/grouporder/data/models/b;", "it", "", "<anonymous>", "(Lin/swiggy/android/tejas/f;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<in.swiggy.android.tejas.f, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f84360a;
        public final /* synthetic */ k b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f84361c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(k kVar, String str, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = kVar;
            this.f84361c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.b, this.f84361c, dVar);
            anonymousClass2.f84360a = obj;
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
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.f84360a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            InteractionType interactionType = InteractionType.CREATE;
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
    public GroupOrderInteractionViewModel$initiateCreateGroupRequest$1(k kVar, CreateGroupCartRequest createGroupCartRequest, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f84357a = kVar;
        this.b = createGroupCartRequest;
        this.f84358c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GroupOrderInteractionViewModel$initiateCreateGroupRequest$1(this.f84357a, this.b, this.f84358c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupOrderInteractionViewModel$initiateCreateGroupRequest$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        k kVar = this.f84357a;
        kotlinx.coroutines.flow.g gVarB = kVar.f84513a.b(this.b);
        String str = this.f84358c;
        kotlinx.coroutines.flow.i.o(new q(new q(new AnonymousClass1(kVar, str, null), gVarB), new AnonymousClass2(kVar, str, null), 3), ViewModelKt.getViewModelScope(kVar));
        return Unit.f87273a;
    }
}
