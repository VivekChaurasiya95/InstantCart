package androidx.compose.foundation.gestures;

import android.os.Build;
import android.view.ViewConfiguration;
import androidx.compose.ui.input.pointer.PointerEventPass;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 extends s0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.network.d f3418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f3419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u1 f3420h;

    public r0(j1 j1Var, com.airbnb.lottie.network.d dVar, Function2 function2, androidx.compose.ui.unit.d dVar2) {
        super(j1Var, function2, dVar2);
        this.f3418f = dVar;
        this.f3419g = kotlinx.coroutines.channels.l.a(Integer.MAX_VALUE, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0157, code lost:
    
        if (r0.invoke(r1, r10) == r11) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(r0 r0Var, j1 j1Var, q0 q0Var, float f2, float f3, ContinuationImpl continuationImpl) {
        MouseWheelScrollingLogic$dispatchMouseWheelScroll$1 mouseWheelScrollingLogic$dispatchMouseWheelScroll$1;
        Ref$FloatRef ref$FloatRef;
        float f4;
        j1 j1Var2;
        r0 r0Var2 = r0Var;
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = r0Var2.f3430e;
        if (continuationImpl instanceof MouseWheelScrollingLogic$dispatchMouseWheelScroll$1) {
            mouseWheelScrollingLogic$dispatchMouseWheelScroll$1 = (MouseWheelScrollingLogic$dispatchMouseWheelScroll$1) continuationImpl;
            int i2 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$1.f3163f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mouseWheelScrollingLogic$dispatchMouseWheelScroll$1.f3163f = i2 - Integer.MIN_VALUE;
            } else {
                mouseWheelScrollingLogic$dispatchMouseWheelScroll$1 = new MouseWheelScrollingLogic$dispatchMouseWheelScroll$1(r0Var2, continuationImpl);
            }
        } else {
            mouseWheelScrollingLogic$dispatchMouseWheelScroll$1 = new MouseWheelScrollingLogic$dispatchMouseWheelScroll$1(r0Var2, continuationImpl);
        }
        MouseWheelScrollingLogic$dispatchMouseWheelScroll$1 mouseWheelScrollingLogic$dispatchMouseWheelScroll$2 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$1;
        Object obj = mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.f3161d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.f3163f;
        if (i3 != 0) {
            if (i3 == 1) {
                f4 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.f3160c;
                ref$FloatRef = mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.b;
                j1Var2 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.f3159a;
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
        ref$ObjectRefZ.f87429a = q0Var;
        long j2 = q0Var.b;
        long j3 = q0Var.f3412a;
        ((androidx.compose.ui.input.pointer.util.d) jVar.b).a(j2, Float.intBitsToFloat((int) (j3 >> 32)));
        ((androidx.compose.ui.input.pointer.util.d) jVar.f69783c).a(j2, Float.intBitsToFloat((int) (j3 & 4294967295L)));
        q0 q0VarJ = j(r0Var2.f3419g);
        if (q0VarJ != null) {
            long j4 = q0VarJ.b;
            long j5 = q0VarJ.f3412a;
            ((androidx.compose.ui.input.pointer.util.d) jVar.b).a(j4, Float.intBitsToFloat((int) (j5 >> 32)));
            ((androidx.compose.ui.input.pointer.util.d) jVar.f69783c).a(j4, Float.intBitsToFloat((int) (j5 & 4294967295L)));
            ref$ObjectRefZ.f87429a = ((q0) ref$ObjectRefZ.f87429a).a(q0VarJ);
        }
        Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
        float fG = j1Var.g(j1Var.e(((q0) ref$ObjectRefZ.f87429a).f3412a));
        ref$FloatRef2.f87426a = fG;
        if (d0.c(fG)) {
            return Unit.f87273a;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = com.facebook.appevents.f.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 30);
        r0Var2 = r0Var;
        MouseWheelScrollingLogic$dispatchMouseWheelScroll$3 mouseWheelScrollingLogic$dispatchMouseWheelScroll$3 = new MouseWheelScrollingLogic$dispatchMouseWheelScroll$3(ref$FloatRef2, ref$ObjectRef, ref$ObjectRefZ, f2, r0Var2, f3, j1Var, null);
        mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.f3159a = j1Var;
        mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.b = ref$FloatRef2;
        mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.f3160c = f3;
        mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.f3163f = 1;
        if (r0Var2.c(mouseWheelScrollingLogic$dispatchMouseWheelScroll$3, mouseWheelScrollingLogic$dispatchMouseWheelScroll$2) != coroutineSingletons) {
            ref$FloatRef = ref$FloatRef2;
            f4 = f3;
            j1Var2 = j1Var;
        }
        return coroutineSingletons;
        long jK = com.facebook.appevents.codeless.i.k(((androidx.compose.ui.input.pointer.util.d) jVar.b).b(Float.MAX_VALUE), ((androidx.compose.ui.input.pointer.util.d) jVar.f69783c).b(Float.MAX_VALUE));
        if (jK == 0) {
            float fD = j1Var2.d(Math.signum(ref$FloatRef.f87426a)) * Math.min(Math.abs(ref$FloatRef.f87426a) / 100.0f, f4) * 1000.0f;
            if (fD == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                jK = 0;
            } else {
                jK = j1Var2.f3376d == Orientation.Horizontal ? com.facebook.appevents.codeless.i.k(fD, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : com.facebook.appevents.codeless.i.k(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fD);
            }
        }
        Function2 function2 = r0Var2.b;
        androidx.compose.ui.unit.q qVar = new androidx.compose.ui.unit.q(jK);
        mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.f3159a = null;
        mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.b = null;
        mouseWheelScrollingLogic$dispatchMouseWheelScroll$2.f3163f = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object e(r0 r0Var, Ref$ObjectRef ref$ObjectRef, Ref$FloatRef ref$FloatRef, j1 j1Var, Ref$ObjectRef ref$ObjectRef2, long j2, ContinuationImpl continuationImpl) {
        MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1 mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1;
        j1 j1Var2;
        Ref$ObjectRef ref$ObjectRef3;
        r0 r0Var2;
        Ref$ObjectRef ref$ObjectRef4;
        Ref$FloatRef ref$FloatRef2;
        boolean z;
        if (continuationImpl instanceof MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1) {
            mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1 = (MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1) continuationImpl;
            int i2 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3180g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3180g = i2 - Integer.MIN_VALUE;
            } else {
                mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1 = new MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1(continuationImpl);
            }
        } else {
            mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1 = new MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1(continuationImpl);
        }
        Object objH = mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3179f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3180g;
        if (i3 == 0) {
            kotlin.l.b(objH);
            if (j2 < 0) {
                return Boolean.FALSE;
            }
            MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2 mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2 = new MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2(r0Var, null);
            mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3175a = r0Var;
            mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.b = ref$ObjectRef;
            mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3176c = ref$FloatRef;
            j1Var2 = j1Var;
            mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3177d = j1Var2;
            ref$ObjectRef3 = ref$ObjectRef2;
            mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3178e = ref$ObjectRef3;
            mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3180g = 1;
            objH = kotlinx.coroutines.f0.h(j2, mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2, mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
            r0Var2 = r0Var;
            ref$ObjectRef4 = ref$ObjectRef;
            ref$FloatRef2 = ref$FloatRef;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref$ObjectRef ref$ObjectRef5 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3178e;
            j1 j1Var3 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3177d;
            ref$FloatRef2 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3176c;
            ref$ObjectRef4 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.b;
            r0 r0Var3 = mouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$1.f3175a;
            kotlin.l.b(objH);
            ref$ObjectRef3 = ref$ObjectRef5;
            j1Var2 = j1Var3;
            r0Var2 = r0Var3;
        }
        q0 q0Var = (q0) objH;
        if (q0Var != null) {
            boolean z2 = ((q0) ref$ObjectRef4.f87429a).f3413c;
            long j3 = q0Var.f3412a;
            ref$ObjectRef4.f87429a = new q0(j3, q0Var.b, z2);
            ref$FloatRef2.f87426a = j1Var2.i(j1Var2.e(j3));
            ref$ObjectRef3.f87429a = com.facebook.appevents.f.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 30);
            in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = r0Var2.f3430e;
            long j4 = q0Var.b;
            long j5 = q0Var.f3412a;
            ((androidx.compose.ui.input.pointer.util.d) jVar.b).a(j4, Float.intBitsToFloat((int) (j5 >> 32)));
            ((androidx.compose.ui.input.pointer.util.d) jVar.f69783c).a(j4, Float.intBitsToFloat((int) (j5 & 4294967295L)));
            z = !d0.c(ref$FloatRef2.f87426a);
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static q0 j(kotlinx.coroutines.channels.b bVar) {
        q0 q0Var = null;
        kotlin.sequences.m mVarA = kotlin.sequences.o.a(new NonTouchScrollingLogicKt$untilNull$1(new p0(bVar, 0), null));
        while (mVarA.hasNext()) {
            q0 q0VarA = (q0) mVarA.next();
            if (q0Var != null) {
                q0VarA = q0Var.a(q0VarA);
            }
            q0Var = q0VarA;
        }
        return q0Var;
    }

    public final float f(i1 i1Var, float f2) {
        j1 j1Var = this.f3427a;
        long jH = j1Var.h(j1Var.d(f2));
        j1 j1Var2 = i1Var.f3361a;
        return j1Var.g(j1Var.e(j1Var2.c(j1Var2.f3383k, jH, 1)));
    }

    public final boolean g(androidx.compose.ui.input.pointer.j jVar) {
        long j2;
        androidx.compose.ui.unit.d dVar = this.f3428c;
        ViewConfiguration viewConfiguration = (ViewConfiguration) this.f3418f.b;
        int i2 = Build.VERSION.SDK_INT;
        float f2 = -(i2 > 26 ? s1.b(viewConfiguration) : dVar.v0(64.0f));
        float f3 = -(i2 > 26 ? s1.a(viewConfiguration) : dVar.v0(64.0f));
        List list = jVar.f7545a;
        androidx.compose.ui.geometry.b bVar = new androidx.compose.ui.geometry.b(0L);
        int size = list.size();
        boolean zD = false;
        int i3 = 0;
        while (true) {
            j2 = bVar.f6991a;
            if (i3 >= size) {
                break;
            }
            bVar = new androidx.compose.ui.geometry.b(androidx.compose.ui.geometry.b.g(j2, ((androidx.compose.ui.input.pointer.q) list.get(i3)).f7562j));
            i3++;
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) * f3)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) * f2)) & 4294967295L);
        j1 j1Var = this.f3427a;
        float fI = j1Var.i(j1Var.e(jFloatToRawIntBits));
        if (fI != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f1 f1Var = j1Var.f3374a;
            zD = fI > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? f1Var.d() : f1Var.b();
        }
        if (zD) {
            return !(this.f3419g.g(new q0(jFloatToRawIntBits, ((androidx.compose.ui.input.pointer.q) CollectionsKt.U(jVar.f7545a)).b, false)) instanceof kotlinx.coroutines.channels.g);
        }
        return this.f3429d;
    }

    public final void h(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2) {
        if (jVar.f7549f == 6) {
            List list = jVar.f7545a;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (((androidx.compose.ui.input.pointer.q) list.get(i2)).l()) {
                    return;
                }
            }
            if (pointerEventPass == PointerEventPass.Initial && this.f3429d) {
                g(jVar);
                s0.a(jVar);
            }
            if (pointerEventPass == PointerEventPass.Main && !this.f3429d && g(jVar)) {
                s0.a(jVar);
            }
        }
    }

    public final void i(kotlinx.coroutines.d0 d0Var) {
        if (this.f3420h == null) {
            this.f3420h = kotlinx.coroutines.n.w(d0Var, null, null, new MouseWheelScrollingLogic$startReceivingEvents$1(this, null), 3);
        }
    }
}
