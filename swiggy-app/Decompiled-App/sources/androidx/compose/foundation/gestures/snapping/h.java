package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.r;
import androidx.compose.animation.core.u;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.v0;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(v0 v0Var, float f2, androidx.compose.animation.core.j jVar, u uVar, Function1 function1, ContinuationImpl continuationImpl) {
        SnapFlingBehaviorKt$animateDecay$1 snapFlingBehaviorKt$animateDecay$1;
        float f3;
        Ref$FloatRef ref$FloatRef;
        if (continuationImpl instanceof SnapFlingBehaviorKt$animateDecay$1) {
            snapFlingBehaviorKt$animateDecay$1 = (SnapFlingBehaviorKt$animateDecay$1) continuationImpl;
            int i2 = snapFlingBehaviorKt$animateDecay$1.f3446e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snapFlingBehaviorKt$animateDecay$1.f3446e = i2 - Integer.MIN_VALUE;
            } else {
                snapFlingBehaviorKt$animateDecay$1 = new SnapFlingBehaviorKt$animateDecay$1(continuationImpl);
            }
        } else {
            snapFlingBehaviorKt$animateDecay$1 = new SnapFlingBehaviorKt$animateDecay$1(continuationImpl);
        }
        Object obj = snapFlingBehaviorKt$animateDecay$1.f3445d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = snapFlingBehaviorKt$animateDecay$1.f3446e;
        if (i3 == 0) {
            l.b(obj);
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            boolean z = ((Number) jVar.b()).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            g gVar = new g(f2, ref$FloatRef2, v0Var, function1, 0);
            snapFlingBehaviorKt$animateDecay$1.b = jVar;
            snapFlingBehaviorKt$animateDecay$1.f3444c = ref$FloatRef2;
            snapFlingBehaviorKt$animateDecay$1.f3443a = f2;
            snapFlingBehaviorKt$animateDecay$1.f3446e = 1;
            if (r.e(jVar, uVar, !z, gVar, snapFlingBehaviorKt$animateDecay$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            f3 = f2;
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            f3 = snapFlingBehaviorKt$animateDecay$1.f3443a;
            ref$FloatRef = snapFlingBehaviorKt$animateDecay$1.f3444c;
            jVar = snapFlingBehaviorKt$animateDecay$1.b;
            l.b(obj);
        }
        return new a(new Float(f3 - ref$FloatRef.f87426a), jVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object b(v0 v0Var, float f2, float f3, androidx.compose.animation.core.j jVar, androidx.compose.animation.core.i iVar, Function1 function1, ContinuationImpl continuationImpl) {
        SnapFlingBehaviorKt$animateWithTarget$1 snapFlingBehaviorKt$animateWithTarget$1;
        float fFloatValue;
        androidx.compose.animation.core.j jVar2;
        Ref$FloatRef ref$FloatRef;
        float f4 = f2;
        if (continuationImpl instanceof SnapFlingBehaviorKt$animateWithTarget$1) {
            snapFlingBehaviorKt$animateWithTarget$1 = (SnapFlingBehaviorKt$animateWithTarget$1) continuationImpl;
            int i2 = snapFlingBehaviorKt$animateWithTarget$1.f3451f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                snapFlingBehaviorKt$animateWithTarget$1.f3451f = i2 - Integer.MIN_VALUE;
            } else {
                snapFlingBehaviorKt$animateWithTarget$1 = new SnapFlingBehaviorKt$animateWithTarget$1(continuationImpl);
            }
        } else {
            snapFlingBehaviorKt$animateWithTarget$1 = new SnapFlingBehaviorKt$animateWithTarget$1(continuationImpl);
        }
        SnapFlingBehaviorKt$animateWithTarget$1 snapFlingBehaviorKt$animateWithTarget$2 = snapFlingBehaviorKt$animateWithTarget$1;
        Object obj = snapFlingBehaviorKt$animateWithTarget$2.f3450e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = snapFlingBehaviorKt$animateWithTarget$2.f3451f;
        if (i3 == 0) {
            l.b(obj);
            Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
            fFloatValue = ((Number) jVar.b()).floatValue();
            Float f5 = new Float(f4);
            boolean z = ((Number) jVar.b()).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            g gVar = new g(f3, ref$FloatRef2, v0Var, function1, 1);
            snapFlingBehaviorKt$animateWithTarget$2.f3448c = jVar;
            snapFlingBehaviorKt$animateWithTarget$2.f3449d = ref$FloatRef2;
            snapFlingBehaviorKt$animateWithTarget$2.f3447a = f4;
            snapFlingBehaviorKt$animateWithTarget$2.b = fFloatValue;
            snapFlingBehaviorKt$animateWithTarget$2.f3451f = 1;
            if (r.f(jVar, f5, iVar, !z, gVar, snapFlingBehaviorKt$animateWithTarget$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            jVar2 = jVar;
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            float f6 = snapFlingBehaviorKt$animateWithTarget$2.b;
            float f7 = snapFlingBehaviorKt$animateWithTarget$2.f3447a;
            ref$FloatRef = snapFlingBehaviorKt$animateWithTarget$2.f3449d;
            jVar2 = snapFlingBehaviorKt$animateWithTarget$2.f3448c;
            l.b(obj);
            fFloatValue = f6;
            f4 = f7;
        }
        return new a(new Float(f4 - ref$FloatRef.f87426a), com.facebook.appevents.f.h(jVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, d(((Number) jVar2.b()).floatValue(), fFloatValue), 29));
    }

    public static final void c(androidx.compose.animation.core.h hVar, v0 v0Var, Function1 function1, float f2) {
        float fA;
        try {
            fA = v0Var.a(f2);
        } catch (CancellationException unused) {
            hVar.a();
            fA = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        function1.invoke(Float.valueOf(fA));
        if (Math.abs(f2 - fA) > 0.5f) {
            hVar.a();
        }
    }

    public static final float d(float f2, float f3) {
        if (f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f2 >= f3 : f2 <= f3) ? f2 : f3;
    }

    public static final int e(androidx.compose.foundation.lazy.u uVar) {
        return (int) (uVar.o == Orientation.Vertical ? uVar.e() & 4294967295L : uVar.e() >> 32);
    }
}
