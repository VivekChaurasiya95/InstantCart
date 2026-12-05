package in.swiggy.android.widget.entity.masthead.compose;

import androidx.compose.foundation.pager.f0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.entity.masthead.compose.EntityMastheadRendererKt$MediaCarousel$1$1", f = "EntityMastheadRenderer.kt", l = {409, 411}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class EntityMastheadRendererKt$MediaCarousel$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71255a;
    public final /* synthetic */ in.swiggy.android.widget.entity.masthead.compose.kit.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f0 f71256c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityMastheadRendererKt$MediaCarousel$1$1(in.swiggy.android.widget.entity.masthead.compose.kit.i iVar, f0 f0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f71256c = f0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new EntityMastheadRendererKt$MediaCarousel$1$1(this.b, this.f71256c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EntityMastheadRendererKt$MediaCarousel$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001b  */
    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0034 -> B:11:0x001b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0044 -> B:11:0x001b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.f71255a
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L18
            if (r1 == r4) goto L14
            if (r1 != r3) goto Le
            goto L18
        Le:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r9)
            return r2
        L14:
            kotlin.l.b(r10)
            goto L2c
        L18:
            kotlin.l.b(r10)
        L1b:
            in.swiggy.android.widget.entity.masthead.compose.kit.i r10 = r9.b
            int r10 = r10.f71316f
            long r5 = (long) r10
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 * r7
            r9.f71255a = r4
            java.lang.Object r10 = kotlinx.coroutines.n.l(r5, r9)
            if (r10 != r0) goto L2c
            goto L46
        L2c:
            androidx.compose.foundation.pager.f0 r10 = r9.f71256c
            androidx.compose.foundation.gestures.l r1 = r10.f4377k
            boolean r1 = r1.a()
            if (r1 != 0) goto L1b
            androidx.camera.view.c r1 = r10.f4370d
            int r1 = r1.d()
            int r1 = r1 + r4
            r9.f71255a = r3
            r5 = 6
            java.lang.Object r10 = androidx.compose.foundation.pager.f0.g(r10, r1, r2, r9, r5)
            if (r10 != r0) goto L1b
        L46:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.entity.masthead.compose.EntityMastheadRendererKt$MediaCarousel$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
