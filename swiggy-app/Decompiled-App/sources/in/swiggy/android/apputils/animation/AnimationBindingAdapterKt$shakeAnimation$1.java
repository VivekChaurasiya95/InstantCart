package in.swiggy.android.apputils.animation;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@c(c = "in.swiggy.android.apputils.animation.AnimationBindingAdapterKt$shakeAnimation$1", f = "AnimationBindingAdapter.kt", l = {47, SkeinParameters.PARAM_TYPE_MESSAGE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AnimationBindingAdapterKt$shakeAnimation$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30269a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f30272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f30273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30274g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function0 f30275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f30276i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimationBindingAdapterKt$shakeAnimation$1(Function0 function0, View view, d dVar) {
        super(2, dVar);
        this.f30275h = function0;
        this.f30276i = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new AnimationBindingAdapterKt$shakeAnimation$1(this.f30275h, this.f30276i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AnimationBindingAdapterKt$shakeAnimation$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044  */
    /* JADX WARN: Code duplicated, block: B:16:0x008a  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f  */
    /* JADX WARN: Code duplicated, block: B:23:0x00aa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00aa -> B:7:0x0018). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.f30274g
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L38
            if (r1 == r4) goto L22
            if (r1 != r3) goto L1b
            int r1 = r13.b
            long r5 = r13.f30273f
            int r7 = r13.f30269a
            android.view.View r8 = r13.f30272e
            kotlin.l.b(r14)
        L18:
            r14 = r8
            goto Lad
        L1b:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r13)
            r13 = 0
            return r13
        L22:
            int r1 = r13.f30271d
            int r5 = r13.f30270c
            int r6 = r13.b
            long r7 = r13.f30273f
            int r9 = r13.f30269a
            android.view.View r10 = r13.f30272e
            kotlin.l.b(r14)
            r14 = r1
            r1 = r6
            r11 = r7
            r7 = r5
            r5 = r11
            r8 = r10
            goto L95
        L38:
            kotlin.l.b(r14)
            android.view.View r14 = r13.f30276i
            r5 = 500(0x1f4, double:2.47E-321)
            r1 = r3
            r6 = r5
            r5 = r2
        L42:
            if (r5 >= r1) goto Lb3
            android.content.Context r8 = r14.getContext()
            int r9 = in.swiggy.android.apputils.t.shake
            android.view.animation.Animation r8 = android.view.animation.AnimationUtils.loadAnimation(r8, r9)
            r14.startAnimation(r8)
            r8.getClass()
            r13.f30272e = r14
            r13.f30269a = r1
            r13.f30273f = r6
            r13.b = r5
            r13.f30270c = r5
            r13.f30271d = r2
            r13.f30274g = r4
            kotlinx.coroutines.m r9 = new kotlinx.coroutines.m
            kotlin.coroutines.d r10 = kotlin.coroutines.intrinsics.a.c(r13)
            r9.<init>(r4, r10)
            r9.t()
            androidx.compose.ui.input.pointer.b0 r10 = new androidx.compose.ui.input.pointer.b0
            r10.<init>(r8, r3)
            r9.v(r10)
            androidx.swiperefreshlayout.widget.i r10 = new androidx.swiperefreshlayout.widget.i
            r10.<init>(r9, r4)
            r8.setAnimationListener(r10)
            r8.start()
            java.lang.Object r8 = r9.s()
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r8 != r9) goto L8a
            goto L8c
        L8a:
            kotlin.Unit r8 = kotlin.Unit.f87273a
        L8c:
            if (r8 != r0) goto L8f
            goto La9
        L8f:
            r8 = r14
            r9 = r1
            r14 = r2
            r1 = r5
            r5 = r6
            r7 = r1
        L95:
            r13.f30272e = r8
            r13.f30269a = r9
            r13.f30273f = r5
            r13.b = r1
            r13.f30270c = r7
            r13.f30271d = r14
            r13.f30274g = r3
            java.lang.Object r14 = kotlinx.coroutines.n.l(r5, r13)
            if (r14 != r0) goto Laa
        La9:
            return r0
        Laa:
            r7 = r9
            goto L18
        Lad:
            int r1 = r1 + r4
            r11 = r5
            r5 = r1
            r1 = r7
            r6 = r11
            goto L42
        Lb3:
            kotlin.jvm.functions.Function0 r13 = r13.f30275h
            r13.invoke()
            kotlin.Unit r13 = kotlin.Unit.f87273a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.apputils.animation.AnimationBindingAdapterKt$shakeAnimation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
