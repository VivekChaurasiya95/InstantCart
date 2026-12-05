package androidx.compose.animation.graphics.vector;

import androidx.collection.p0;
import androidx.collection.w0;
import androidx.compose.animation.core.q1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import kotlin.collections.e0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(q1 q1Var, x xVar, int i2, androidx.compose.runtime.m mVar, int i3) {
        Object obj;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8 = i2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1894587123);
        int i9 = i3 | (i0Var.g(q1Var) ? 4 : 2) | (i0Var.i(xVar) ? 32 : 16) | (i0Var.e(i8) ? 256 : 128) | (i0Var.g(this) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i9 & 1, (i9 & 1171) != 1170)) {
            boolean z2 = (i9 & 896) == 256;
            Object objU = i0Var.U();
            if (z2) {
                long[] jArr = w0.f2204a;
                p0 p0Var = new p0();
                b(p0Var, i8, 0);
                i0Var.t0(p0Var);
                obj = p0Var;
            } else {
                obj = objU;
                if (objU == androidx.compose.runtime.l.f6605a) {
                    long[] jArr2 = w0.f2204a;
                    p0 p0Var2 = new p0();
                    b(p0Var2, i8, 0);
                    i0Var.t0(p0Var2);
                    obj = p0Var2;
                }
            }
            p0 p0Var3 = (p0) obj;
            Object[] objArr = p0Var3.b;
            Object[] objArr2 = p0Var3.f2183c;
            long[] jArr3 = p0Var3.f2182a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j2 = jArr3[i10];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8;
                        int i12 = 8 - ((~(i10 - length)) >>> 31);
                        long j3 = j2;
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j3 & 255) < 128) {
                                int i14 = (i10 << 3) + i13;
                                Object obj2 = objArr[i14];
                                o oVar = (o) objArr2[i14];
                                String str = (String) obj2;
                                i6 = i11;
                                ArrayList arrayList = oVar.f2771a;
                                if (arrayList.size() > 1) {
                                    e0.t(arrayList, new d(0));
                                }
                                i5 = i13;
                                i7 = i10;
                                y2 y2VarA = oVar.a(q1Var, str, i8, i0Var, i9 & 910);
                                switch (str.hashCode()) {
                                    case -1721943862:
                                        if (!str.equals("translateX")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2781f = y2VarA;
                                        }
                                        break;
                                    case -1721943861:
                                        if (!str.equals("translateY")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2782g = y2VarA;
                                        }
                                        break;
                                    case -1143814757:
                                        if (!str.equals("fillAlpha")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2788m = y2VarA;
                                        }
                                        break;
                                    case -1141881952:
                                        if (!str.equals("fillColor")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2784i = y2VarA;
                                        }
                                        break;
                                    case -1121758502:
                                        if (!str.equals("trimPathOffset")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.p = y2VarA;
                                        }
                                        break;
                                    case -987906986:
                                        if (!str.equals("pivotX")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.b = y2VarA;
                                        }
                                        break;
                                    case -987906985:
                                        if (!str.equals("pivotY")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2778c = y2VarA;
                                        }
                                        break;
                                    case -908189618:
                                        if (!str.equals("scaleX")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2779d = y2VarA;
                                        }
                                        break;
                                    case -908189617:
                                        if (!str.equals("scaleY")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2780e = y2VarA;
                                        }
                                        break;
                                    case -170626757:
                                        if (!str.equals("trimPathStart")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.n = y2VarA;
                                        }
                                        break;
                                    case -40300674:
                                        if (!str.equals("rotation")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2777a = y2VarA;
                                        }
                                        break;
                                    case 1233923439:
                                        if (!str.equals("pathData")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2783h = y2VarA;
                                        }
                                        break;
                                    case 1903848966:
                                        if (!str.equals("strokeAlpha")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2787l = y2VarA;
                                        }
                                        break;
                                    case 1905781771:
                                        if (!str.equals("strokeColor")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2785j = y2VarA;
                                        }
                                        break;
                                    case 1924065902:
                                        if (!str.equals("strokeWidth")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.f2786k = y2VarA;
                                        }
                                        break;
                                    case 2136119284:
                                        if (!str.equals("trimPathEnd")) {
                                            defpackage.e.f("Unknown propertyName: ".concat(str));
                                            return;
                                        } else {
                                            y2VarA.getClass();
                                            xVar.o = y2VarA;
                                        }
                                        break;
                                    default:
                                        defpackage.e.f("Unknown propertyName: ".concat(str));
                                        return;
                                }
                            } else {
                                i5 = i13;
                                i6 = i11;
                                i7 = i10;
                            }
                            j3 >>= i6;
                            i13 = i5 + 1;
                            i8 = i2;
                            i10 = i7;
                            i11 = i6;
                        }
                        int i15 = i11;
                        z = false;
                        i4 = i10;
                        if (i12 == i15) {
                        }
                    } else {
                        i4 = i10;
                        z = false;
                    }
                    if (i4 != length) {
                        i10 = i4 + 1;
                        i8 = i2;
                    }
                }
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(this, q1Var, xVar, i2, i3);
        }
    }

    public abstract void b(p0 p0Var, int i2, int i3);

    public abstract int c();
}
