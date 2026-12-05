package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.widget.compose.kit.a1;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70539a;
    public final Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f70539a = i2;
        this.b = obj;
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(c2 c2Var, k0 k0Var, y yVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2;
        int i3 = this.f70539a;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        Object obj = this.b;
        switch (i3) {
            case 0:
                c2Var.getClass();
                k0Var.getClass();
                a1 a1Var = k0Var.f69919d;
                yVar.getClass();
                i0 i0Var3 = (i0) mVar;
                i0Var3.l0(892666619);
                int i4 = (i2 & 6) == 0 ? i2 | (i0Var3.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 48) == 0) {
                    i4 |= i0Var3.g(k0Var) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i4 |= i0Var3.g(yVar) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i4 |= (i2 & 4096) == 0 ? i0Var3.g(this) : i0Var3.i(this) ? Barcode.FORMAT_PDF417 : 1024;
                }
                if (i0Var3.Z(i4 & 1, (i4 & 1171) != 1170)) {
                    in.swiggy.android.widget.discovery.facets.compose.kit.l lVar = (in.swiggy.android.widget.discovery.facets.compose.kit.l) c2Var;
                    in.swiggy.android.dls.imageloading.a aVar = (in.swiggy.android.dls.imageloading.a) obj;
                    y2 y2Var = a1Var.b;
                    float fFloatValue = y2Var != null ? ((Number) y2Var.getValue()).floatValue() : 1.0f;
                    boolean z = a1Var.f69847a;
                    int i5 = i4 & 896;
                    int i6 = i4 & 112;
                    boolean z2 = (i5 == 256) | (i6 == 32);
                    Object objU = i0Var3.U();
                    if (z2 || objU == w0Var) {
                        objU = new in.swiggy.android.instamartcommons.fragments.b(18, yVar, k0Var);
                        i0Var3.t0(objU);
                    }
                    Function2 function2 = (Function2) objU;
                    boolean z3 = (i5 == 256) | (i6 == 32);
                    Object objU2 = i0Var3.U();
                    if (z3 || objU2 == w0Var) {
                        objU2 = new androidx.compose.foundation.contextmenu.i(28, yVar, k0Var);
                        i0Var3.t0(objU2);
                    }
                    kotlin.jvm.functions.c cVar = (kotlin.jvm.functions.c) objU2;
                    boolean z4 = i5 == 256;
                    Object objU3 = i0Var3.U();
                    if (z4 || objU3 == w0Var) {
                        objU3 = new a(yVar, 0);
                        i0Var3.t0(objU3);
                    }
                    i0Var = i0Var3;
                    q.e(lVar, function2, cVar, (Function2) objU3, null, fFloatValue, z, null, null, false, null, null, aVar, null, i0Var, i4 & 14, 0, 12176);
                } else {
                    i0Var = i0Var3;
                    i0Var.c0();
                }
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 11, this, c2Var, k0Var, yVar);
                }
                break;
            case 1:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                i0 i0Var4 = (i0) mVar;
                i0Var4.l0(-101961353);
                int i7 = (i2 & 6) == 0 ? i2 | (i0Var4.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 48) == 0) {
                    i7 |= i0Var4.g(k0Var) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i7 |= i0Var4.g(yVar) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i7 |= (i2 & 4096) == 0 ? i0Var4.g(this) : i0Var4.i(this) ? Barcode.FORMAT_PDF417 : 1024;
                }
                if (i0Var4.Z(i7 & 1, (i7 & 1171) != 1170)) {
                    in.swiggy.android.widget.menu.filter.badge.compose.kit.j jVar = ((in.swiggy.android.widget.menu.filter.badge.compose.kit.k) c2Var).f75267f;
                    boolean z5 = k0Var.f69919d.f69847a;
                    int i8 = i7 & 896;
                    boolean z6 = i8 == 256;
                    Object objU4 = i0Var4.U();
                    if (z6 || objU4 == w0Var) {
                        objU4 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 10);
                        i0Var4.t0(objU4);
                    }
                    Function0 function0 = (Function0) objU4;
                    boolean z7 = i8 == 256;
                    Object objU5 = i0Var4.U();
                    if (z7 || objU5 == w0Var) {
                        objU5 = new in.swiggy.android.widget.im.cross.sell.compose.a(yVar, 11);
                        i0Var4.t0(objU5);
                    }
                    Function0 function1 = (Function0) objU5;
                    boolean z8 = i8 == 256;
                    Object objU6 = i0Var4.U();
                    if (z8 || objU6 == w0Var) {
                        objU6 = new a(yVar, 1);
                        i0Var4.t0(objU6);
                    }
                    Function2 function3 = (Function2) objU6;
                    boolean z9 = i8 == 256;
                    Object objU7 = i0Var4.U();
                    if (z9 || objU7 == w0Var) {
                        objU7 = new a(yVar, 2);
                        i0Var4.t0(objU7);
                    }
                    Function2 function4 = (Function2) objU7;
                    boolean z10 = i8 == 256;
                    Object objU8 = i0Var4.U();
                    if (z10 || objU8 == w0Var) {
                        objU8 = new in.swiggy.android.dogallery.ui.gallery.tab.a(yVar, 20);
                        i0Var4.t0(objU8);
                    }
                    kotlin.jvm.functions.c cVar2 = (kotlin.jvm.functions.c) objU8;
                    boolean z11 = i8 == 256;
                    Object objU9 = i0Var4.U();
                    if (z11 || objU9 == w0Var) {
                        objU9 = new a(yVar, 3);
                        i0Var4.t0(objU9);
                    }
                    Function2 function5 = (Function2) objU9;
                    boolean z12 = i8 == 256;
                    Object objU10 = i0Var4.U();
                    if (z12 || objU10 == w0Var) {
                        objU10 = new in.swiggy.android.widget.dish.compose.a(yVar, 6);
                        i0Var4.t0(objU10);
                    }
                    Function1 function6 = (Function1) objU10;
                    boolean z13 = i8 == 256;
                    Object objU11 = i0Var4.U();
                    if (z13 || objU11 == w0Var) {
                        objU11 = new in.swiggy.android.widget.dish.compose.a(yVar, 7);
                        i0Var4.t0(objU11);
                    }
                    i0Var2 = i0Var4;
                    in.swiggy.android.widget.menu.filter.badge.compose.p.e(jVar, z5, function0, function1, function3, function4, cVar2, function5, function6, (Function1) objU11, (in.swiggy.android.dls.imageloading.a) obj, null, i0Var2, 0);
                } else {
                    i0Var2 = i0Var4;
                    i0Var2.c0();
                }
                y1 y1VarW2 = i0Var2.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new t0(i2, 20, this, c2Var, k0Var, yVar);
                }
                break;
            default:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                i0 i0Var5 = (i0) mVar;
                i0Var5.l0(1978009662);
                int i9 = (i2 & 6) == 0 ? i2 | (i0Var5.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 48) == 0) {
                    i9 |= i0Var5.g(k0Var) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i9 |= i0Var5.g(yVar) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i9 |= i0Var5.g(this) ? Barcode.FORMAT_PDF417 : 1024;
                }
                if (i0Var5.Z(i9 & 1, (i9 & 1171) != 1170)) {
                    int i10 = i9 & 14;
                    int i11 = i9 << 3;
                    in.swiggy.android.widget.rdg.compose.f.a((in.swiggy.android.widget.rdg.compose.kit.j) c2Var, null, k0Var, yVar, (Function0) obj, i0Var5, i10 | (i11 & 896) | (i11 & 7168));
                } else {
                    i0Var5.c0();
                }
                y1 y1VarW3 = i0Var5.w();
                if (y1VarW3 != null) {
                    y1VarW3.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 9, this, c2Var, k0Var, yVar);
                }
                break;
        }
    }
}
