package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.ui.platform.t1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final StackTraceElement[] f7596a = new StackTraceElement[0];

    public static final boolean a(q qVar) {
        return (qVar.l() || qVar.f7560h || !qVar.f7556d) ? false : true;
    }

    public static final boolean b(q qVar) {
        return !qVar.f7560h && qVar.f7556d;
    }

    public static final boolean c(q qVar) {
        return (qVar.l() || !qVar.f7560h || qVar.f7556d) ? false : true;
    }

    public static final boolean d(q qVar) {
        return qVar.f7560h && !qVar.f7556d;
    }

    public static final boolean e(long j2, q qVar) {
        long j3 = qVar.f7555c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return (fIntBitsToFloat2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) | (fIntBitsToFloat > ((float) i2)) | (fIntBitsToFloat < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) | (fIntBitsToFloat2 > ((float) i3));
    }

    public static final boolean f(q qVar, long j2, long j3) {
        int i2 = qVar.f7561i == 1 ? 1 : 0;
        long j4 = qVar.f7555c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
        float f2 = i2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j3 >> 32)) * f2;
        float f3 = ((int) (j2 >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j3 & 4294967295L)) * f2;
        return (fIntBitsToFloat > f3) | (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j2 & 4294967295L)) + fIntBitsToFloat4);
    }

    public static final boolean g(int i2) {
        return (i2 & 1) != 0;
    }

    public static final androidx.compose.ui.q h(androidx.compose.ui.q qVar, final androidx.compose.ui.viewinterop.c cVar) {
        x xVar = new x();
        xVar.b = new Function1<MotionEvent, Boolean>() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean zDispatchTouchEvent;
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                androidx.compose.ui.viewinterop.c cVar2 = cVar;
                switch (actionMasked) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = cVar2.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        zDispatchTouchEvent = cVar2.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
            }
        };
        b0 b0Var = new b0();
        b0 b0Var2 = xVar.f7593c;
        if (b0Var2 != null) {
            b0Var2.b = null;
        }
        xVar.f7593c = b0Var;
        b0Var.b = xVar;
        cVar.setOnRequestDisallowInterceptTouchEvent$ui(b0Var);
        return qVar.then(xVar);
    }

    public static androidx.compose.ui.q i(androidx.compose.ui.q qVar, final Function1 function1) {
        return androidx.compose.ui.j.a(qVar, t1.a(), new kotlin.jvm.functions.c() { // from class: androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$2
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                ((Number) obj3).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(374375707);
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new x();
                    i0Var.t0(objU);
                }
                x xVar = (x) objU;
                xVar.b = function1;
                b0 b0Var = xVar.f7593c;
                if (b0Var != null) {
                    b0Var.b = null;
                }
                xVar.f7593c = null;
                i0Var.s(false);
                return xVar;
            }
        });
    }

    public static final long j(q qVar) {
        return l(qVar, false);
    }

    public static final long k(q qVar) {
        return l(qVar, true);
    }

    public static final long l(q qVar, boolean z) {
        long jF = androidx.compose.ui.geometry.b.f(qVar.f7555c, qVar.f7559g);
        if (z || !qVar.l()) {
            return jF;
        }
        return 0L;
    }

    public static final boolean m(q qVar) {
        return !androidx.compose.ui.geometry.b.b(l(qVar, true), 0L);
    }
}
