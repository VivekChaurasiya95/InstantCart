package in.swiggy.address.ui.editaddressV2;

import androidx.appcompat.app.c0;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.v1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.q;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.s0;
import com.facebook.internal.x;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.android.dw.schema.properties.g1;
import in.swiggy.android.composer.feature.addressHalfCard.util.AddressHalfcardHelper$TextType;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f28871a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(8), false, -268146176);

    static {
        new androidx.compose.runtime.internal.f(new g1(28), false, -1980699316);
    }

    public static final void a(String str, String str2, Integer num, Function0 function0, q qVar, androidx.compose.runtime.m mVar, int i2) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-857912127);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(num) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU);
            }
            q2 q2Var = (q2) objU;
            k0 k0Var = n2.f3607c;
            q qVarThen = qVar.then(k0Var);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            coil.compose.l.a(str, null, w.f3660a.a(androidx.compose.foundation.layout.c.a(1.6842105f, n2.e(nVar, 1.0f), false), androidx.compose.ui.b.b), null, null, o.f7681d, null, i0Var, (i3 & 14) | 1572912, 952);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, k0Var);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            q qVarH = a1.h(1.0f, n2.e(nVar, 1.0f), true);
            z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            q qVarM = androidx.compose.foundation.layout.k.m(24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f));
            a0 a0VarA2 = z.a(new androidx.compose.foundation.layout.h(16.0f, true, new c0(false)), androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
            d(str2, num, null, i0Var, (i3 >> 3) & 126);
            x.g("Delivery address has been updated successfully", TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, n2.s(nVar, 250.0f), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 3510, 0, 8144);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
            q qVarG = n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18.0f, 7), 8.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jK = wVar.k();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            in.swiggy.android.nux.loginlimit.h.f(q2Var.i(), wVar2.Q1(), jK, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVarG, i0Var, 27648);
            i0Var.s(true);
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            boolean z = (i3 & 7168) == 2048;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new AddressChangeConfirmBottomSheetKt$AddressChangeConfirmBottomSheet$2$1(function0, q2Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(str, str2, num, function0, qVar, i2, 1);
        }
    }

    public static final void b(int i2, androidx.compose.runtime.m mVar, boolean z) {
        int i3;
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1493132741);
        int i4 = i2 | 6;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            long jM1 = com.google.android.gms.dynamite.f.b0(i0Var).m1();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar, 1.0f);
            boolean zF = i0Var.f(jM1);
            Object objU = i0Var.U();
            if (zF || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.compose.foundation.text.c(jM1, 3);
                i0Var.t0(objU);
            }
            q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.graphics.i0.h(qVarE, (Function1) objU)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 7);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i3 = 0;
            x.g("Select delivery address", TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, 438, 0, 8184);
            i0Var.j0(1447219729);
            i0Var.j0(1847800532);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            int i5 = dVar.i(new s0(com.google.android.gms.dynamite.f.b0(i0Var).f(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
            try {
                dVar.c("You can update address ");
                dVar.f(i5);
                int i6 = dVar.i(new s0(com.google.android.gms.dynamite.f.b0(i0Var).B(), 0L, t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530));
                try {
                    dVar.c("only once for this order");
                    dVar.f(i6);
                    androidx.compose.ui.text.h hVarJ = dVar.j();
                    i0Var.s(false);
                    in.swiggy.android.commons.utils.c.q(hVarJ, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, com.google.android.gms.dynamite.f.q0(i0Var).o, false, i0Var, 48, 0, 393212);
                    i0Var = i0Var;
                    i0Var.s(false);
                    z2 = true;
                    i0Var.s(true);
                } catch (Throwable th) {
                    dVar.f(i6);
                    throw th;
                }
            } catch (Throwable th2) {
                dVar.f(i5);
                throw th2;
            }
        } else {
            i3 = 0;
            i0Var.c0();
            z2 = z;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(z2, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x042e  */
    /* JADX WARN: Code duplicated, block: B:105:0x043e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0481  */
    /* JADX WARN: Code duplicated, block: B:110:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:111:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:114:0x051f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0589  */
    /* JADX WARN: Code duplicated, block: B:119:0x0593  */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:45:0x0092  */
    /* JADX WARN: Code duplicated, block: B:48:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x0132  */
    /* JADX WARN: Code duplicated, block: B:53:0x0136  */
    /* JADX WARN: Code duplicated, block: B:56:0x0152  */
    /* JADX WARN: Code duplicated, block: B:57:0x015f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0162  */
    /* JADX WARN: Code duplicated, block: B:60:0x016e  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:71:0x020d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0232  */
    /* JADX WARN: Code duplicated, block: B:76:0x028e  */
    /* JADX WARN: Code duplicated, block: B:78:0x029f  */
    /* JADX WARN: Code duplicated, block: B:80:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:82:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:83:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:85:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:86:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:88:0x030d  */
    /* JADX WARN: Code duplicated, block: B:91:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:93:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:96:0x0407  */
    /* JADX WARN: Code duplicated, block: B:97:0x040b  */
    public static final void c(in.swiggy.android.composer.feature.addressHalfCard.data.a aVar, boolean z, Function0 function0, androidx.compose.runtime.m mVar, int i2, int i3) {
        boolean z2;
        boolean z3;
        boolean z4;
        y1 y1VarW;
        boolean z5;
        boolean z6;
        boolean z7;
        long j2;
        androidx.compose.ui.n nVar;
        boolean z8;
        Object objU;
        boolean z9;
        Function0 function1;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function1 function5;
        Function2 function6;
        boolean z10;
        long jS;
        boolean z11;
        androidx.compose.ui.graphics.q qVar;
        boolean z12;
        AddressHalfcardHelper$TextType addressHalfcardHelper$TextType;
        boolean z13;
        long jS1;
        i0 i0Var;
        androidx.compose.ui.n nVar2;
        boolean z14;
        boolean z15;
        int i4;
        int i5;
        in.swiggy.android.composer.feature.addressHalfCard.data.a aVar2 = aVar;
        aVar2.getClass();
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(742637462);
        int i6 = (i0Var2.g(aVar2) ? 4 : 2) | i2;
        int i7 = i3 & 2;
        if (i7 == 0) {
            if ((i2 & 48) == 0) {
                z2 = z;
                i6 |= i0Var2.h(z2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (i0Var2.i(function0)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i6 |= i5;
            }
            if ((i6 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i6 & 1, z3)) {
                if (i7 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                j0 j0Var = (j0) i0Var2.k(in.swiggy.android.dls.compose.theme.k0.f44780a);
                z6 = aVar2.f37793c;
                z7 = aVar2.f37794d;
                if (z7) {
                    j2 = androidx.compose.ui.graphics.a0.f7009e;
                } else {
                    j2 = in.swiggy.android.composer.theme.colors.a.f38998e;
                }
                nVar = androidx.compose.ui.n.b;
                u0 u0Var = androidx.compose.ui.graphics.i0.b;
                q qVarD = p.d(nVar, j2, u0Var);
                if ((i6 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objU = i0Var2.U();
                if (z8 || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new v1(22, function0);
                    i0Var2.t0(objU);
                }
                z9 = z5;
                q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.k(qVarD, z5, null, null, null, (Function0) objU, 14));
                androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                a0 a0VarA = z.a(dVar, eVar, i0Var2, 0);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarM);
                androidx.compose.ui.node.g.N0.getClass();
                function1 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                function5 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function5);
                function6 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
                q qVarM2 = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 1, nVar);
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
                i2 i2VarA = g2.a(fVar2, fVar, i0Var2, 48);
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarM2);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function6);
                q qVarP = n2.p(nVar, 48.0f, 42.0f);
                if (z6) {
                    i0Var2.j0(267574832);
                    z10 = false;
                    i0Var2.s(false);
                    jS = in.swiggy.android.composer.theme.colors.a.f38997d;
                } else {
                    z10 = false;
                    if (z7) {
                        i0Var2.j0(267686773);
                        i0Var2.s(false);
                        jS = in.swiggy.android.composer.theme.colors.a.f38998e;
                    } else {
                        i0Var2.j0(267757267);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(false);
                        jS = wVar.S();
                        i0Var2.s(false);
                    }
                }
                q qVarD4 = p.d(qVarP, jS, androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var2, j0Var.f44773c)));
                z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, z10);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarD4);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
                androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function5);
                androidx.compose.runtime.j.r(i0Var2, qVarD5, function6);
                k0 k0Var = n2.f3607c;
                a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
                int iHashCode4 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                q qVarD6 = androidx.compose.ui.j.d(i0Var2, k0Var);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA2, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM4, function3);
                androidx.activity.a.u(iHashCode4, i0Var2, function4, i0Var2, function5);
                androidx.compose.runtime.j.r(i0Var2, qVarD6, function6);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(aVar2.f37795e, i0Var2, 0);
                q qVarG = n2.g(n2.s(nVar, 14.0f), 14.0f);
                if (z9) {
                    i0Var2.j0(-2048857218);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    z11 = false;
                    i0Var2.s(false);
                    qVar = new androidx.compose.ui.graphics.q(wVar2.B(), 5);
                    i0Var2.s(false);
                } else {
                    z11 = false;
                    i0Var2.j0(-2048732443);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    qVar = new androidx.compose.ui.graphics.q(wVar3.s1(), 5);
                    i0Var2.s(false);
                }
                z12 = z11;
                p.a(cVarA0, "Address Icon", qVarG, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
                String str = aVar2.b;
                addressHalfcardHelper$TextType = AddressHalfcardHelper$TextType.DISTANCE_INFO;
                addressHalfcardHelper$TextType.getClass();
                if (z7) {
                    i0Var2.j0(-548931272);
                    i4 = in.swiggy.android.composer.feature.addressHalfCard.util.a.f37802a[addressHalfcardHelper$TextType.ordinal()];
                    z13 = true;
                    if (i4 != 1) {
                        i0Var2.j0(-1680273411);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(z12);
                        jS1 = wVar4.B();
                        i0Var2.s(z12);
                    } else if (i4 != 2) {
                        i0Var2.j0(-1680270919);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(z12);
                        jS1 = wVar5.f();
                        i0Var2.s(z12);
                    } else {
                        if (i4 == 3) {
                            throw defpackage.w.y(-1680275446, i0Var2, z12);
                        }
                        i0Var2.j0(-1680268454);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(z12);
                        jS1 = wVar6.j();
                        i0Var2.s(z12);
                    }
                    i0Var2.s(z12);
                } else {
                    z13 = true;
                    i0Var2.j0(-548667679);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(z12);
                    jS1 = wVar7.s1();
                    i0Var2.s(z12);
                }
                i0Var2.j0(1076531830);
                g0 g0Var = (g0) i0Var2.k(l0.f44793a);
                i0Var2.s(z12);
                boolean z16 = z13;
                in.swiggy.android.commons.utils.c.p(str, androidx.compose.foundation.layout.k.k(nVar, 2.0f), jS1, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, g0Var.K, false, i0Var2, 48, 3120, 186360);
                i0Var2.s(z16);
                i0Var2.s(z16);
                q qVarH = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, j2.a(nVar, 1.0f))));
                a0 a0VarA3 = z.a(dVar, eVar, i0Var2, 0);
                int iHashCode5 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                q qVarD7 = androidx.compose.ui.j.d(i0Var2, qVarH);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, a0VarA3, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM5, function3);
                androidx.activity.a.u(iHashCode5, i0Var2, function4, i0Var2, function5);
                androidx.compose.runtime.j.r(i0Var2, qVarD7, function6);
                q qVarE = n2.e(nVar, 1.0f);
                i2 i2VarA2 = g2.a(fVar2, fVar, i0Var2, 48);
                int iHashCode6 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                q qVarD8 = androidx.compose.ui.j.d(i0Var2, qVarE);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function1);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA2, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM6, function3);
                androidx.activity.a.u(iHashCode6, i0Var2, function4, i0Var2, function5);
                androidx.compose.runtime.j.r(i0Var2, qVarD8, function6);
                String str2 = aVar.f37796f;
                TextColor textColorC = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.C(aVar, AddressHalfcardHelper$TextType.HEADER);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                }
                x.g(str2, textStyleV2, textColorC, androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, z16 ? 1 : 0, new r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false)), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597488, 0, 8096);
                i0Var = i0Var2;
                if (z6) {
                    i0Var.j0(1899312276);
                    q qVarO = androidx.compose.foundation.layout.k.o(nVar, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    q qVarL = androidx.compose.foundation.layout.k.l(p.d(qVarO, wVar8.k0(), androidx.compose.foundation.shape.g.a(100)), 4.0f, 2.0f);
                    z0 z0VarD2 = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode7 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
                    q qVarD9 = androidx.compose.ui.j.d(i0Var, qVarL);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM7, function3);
                    androidx.activity.a.u(iHashCode7, i0Var, function4, i0Var, function5);
                    androidx.compose.runtime.j.r(i0Var, qVarD9, function6);
                    nVar2 = nVar;
                    x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.address.f.selected_tag), TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.COLOR_POSITIVE, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                    i0Var = i0Var;
                    z14 = true;
                    i0Var.s(true);
                    z15 = false;
                } else {
                    nVar2 = nVar;
                    z14 = true;
                    z15 = false;
                    i0Var.j0(1893554584);
                }
                i0Var.s(z15);
                i0Var.s(z14);
                aVar2 = aVar;
                i0 i0Var3 = i0Var;
                x.g(aVar2.f37797g, TextStyleV2.BODY3_NEUTRAL_REGULAR, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.C(aVar2, AddressHalfcardHelper$TextType.SUB_HEADER), null, 2, null, 2, false, null, false, null, null, null, i0Var3, 1597488, 0, 8104);
                i0Var2 = i0Var3;
                i0Var2.s(true);
                i0Var2.s(true);
                q qVarG2 = n2.g(n2.e(nVar2, 1.0f), 1.0f);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar9 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                r.a(p.d(qVarG2, wVar9.m1(), u0Var), i0Var2, 0);
                i0Var2.s(true);
                z4 = z9;
            } else {
                i0Var2.c0();
                z4 = z2;
            }
            y1VarW = i0Var2.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new m(aVar2, z4, function0, i2, i3, 0);
            }
        }
        i6 |= 48;
        z2 = z;
        if ((i2 & 384) == 0) {
            if (i0Var2.i(function0)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i6 |= i5;
        }
        if ((i6 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var2.Z(i6 & 1, z3)) {
            if (i7 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            j0 j0Var2 = (j0) i0Var2.k(in.swiggy.android.dls.compose.theme.k0.f44780a);
            z6 = aVar2.f37793c;
            z7 = aVar2.f37794d;
            if (z7) {
                j2 = androidx.compose.ui.graphics.a0.f7009e;
            } else {
                j2 = in.swiggy.android.composer.theme.colors.a.f38998e;
            }
            nVar = androidx.compose.ui.n.b;
            u0 u0Var2 = androidx.compose.ui.graphics.i0.b;
            q qVarD10 = p.d(nVar, j2, u0Var2);
            if ((i6 & 896) == 256) {
                z8 = true;
            } else {
                z8 = false;
            }
            objU = i0Var2.U();
            if (z8) {
                objU = new v1(22, function0);
                i0Var2.t0(objU);
            } else {
                objU = new v1(22, function0);
                i0Var2.t0(objU);
            }
            z9 = z5;
            q qVarM3 = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.k(qVarD10, z5, null, null, null, (Function0) objU, 14));
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA4 = z.a(dVar2, eVar2, i0Var2, 0);
            int iHashCode8 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM8 = i0Var2.m();
            q qVarD11 = androidx.compose.ui.j.d(i0Var2, qVarM3);
            androidx.compose.ui.node.g.N0.getClass();
            function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA4, function2);
            function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM8, function3);
            Integer numValueOf2 = Integer.valueOf(iHashCode8);
            function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf2, function4);
            function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function5);
            function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD11, function6);
            q qVarM4 = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 1, nVar);
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar4 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA3 = g2.a(fVar4, fVar3, i0Var2, 48);
            int iHashCode9 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM9 = i0Var2.m();
            q qVarD12 = androidx.compose.ui.j.d(i0Var2, qVarM4);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA3, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM9, function3);
            androidx.activity.a.u(iHashCode9, i0Var2, function4, i0Var2, function5);
            androidx.compose.runtime.j.r(i0Var2, qVarD12, function6);
            q qVarP2 = n2.p(nVar, 48.0f, 42.0f);
            if (z6) {
                i0Var2.j0(267574832);
                z10 = false;
                i0Var2.s(false);
                jS = in.swiggy.android.composer.theme.colors.a.f38997d;
            } else {
                z10 = false;
                if (z7) {
                    i0Var2.j0(267686773);
                    i0Var2.s(false);
                    jS = in.swiggy.android.composer.theme.colors.a.f38998e;
                } else {
                    i0Var2.j0(267757267);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar10 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    jS = wVar10.S();
                    i0Var2.s(false);
                }
            }
            q qVarD13 = p.d(qVarP2, jS, androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var2, j0Var2.f44773c)));
            z0 z0VarD3 = r.d(androidx.compose.ui.b.f6882e, z10);
            int iHashCode10 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM10 = i0Var2.m();
            q qVarD14 = androidx.compose.ui.j.d(i0Var2, qVarD13);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD3, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM10, function3);
            androidx.activity.a.u(iHashCode10, i0Var2, function4, i0Var2, function5);
            androidx.compose.runtime.j.r(i0Var2, qVarD14, function6);
            k0 k0Var2 = n2.f3607c;
            a0 a0VarA5 = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
            int iHashCode11 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM11 = i0Var2.m();
            q qVarD15 = androidx.compose.ui.j.d(i0Var2, k0Var2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA5, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM11, function3);
            androidx.activity.a.u(iHashCode11, i0Var2, function4, i0Var2, function5);
            androidx.compose.runtime.j.r(i0Var2, qVarD15, function6);
            androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(aVar2.f37795e, i0Var2, 0);
            q qVarG3 = n2.g(n2.s(nVar, 14.0f), 14.0f);
            if (z9) {
                i0Var2.j0(-2048857218);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar11 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                z11 = false;
                i0Var2.s(false);
                qVar = new androidx.compose.ui.graphics.q(wVar11.B(), 5);
                i0Var2.s(false);
            } else {
                z11 = false;
                i0Var2.j0(-2048732443);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar12 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                qVar = new androidx.compose.ui.graphics.q(wVar12.s1(), 5);
                i0Var2.s(false);
            }
            z12 = z11;
            p.a(cVarA1, "Address Icon", qVarG3, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
            String str3 = aVar2.b;
            addressHalfcardHelper$TextType = AddressHalfcardHelper$TextType.DISTANCE_INFO;
            addressHalfcardHelper$TextType.getClass();
            if (z7) {
                i0Var2.j0(-548931272);
                i4 = in.swiggy.android.composer.feature.addressHalfCard.util.a.f37802a[addressHalfcardHelper$TextType.ordinal()];
                z13 = true;
                if (i4 != 1) {
                    i0Var2.j0(-1680273411);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar13 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(z12);
                    jS1 = wVar13.B();
                    i0Var2.s(z12);
                } else if (i4 != 2) {
                    i0Var2.j0(-1680270919);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar14 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(z12);
                    jS1 = wVar14.f();
                    i0Var2.s(z12);
                } else {
                    if (i4 == 3) {
                        throw defpackage.w.y(-1680275446, i0Var2, z12);
                    }
                    i0Var2.j0(-1680268454);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar15 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(z12);
                    jS1 = wVar15.j();
                    i0Var2.s(z12);
                }
                i0Var2.s(z12);
            } else {
                z13 = true;
                i0Var2.j0(-548667679);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar16 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(z12);
                jS1 = wVar16.s1();
                i0Var2.s(z12);
            }
            i0Var2.j0(1076531830);
            g0 g0Var2 = (g0) i0Var2.k(l0.f44793a);
            i0Var2.s(z12);
            boolean z17 = z13;
            in.swiggy.android.commons.utils.c.p(str3, androidx.compose.foundation.layout.k.k(nVar, 2.0f), jS1, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, g0Var2.K, false, i0Var2, 48, 3120, 186360);
            i0Var2.s(z17);
            i0Var2.s(z17);
            q qVarH2 = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, j2.a(nVar, 1.0f))));
            a0 a0VarA6 = z.a(dVar2, eVar2, i0Var2, 0);
            int iHashCode12 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM12 = i0Var2.m();
            q qVarD16 = androidx.compose.ui.j.d(i0Var2, qVarH2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA6, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM12, function3);
            androidx.activity.a.u(iHashCode12, i0Var2, function4, i0Var2, function5);
            androidx.compose.runtime.j.r(i0Var2, qVarD16, function6);
            q qVarE2 = n2.e(nVar, 1.0f);
            i2 i2VarA4 = g2.a(fVar4, fVar3, i0Var2, 48);
            int iHashCode13 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM13 = i0Var2.m();
            q qVarD17 = androidx.compose.ui.j.d(i0Var2, qVarE2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA4, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM13, function3);
            androidx.activity.a.u(iHashCode13, i0Var2, function4, i0Var2, function5);
            androidx.compose.runtime.j.r(i0Var2, qVarD17, function6);
            String str4 = aVar.f37796f;
            TextColor textColorC2 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.C(aVar, AddressHalfcardHelper$TextType.HEADER);
            TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
            }
            x.g(str4, textStyleV3, textColorC2, androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, z17 ? 1 : 0, new r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false)), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597488, 0, 8096);
            i0Var = i0Var2;
            if (z6) {
                i0Var.j0(1899312276);
                q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar17 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                q qVarL2 = androidx.compose.foundation.layout.k.l(p.d(qVarO2, wVar17.k0(), androidx.compose.foundation.shape.g.a(100)), 4.0f, 2.0f);
                z0 z0VarD4 = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode14 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM14 = i0Var.m();
                q qVarD18 = androidx.compose.ui.j.d(i0Var, qVarL2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD4, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM14, function3);
                androidx.activity.a.u(iHashCode14, i0Var, function4, i0Var, function5);
                androidx.compose.runtime.j.r(i0Var, qVarD18, function6);
                nVar2 = nVar;
                x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.address.f.selected_tag), TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.COLOR_POSITIVE, null, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8184);
                i0Var = i0Var;
                z14 = true;
                i0Var.s(true);
                z15 = false;
            } else {
                nVar2 = nVar;
                z14 = true;
                z15 = false;
                i0Var.j0(1893554584);
            }
            i0Var.s(z15);
            i0Var.s(z14);
            aVar2 = aVar;
            i0 i0Var4 = i0Var;
            x.g(aVar2.f37797g, TextStyleV2.BODY3_NEUTRAL_REGULAR, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.C(aVar2, AddressHalfcardHelper$TextType.SUB_HEADER), null, 2, null, 2, false, null, false, null, null, null, i0Var4, 1597488, 0, 8104);
            i0Var2 = i0Var4;
            i0Var2.s(true);
            i0Var2.s(true);
            q qVarG4 = n2.g(n2.e(nVar2, 1.0f), 1.0f);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar18 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            r.a(p.d(qVarG4, wVar18.m1(), u0Var2), i0Var2, 0);
            i0Var2.s(true);
            z4 = z9;
        } else {
            i0Var2.c0();
            z4 = z2;
        }
        y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m(aVar2, z4, function0, i2, i3, 0);
        }
    }

    public static final void d(String str, Integer num, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        q qVar2;
        q qVar3;
        boolean z;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(839707923);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(num) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarO = n2.o(nVar, 100.0f);
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(lVarG.getValue(), true, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, i0Var, 956);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            com.airbnb.lottie.j value = lVarG.getValue();
            androidx.compose.ui.layout.n nVar2 = o.f7679a;
            w wVar = w.f3660a;
            if (value != null || num == null) {
                i0Var.j0(-49681841);
                com.airbnb.lottie.j value2 = lVarG.getValue();
                q qVarB = wVar.b(nVar);
                boolean zG = i0Var.g(fVarA);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new a(fVarA, 0);
                    i0Var.t0(objU);
                }
                qVar3 = qVarO;
                com.airbnb.lottie.compose.c.c(value2, (Function0) objU, qVarB, false, false, false, false, null, false, null, null, nVar2, false, false, null, null, false, i0Var, 0, 48, 129016);
                i0Var = i0Var;
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(-49993205);
                p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var, (i4 >> 3) & 14), null, androidx.compose.ui.draw.n.a(wVar.b(nVar), androidx.compose.foundation.shape.g.f4514a), null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
                z = true;
                qVar3 = qVarO;
            }
            i0Var.s(z);
            qVar2 = qVar3;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(str, num, qVar2, i2, 21);
        }
    }
}
