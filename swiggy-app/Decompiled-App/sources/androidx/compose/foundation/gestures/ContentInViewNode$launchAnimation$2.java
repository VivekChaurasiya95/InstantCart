package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", l = {212}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class ContentInViewNode$launchAnimation$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3045a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f3046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f3047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f3048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3049f;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", l = {219}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/i1;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/i1;)V"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<i1, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3050a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ r1 f3051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ i f3052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ c f3053e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f3054f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.g1 f3055g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(r1 r1Var, i iVar, c cVar, long j2, kotlinx.coroutines.g1 g1Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f3051c = r1Var;
            this.f3052d = iVar;
            this.f3053e = cVar;
            this.f3054f = j2;
            this.f3055g = g1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f3051c, this.f3052d, this.f3053e, this.f3054f, this.f3055g, dVar);
            anonymousClass1.b = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((i1) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f3050a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                i1 i1Var = (i1) this.b;
                long j2 = this.f3054f;
                i iVar = this.f3052d;
                c cVar = this.f3053e;
                float fA1 = i.a1(iVar, cVar, j2);
                r1 r1Var = this.f3051c;
                r1Var.f3425e = fA1;
                androidx.compose.foundation.i iVar2 = new androidx.compose.foundation.i(iVar, r1Var, this.f3055g, i1Var);
                h hVar = new h(0, iVar, r1Var, cVar);
                this.f3050a = 1;
                if (r1Var.a(iVar2, hVar, this) == coroutineSingletons) {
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
    public ContentInViewNode$launchAnimation$2(i iVar, r1 r1Var, c cVar, long j2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f3046c = iVar;
        this.f3047d = r1Var;
        this.f3048e = cVar;
        this.f3049f = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ContentInViewNode$launchAnimation$2 contentInViewNode$launchAnimation$2 = new ContentInViewNode$launchAnimation$2(this.f3046c, this.f3047d, this.f3048e, this.f3049f, dVar);
        contentInViewNode$launchAnimation$2.b = obj;
        return contentInViewNode$launchAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ContentInViewNode$launchAnimation$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        i iVar = this.f3046c;
        androidx.appcompat.app.w wVar = iVar.t;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f3045a;
        try {
            try {
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    kotlinx.coroutines.g1 g1VarR = kotlinx.coroutines.n.r(((kotlinx.coroutines.d0) this.b).getCoroutineContext());
                    iVar.w = true;
                    j1 j1Var = iVar.p;
                    MutatePriority mutatePriority = MutatePriority.Default;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f3047d, iVar, this.f3048e, this.f3049f, g1VarR, null);
                    this.f3045a = 1;
                    if (j1Var.f(mutatePriority, anonymousClass1, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                wVar.u();
                iVar.w = false;
                wVar.n(null);
                iVar.u = false;
                return Unit.f87273a;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            iVar.w = false;
            wVar.n(null);
            iVar.u = false;
            throw th;
        }
    }
}
