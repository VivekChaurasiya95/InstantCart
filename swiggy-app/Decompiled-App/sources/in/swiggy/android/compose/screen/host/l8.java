package in.swiggy.android.compose.screen.host;

import android.content.Context;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import coil.memory.MemoryCache$Key;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dls.icon.IconColor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.graphics.m0 f35205a = new androidx.compose.ui.graphics.m0(0, 0, 9187343241974906880L, null, kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4292861927L)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4293651442L))));

    public static final void a(final c8 c8Var, final int i2, final int i3, final int i4, final boolean z, final Function2 function2, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i5) {
        int i6;
        boolean z2;
        androidx.compose.runtime.i0 i0Var;
        String str;
        androidx.compose.runtime.i0 i0Var2;
        com.airbnb.lottie.compose.l lVar;
        androidx.compose.ui.layout.n nVar;
        boolean z3;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-420445937);
        if ((i5 & 6) == 0) {
            i6 = (i0Var3.g(c8Var) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= i0Var3.e(i2) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= i0Var3.e(i3) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= i0Var3.e(i4) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i5 & 24576) == 0) {
            z2 = z;
            i6 |= i0Var3.h(z2) ? 16384 : 8192;
        } else {
            z2 = z;
        }
        if ((196608 & i5) == 0) {
            i6 |= i0Var3.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i5 & 1572864) == 0) {
            i6 |= i0Var3.g(qVar) ? 1048576 : 524288;
        }
        if (i0Var3.Z(i6 & 1, (599187 & i6) != 599186)) {
            String str2 = c8Var.f34738c;
            str2.getClass();
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str2), null, i0Var3, 0, 62);
            Integer numValueOf = Integer.valueOf(i2);
            com.airbnb.lottie.j value = lVarG.getValue();
            boolean zG = i0Var3.g(lVarG) | ((i6 & 458752) == 131072) | ((i6 & 112) == 32);
            Object objU = i0Var3.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                str = null;
                objU = new MenuBrandPagesKt$BrandPageLottie$1$1(lVarG, function2, i2, null);
                i0Var3.t0(objU);
            } else {
                str = null;
            }
            androidx.compose.runtime.j.i(numValueOf, value, (Function2) objU, i0Var3);
            com.airbnb.lottie.j value2 = lVarG.getValue();
            androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.f7679a;
            if (value2 != null || StringsKt.T(c8Var.f34739d)) {
                i0Var2 = i0Var3;
                lVar = lVarG;
                nVar = nVar2;
                z3 = false;
                i0Var2.j0(-1394868333);
            } else {
                i0Var3.j0(-1379776076);
                String str3 = str;
                lVar = lVarG;
                z3 = false;
                String strA = in.swiggy.android.widget.compose.kit.r.a(i3, i4, 248, null, c8Var.f34739d, false, false, false, false);
                String str4 = c8Var.f34740e;
                nVar = nVar2;
                coil.compose.l.a(strA, StringsKt.T(str4) ? str3 : str4, androidx.compose.ui.draw.n.b(qVar.then(androidx.compose.foundation.layout.n2.f3607c)), null, null, nVar, null, i0Var3, 1572864, 952);
                i0Var2 = i0Var3;
            }
            i0Var2.s(z3);
            androidx.compose.runtime.i0 i0Var4 = i0Var2;
            com.airbnb.lottie.compose.c.b(lVar.getValue(), androidx.compose.ui.draw.n.b(qVar.then(androidx.compose.foundation.layout.n2.f3607c)), z2, null, Integer.MAX_VALUE, false, nVar, false, i0Var4, ((i6 >> 6) & 896) | 1572864, 1572864, 4128696);
            i0Var = i0Var4;
        } else {
            i0Var = i0Var3;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.e8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l8.a(c8Var, i2, i3, i4, z, function2, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i5 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(List list, int i2, androidx.compose.runtime.y2 y2Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3) {
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(126019915);
        int i4 = i3 | (i0Var.i(list) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.g(y2Var) ? 256 : 128) | (i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            i0Var.j0(468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jC = androidx.compose.ui.graphics.a0.c(0.35f, wVar.Q1(), 14);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jQ1 = wVar2.Q1();
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(qVar, 1.0f), 3.0f);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(304335624);
            int i5 = 0;
            for (Object obj : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                androidx.compose.ui.q qVarC = androidx.compose.foundation.layout.n2.c(new androidx.compose.foundation.layout.r1(1.0f, true), 1.0f);
                androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
                androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarC, jC, u0Var);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                long j2 = jC;
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                if (i5 <= i2) {
                    i0Var.j0(2098556368);
                    androidx.compose.ui.q qVarH = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.n2.c(qVarH, 1.0f), 1.0f);
                    if (i5 == i2) {
                        i0Var.j0(2098793859);
                        boolean z2 = (i4 & 896) == 256;
                        Object objU = i0Var.U();
                        if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                            objU = new h5(y2Var, 2);
                            i0Var.t0(objU);
                        }
                        qVarH = androidx.compose.ui.graphics.i0.h(qVarH, (Function1) objU);
                        z = false;
                        i0Var.s(false);
                    } else {
                        z = false;
                        i0Var.j0(2099101162);
                        i0Var.s(false);
                    }
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarE.then(qVarH), jQ1, u0Var), i0Var, z ? 1 : 0);
                } else {
                    z = false;
                    i0Var.j0(2082069018);
                }
                i0Var.s(z);
                i0Var.s(true);
                i5 = i6;
                jC = j2;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(list, i2, y2Var, qVar, i3, 27);
        }
    }

    public static final void c(final m8 m8Var, final androidx.compose.runtime.y2 y2Var, final androidx.compose.runtime.y2 y2Var2, androidx.compose.runtime.y2 y2Var3, int i2, final Function2 function2, Function0 function0, Function0 function1, Function0 function3, Function0 function4, final Function0 function5, Function1 function6, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i3, int i4) {
        int i5;
        androidx.compose.runtime.y2 y2Var4;
        int i6;
        Function0 function7;
        androidx.compose.ui.q qVar2;
        Function0 function8;
        Function0 function9;
        androidx.compose.runtime.y2 y2Var5;
        androidx.compose.runtime.i0 i0Var;
        int i7;
        ArrayList arrayList;
        Object menuBrandPagesKt$MenuBrandPagesBackdrop$4$1;
        String str;
        final androidx.compose.foundation.pager.c cVar;
        String str2;
        Function0 function10 = function3;
        Function1 function11 = function6;
        m8Var.getClass();
        y2Var.getClass();
        y2Var2.getClass();
        y2Var3.getClass();
        function2.getClass();
        function0.getClass();
        function1.getClass();
        function10.getClass();
        function4.getClass();
        function5.getClass();
        function11.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1521360191);
        if ((i3 & 6) == 0) {
            i5 = (i0Var2.g(m8Var) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.g(y2Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            y2Var4 = y2Var2;
            i5 |= i0Var2.g(y2Var4) ? 256 : 128;
        } else {
            y2Var4 = y2Var2;
        }
        int i8 = i5;
        if ((i3 & 3072) == 0) {
            i8 |= i0Var2.g(y2Var3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i8 |= i0Var2.e(i2) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i8 |= i0Var2.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i3 & 1572864) == 0) {
            i8 |= i0Var2.i(function0) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i8 |= i0Var2.i(function1) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i8 |= i0Var2.i(function10) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i8 |= i0Var2.i(function4) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i6 = i4 | (i0Var2.i(function5) ? 4 : 2);
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var2.i(function11) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var2.g(qVar) ? 256 : 128;
        }
        int i9 = i6;
        if (i0Var2.Z(i8 & 1, ((i8 & 306783379) == 306783378 && (i9 & 147) == 146) ? false : true)) {
            List list = m8Var.f35242a;
            int i10 = m8Var.b;
            if (list.isEmpty()) {
                androidx.compose.runtime.y1 y1VarW = i0Var2.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new g8(m8Var, y2Var, y2Var4, y2Var3, i2, function2, function0, function1, function10, function4, function5, function11, qVar, i3, i4, 0);
                    return;
                }
                return;
            }
            y2Var5 = y2Var3;
            qVar2 = qVar;
            androidx.compose.runtime.h1 h1VarW = androidx.compose.runtime.t.w(Integer.valueOf(i10), i0Var2);
            androidx.compose.runtime.h1 h1VarW2 = androidx.compose.runtime.t.w(function2, i0Var2);
            int i11 = i8 & 14;
            boolean z = i11 == 4;
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new i2(m8Var, 4);
                i0Var2.t0(objU);
            }
            androidx.compose.foundation.pager.c cVarB = androidx.compose.foundation.pager.k0.b(0, (Function0) objU, i0Var2, 0, 3);
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = new LinkedHashSet();
                i0Var2.t0(objU2);
            }
            Set set = (Set) objU2;
            List list2 = list;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((c8) it.next()).f34737a);
            }
            boolean zI = (i11 == 4) | i0Var2.i(set) | i0Var2.i(context) | i0Var2.g(h1VarW2);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var) {
                i7 = 32;
                arrayList = arrayList2;
                MenuBrandPagesKt$MenuBrandPagesBackdrop$3$1 menuBrandPagesKt$MenuBrandPagesBackdrop$3$1 = new MenuBrandPagesKt$MenuBrandPagesBackdrop$3$1(m8Var, set, context, h1VarW2, null);
                i0Var2.t0(menuBrandPagesKt$MenuBrandPagesBackdrop$3$1);
                objU3 = menuBrandPagesKt$MenuBrandPagesBackdrop$3$1;
            } else {
                arrayList = arrayList2;
                i7 = 32;
            }
            androidx.compose.runtime.j.g(i0Var2, arrayList, (Function2) objU3);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.compose.menu.c.menu_brand_pages_page_state, new Object[]{Integer.valueOf(i10 + 1), Integer.valueOf(list.size())}, i0Var2);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.compose.menu.c.menu_brand_pages_content_description);
            boolean zG = i0Var2.g(r25) | i0Var2.g(h1VarW) | ((i9 & 112) == i7);
            int i12 = i8 & 29360128;
            boolean z2 = zG | (i12 == 8388608);
            Object objU4 = i0Var2.U();
            if (z2 || objU4 == w0Var) {
                str = strA;
                cVar = r25;
                menuBrandPagesKt$MenuBrandPagesBackdrop$4$1 = new MenuBrandPagesKt$MenuBrandPagesBackdrop$4$1(cVar, function6, function1, h1VarW, null);
                function11 = function6;
                str2 = strZ;
                function9 = function1;
                i0Var2.t0(menuBrandPagesKt$MenuBrandPagesBackdrop$4$1);
            } else {
                str = strA;
                menuBrandPagesKt$MenuBrandPagesBackdrop$4$1 = objU4;
                cVar = cVarB;
                str2 = strZ;
                function9 = function1;
                function11 = function6;
            }
            androidx.compose.runtime.j.i(cVar, function11, (Function2) menuBrandPagesKt$MenuBrandPagesBackdrop$4$1, i0Var2);
            boolean z3 = ((i8 & 7168) == 2048) | ((57344 & i8) == 16384);
            Object objU5 = i0Var2.U();
            if (z3 || objU5 == w0Var) {
                objU5 = new androidx.compose.foundation.lazy.b0(i2, y2Var5, 7);
                i0Var2.t0(objU5);
            }
            androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(androidx.compose.ui.draw.h.c(qVar2, (Function1) objU5), f35205a, null, 6);
            boolean zG2 = i0Var2.g(str);
            Object objU6 = i0Var2.U();
            if (zG2 || objU6 == w0Var) {
                objU6 = new s3(str, 3);
                i0Var2.t0(objU6);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarC, false, (Function1) objU6);
            boolean z4 = (i12 == 8388608) | ((3670016 & i8) == 1048576) | ((1879048192 & i8) == 536870912) | ((234881024 & i8) == 67108864);
            Object objU7 = i0Var2.U();
            if (z4 || objU7 == w0Var) {
                function8 = function0;
                function10 = function3;
                function7 = function4;
                objU7 = new j8(function8, function9, function7, function10);
                i0Var2.t0(objU7);
            } else {
                function8 = function0;
                function10 = function3;
                function7 = function4;
            }
            final String str3 = str2;
            i0Var = i0Var2;
            androidx.compose.foundation.layout.z2.a(androidx.compose.ui.input.pointer.f0.a(qVarB, list, (PointerInputEventHandler) objU7), null, false, androidx.compose.runtime.internal.g.d(-297890027, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.screen.host.h8
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    int i13 = 1;
                    androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var3.k(androidx.compose.ui.platform.i1.f8066h);
                        final int iS = dVar.S(yVar.d());
                        final int iS2 = dVar.S(yVar.c());
                        final Context context2 = (Context) i0Var3.k(AndroidCompositionLocals_androidKt.b);
                        final m8 m8Var2 = m8Var;
                        Integer numValueOf = Integer.valueOf(m8Var2.b);
                        boolean zG3 = i0Var3.g(m8Var2);
                        androidx.compose.foundation.pager.f0 f0Var = cVar;
                        boolean zG4 = zG3 | i0Var3.g(f0Var);
                        Object objU8 = i0Var3.U();
                        androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                        if (zG4 || objU8 == w0Var2) {
                            objU8 = new MenuBrandPagesKt$MenuBrandPagesBackdrop$8$1$1(m8Var2, f0Var, null);
                            i0Var3.t0(objU8);
                        }
                        androidx.compose.runtime.j.i(f0Var, numValueOf, (Function2) objU8, i0Var3);
                        androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
                        androidx.compose.ui.q qVarB2 = androidx.compose.ui.draw.n.b(k0Var);
                        final String str4 = str3;
                        final Function2 function12 = function2;
                        androidx.compose.foundation.pager.g.a(f0Var, qVarB2, null, null, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(1711561686, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.compose.screen.host.i8
                            /* JADX WARN: Code duplicated, block: B:47:0x015a  */
                            @Override // kotlin.jvm.functions.d
                            public final Object invoke(Object obj4, Object obj5, Object obj6, Object obj7) {
                                androidx.compose.ui.q qVarA;
                                androidx.compose.runtime.i0 i0Var4;
                                c8 c8Var;
                                androidx.compose.runtime.w0 w0Var3;
                                boolean z5;
                                String strA2;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj6;
                                int iIntValue3 = ((Integer) obj7).intValue();
                                ((androidx.compose.foundation.pager.a0) obj4).getClass();
                                m8 m8Var3 = m8Var2;
                                List list3 = m8Var3.f35242a;
                                int i14 = m8Var3.b;
                                c8 c8Var2 = (c8) CollectionsKt.W(iIntValue2, list3);
                                if (c8Var2 == null) {
                                    return Unit.f87273a;
                                }
                                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                                androidx.compose.runtime.w0 w0Var4 = androidx.compose.runtime.l.f6605a;
                                if (iIntValue2 == i14) {
                                    androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar3;
                                    i0Var5.j0(-717111741);
                                    String str5 = str4;
                                    boolean zG5 = i0Var5.g(str5);
                                    Object objU9 = i0Var5.U();
                                    Object obj8 = objU9;
                                    if (zG5 || objU9 == w0Var4) {
                                        s3 s3Var = new s3(str5, 2);
                                        i0Var5.t0(s3Var);
                                        obj8 = s3Var;
                                    }
                                    qVarA = androidx.compose.ui.semantics.r.b(nVar, false, (Function1) obj8);
                                    i0Var5.s(false);
                                } else {
                                    androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar3;
                                    i0Var6.j0(-716972148);
                                    Object objU10 = i0Var6.U();
                                    if (objU10 == w0Var4) {
                                        objU10 = new a8(3);
                                        i0Var6.t0(objU10);
                                    }
                                    qVarA = androidx.compose.ui.semantics.r.a(nVar, (Function1) objU10);
                                    i0Var6.s(false);
                                }
                                androidx.compose.foundation.layout.k0 k0Var2 = androidx.compose.foundation.layout.n2.f3607c;
                                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                                androidx.compose.runtime.i0 i0Var7 = (androidx.compose.runtime.i0) mVar3;
                                int iHashCode = Long.hashCode(i0Var7.T);
                                androidx.compose.runtime.internal.k kVarM = i0Var7.m();
                                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(mVar3, k0Var2);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function13 = androidx.compose.ui.node.f.b;
                                androidx.compose.runtime.i0 i0Var8 = (androidx.compose.runtime.i0) mVar3;
                                i0Var8.n0();
                                if (i0Var8.S) {
                                    i0Var8.l(function13);
                                } else {
                                    i0Var8.w0();
                                }
                                androidx.compose.runtime.j.r(mVar3, z0VarD, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(mVar3, kVarM, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(mVar3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(mVar3, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(mVar3, qVarD, androidx.compose.ui.node.f.f7794d);
                                int i15 = k8.f35158a[c8Var2.b.ordinal()];
                                int i16 = iS;
                                int i17 = iS2;
                                Function2 function14 = function12;
                                if (i15 == 1) {
                                    i0Var4 = i0Var8;
                                    i0Var4.j0(-519557734);
                                    List list4 = m8Var3.f35242a;
                                    if (list4.isEmpty()) {
                                        c8Var = null;
                                    } else {
                                        c8Var = (c8) CollectionsKt.W(iIntValue2 == 0 ? list4.size() - 1 : iIntValue2 - 1, list4);
                                    }
                                    if (c8Var == null) {
                                        w0Var3 = w0Var4;
                                        z5 = true;
                                        strA2 = null;
                                    } else {
                                        if (c8Var.b != MenuBrandPageMediaType.Image) {
                                            c8Var = null;
                                        }
                                        if (c8Var != null) {
                                            String str6 = c8Var.f34738c;
                                            w0Var3 = w0Var4;
                                            z5 = true;
                                            strA2 = in.swiggy.android.widget.compose.kit.r.a(i16, i17, 248, null, str6, false, false, false, false);
                                        } else {
                                            w0Var3 = w0Var4;
                                            z5 = true;
                                            strA2 = null;
                                        }
                                    }
                                    coil.request.i iVar = new coil.request.i(context2);
                                    String str7 = strA2;
                                    iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(i16, i17, 248, null, c8Var2.f34738c, false, false, false, false);
                                    if (str7 != null) {
                                        iVar.s = new MemoryCache$Key(str7);
                                    }
                                    iVar.c(0);
                                    coil.request.k kVarB = iVar.b();
                                    String str8 = c8Var2.f34740e;
                                    if (StringsKt.T(str8)) {
                                        str8 = null;
                                    }
                                    androidx.compose.ui.q qVarThen = qVarA.then(k0Var2);
                                    boolean z6 = (i0Var4.g(function14) ? 1 : 0) | (((((iIntValue3 & 112) ^ 48) <= 32 || !i0Var4.e(iIntValue2)) && (iIntValue3 & 48) != 32) ? false : z5 ? 1 : 0);
                                    Object objU11 = i0Var4.U();
                                    if (z6 != 0 || objU11 == w0Var3) {
                                        objU11 = new androidx.compose.foundation.lazy.grid.e(iIntValue2, z5 ? 1 : 0, function14);
                                        i0Var4.t0(objU11);
                                    }
                                    coil.compose.l.b(kVarB, str8, qVarThen, null, null, null, (Function1) objU11, null, null, androidx.compose.ui.layout.o.f7679a, null, mVar3, 0, 6, 15224);
                                    i0Var4.s(false);
                                } else {
                                    if (i15 != 2) {
                                        throw defpackage.w.y(-1125140512, i0Var8, false);
                                    }
                                    i0Var8.j0(-1125099482);
                                    int i18 = iIntValue3 & 112;
                                    i0Var4 = i0Var8;
                                    l8.a(c8Var2, iIntValue2, i16, i17, m8Var3.f35244d && iIntValue2 == i14, function14, qVarA.then(k0Var2), mVar3, i18);
                                    i0Var4.s(false);
                                    z5 = true;
                                }
                                i0Var4.s(z5);
                                return Unit.f87273a;
                            }
                        }, i0Var3), i0Var3, 100687920, 16108);
                        i0Var3.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        long jB = wVar.B();
                        androidx.compose.runtime.y2 y2Var6 = y2Var2;
                        boolean zG5 = i0Var3.g(y2Var6) | i0Var3.f(jB);
                        Object objU9 = i0Var3.U();
                        if (zG5 || objU9 == w0Var2) {
                            objU9 = new androidx.compose.material.y1(y2Var6, jB);
                            i0Var3.t0(objU9);
                        }
                        androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.h.c(k0Var, (Function1) objU9), i0Var3, 0);
                        List list3 = m8Var2.f35242a;
                        int i14 = m8Var2.b;
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6885h;
                        androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        l8.b(list3, i14, y2Var, androidx.compose.foundation.layout.k.o(wVar2.a(nVar, gVar), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 178.0f, 2), i0Var3, 0);
                        if (m8Var2.f35243c) {
                            i0Var3.j0(-1033903269);
                            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, in.swiggy.android.compose.menu.c.menu_brand_pages_close_content_description);
                            androidx.compose.ui.q qVarP = androidx.compose.foundation.layout.n2.p(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 44.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 28.0f, 36.0f);
                            boolean zG6 = i0Var3.g(y2Var6);
                            Object objU10 = i0Var3.U();
                            if (zG6 || objU10 == w0Var2) {
                                objU10 = new h5(y2Var6, i13);
                                i0Var3.t0(objU10);
                            }
                            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarP, (Function1) objU10);
                            boolean zG7 = i0Var3.g(strA2);
                            Object objU11 = i0Var3.U();
                            if (zG7 || objU11 == w0Var2) {
                                objU11 = new s3(strA2, 1);
                                i0Var3.t0(objU11);
                            }
                            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(androidx.compose.ui.semantics.r.b(qVarH, false, (Function1) objU11), false, null, null, null, function5, 15);
                            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                            int iHashCode = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarK);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function13 = androidx.compose.ui.node.f.b;
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function13);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.accounts.utils.b.f29708d;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_20dp);
                                in.swiggy.android.accounts.utils.b.f29708d = bVar;
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, strA2, androidx.compose.foundation.layout.n1.h(-2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, false, i0Var3, 3456, 16);
                            i0Var3.s(true);
                        } else {
                            i0Var3.j0(-1047527955);
                        }
                        i0Var3.s(false);
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var2), i0Var, 3072, 6);
        } else {
            function7 = function4;
            qVar2 = qVar;
            function8 = function0;
            function9 = function1;
            y2Var5 = y2Var3;
            i0Var = i0Var2;
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new g8(m8Var, y2Var, y2Var2, y2Var5, i2, function2, function8, function9, function10, function7, function5, function11, qVar2, i3, i4, 1);
        }
    }

    public static final void d(final kotlinx.coroutines.flow.p0 p0Var, final androidx.compose.runtime.y2 y2Var, final androidx.compose.runtime.y2 y2Var2, final int i2, final Function2 function2, final Function0 function0, final Function0 function1, final Function0 function3, final Function0 function4, final Function0 function5, final Function1 function6, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i3) {
        p0Var.getClass();
        y2Var.getClass();
        y2Var2.getClass();
        function2.getClass();
        function0.getClass();
        function1.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1714272026);
        int i4 = i3 | (i0Var.i(p0Var) ? 4 : 2) | (i0Var.g(y2Var) ? 32 : 16) | (i0Var.e(i2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function1) ? 1048576 : 524288) | (i0Var.i(function3) ? 8388608 : 4194304) | (i0Var.i(function4) ? 67108864 : 33554432) | (i0Var.i(function5) ? 536870912 : 268435456);
        int i5 = 48 | (i0Var.i(function6) ? 4 : 2);
        int i6 = 1;
        if (i0Var.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 19) == 18) ? false : true)) {
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, i4 & 14, 7);
            boolean zG = i0Var.g(y2VarCollectAsStateWithLifecycle);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.t.h(new r6(y2VarCollectAsStateWithLifecycle, i6));
                i0Var.t0(objU);
            }
            androidx.compose.runtime.y2 y2Var3 = (androidx.compose.runtime.y2) objU;
            boolean zG2 = i0Var.g(y2VarCollectAsStateWithLifecycle);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.h(new r6(y2VarCollectAsStateWithLifecycle, 2));
                i0Var.t0(objU2);
            }
            c((m8) y2Var3.getValue(), (androidx.compose.runtime.y2) objU2, y2Var, y2Var2, i2, function2, function0, function1, function3, function4, function5, function6, qVar, i0Var, (i4 << 3) & 2147483520, ((i4 >> 27) & 14) | ((i5 << 3) & 112) | 384);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(y2Var, y2Var2, i2, function2, function0, function1, function3, function4, function5, function6, qVar, i3) { // from class: in.swiggy.android.compose.screen.host.f8
                public final /* synthetic */ androidx.compose.runtime.y2 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.y2 f34908c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f34909d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function2 f34910e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f34911f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function0 f34912g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f34913h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function0 f34914i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function0 f34915j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ Function1 f34916k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f34917l;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(385);
                    l8.d(this.f34907a, this.b, this.f34908c, this.f34909d, this.f34910e, this.f34911f, this.f34912g, this.f34913h, this.f34914i, this.f34915j, this.f34916k, this.f34917l, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
