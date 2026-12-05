package in.swiggy.android.composer.common;

import android.view.View;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class w {
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x0076  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0081  */
    /* JADX WARN: Code duplicated, block: B:53:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0091  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:78:0x0113  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void a(androidx.compose.ui.c cVar, long j2, Function0 function0, androidx.compose.ui.window.v vVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        Function0 function1;
        androidx.compose.ui.window.v vVar2;
        boolean z;
        androidx.compose.ui.c cVar2;
        androidx.compose.ui.window.v vVar3;
        y1 y1VarW;
        v vVar4;
        androidx.compose.ui.c cVar3;
        androidx.compose.ui.window.v vVar5;
        View view;
        int i5;
        i0 i0Var = (i0) mVar;
        i0Var.l0(72130976);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (i0Var.g(cVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.f(j2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function1 = function0;
            i4 |= i0Var.i(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                vVar2 = vVar;
                i4 |= i0Var.g(vVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i2 & 24576) != 0) {
                if (i0Var.i(fVar)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i4 |= i5;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i6 != 0) {
                    cVar = androidx.compose.ui.b.f6879a;
                }
                cVar3 = cVar;
                if (i7 != 0) {
                    vVar5 = new androidx.compose.ui.window.v(31, false, false, false);
                } else {
                    vVar5 = vVar2;
                }
                view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                Lifecycle lifecycle = ((LifecycleOwner) i0Var.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
                if (view.isAttachedToWindow() || view.getWindowToken() == null) {
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    } else {
                        vVar4 = new v(cVar3, j2, function0, vVar5, fVar, i2, i3, 0);
                    }
                } else if (lifecycle.getState().isAtLeast(Lifecycle.State.STARTED)) {
                    androidx.compose.ui.window.v vVar6 = vVar5;
                    androidx.compose.ui.window.f.b(cVar3, j2, function0, vVar6, fVar, i0Var, i4 & 65534, 0);
                    cVar2 = cVar3;
                    vVar3 = vVar6;
                } else {
                    y1VarW = i0Var.w();
                    if (y1VarW == null) {
                        return;
                    } else {
                        vVar4 = new v(cVar3, j2, function1, vVar5, fVar, i2, i3, 1);
                    }
                }
                y1VarW.f6839d = vVar4;
            }
            i0Var.c0();
            cVar2 = cVar;
            vVar3 = vVar2;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                vVar4 = new v(cVar2, j2, function0, vVar3, fVar, i2, i3, 2);
                y1VarW.f6839d = vVar4;
            }
        }
        i4 |= 3072;
        vVar2 = vVar;
        if ((i2 & 24576) != 0) {
            if (i0Var.i(fVar)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i4 |= i5;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i6 != 0) {
                cVar = androidx.compose.ui.b.f6879a;
            }
            cVar3 = cVar;
            if (i7 != 0) {
                vVar5 = new androidx.compose.ui.window.v(31, false, false, false);
            } else {
                vVar5 = vVar2;
            }
            view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            Lifecycle lifecycle2 = ((LifecycleOwner) i0Var.k(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            if (view.isAttachedToWindow()) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    vVar4 = new v(cVar3, j2, function0, vVar5, fVar, i2, i3, 0);
                }
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    vVar4 = new v(cVar3, j2, function0, vVar5, fVar, i2, i3, 0);
                }
            }
            y1VarW.f6839d = vVar4;
        }
        i0Var.c0();
        cVar2 = cVar;
        vVar3 = vVar2;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            vVar4 = new v(cVar2, j2, function0, vVar3, fVar, i2, i3, 2);
            y1VarW.f6839d = vVar4;
        }
    }
}
