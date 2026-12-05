package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", f = "AnimateAsState.kt", l = {430}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class AnimateAsStateKt$animateValueAsState$3$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.channels.a f2393a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.channels.e f2395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f2396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f2397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f2398g;

    /* JADX INFO: renamed from: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", f = "AnimateAsState.kt", l = {439}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2399a;
        public final /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f2400c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.runtime.h1 f2401d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.runtime.h1 f2402e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Object obj, b bVar, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = obj;
            this.f2400c = bVar;
            this.f2401d = h1Var;
            this.f2402e = h1Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f2400c, this.f2401d, this.f2402e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f2399a;
            b bVar = this.f2400c;
            if (i2 == 0) {
                kotlin.l.b(obj);
                if (!Intrinsics.e(this.b, ((w2) bVar.f2474e).getValue())) {
                    x0 x0Var = e.f2508a;
                    i iVar = (i) this.f2401d.getValue();
                    this.f2399a = 1;
                    anonymousClass1 = this;
                    if (b.c(this.f2400c, this.b, iVar, null, null, anonymousClass1, 12) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return Unit.f87273a;
            }
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            anonymousClass1 = this;
            x0 x0Var2 = e.f2508a;
            Function1 function1 = (Function1) anonymousClass1.f2402e.getValue();
            if (function1 != null) {
                function1.invoke(bVar.d());
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimateAsStateKt$animateValueAsState$3$1(kotlinx.coroutines.channels.e eVar, b bVar, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f2395d = eVar;
        this.f2396e = bVar;
        this.f2397f = h1Var;
        this.f2398g = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        AnimateAsStateKt$animateValueAsState$3$1 animateAsStateKt$animateValueAsState$3$1 = new AnimateAsStateKt$animateValueAsState$3$1(this.f2395d, this.f2396e, this.f2397f, this.f2398g, dVar);
        animateAsStateKt$animateValueAsState$3$1.f2394c = obj;
        return animateAsStateKt$animateValueAsState$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimateAsStateKt$animateValueAsState$3$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0034 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0032 -> B:12:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0034
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.b
            r2 = 0
            kotlinx.coroutines.channels.e r3 = r13.f2395d
            r4 = 1
            if (r1 == 0) goto L1c
            if (r1 != r4) goto L16
            kotlinx.coroutines.channels.a r1 = r13.f2393a
            java.lang.Object r5 = r13.f2394c
            kotlinx.coroutines.d0 r5 = (kotlinx.coroutines.d0) r5
            kotlin.l.b(r14)
            goto L35
        L16:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r13)
            return r2
        L1c:
            kotlin.l.b(r14)
            java.lang.Object r14 = r13.f2394c
            kotlinx.coroutines.d0 r14 = (kotlinx.coroutines.d0) r14
            kotlinx.coroutines.channels.a r1 = r3.iterator()
            r5 = r14
        L28:
            r13.f2394c = r5
            r13.f2393a = r1
            r13.b = r4
            java.lang.Object r14 = r1.b(r13)
            if (r14 != r0) goto L35
            return r0
        L35:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L5f
            java.lang.Object r14 = r1.c()
            java.lang.Object r6 = r3.i()
            java.lang.Object r6 = kotlinx.coroutines.channels.h.b(r6)
            if (r6 != 0) goto L4d
            r8 = r14
            goto L4e
        L4d:
            r8 = r6
        L4e:
            androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1 r7 = new androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1
            androidx.compose.runtime.h1 r11 = r13.f2398g
            r12 = 0
            androidx.compose.animation.core.b r9 = r13.f2396e
            androidx.compose.runtime.h1 r10 = r13.f2397f
            r7.<init>(r8, r9, r10, r11, r12)
            r14 = 3
            kotlinx.coroutines.n.w(r5, r2, r2, r7, r14)
            goto L28
        L5f:
            kotlin.Unit r13 = kotlin.Unit.f87273a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
