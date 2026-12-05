package in.swiggy.android.widget.rig.compose;

import androidx.compose.runtime.y1;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.rig.compose.kit.r1;
import in.swiggy.android.widget.rig.compose.kit.z1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.compose.kit.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77596a;
    public final Function0 b;

    public /* synthetic */ g(int i2, Function0 function0) {
        this.f77596a = i2;
        this.b = function0;
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        androidx.compose.runtime.i0 i0Var4;
        int i3 = this.f77596a;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
        switch (i3) {
            case 0:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar;
                i0Var5.l0(1860761921);
                int i4 = (i2 & 6) == 0 ? i2 | (i0Var5.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 48) == 0) {
                    i4 |= i0Var5.g(k0Var) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i4 |= i0Var5.g(yVar) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i4 |= i0Var5.g(this) ? Barcode.FORMAT_PDF417 : 1024;
                }
                if (i0Var5.Z(i4 & 1, (i4 & 1171) != 1170)) {
                    in.swiggy.android.widget.rig.compose.kit.m mVar2 = (in.swiggy.android.widget.rig.compose.kit.m) c2Var;
                    Function1 function1 = yVar.f69998a;
                    String strK = defpackage.w.k("rig-orderability-", mVar2.f77750c);
                    in.swiggy.android.widget.compose.kit.v vVar = new in.swiggy.android.widget.compose.kit.v(1.0f, null, 4);
                    int i5 = i4 & 14;
                    z = i5 == 4;
                    Object objU = i0Var5.U();
                    if (z || objU == w0Var) {
                        objU = new f(mVar2, 0);
                        i0Var5.t0(objU);
                    }
                    i0Var = i0Var5;
                    q.g(mVar2, function1, in.swiggy.android.widget.compose.kit.d0.c(nVar, strK, vVar, (Function0) objU, 4), k0Var, this.b, i0Var, ((i4 << 6) & 7168) | i5);
                } else {
                    i0Var = i0Var5;
                    i0Var.c0();
                }
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 19, this, c2Var, k0Var, yVar);
                }
                break;
            case 1:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar;
                i0Var6.l0(2138886033);
                int i6 = (i2 & 6) == 0 ? (i0Var6.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 48) == 0) {
                    i6 |= i0Var6.g(k0Var) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i6 |= i0Var6.g(yVar) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i6 |= i0Var6.g(this) ? Barcode.FORMAT_PDF417 : 1024;
                }
                if (i0Var6.Z(i6 & 1, (i6 & 1171) != 1170)) {
                    in.swiggy.android.widget.rig.compose.kit.w wVar = (in.swiggy.android.widget.rig.compose.kit.w) c2Var;
                    Function1 function2 = yVar.f69998a;
                    String strK2 = defpackage.w.k("rig-optimised-orderability-", wVar.f77830c);
                    in.swiggy.android.widget.compose.kit.v vVar2 = new in.swiggy.android.widget.compose.kit.v(1.0f, null, 4);
                    int i7 = i6 & 14;
                    z = i7 == 4;
                    Object objU2 = i0Var6.U();
                    if (z || objU2 == w0Var) {
                        objU2 = new f(wVar, 2);
                        i0Var6.t0(objU2);
                    }
                    i0Var2 = i0Var6;
                    c0.s(wVar, function2, in.swiggy.android.widget.compose.kit.d0.c(nVar, strK2, vVar2, (Function0) objU2, 4), k0Var, this.b, i0Var2, ((i6 << 6) & 7168) | i7);
                } else {
                    i0Var2 = i0Var6;
                    i0Var2.c0();
                }
                y1 y1VarW2 = i0Var2.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 20, this, c2Var, k0Var, yVar);
                }
                break;
            case 2:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar;
                i0Var7.l0(952527633);
                int i8 = (i2 & 6) == 0 ? i2 | (i0Var7.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 48) == 0) {
                    i8 |= i0Var7.g(k0Var) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i8 |= i0Var7.g(yVar) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i8 |= i0Var7.g(this) ? Barcode.FORMAT_PDF417 : 1024;
                }
                if (i0Var7.Z(i8 & 1, (i8 & 1171) != 1170)) {
                    r1 r1Var = (r1) c2Var;
                    Function1 function3 = yVar.f69998a;
                    String strK3 = defpackage.w.k("rig-thumbnail-orderability-", r1Var.f77788c);
                    in.swiggy.android.widget.compose.kit.v vVar3 = new in.swiggy.android.widget.compose.kit.v(1.0f, null, 4);
                    int i9 = i8 & 14;
                    z = i9 == 4;
                    Object objU3 = i0Var7.U();
                    if (z || objU3 == w0Var) {
                        objU3 = new f(r1Var, 4);
                        i0Var7.t0(objU3);
                    }
                    i0Var3 = i0Var7;
                    y0.a(r1Var, function3, in.swiggy.android.widget.compose.kit.d0.c(nVar, strK3, vVar3, (Function0) objU3, 4), k0Var, this.b, i0Var3, ((i8 << 6) & 7168) | i9);
                } else {
                    i0Var3 = i0Var7;
                    i0Var3.c0();
                }
                y1 y1VarW3 = i0Var3.w();
                if (y1VarW3 != null) {
                    y1VarW3.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 23, this, c2Var, k0Var, yVar);
                }
                break;
            default:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar;
                i0Var8.l0(-1745377807);
                int i10 = (i2 & 6) == 0 ? (i0Var8.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 48) == 0) {
                    i10 |= i0Var8.g(k0Var) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i10 |= i0Var8.g(yVar) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i10 |= i0Var8.g(this) ? Barcode.FORMAT_PDF417 : 1024;
                }
                if (i0Var8.Z(i10 & 1, (i10 & 1171) != 1170)) {
                    z1 z1Var = (z1) c2Var;
                    Function1 function4 = yVar.f69998a;
                    String strK4 = defpackage.w.k("rig-toing-orderability-", z1Var.f77855c);
                    in.swiggy.android.widget.compose.kit.v vVar4 = new in.swiggy.android.widget.compose.kit.v(1.0f, null, 4);
                    int i11 = i10 & 14;
                    z = i11 == 4;
                    Object objU4 = i0Var8.U();
                    if (z || objU4 == w0Var) {
                        objU4 = new f(z1Var, 5);
                        i0Var8.t0(objU4);
                    }
                    i0Var4 = i0Var8;
                    i1.a(z1Var, function4, in.swiggy.android.widget.compose.kit.d0.c(nVar, strK4, vVar4, (Function0) objU4, 4), k0Var, this.b, i0Var4, i11 | ((i10 << 6) & 7168));
                } else {
                    i0Var4 = i0Var8;
                    i0Var4.c0();
                }
                y1 y1VarW4 = i0Var4.w();
                if (y1VarW4 != null) {
                    y1VarW4.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 24, this, c2Var, k0Var, yVar);
                }
                break;
        }
    }
}
