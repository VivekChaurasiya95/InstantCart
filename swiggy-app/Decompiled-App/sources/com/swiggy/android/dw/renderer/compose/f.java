package com.swiggy.android.dw.renderer.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.model.v2.w;
import com.swiggy.android.dw.schema.properties.e0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {
    public static final void a(final m1 m1Var, w wVar, q qVar, List list, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        w wVar2;
        int i4;
        q qVar2;
        int i5;
        List list2;
        int i6;
        final w wVar3;
        final q qVar3;
        final List list3;
        y1 y1VarW;
        Function2 function2;
        m1Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1211388339);
        int i7 = i2 | (i0Var.i(m1Var) ? 4 : 2);
        int i8 = i3 & 2;
        if (i8 != 0) {
            i4 = i7 | 48;
            wVar2 = wVar;
        } else {
            wVar2 = wVar;
            i4 = i7 | (i0Var.i(wVar2) ? 32 : 16);
        }
        int i9 = i3 & 4;
        if (i9 != 0) {
            i5 = i4 | 384;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i5 = i4 | (i0Var.g(qVar2) ? 256 : 128);
        }
        int i10 = i3 & 8;
        if (i10 != 0) {
            i6 = i5 | 3072;
            list2 = list;
        } else {
            list2 = list;
            i6 = i5 | (i0Var.i(list2) ? Barcode.FORMAT_PDF417 : 1024);
        }
        if (i0Var.Z(i6 & 1, (i6 & 1171) != 1170)) {
            wVar3 = null;
            if (i8 == 0) {
                wVar3 = wVar2;
            }
            qVar3 = i9 != 0 ? androidx.compose.ui.n.b : qVar2;
            list3 = i10 != 0 ? EmptyList.f87280a : list2;
            h hVar = (h) i0Var.k(c.f25494a);
            Function1 function1 = (Function1) i0Var.k(o.f25522a);
            float fL0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).l0();
            List list4 = m1Var.b().r;
            e0.Companion.getClass();
            boolean zB = !list4.contains(new e0(1)) ? true : in.swiggy.android.feature.home.bookinghud.f.B(m1Var);
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zB) {
                i0Var.j0(2138275509);
                i0Var.s(false);
                z2 z2Var = o.f25523c;
                boolean z = ((Boolean) i0Var.k(z2Var)).booleanValue() && m1Var.b().f26057h && m1Var.b().f26062m > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (function1 == null || m1Var.b().f26057h) {
                    i0Var.j0(2138275509);
                } else {
                    i0Var.j0(2140856786);
                    boolean zG = i0Var.g(function1) | i0Var.i(list3) | i0Var.d(fL0);
                    Object objU = i0Var.U();
                    if (zG || objU == w0Var) {
                        objU = new d(function1, list3, fL0, 1);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.k((Function0) objU, i0Var);
                }
                i0Var.s(false);
                String strA = m1Var.a();
                boolean zI = i0Var.i(m1Var) | i0Var.i(hVar);
                Object objU2 = i0Var.U();
                if (zI || objU2 == w0Var) {
                    objU2 = new MappedViewKt$MappedView$4$1(m1Var, hVar, 0);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.g(i0Var, strA, (Function2) objU2);
                androidx.compose.runtime.j.b(new w1[]{o.b.a(list3), z2Var.a(Boolean.valueOf(z))}, androidx.compose.runtime.internal.g.d(1394504077, new androidx.compose.foundation.text.contextmenu.provider.d(m1Var, wVar3, qVar3, hVar), i0Var), i0Var, 56);
            } else {
                i0Var.j0(2140543221);
                if (function1 != null) {
                    i0Var.j0(2140573322);
                    boolean zG2 = i0Var.g(function1) | i0Var.i(list3) | i0Var.d(fL0);
                    Object objU3 = i0Var.U();
                    if (zG2 || objU3 == w0Var) {
                        objU3 = new d(function1, list3, fL0, 0);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.runtime.j.k((Function0) objU3, i0Var);
                } else {
                    i0Var.j0(2138275509);
                }
                i0Var.s(false);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i11 = 0;
                function2 = new Function2(m1Var, wVar3, qVar3, list3, i2, i3, i11) { // from class: com.swiggy.android.dw.renderer.compose.e

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f25498a;
                    public final /* synthetic */ m1 b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ w f25499c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ q f25500d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ List f25501e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f25502f;

                    {
                        this.f25498a = i11;
                        this.f25502f = i3;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f25498a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(1);
                                f.a(this.b, this.f25499c, this.f25500d, this.f25501e, (androidx.compose.runtime.m) obj, iT, this.f25502f);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(1);
                                f.a(this.b, this.f25499c, this.f25500d, this.f25501e, (androidx.compose.runtime.m) obj, iT2, this.f25502f);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        wVar3 = wVar2;
        qVar3 = qVar2;
        list3 = list2;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i12 = 1;
            function2 = new Function2(m1Var, wVar3, qVar3, list3, i2, i3, i12) { // from class: com.swiggy.android.dw.renderer.compose.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f25498a;
                public final /* synthetic */ m1 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ w f25499c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ q f25500d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ List f25501e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f25502f;

                {
                    this.f25498a = i12;
                    this.f25502f = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f25498a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            f.a(this.b, this.f25499c, this.f25500d, this.f25501e, (androidx.compose.runtime.m) obj, iT, this.f25502f);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            f.a(this.b, this.f25499c, this.f25500d, this.f25501e, (androidx.compose.runtime.m) obj, iT2, this.f25502f);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }
}
