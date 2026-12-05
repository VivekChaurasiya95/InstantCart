package in.swiggy.android.composer.feature.shoppingList.ui;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.core.j0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.lazy.s;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.g1;
import androidx.compose.foundation.text.selection.s0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.focus.r;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.input.y;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.composer.feature.referral.ui.l0;
import in.swiggy.android.dls.compose.inputfield.model.x;
import in.swiggy.android.dls.compose.inputfield.model.z;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.imshoppinglist.fragments.ShoppingListFragment;
import in.swiggy.dls.componentkit.checkbox.DlsCheckBoxSize;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f38916a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(26), false, 1403923679);
    public static final androidx.compose.runtime.internal.f b = new androidx.compose.runtime.internal.f(new yf(18), false, 847171866);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f38917c = new androidx.compose.runtime.internal.f(new yf(19), false, 2050686380);

    public static final void a(q qVar, int i2, String str, Function0 function0, m mVar, int i3, int i4) {
        q qVar2;
        int i5;
        String str2;
        int i6;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(784907089);
        int i7 = i4 & 1;
        if (i7 != 0) {
            i5 = i3 | 6;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i5 = (i0Var.g(qVar2) ? 4 : 2) | i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var.e(i2) ? 32 : 16;
        }
        int i8 = i4 & 4;
        if (i8 != 0) {
            i6 = i5 | 384;
            str2 = str;
        } else {
            str2 = str;
            i6 = i5 | (i0Var.g(str2) ? 256 : 128);
        }
        if ((i3 & 3072) == 0) {
            i6 |= i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i6 & 1, (i6 & 1171) != 1170)) {
            q qVar3 = i7 != 0 ? n.b : qVar2;
            if (i8 != 0) {
                str2 = null;
            }
            Resources resources = ((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)).getResources();
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jR0 = wVar.r0();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            q qVarM = z2.m(p.d(n2.w(n2.e(p.d(qVar3, jR0, u0Var), 1.0f), null, 3), a0.f7009e, u0Var));
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            u.b(androidx.compose.foundation.layout.k.k(qVarM, 16.0f), null, 0L, 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(1113588877, new je(function0, resources, str2, i2, 8), i0Var), i0Var, 1572864, 62);
            qVar2 = qVar3;
        } else {
            i0Var.c0();
        }
        String str3 = str2;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.c(qVar2, i2, str3, function0, i3, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x021e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0231  */
    public static final void b(List list, Function1 function1, m mVar, int i2) {
        Function1 function2;
        int i3;
        Object j0Var;
        float f2;
        float f3;
        z yVar;
        boolean z;
        z wVar;
        boolean zI;
        Object objU;
        Object objU2;
        list.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1770052117);
        if (i0Var.Z(i2 & 1, (i2 & 19) != 18)) {
            Resources resources = ((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)).getResources();
            Object objU3 = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU3 == w0Var) {
                objU3 = t.p("");
                i0Var.t0(objU3);
            }
            h1 h1Var = (h1) objU3;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = t.p(Boolean.FALSE);
                i0Var.t0(objU4);
            }
            h1 h1Var2 = (h1) objU4;
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = defpackage.w.d(i0Var);
            }
            r rVar = (r) objU5;
            boolean zI2 = i0Var.i(list);
            Object objU6 = i0Var.U();
            if (zI2 || objU6 == w0Var) {
                function2 = function1;
                j0Var = new j0(h1Var, rVar, function2, list, 19);
                i0Var.t0(j0Var);
            } else {
                j0Var = objU6;
                function2 = function1;
            }
            in.swiggy.android.dls.compose.inputfield.model.p pVar = new in.swiggy.android.dls.compose.inputfield.model.p(null, new in.swiggy.android.dls.compose.inputfield.model.k((Function0) j0Var), 9);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n nVar = n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            long j2 = a0.f7009e;
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            if (list.isEmpty()) {
                i0Var.j0(-212984112);
                com.google.android.gms.dynamite.f.c0(i0Var).getClass();
                i0Var.s(false);
                f2 = 24.0f;
            } else {
                i0Var.j0(-212983699);
                i0Var.s(false);
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if (list.isEmpty()) {
                i0Var.j0(-212981008);
                com.google.android.gms.dynamite.f.c0(i0Var).getClass();
                i0Var.s(false);
                f3 = 24.0f;
            } else {
                i0Var.j0(-212980595);
                i0Var.s(false);
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            q qVarD = p.d(qVarM, j2, androidx.compose.foundation.shape.g.c(24.0f, 24.0f, f2, f3));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            boolean zG = i0Var.g((String) h1Var.getValue());
            Object objU7 = i0Var.U();
            if (zG || objU7 == w0Var) {
                String str = (String) h1Var.getValue();
                int length = ((String) h1Var.getValue()).length();
                objU7 = t.p(new y(4, str, com.facebook.appevents.j.e(length, length)));
                i0Var.t0(objU7);
            }
            h1 h1Var3 = (h1) objU7;
            String string = resources.getString(in.swiggy.android.composer.d.add_your_items);
            string.getClass();
            String str2 = (String) h1Var.getValue();
            if (((Boolean) h1Var2.getValue()).booleanValue()) {
                wVar = new x(resources.getString(in.swiggy.android.composer.d.shopping_list_hint_text), null, false, null, 14);
            } else {
                if (((CharSequence) h1Var.getValue()).length() > 0) {
                    wVar = new in.swiggy.android.dls.compose.inputfield.model.w(resources.getString(in.swiggy.android.composer.d.shopping_list_hint_text), true, null, false, null, 20);
                } else {
                    z = true;
                    yVar = new in.swiggy.android.dls.compose.inputfield.model.y(resources.getString(in.swiggy.android.composer.d.shopping_list_hint_text), true, null);
                }
                in.swiggy.android.dls.compose.inputfield.model.q qVar = new in.swiggy.android.dls.compose.inputfield.model.q(string, str2, yVar, pVar);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                q qVarD3 = in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.n(nVar, 16.0f, 8.0f, 16.0f, 16.0f), "shopping_list_input_field");
                zI = i0Var.i(list);
                objU = i0Var.U();
                if (zI || objU == w0Var) {
                    objU = new androidx.compose.foundation.i(22, h1Var, function2, list);
                    i0Var.t0(objU);
                }
                Function1 function3 = (Function1) objU;
                objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new androidx.compose.foundation.text.n(25, h1Var2);
                    i0Var.t0(objU2);
                }
                i3 = 0;
                com.bumptech.glide.e.b(qVar, qVarD3, function3, (Function1) objU2, rVar, h1Var3, false, i0Var, 27648, 192);
                i0Var.s(z);
            }
            yVar = wVar;
            z = true;
            in.swiggy.android.dls.compose.inputfield.model.q qVar2 = new in.swiggy.android.dls.compose.inputfield.model.q(string, str2, yVar, pVar);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarD4 = in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.n(nVar, 16.0f, 8.0f, 16.0f, 16.0f), "shopping_list_input_field");
            zI = i0Var.i(list);
            objU = i0Var.U();
            if (zI) {
                objU = new androidx.compose.foundation.i(22, h1Var, function2, list);
                i0Var.t0(objU);
            } else {
                objU = new androidx.compose.foundation.i(22, h1Var, function2, list);
                i0Var.t0(objU);
            }
            Function1 function4 = (Function1) objU;
            objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.text.n(25, h1Var2);
                i0Var.t0(objU2);
            }
            i3 = 0;
            com.bumptech.glide.e.b(qVar2, qVarD4, function4, (Function1) objU2, rVar, h1Var3, false, i0Var, 27648, 192);
            i0Var.s(z);
        } else {
            function2 = function1;
            i3 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(list, function2, i2, i3);
        }
    }

    public static final List c(String str, List list) {
        if (StringsKt.T(str)) {
            return EmptyList.f87280a;
        }
        List listI = new Regex("[,\\n]|\\band\\b").i(str);
        ArrayList arrayList = new ArrayList(b0.q(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.u0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str2 = (String) obj;
            if (str2.length() > 0) {
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    do {
                        if (it2.hasNext()) {
                        }
                    } while (!kotlin.text.x.q((String) ((Pair) it2.next()).f87263a, str2, true));
                }
                arrayList2.add(obj);
                break;
            }
        }
        return arrayList2;
    }

    public static final void d(final q qVar, final int i2, final boolean z, final String str, final boolean z2, final y2 y2Var, Function2 function2, final Function1 function1, final Function1 function3, final Function1 function4, final in.swiggy.android.composer.feature.shoppingList.data.a aVar, m mVar, final int i3) {
        int i4;
        y2 y2Var2;
        int i5;
        Function2 function5;
        i0 i0Var;
        i0 i0Var2;
        w0 w0Var;
        h1 h1Var;
        char c2;
        boolean z3;
        float f2;
        float f3;
        h1 h1Var2;
        n nVar;
        boolean z4;
        float f4;
        boolean z5;
        Function1 function6;
        w0 w0Var2;
        int i6;
        int i7;
        boolean z6;
        boolean z7;
        h1 h1Var3;
        str.getClass();
        y2Var.getClass();
        function2.getClass();
        function1.getClass();
        function3.getClass();
        function4.getClass();
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-1037011580);
        if ((i3 & 6) == 0) {
            i4 = (i0Var3.g(qVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var3.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var3.h(z) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var3.g(str) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var3.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            y2Var2 = y2Var;
            i4 |= i0Var3.g(y2Var2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            y2Var2 = y2Var;
        }
        if ((i3 & 1572864) == 0) {
            i4 |= i0Var3.i(function2) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i4 |= i0Var3.i(function1) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i4 |= i0Var3.i(function3) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i4 |= i0Var3.i(function4) ? 536870912 : 268435456;
        }
        char c3 = i0Var3.g(aVar) ? (char) 4 : (char) 2;
        if (i0Var3.Z(i4 & 1, ((i4 & 306783379) == 306783378 && (c3 & 3) == 2) ? false : true)) {
            in.swiggy.android.imshoppinglist.viewmodels.c cVar = (in.swiggy.android.imshoppinglist.viewmodels.c) ((ShoppingListFragment) aVar).u1();
            cVar.getClass();
            cVar.f53365d.a(cVar.R3(i2, "impression-list-item", str, new HashMap()));
            Object objU = i0Var3.U();
            w0 w0Var3 = l.f6605a;
            if (objU == w0Var3) {
                objU = t.p(Boolean.FALSE);
                i0Var3.t0(objU);
            }
            h1 h1Var4 = (h1) objU;
            Object objU2 = i0Var3.U();
            if (objU2 == w0Var3) {
                objU2 = t.p(Boolean.FALSE);
                i0Var3.t0(objU2);
            }
            h1 h1Var5 = (h1) objU2;
            Object objU3 = i0Var3.U();
            if (objU3 == w0Var3) {
                objU3 = t.p("");
                i0Var3.t0(objU3);
            }
            h1 h1Var6 = (h1) objU3;
            Object objU4 = i0Var3.U();
            if (objU4 == w0Var3) {
                objU4 = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var3.t0(objU4);
            }
            q2 q2Var = (q2) objU4;
            y2 y2VarB = androidx.compose.animation.core.e.b(q2Var.i(), null, "offsetAnimation", null, i0Var3, 3072, 22);
            Object objU5 = i0Var3.U();
            if (objU5 == w0Var3) {
                objU5 = t.p(Boolean.FALSE);
                i0Var = i0Var3;
                i0Var.t0(objU5);
            } else {
                i0Var = i0Var3;
            }
            h1 h1Var7 = (h1) objU5;
            Object objU6 = i0Var.U();
            if (objU6 == w0Var3) {
                objU6 = defpackage.w.d(i0Var);
            }
            r rVar = (r) objU6;
            Object value = y2Var2.getValue();
            int i8 = i4;
            int i9 = i8 & 112;
            boolean z8 = ((i8 & 458752) == 131072) | (i9 == 32);
            Object objU7 = i0Var.U();
            if (z8 || objU7 == w0Var3) {
                i0Var2 = i0Var;
                w0Var = w0Var3;
                h1Var = h1Var5;
                c2 = 2048;
                objU7 = new ShoppingListScreenKt$ShoppingListItem$1$1(y2Var, i2, h1Var4, h1Var, null);
                i0Var2.t0(objU7);
            } else {
                i0Var2 = i0Var;
                w0Var = w0Var3;
                h1Var = h1Var5;
                c2 = 2048;
            }
            androidx.compose.runtime.j.g(i0Var2, value, (Function2) objU7);
            int i10 = i8 & 7168;
            boolean z9 = i10 == c2;
            Object objU8 = i0Var2.U();
            w0 w0Var4 = w0Var;
            if (z9 || objU8 == w0Var4) {
                objU8 = new ShoppingListScreenKt$ShoppingListItem$2$1(r32, str, null);
                i0Var2.t0(objU8);
            }
            int i11 = (i8 >> 9) & 14;
            androidx.compose.runtime.j.g(i0Var2, str, (Function2) objU8);
            q qVarE = n2.e(n2.g(qVar, 54.0f), 1.0f);
            long j2 = a0.f7009e;
            if (z) {
                i0Var2.j0(-135672791);
                i0Var2.j0(49132942);
                in.swiggy.android.dls.compose.theme.x xVar = (in.swiggy.android.dls.compose.theme.x) i0Var2.k(in.swiggy.android.dls.compose.theme.y.f44895a);
                z3 = false;
                i0Var2.s(false);
                xVar.getClass();
                i0Var2.s(false);
                f2 = 24.0f;
            } else {
                z3 = false;
                i0Var2.j0(-135672378);
                i0Var2.s(false);
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if (z) {
                i0Var2.j0(-135669847);
                i0Var2.j0(49132942);
                in.swiggy.android.dls.compose.theme.x xVar2 = (in.swiggy.android.dls.compose.theme.x) i0Var2.k(in.swiggy.android.dls.compose.theme.y.f44895a);
                i0Var2.s(false);
                xVar2.getClass();
                i0Var2.s(false);
                f3 = 24.0f;
            } else {
                i0Var2.j0(-135669434);
                i0Var2.s(z3);
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            q qVarD = p.d(qVarE, j2, androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, f3, 3));
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
            q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.foundation.layout.k.o(qVarD, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 1.0f, 2));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarB);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function7 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function8);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function9 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function9);
            Function1 function10 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function11);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            boolean zG = i0Var2.g(y2VarB);
            Object objU9 = i0Var2.U();
            if (zG || objU9 == w0Var4) {
                objU9 = new defpackage.r(y2VarB, 8);
                i0Var2.t0(objU9);
            }
            n nVar2 = n.b;
            q qVarF = n1.f(nVar2, (Function1) objU9);
            Unit unit = Unit.f87273a;
            int i12 = i8 & 234881024;
            boolean z10 = (i12 == 67108864) | (i9 == 32);
            Object objU10 = i0Var2.U();
            if (z10 || objU10 == w0Var4) {
                objU10 = new j(function3, i2, q2Var, h1Var);
                i0Var2.t0(objU10);
            }
            q qVarA = f0.a(qVarF, unit, (PointerInputEventHandler) objU10);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarA);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function7);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function8);
            androidx.activity.a.u(iHashCode2, i0Var2, function9, i0Var2, function10);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function11);
            if (((Boolean) h1Var4.getValue()).booleanValue()) {
                i0Var2.j0(1341993788);
                String str2 = (String) r32.getValue();
                Object objU11 = i0Var2.U();
                if (objU11 == w0Var4) {
                    h1Var3 = h1Var6;
                    objU11 = new androidx.compose.foundation.text.n(26, h1Var3);
                    i0Var2.t0(objU11);
                } else {
                    h1Var3 = r32;
                }
                Function1 function12 = (Function1) objU11;
                q qVarA2 = j2.a(nVar2, 1.0f);
                com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                q qVarC = androidx.compose.ui.focus.t.c(androidx.compose.foundation.layout.k.k(qVarA2, 12.0f), rVar);
                Object objU12 = i0Var2.U();
                if (objU12 == w0Var4) {
                    h1Var2 = h1Var;
                    objU12 = new androidx.compose.animation.core.a(rVar, h1Var7, h1Var4, h1Var2, 15);
                    i0Var2.t0(objU12);
                } else {
                    h1Var2 = h1Var;
                }
                q qVarB2 = androidx.compose.ui.focus.c.b(qVarC, (Function1) objU12);
                b1 b1Var = com.google.android.gms.dynamite.f.q0(i0Var2).f44743l;
                androidx.compose.foundation.text.h1 h1Var8 = androidx.compose.foundation.text.h1.f4731e;
                androidx.compose.foundation.text.h1 h1VarA = androidx.compose.foundation.text.h1.a(0, 0, 7, 119);
                boolean z11 = ((c3 & 14) == 4) | ((i8 & 3670016) == 1048576) | (i10 == 2048) | (i9 == 32) | (i12 == 67108864);
                Object objU13 = i0Var2.U();
                if (z11 || objU13 == w0Var4) {
                    objU13 = new in.swiggy.android.composer.feature.landing.plan.benefittracker.g(str, function2, i2, function3, aVar, h1Var3);
                    i0Var2.t0(objU13);
                }
                in.swiggy.dls.common_component_kit.view.a.a(str2, function12, qVarB2, false, b1Var, h1VarA, new g1((Function1) objU13, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 62), true, 0, 0, null, null, new androidx.compose.ui.graphics.b1(com.google.android.gms.dynamite.f.b0(i0Var2).I()), null, false, i0Var2, 100663344, 114200);
                i0Var2.s(false);
                function6 = function3;
                nVar = nVar2;
                i0Var3 = i0Var2;
                i6 = i12;
                i5 = i2;
                i7 = 67108864;
                w0Var2 = w0Var4;
            } else {
                h1Var2 = h1Var;
                nVar = nVar2;
                i0Var2.j0(1343502000);
                int i13 = i8 & 57344;
                boolean z12 = ((i8 & 1879048192) == 536870912) | (i13 == 16384);
                Object objU14 = i0Var2.U();
                if (z12 || objU14 == w0Var4) {
                    z4 = z2;
                    objU14 = new androidx.compose.foundation.selection.h(4, function4, z4);
                    i0Var2.t0(objU14);
                } else {
                    z4 = z2;
                }
                Function0 function13 = (Function0) objU14;
                DlsCheckBoxSize dlsCheckBoxSize = DlsCheckBoxSize.SIZE20;
                boolean z13 = ((i8 & 29360128) == 8388608) | (i9 == 32) | (i12 == 67108864) | (i13 == 16384) | ((c3 & 14) == 4) | (i10 == 2048);
                Object objU15 = i0Var2.U();
                if (z13 || objU15 == w0Var4) {
                    final boolean z14 = z4;
                    f4 = 1.0f;
                    objU15 = new Function1() { // from class: in.swiggy.android.composer.feature.shoppingList.ui.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            ((Boolean) obj).getClass();
                            int i14 = i2;
                            function1.invoke(Integer.valueOf(i14));
                            function3.invoke(Integer.valueOf(i14));
                            if (z14) {
                                ShoppingListFragment shoppingListFragment = (ShoppingListFragment) aVar;
                                String str3 = str;
                                str3.getClass();
                                in.swiggy.android.imshoppinglist.viewmodels.c cVar2 = (in.swiggy.android.imshoppinglist.viewmodels.c) shoppingListFragment.u1();
                                cVar2.getClass();
                                cVar2.f53365d.d(cVar2.R3(i14, "click-list-item-checkbox", str3, new HashMap()));
                            }
                            return Unit.f87273a;
                        }
                    };
                    z5 = z14;
                    i0Var2.t0(objU15);
                } else {
                    z5 = z4;
                    f4 = 1.0f;
                }
                i0 i0Var4 = i0Var2;
                function6 = function3;
                in.swiggy.android.widget.griddishfirst.view.di.a.a(new in.swiggy.dls.componentkit.checkbox.a(z5, function13, dlsCheckBoxSize, (Function1) objU15), androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), true, i0Var4, 432, 0);
                w0Var2 = w0Var4;
                i6 = i12;
                i5 = i2;
                com.facebook.appevents.codeless.i.a(str, j2.a(nVar, f4), com.google.android.gms.dynamite.f.q0(i0Var4).f44743l, 0, null, 0, false, i0Var4, i11, 248);
                i0Var3 = i0Var4;
                i7 = 67108864;
                boolean z15 = (i9 == 32) | (i6 == 67108864);
                Object objU16 = i0Var3.U();
                if (z15 || objU16 == w0Var2) {
                    objU16 = new com.moengage.pushbase.internal.r(function6, i5, h1Var4, 5);
                    i0Var3.t0(objU16);
                }
                androidx.compose.material.f0.h((Function0) objU16, null, false, b, i0Var3, 24576, 14);
                i0Var3.s(false);
            }
            boolean zBooleanValue = ((Boolean) h1Var2.getValue()).booleanValue();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            if (zBooleanValue) {
                i0Var3.j0(1344986621);
                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                q qVarD4 = p.d(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), a0.c(0.15f, a0.f7010f, 14), u0Var);
                boolean z16 = (i9 == 32) | ((i8 & 3670016) == 1048576) | (i6 == i7);
                Object objU17 = i0Var3.U();
                if (z16 || objU17 == w0Var2) {
                    function5 = function2;
                    objU17 = new com.moengage.pushbase.internal.r(function5, i5, function6, 6);
                    i0Var3.t0(objU17);
                } else {
                    function5 = function2;
                }
                androidx.compose.material.f0.h((Function0) objU17, qVarD4, false, f38917c, i0Var3, 24576, 12);
                z6 = false;
            } else {
                function5 = function2;
                z6 = false;
                i0Var3.j0(1323636456);
            }
            i0Var3.s(z6);
            i0Var3.s(true);
            if (z) {
                z7 = false;
                i0Var3.j0(271286500);
            } else {
                i0Var3.j0(293308342);
                androidx.compose.material.l.d(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.d(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), j2, u0Var)), com.google.android.gms.dynamite.f.b0(i0Var3).m1(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var3, 0, 12);
                z7 = false;
            }
            i0Var3.s(z7);
            i0Var3.s(true);
        } else {
            i5 = i2;
            function5 = function2;
            i0Var3.c0();
        }
        y1 y1VarW = i0Var3.w();
        if (y1VarW != null) {
            final Function2 function14 = function5;
            final int i14 = i5;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.shoppingList.ui.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    b.d(qVar, i14, z, str, z2, y2Var, function14, function1, function3, function4, aVar, (m) obj, androidx.compose.runtime.j.t(i3 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void e(in.swiggy.android.composer.feature.shoppingList.data.c cVar, in.swiggy.android.composer.feature.shoppingList.data.a aVar, m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(2144704716);
        int i3 = (i0Var2.i(cVar) ? 4 : 2) | i2 | (i0Var2.g(aVar) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean zI = i0Var2.i(cVar);
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (zI || objU == w0Var) {
                objU = new e(cVar, 0);
                i0Var2.t0(objU);
            }
            coil3.svg.internal.a.a(false, (Function0) objU, i0Var2, 0, 1);
            Resources resources = ((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b)).getResources();
            androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) i0Var2.k(i1.f8067i);
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                List list = cVar.f38902a;
                ArrayList arrayList = new ArrayList(b0.q(list, 10));
                int i4 = 0;
                for (Object obj : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        kotlin.collections.a0.p();
                        throw null;
                    }
                    arrayList.add(new Pair((String) obj, Boolean.valueOf(i4 < 25)));
                    i4 = i5;
                }
                Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                Object[] objArrCopyOf = Arrays.copyOf(pairArr, pairArr.length);
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.addAll(kotlin.collections.x.S(objArrCopyOf));
                i0Var2.t0(snapshotStateList);
                objU2 = snapshotStateList;
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) objU2;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = t.h(new l0(snapshotStateList2, 1));
                i0Var2.t0(objU3);
            }
            y2 y2Var = (y2) objU3;
            i0Var2.j0(468356887);
            w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            long jR0 = wVar.r0();
            k0 k0Var = n2.f3607c;
            Unit unit = Unit.f87273a;
            boolean zI2 = i0Var2.i(jVar);
            Object objU4 = i0Var2.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new s0(jVar, 2);
                i0Var2.t0(objU4);
            }
            i0Var = i0Var2;
            u.b(f0.a(k0Var, unit, (PointerInputEventHandler) objU4), null, jR0, 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1612314360, new in.swiggy.address.formV2.ui.f(snapshotStateList2, cVar, resources, aVar, y2Var, jVar, 7), i0Var2), i0Var, 1572864, 58);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.filters.j0(cVar, aVar, i2, 23);
        }
    }

    public static final void f(q qVar, List list, Function2 function2, Function1 function1, Function1 function3, in.swiggy.android.composer.feature.shoppingList.data.a aVar, m mVar, int i2) {
        Object shoppingListScreenKt$ShoppingListView$1$1;
        Integer num;
        qVar.getClass();
        list.getClass();
        function2.getClass();
        function1.getClass();
        function3.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1535419988);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.i(function3) ? 16384 : 8192) | (i0Var.g(aVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = t.p(null);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            androidx.compose.foundation.lazy.d0 d0VarA = g0.a(0, 0, i0Var, 3);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU2);
            }
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU2;
            Integer numValueOf = Integer.valueOf(list.size());
            boolean zI = i0Var.i(list) | i0Var.i(d0Var) | i0Var.g(d0VarA);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                num = numValueOf;
                shoppingListScreenKt$ShoppingListView$1$1 = new ShoppingListScreenKt$ShoppingListView$1$1(list, h1Var, d0Var, d0VarA, null);
                i0Var.t0(shoppingListScreenKt$ShoppingListView$1$1);
            } else {
                num = numValueOf;
                shoppingListScreenKt$ShoppingListView$1$1 = objU3;
            }
            androidx.compose.runtime.j.g(i0Var, num, (Function2) shoppingListScreenKt$ShoppingListView$1$1);
            q qVarThen = qVar.then(n2.f3607c);
            boolean zI2 = i0Var.i(list) | ((57344 & i3) == 16384) | ((i3 & 458752) == 131072);
            Object objU4 = i0Var.U();
            if (zI2 || objU4 == w0Var) {
                objU4 = new androidx.compose.material.z(list, h1Var, function2, function1, function3, aVar, 4);
                i0Var.t0(objU4);
            }
            s.a(qVarThen, d0VarA, null, null, null, null, false, null, (Function1) objU4, i0Var, 0, 508);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.f(qVar, list, function2, function1, function3, aVar, i2);
        }
    }
}
