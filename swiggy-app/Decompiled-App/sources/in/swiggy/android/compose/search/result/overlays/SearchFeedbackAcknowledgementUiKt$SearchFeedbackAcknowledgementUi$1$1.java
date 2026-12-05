package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.animation.core.w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g1;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1", f = "SearchFeedbackAcknowledgementUi.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED, 72, 77}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36971a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f36972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f36973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f36974e;

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.result.overlays.SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1$1", f = "SearchFeedbackAcknowledgementUi.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlinx/coroutines/g1;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlinx/coroutines/g1;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super g1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f36975a;
        public final /* synthetic */ androidx.compose.animation.core.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ w1 f36976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.animation.core.b f36977d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f36978e;

        /* JADX INFO: renamed from: in.swiggy.android.compose.search.result.overlays.SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1$1$1", f = "SearchFeedbackAcknowledgementUi.kt", l = {73}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00671 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f36979a;
            public final /* synthetic */ androidx.compose.animation.core.b b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w1 f36980c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00671(androidx.compose.animation.core.b bVar, w1 w1Var, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = bVar;
                this.f36980c = w1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00671(this.b, this.f36980c, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00671) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f36979a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f36979a = 1;
                    if (androidx.compose.animation.core.b.c(this.b, f2, this.f36980c, null, null, this, 12) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: in.swiggy.android.compose.search.result.overlays.SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1$1$2", f = "SearchFeedbackAcknowledgementUi.kt", l = {74}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f36981a;
            public final /* synthetic */ androidx.compose.animation.core.b b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ float f36982c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ w1 f36983d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(androidx.compose.animation.core.b bVar, float f2, w1 w1Var, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = bVar;
                this.f36982c = f2;
                this.f36983d = w1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass2(this.b, this.f36982c, this.f36983d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f36981a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    Float f2 = new Float(this.f36982c);
                    this.f36981a = 1;
                    if (androidx.compose.animation.core.b.c(this.b, f2, this.f36983d, null, null, this, 12) == coroutineSingletons) {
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
        public AnonymousClass1(androidx.compose.animation.core.b bVar, w1 w1Var, androidx.compose.animation.core.b bVar2, float f2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f36976c = w1Var;
            this.f36977d = bVar2;
            this.f36978e = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f36976c, this.f36977d, this.f36978e, dVar);
            anonymousClass1.f36975a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f36975a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            androidx.compose.animation.core.b bVar = this.b;
            w1 w1Var = this.f36976c;
            kotlinx.coroutines.n.w(d0Var, null, null, new C00671(bVar, w1Var, null), 3);
            return kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(this.f36977d, this.f36978e, w1Var, null), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1(boolean z, androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, float f2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f36972c = bVar;
        this.f36973d = bVar2;
        this.f36974e = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1(this.b, this.f36972c, this.f36973d, this.f36974e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFeedbackAcknowledgementUiKt$SearchFeedbackAcknowledgementUi$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (androidx.compose.animation.core.b.c(r6, r7, r8, null, null, r13, 12) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006e, code lost:
    
        if (r13.f36973d.f(r14, r13) == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f36971a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    kotlin.l.b(obj);
                    Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f36971a = 3;
                } else if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            kotlin.l.b(obj);
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        w1 w1VarI = androidx.compose.animation.core.c.i(200, 0, new androidx.compose.animation.core.x(16), 2);
        boolean z = this.b;
        androidx.compose.animation.core.b bVar = this.f36972c;
        if (z) {
            Float f3 = new Float(1.0f);
            this.f36971a = 1;
        } else {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(bVar, w1VarI, this.f36973d, this.f36974e, null);
            this.f36971a = 2;
            if (kotlinx.coroutines.n.k(anonymousClass1, this) != coroutineSingletons) {
                Float f4 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f36971a = 3;
            }
        }
        return coroutineSingletons;
    }
}
