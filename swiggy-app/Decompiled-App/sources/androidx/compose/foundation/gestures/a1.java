package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.text.g2;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.activity.n0 f3339a = new androidx.activity.n0(22);
    public static final y0 b = new y0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x0 f3340c = new x0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final z0 f3341d = new z0();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(j1 j1Var, long j2, ContinuationImpl continuationImpl) {
        ScrollableKt$semanticsScrollBy$1 scrollableKt$semanticsScrollBy$1;
        Ref$FloatRef ref$FloatRef;
        j1 j1Var2;
        if (continuationImpl instanceof ScrollableKt$semanticsScrollBy$1) {
            scrollableKt$semanticsScrollBy$1 = (ScrollableKt$semanticsScrollBy$1) continuationImpl;
            int i2 = scrollableKt$semanticsScrollBy$1.f3210d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                scrollableKt$semanticsScrollBy$1.f3210d = i2 - Integer.MIN_VALUE;
            } else {
                scrollableKt$semanticsScrollBy$1 = new ScrollableKt$semanticsScrollBy$1(continuationImpl);
            }
        } else {
            scrollableKt$semanticsScrollBy$1 = new ScrollableKt$semanticsScrollBy$1(continuationImpl);
        }
        Object obj = scrollableKt$semanticsScrollBy$1.f3209c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = scrollableKt$semanticsScrollBy$1.f3210d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            ref$FloatRef = new Ref$FloatRef();
            MutatePriority mutatePriority = MutatePriority.Default;
            ScrollableKt$semanticsScrollBy$2 scrollableKt$semanticsScrollBy$2 = new ScrollableKt$semanticsScrollBy$2(j1Var, j2, ref$FloatRef, null);
            scrollableKt$semanticsScrollBy$1.f3208a = j1Var;
            scrollableKt$semanticsScrollBy$1.b = ref$FloatRef;
            scrollableKt$semanticsScrollBy$1.f3210d = 1;
            if (j1Var.f(mutatePriority, scrollableKt$semanticsScrollBy$2, scrollableKt$semanticsScrollBy$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            j1Var2 = j1Var;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref$FloatRef ref$FloatRef2 = scrollableKt$semanticsScrollBy$1.b;
            j1 j1Var3 = scrollableKt$semanticsScrollBy$1.f3208a;
            kotlin.l.b(obj);
            ref$FloatRef = ref$FloatRef2;
            j1Var2 = j1Var3;
        }
        return new androidx.compose.ui.geometry.b(j1Var2.h(ref$FloatRef.f87426a));
    }

    public static androidx.compose.ui.q b(g2 g2Var, Orientation orientation, boolean z, boolean z2, androidx.compose.foundation.interaction.l lVar) {
        return new w0(g2Var, orientation, z, z2, lVar);
    }
}
