package androidx.compose.foundation.pager;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1", f = "LazyLayoutPager.kt", l = {296}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class LazyLayoutPagerKt$dragDirectionDetector$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4322a;
    public final /* synthetic */ androidx.compose.ui.input.pointer.v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f4323c;

    /* JADX INFO: renamed from: androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1$1", f = "LazyLayoutPager.kt", l = {298, 302}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
        public androidx.compose.ui.input.pointer.q b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.compose.ui.input.pointer.q f4324c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4325d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public /* synthetic */ Object f4326e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ f0 f4327f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(f0 f0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f4327f = f0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f4327f, dVar);
            anonymousClass1.f4326e = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0075  */
        /* JADX WARN: Code duplicated, block: B:24:0x0084 A[LOOP:0: B:20:0x0073->B:24:0x0084, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:28:0x0087 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:29:0x0081 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0063 -> B:19:0x0067). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r12.f4325d
                r2 = 0
                androidx.compose.foundation.pager.f0 r3 = r12.f4327f
                r4 = 2
                r5 = 0
                r6 = 1
                if (r1 == 0) goto L2a
                if (r1 == r6) goto L22
                if (r1 != r4) goto L1c
                androidx.compose.ui.input.pointer.q r1 = r12.f4324c
                androidx.compose.ui.input.pointer.q r2 = r12.b
                java.lang.Object r6 = r12.f4326e
                androidx.compose.ui.input.pointer.g0 r6 = (androidx.compose.ui.input.pointer.g0) r6
                kotlin.l.b(r13)
                goto L67
            L1c:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.e.f(r12)
                return r2
            L22:
                java.lang.Object r1 = r12.f4326e
                androidx.compose.ui.input.pointer.g0 r1 = (androidx.compose.ui.input.pointer.g0) r1
                kotlin.l.b(r13)
                goto L3f
            L2a:
                kotlin.l.b(r13)
                java.lang.Object r13 = r12.f4326e
                r1 = r13
                androidx.compose.ui.input.pointer.g0 r1 = (androidx.compose.ui.input.pointer.g0) r1
                androidx.compose.ui.input.pointer.PointerEventPass r13 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                r12.f4326e = r1
                r12.f4325d = r6
                java.lang.Object r13 = androidx.compose.foundation.gestures.k1.a(r1, r5, r13, r12)
                if (r13 != r0) goto L3f
                goto L62
            L3f:
                androidx.compose.ui.input.pointer.q r13 = (androidx.compose.ui.input.pointer.q) r13
                androidx.compose.runtime.h1 r6 = r3.f4369c
                androidx.compose.ui.geometry.b r7 = new androidx.compose.ui.geometry.b
                r8 = 0
                r7.<init>(r8)
                androidx.compose.runtime.w2 r6 = (androidx.compose.runtime.w2) r6
                r6.setValue(r7)
                r6 = r1
            L50:
                if (r2 != 0) goto L93
                androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
                r12.f4326e = r6
                r12.b = r13
                r12.f4324c = r2
                r12.f4325d = r4
                java.lang.Object r1 = r6.a(r1, r12)
                if (r1 != r0) goto L63
            L62:
                return r0
            L63:
                r11 = r2
                r2 = r13
                r13 = r1
                r1 = r11
            L67:
                androidx.compose.ui.input.pointer.j r13 = (androidx.compose.ui.input.pointer.j) r13
                java.util.List r7 = r13.f7545a
                r8 = r7
                java.util.Collection r8 = (java.util.Collection) r8
                int r8 = r8.size()
                r9 = r5
            L73:
                if (r9 >= r8) goto L87
                java.lang.Object r10 = r7.get(r9)
                androidx.compose.ui.input.pointer.q r10 = (androidx.compose.ui.input.pointer.q) r10
                boolean r10 = androidx.compose.ui.input.pointer.y.c(r10)
                if (r10 != 0) goto L84
                r13 = r2
                r2 = r1
                goto L50
            L84:
                int r9 = r9 + 1
                goto L73
            L87:
                java.util.List r13 = r13.f7545a
                java.lang.Object r13 = r13.get(r5)
                androidx.compose.ui.input.pointer.q r13 = (androidx.compose.ui.input.pointer.q) r13
                r11 = r2
                r2 = r13
                r13 = r11
                goto L50
            L93:
                long r0 = r2.f7555c
                long r12 = r13.f7555c
                long r12 = androidx.compose.ui.geometry.b.f(r0, r12)
                androidx.compose.runtime.h1 r0 = r3.f4369c
                androidx.compose.ui.geometry.b r1 = new androidx.compose.ui.geometry.b
                r1.<init>(r12)
                androidx.compose.runtime.w2 r0 = (androidx.compose.runtime.w2) r0
                r0.setValue(r1)
                kotlin.Unit r12 = kotlin.Unit.f87273a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.LazyLayoutPagerKt$dragDirectionDetector$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyLayoutPagerKt$dragDirectionDetector$1$1(androidx.compose.ui.input.pointer.v vVar, f0 f0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = vVar;
        this.f4323c = f0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LazyLayoutPagerKt$dragDirectionDetector$1$1(this.b, this.f4323c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LazyLayoutPagerKt$dragDirectionDetector$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f4322a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f4323c, null);
            this.f4322a = 1;
            if (androidx.compose.foundation.gestures.d0.f(this.b, anonymousClass1, this) == coroutineSingletons) {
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
