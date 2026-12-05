package androidx.compose.foundation.text.input.internal;

import androidx.compose.runtime.q2;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", f = "CursorAnimationState.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 1, 0})
final class CursorAnimationState$snapToVisibleAndAnimate$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4785a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", f = "CursorAnimationState.kt", l = {72, 77, 79, 81}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4786a;
        public final /* synthetic */ g1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ j f4787c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(g1 g1Var, j jVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = g1Var;
            this.f4787c = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f4787c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0062  */
        /* JADX WARN: Code duplicated, block: B:33:0x0063 A[Catch: all -> 0x001f, TryCatch #0 {all -> 0x001f, blocks: (B:8:0x001b, B:36:0x006f, B:30:0x005a, B:33:0x0063, B:14:0x0028, B:15:0x002c, B:28:0x0054, B:29:0x0059, B:23:0x0044, B:25:0x004b), top: B:40:0x0011 }] */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
        
            if (kotlinx.coroutines.n.l(500, r12) == r2) goto L35;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x006c -> B:36:0x006f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            j jVar = this.f4787c;
            q2 q2Var = jVar.f4806c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f4786a;
            try {
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    g1 g1Var = this.b;
                    if (g1Var != null) {
                        this.f4786a = 1;
                        if (kotlinx.coroutines.n.i(g1Var, this) != coroutineSingletons) {
                        }
                    }
                    return coroutineSingletons;
                }
                if (i2 != 1) {
                    if (i2 == 2) {
                        kotlin.l.b(obj);
                        throw new KotlinNothingValueException();
                    }
                    if (i2 == 3) {
                        kotlin.l.b(obj);
                        q2Var.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        this.f4786a = 4;
                    } else {
                        if (i2 != 4) {
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kotlin.l.b(obj);
                    }
                    q2Var.j(1.0f);
                    this.f4786a = 3;
                    if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                        q2Var.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        this.f4786a = 4;
                    }
                    return coroutineSingletons;
                }
                kotlin.l.b(obj);
                q2Var.j(1.0f);
                if (!jVar.f4805a) {
                    this.f4786a = 2;
                    if (kotlinx.coroutines.n.f(this) == coroutineSingletons) {
                    }
                    throw new KotlinNothingValueException();
                }
                this.f4786a = 3;
                if (kotlinx.coroutines.n.l(500L, this) == coroutineSingletons) {
                    q2Var.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f4786a = 4;
                }
                return coroutineSingletons;
            } catch (Throwable th) {
                q2Var.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CursorAnimationState$snapToVisibleAndAnimate$2(j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        CursorAnimationState$snapToVisibleAndAnimate$2 cursorAnimationState$snapToVisibleAndAnimate$2 = new CursorAnimationState$snapToVisibleAndAnimate$2(this.b, dVar);
        cursorAnimationState$snapToVisibleAndAnimate$2.f4785a = obj;
        return cursorAnimationState$snapToVisibleAndAnimate$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CursorAnimationState$snapToVisibleAndAnimate$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        d0 d0Var = (d0) this.f4785a;
        j jVar = this.b;
        AtomicReference atomicReference = jVar.b;
        u1 u1VarW = kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass1((g1) atomicReference.getAndSet(null), jVar, null), 3);
        while (!atomicReference.compareAndSet(null, u1VarW)) {
            if (atomicReference.get() != null) {
                z = false;
                return Boolean.valueOf(z);
            }
        }
        z = true;
        return Boolean.valueOf(z);
    }
}
