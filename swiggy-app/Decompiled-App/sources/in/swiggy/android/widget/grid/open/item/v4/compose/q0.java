package in.swiggy.android.widget.grid.open.item.v4.compose;

import android.content.Context;
import android.graphics.Matrix;
import android.view.Surface;
import android.view.View;
import androidx.camera.camera2.internal.u1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4MediaType;
import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;
import in.swiggy.dls.im.componentkit.items.Priority;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u1 f72783a = new u1((androidx.compose.ui.q) androidx.compose.ui.n.b, (Function0) new in.swiggy.android.widget.dish.compose.kit.q(15), false);

    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 androidx.compose.runtime.i0, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    public static final void a(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar, final boolean z, final boolean z2, final boolean z3, final boolean z4, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        tVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(800941473);
        int i3 = i2 | (i0Var.g(tVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.h(z2) ? 256 : 128) | (i0Var.h(z3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z4) ? 16384 : 8192);
        if ((i2 & 196608) == 0) {
            i3 |= i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            in.swiggy.android.widget.grid.open.item.v4.compose.factory.y yVar = tVar.f72697h;
            Object obj = tVar.f72691a;
            if (yVar == null || !c(tVar)) {
                i0Var.j0(-1990523728);
                if (tVar.f72692c) {
                    i0Var.j0(-1990495549);
                    if (z4) {
                        i0Var.j0(-1990456365);
                        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
                        float fV0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(8.0f);
                        boolean zG = i0Var.g(context) | i0Var.g(obj) | i0Var.d(fV0);
                        Object objU = i0Var.U();
                        if (zG || objU == androidx.compose.runtime.l.f6605a) {
                            coil.request.i iVar = new coil.request.i(context);
                            iVar.f13340c = obj;
                            iVar.f13346i = coil.util.c.c(kotlin.collections.x.S(new coil.transform.a[]{new coil.transform.a(fV0)}));
                            objU = iVar.b();
                            i0Var.t0(objU);
                        }
                        obj = (coil.request.k) objU;
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-1990035757);
                        i0Var.s(false);
                    }
                    coil.compose.l.a(obj, tVar.b, qVar, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, ((i3 >> 9) & 896) | 1572864, 952);
                } else {
                    i0Var.j0(-1994585503);
                }
                i0Var.s(r9);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.k0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        switch (i4) {
                            case 0:
                                ((Integer) obj3).getClass();
                                q0.a(tVar, z, z2, z3, z4, qVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                            default:
                                ((Integer) obj3).getClass();
                                q0.a(tVar, z, z2, z3, z4, qVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(-1994585503);
                i0Var.s(false);
                b(yVar, tVar.f72691a, tVar.b, z, z2, z3, qVar, i0Var, ((i3 << 6) & 523264) | ((i3 << 3) & 3670016));
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    switch (i5) {
                        case 0:
                            ((Integer) obj3).getClass();
                            q0.a(tVar, z, z2, z3, z4, qVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            q0.a(tVar, z, z2, z3, z4, qVar, (androidx.compose.runtime.m) obj2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x0245  */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v40 */
    public static final void b(in.swiggy.android.widget.grid.open.item.v4.compose.factory.y yVar, String str, String str2, final boolean z, final boolean z2, final boolean z3, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        int i4;
        Object obj;
        float[] fArrA;
        float f2;
        float f3;
        boolean[] zArr;
        final in.swiggy.android.widget.grid.open.item.v4.compose.factory.y yVar2;
        boolean z4;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-997274002);
        if ((i2 & 6) == 0) {
            i3 = (i0Var3.g(yVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var3.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var3.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var3.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var3.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var3.h(z3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= i0Var3.g(qVar) ? 1048576 : 524288;
        }
        if (i0Var3.Z(i3 & 1, (i3 & 599187) != 599186)) {
            Context context = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
            z2 z2Var = AndroidCompositionLocals_androidKt.f7936f;
            View view = (View) i0Var3.k(z2Var);
            int i5 = i3 & 14;
            h1 h1VarW = androidx.compose.runtime.t.w(yVar, i0Var3);
            Object objU = i0Var3.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var3.t0(objU);
            }
            h1 h1Var = (h1) objU;
            View view2 = (View) i0Var3.k(z2Var);
            boolean zI = i0Var3.i(view2);
            int i6 = i3;
            Object objU2 = i0Var3.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.address.utils.d(view2, h1Var, 2);
                i0Var3.t0(objU2);
            }
            androidx.compose.runtime.j.e(view2, (Function1) objU2, i0Var3);
            final boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
            Object objU3 = i0Var3.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.m(0L));
                i0Var3.t0(objU3);
            }
            h1 h1Var2 = (h1) objU3;
            Object objU4 = i0Var3.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.p(null);
                i0Var3.t0(objU4);
            }
            final h1 h1Var3 = (h1) objU4;
            Object objU5 = i0Var3.U();
            if (objU5 == w0Var) {
                objU5 = androidx.compose.runtime.j.p(0);
                i0Var3.t0(objU5);
            }
            final g1 g1Var = (g1) objU5;
            Object objU6 = i0Var3.U();
            if (objU6 == w0Var) {
                objU6 = androidx.compose.runtime.j.p(0);
                i0Var3.t0(objU6);
            }
            final g1 g1Var2 = (g1) objU6;
            Object objU7 = i0Var3.U();
            if (objU7 == w0Var) {
                i4 = 1;
                int[] iArr = {0};
                i0Var3.t0(iArr);
                obj = iArr;
            } else {
                i4 = 1;
                obj = objU7;
            }
            int[] iArr2 = (int[]) obj;
            Object objU8 = i0Var3.U();
            Object obj2 = objU8;
            if (objU8 == w0Var) {
                int[] iArr3 = new int[2];
                iArr3[0] = 0;
                iArr3[i4] = 0;
                i0Var3.t0(iArr3);
                obj2 = iArr3;
            }
            int[] iArr4 = (int[]) obj2;
            Object objU9 = i0Var3.U();
            Object obj3 = objU9;
            if (objU9 == w0Var) {
                boolean[] zArr2 = new boolean[i4];
                zArr2[0] = i4;
                i0Var3.t0(zArr2);
                obj3 = zArr2;
            }
            boolean[] zArr3 = (boolean[]) obj3;
            h1 h1Var4 = yVar.f72576k;
            h1 h1Var5 = yVar.f72577l;
            boolean zBooleanValue2 = ((Boolean) ((w2) h1Var4).getValue()).booleanValue();
            boolean zG = i0Var3.g((in.swiggy.android.widget.grid.open.item.v4.compose.kit.c0) ((w2) h1Var5).getValue()) | i0Var3.f(((androidx.compose.ui.unit.m) h1Var2.getValue()).f8737a);
            Object objU10 = i0Var3.U();
            if (zG || objU10 == w0Var) {
                long j2 = ((androidx.compose.ui.unit.m) h1Var2.getValue()).f8737a;
                in.swiggy.android.widget.grid.open.item.v4.compose.kit.c0 c0Var = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.c0) ((w2) h1Var5).getValue();
                float f4 = (int) (j2 >> 32);
                float f5 = (int) (j2 & 4294967295L);
                if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f5 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fArrA = null;
                } else {
                    float f6 = c0Var.f72632c;
                    int i7 = c0Var.f72631a;
                    int i8 = c0Var.b;
                    Float fValueOf = Float.valueOf(f6);
                    if (f6 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fValueOf = null;
                    }
                    float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
                    int i9 = c0Var.f72633d;
                    boolean z5 = i9 == 90 || i9 == 270;
                    float f7 = z5 ? i8 : i7 * fFloatValue;
                    float f8 = z5 ? i7 * fFloatValue : i8;
                    if (f7 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f8 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fArrA = null;
                    } else {
                        float f9 = f7 / f8;
                        float f10 = f4 / f5;
                        if (i9 != 0 || Math.abs((f9 / f10) - 1.0f) > 0.01f) {
                            if (f9 > f10) {
                                f3 = f9 / f10;
                                f2 = 1.0f;
                            } else {
                                f2 = f10 / f9;
                                f3 = 1.0f;
                            }
                            Matrix matrix = new Matrix();
                            float f11 = f4 / 2.0f;
                            float f12 = f5 / 2.0f;
                            if (i9 != 0) {
                                matrix.postRotate(i9, f11, f12);
                            }
                            matrix.postScale(f3, f2, f11, f12);
                            fArrA = androidx.compose.ui.graphics.n0.a();
                            androidx.compose.ui.graphics.i0.n(matrix, fArrA);
                        } else {
                            fArrA = null;
                        }
                    }
                }
                objU10 = fArrA != null ? new androidx.compose.ui.graphics.n0(fArrA) : null;
                i0Var3.t0(objU10);
            }
            androidx.compose.ui.graphics.n0 n0Var = (androidx.compose.ui.graphics.n0) objU10;
            float[] fArr = n0Var != null ? n0Var.f7197a : null;
            boolean zI2 = i0Var3.i(zArr3);
            Object objU11 = i0Var3.U();
            if (zI2 || objU11 == w0Var) {
                objU11 = new in.swiggy.android.widget.faq.compose.a(zArr3, 11);
                i0Var3.t0(objU11);
            }
            androidx.compose.runtime.j.e(view, (Function1) objU11, i0Var3);
            Surface surface = (Surface) h1Var3.getValue();
            boolean zI3 = (i5 == 4) | i0Var3.i(context);
            Object objU12 = i0Var3.U();
            if (zI3 || objU12 == w0Var) {
                zArr = zArr3;
                yVar2 = yVar;
                androidx.activity.compose.c cVar = new androidx.activity.compose.c(yVar2, context, h1Var3, g1Var, g1Var2);
                i0Var3.t0(cVar);
                objU12 = cVar;
            } else {
                yVar2 = yVar;
                zArr = zArr3;
            }
            androidx.compose.runtime.j.d(yVar2, surface, (Function1) objU12, i0Var3);
            boolean zH = (i5 == 4) | ((57344 & i6) == 16384) | ((458752 & i6) == 131072) | ((i6 & 7168) == 2048) | i0Var3.h(zBooleanValue);
            Object objU13 = i0Var3.U();
            if (zH || objU13 == w0Var) {
                z4 = true;
                Function0 function0 = new Function0() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.l0
                    /* JADX WARN: Code duplicated, block: B:110:0x0157  */
                    /* JADX WARN: Code duplicated, block: B:111:0x015c  */
                    /* JADX WARN: Code duplicated, block: B:113:0x016c  */
                    /* JADX WARN: Code duplicated, block: B:114:0x0174  */
                    /* JADX WARN: Code duplicated, block: B:116:0x017a  */
                    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Surface surface2;
                        in.swiggy.dls.im.componentkit.items.r0 r0Var;
                        boolean z6;
                        Surface surface3 = (Surface) h1Var3.getValue();
                        in.swiggy.android.widget.grid.open.item.v4.compose.factory.y yVar3 = yVar2;
                        g1 g1Var3 = g1Var;
                        g1 g1Var4 = g1Var2;
                        if (surface3 != null) {
                            s2 s2Var = (s2) g1Var3;
                            if (s2Var.i() > 0) {
                                s2 s2Var2 = (s2) g1Var4;
                                if (s2Var2.i() > 0) {
                                    int i10 = s2Var.i();
                                    int i11 = s2Var2.i();
                                    if (!yVar3.f72575j) {
                                        in.swiggy.android.widget.grid.open.item.v4.compose.factory.j0 j0Var = yVar3.f72578m;
                                        if (!j0Var.s && i10 > 0 && i11 > 0) {
                                            j0Var.f72540f = i10;
                                            j0Var.f72541g = i11;
                                        }
                                    }
                                }
                            }
                        }
                        boolean z7 = yVar3.f72575j;
                        in.swiggy.android.widget.grid.open.item.v4.compose.factory.j0 j0Var2 = yVar3.f72578m;
                        if (!z7) {
                            boolean z8 = yVar3.f72573h;
                            boolean z9 = z2;
                            if (z8 != z9) {
                                yVar3.f72573h = z9;
                                if (z9) {
                                    j0Var2.b();
                                    j0Var2.q = true;
                                    com.google.android.exoplayer2.r rVar = j0Var2.f72542h;
                                    if (rVar != null) {
                                        rVar.pause();
                                    }
                                } else {
                                    j0Var2.q = false;
                                    j0Var2.d();
                                }
                            }
                        }
                        boolean z10 = yVar3.f72575j;
                        in.swiggy.android.widget.grid.open.item.v4.compose.factory.e0 e0Var = in.swiggy.android.widget.grid.open.item.v4.compose.factory.e0.f72517a;
                        in.swiggy.android.widget.grid.open.item.v4.compose.factory.g0 g0Var = in.swiggy.android.widget.grid.open.item.v4.compose.factory.g0.f72521a;
                        in.swiggy.android.widget.grid.open.item.v4.compose.factory.f0 f0Var = in.swiggy.android.widget.grid.open.item.v4.compose.factory.f0.f72519a;
                        if (!z10) {
                            boolean z11 = yVar3.f72574i;
                            boolean z12 = z3;
                            if (z11 != z12) {
                                yVar3.f72574i = z12;
                                if (z12) {
                                    if (j0Var2.n.equals(f0Var)) {
                                        j0Var2.b();
                                        j0Var2.n = g0Var;
                                        if (j0Var2.q) {
                                            z6 = j0Var2.r;
                                        } else if (j0Var2.f72545k) {
                                            com.google.android.exoplayer2.r rVar2 = j0Var2.f72542h;
                                            if (rVar2 != null ? rVar2.H() : true) {
                                                z6 = true;
                                            } else {
                                                z6 = false;
                                            }
                                        } else {
                                            z6 = false;
                                        }
                                        j0Var2.o = z6;
                                        j0Var2.p = z6;
                                        com.google.android.exoplayer2.r rVar3 = j0Var2.f72542h;
                                        if (rVar3 != null) {
                                            rVar3.pause();
                                        }
                                    }
                                } else if (j0Var2.n.equals(g0Var)) {
                                    j0Var2.n = f0Var;
                                    boolean z13 = j0Var2.o;
                                    j0Var2.o = false;
                                    j0Var2.p = false;
                                    if (z13 && j0Var2.f72545k) {
                                        Surface surface4 = j0Var2.f72539e;
                                        if (surface4 == null || !surface4.isValid()) {
                                            j0Var2.n = e0Var;
                                        } else {
                                            j0Var2.d();
                                        }
                                    } else {
                                        j0Var2.r = false;
                                    }
                                }
                            }
                        }
                        boolean z14 = z && zBooleanValue && surface3 != null && ((s2) g1Var3).i() > 0 && ((s2) g1Var4).i() > 0;
                        if (!yVar3.f72575j) {
                            if (z14) {
                                boolean z15 = j0Var2.s;
                                in.swiggy.dls.im.componentkit.items.e0 e0Var2 = j0Var2.f72536a;
                                if (!z15) {
                                    if (j0Var2.n.equals(e0Var)) {
                                        Surface surface5 = j0Var2.f72539e;
                                        if (surface5 != null && surface5.isValid()) {
                                            com.google.android.exoplayer2.r rVar4 = j0Var2.f72542h;
                                            if (j0Var2.p && j0Var2.f72545k && rVar4 != null) {
                                                j0Var2.n = f0Var;
                                                j0Var2.o = false;
                                                j0Var2.p = false;
                                                j0Var2.r = true;
                                                j0Var2.d();
                                            } else {
                                                if (rVar4 != null) {
                                                    j0Var2.releasePlayer();
                                                }
                                                j0Var2.n = f0Var;
                                                j0Var2.o = false;
                                                j0Var2.p = false;
                                                j0Var2.r = false;
                                                j0Var2.f72545k = false;
                                                if (!j0Var2.f72545k) {
                                                    j0Var2.f72545k = true;
                                                    if (j0Var2.n.equals(g0Var)) {
                                                        j0Var2.o = true;
                                                        j0Var2.r = true;
                                                    } else if (((Boolean) e0Var2.f83822h.invoke(MediaPlaybackIntent.AUTOMATIC)).booleanValue()) {
                                                        j0Var2.f72543i = true;
                                                        r0Var = e0Var2.f83819e;
                                                        if (r0Var != null) {
                                                            r0Var.m(j0Var2, Priority.Default);
                                                        }
                                                    } else {
                                                        j0Var2.b.invoke(Boolean.TRUE);
                                                    }
                                                }
                                            }
                                        }
                                    } else if (!j0Var2.f72545k && (surface2 = j0Var2.f72539e) != null && surface2.isValid()) {
                                        j0Var2.f72545k = true;
                                        if (j0Var2.n.equals(g0Var)) {
                                            j0Var2.o = true;
                                            j0Var2.r = true;
                                        } else if (((Boolean) e0Var2.f83822h.invoke(MediaPlaybackIntent.AUTOMATIC)).booleanValue()) {
                                            j0Var2.b.invoke(Boolean.TRUE);
                                        } else {
                                            j0Var2.f72543i = true;
                                            r0Var = e0Var2.f83819e;
                                            if (r0Var != null) {
                                                r0Var.m(j0Var2, Priority.Default);
                                            }
                                        }
                                    }
                                }
                            } else {
                                j0Var2.c();
                            }
                        }
                        return Unit.f87273a;
                    }
                };
                i0Var3.t0(function0);
                objU13 = function0;
            } else {
                z4 = true;
            }
            androidx.compose.runtime.j.k((Function0) objU13, i0Var3);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            androidx.compose.ui.q qVarThen = qVar.then(k0Var);
            Object objU14 = i0Var3.U();
            if (objU14 == w0Var) {
                objU14 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(27, h1Var2);
                i0Var3.t0(objU14);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.layout.f0.h(qVarThen, (Function1) objU14);
            boolean z6 = (i6 & 896) == 256 ? z4 : false;
            Object objU15 = i0Var3.U();
            if (z6 || objU15 == w0Var) {
                objU15 = new in.swiggy.android.header_widget.c(str2, 18);
                i0Var3.t0(objU15);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarH, false, (Function1) objU15);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function1);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean[] zArr4 = zArr;
            boolean zI4 = i0Var3.i(iArr4) | i0Var3.i(iArr2) | i0Var3.i(zArr4) | i0Var3.i(view) | i0Var3.g(h1VarW);
            Object objU16 = i0Var3.U();
            if (zI4 || objU16 == w0Var) {
                objU16 = new j0(iArr4, iArr2, view, zArr4, g1Var, g1Var2, h1Var3, h1VarW);
                i0Var3.t0(objU16);
            }
            f2.a(k0Var, fArr, (Function1) objU16, i0Var3, 54);
            if (!zBooleanValue2 || StringsKt.T(str)) {
                androidx.compose.runtime.i0 i0Var4 = i0Var3;
                i0Var4.j0(814869102);
                i0Var2 = i0Var4;
            } else {
                i0Var3.j0(823917599);
                coil.compose.l.a(str, null, k0Var, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var3, ((i6 >> 3) & 14) | 1573296, 952);
                i0Var2 = i0Var3;
            }
            i0Var2.s(false);
            i0Var2.s(z4);
            i0Var = i0Var2;
        } else {
            androidx.compose.runtime.i0 i0Var5 = i0Var3;
            i0Var5.c0();
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.card.compose.m0(yVar, str, str2, z, z2, z3, qVar, i2);
        }
    }

    public static final boolean c(in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar) {
        String str;
        tVar.getClass();
        return (!tVar.f72692c || tVar.f72697h == null || tVar.f72693d != OpenItemV4MediaType.VIDEO_THUMBNAIL || (str = tVar.f72696g) == null || StringsKt.T(str)) ? false : true;
    }

    public static final u1 d(boolean z, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(810015331);
        if (!z) {
            i0Var.s(false);
            return f72783a;
        }
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = androidx.compose.runtime.t.p(Boolean.FALSE);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        Object objU2 = i0Var.U();
        if (objU2 == w0Var) {
            objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
            i0Var.t0(objU2);
        }
        h1 h1Var2 = (h1) objU2;
        View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
        boolean zI = i0Var.i(view);
        Object objU3 = i0Var.U();
        if (zI || objU3 == w0Var) {
            objU3 = new in.swiggy.address.utils.d(view, h1Var2, 1);
            i0Var.t0(objU3);
        }
        androidx.compose.runtime.j.e(view, (Function1) objU3, i0Var);
        boolean z2 = ((Boolean) h1Var.getValue()).booleanValue() && !((Boolean) h1Var2.getValue()).booleanValue();
        Object objU4 = i0Var.U();
        if (objU4 == w0Var) {
            objU4 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(28, h1Var);
            i0Var.t0(objU4);
        }
        androidx.compose.ui.q qVarH = androidx.compose.ui.layout.i0.h(androidx.compose.ui.n.b, 0L, 0.3f, (Function1) objU4, 5);
        Object objU5 = i0Var.U();
        if (objU5 == w0Var) {
            objU5 = new in.swiggy.android.track.v4.ui.orderinfo.widgets.a(8, h1Var2);
            i0Var.t0(objU5);
        }
        u1 u1Var = new u1(qVarH, (Function0) objU5, z2);
        i0Var.s(false);
        return u1Var;
    }
}
