package in.swiggy.address.searchLocation.ui.headerButton;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.material.b3;
import androidx.compose.material.v1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.j;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.transition.o;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import defpackage.v;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.compose.theme.x;
import in.swiggy.android.dls.compose.theme.y;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h {
    public static final void a(q qVar, in.swiggy.address.ui.addAddress.b bVar, Function0 function0, m mVar, int i2) {
        i0 i0Var;
        boolean z;
        bVar.getClass();
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(786660046);
        int i3 = i2 | (i0Var2.g(qVar) ? 4 : 2) | (i0Var2.g(bVar) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            ThemeType themeType = (ThemeType) i0Var2.k(s.f37745a);
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F(themeType);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var2, 6);
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean zEquals = bVar.equals(in.swiggy.address.ui.addAddress.a.f28862a);
            n nVar = n.b;
            w0 w0Var = l.f6605a;
            androidx.compose.foundation.layout.e eVar = androidx.compose.foundation.layout.k.f3589e;
            if (zEquals) {
                i0Var2.j0(-2081003297);
                q qVarA = j2.a(nVar, 1.0f);
                in.swiggy.android.dls.icon.compose.b bVar2 = zF ? new in.swiggy.android.dls.icon.compose.b(i.dls_location_pin_20dp) : new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.d(themeType));
                IconColor iconColor = zF ? IconColor.COLOR_PRIMARY : null;
                boolean z2 = (i3 & 896) == 256;
                Object objU = i0Var2.U();
                if (z2 || objU == w0Var) {
                    objU = new v1(20, function0);
                    i0Var2.t0(objU);
                }
                z = true;
                g.a(qVarA, bVar2, iconColor, "Use Current Location", "Use Current Location", 3, null, eVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, (Function0) objU, i0Var2, 12610560, 0, 3904);
                i0Var = i0Var2;
                i0Var.s(false);
            } else {
                z = true;
                i0Var2.j0(-2080326133);
                q qVarA2 = j2.a(nVar, 1.0f);
                in.swiggy.android.dls.icon.compose.b bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.e(themeType));
                boolean z3 = (i3 & 896) == 256;
                Object objU2 = i0Var2.U();
                if (z3 || objU2 == w0Var) {
                    objU2 = new v1(9, function0);
                    i0Var2.t0(objU2);
                }
                g.a(qVarA2, bVar3, null, "Turn on Location", "Turn on Location", 3, null, eVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, (Function0) objU2, i0Var2, 12610944, 0, 3904);
                i0Var = i0Var2;
                i0Var.s(false);
            }
            i0Var.s(z);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(qVar, bVar, function0, i2, 17);
        }
    }

    public static final void b(q qVar, boolean z, in.swiggy.address.ui.addAddress.b bVar, Function0 function0, Function0 function1, m mVar, int i2) {
        i0 i0Var;
        int i3;
        in.swiggy.address.ui.addAddress.a aVar;
        n nVar;
        w0 w0Var;
        boolean z2;
        float f2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1646589751);
        int i4 = i2 | (i0Var2.g(qVar) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.g(bVar) ? 256 : 128) | (i0Var2.i(function0) ? 2048 : 1024) | (i0Var2.i(function1) ? 16384 : 8192);
        if (i0Var2.Z(i4 & 1, (i4 & 9363) != 9362)) {
            ThemeType themeType = (ThemeType) i0Var2.k(s.f37745a);
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F(themeType);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var2, 6);
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.address.ui.addAddress.a aVar2 = in.swiggy.address.ui.addAddress.a.f28862a;
            boolean zE = Intrinsics.e(bVar, aVar2);
            n nVar2 = n.b;
            w0 w0Var2 = l.f6605a;
            if (zE) {
                i0Var2.j0(-1917419243);
                q qVarA = j2.a(nVar2, 0.53f);
                in.swiggy.android.dls.icon.compose.b bVar2 = zF ? new in.swiggy.android.dls.icon.compose.b(i.dls_location_pin_20dp) : new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.d(themeType));
                IconColor iconColor = zF ? IconColor.COLOR_PRIMARY : null;
                boolean z3 = (i4 & 7168) == 2048;
                Object objU = i0Var2.U();
                if (z3 || objU == w0Var2) {
                    objU = new v1(8, function0);
                    i0Var2.t0(objU);
                }
                i3 = i4;
                w0Var = w0Var2;
                aVar = aVar2;
                nVar = nVar2;
                z2 = false;
                g.a(qVarA, bVar2, iconColor, "Use Current Location", "Use Current Location", 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, (Function0) objU, i0Var2, 27648, 0, 4064);
                i0Var = i0Var2;
                i0Var.s(false);
                f2 = 0.5f;
            } else {
                i3 = i4;
                aVar = aVar2;
                nVar = nVar2;
                w0Var = w0Var2;
                z2 = false;
                i0Var2.j0(-1916844286);
                q qVarA2 = j2.a(nVar, 0.5f);
                f2 = 0.5f;
                in.swiggy.android.dls.icon.compose.b bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.e(themeType));
                boolean z4 = (i3 & 7168) == 2048;
                Object objU2 = i0Var2.U();
                if (z4 || objU2 == w0Var) {
                    objU2 = new v1(14, function0);
                    i0Var2.t0(objU2);
                }
                g.a(qVarA2, bVar3, null, "Turn on Location", "Turn on Location", 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, (Function0) objU2, i0Var2, 28032, 0, 4064);
                i0Var = i0Var2;
                i0Var.s(false);
            }
            boolean z5 = (i3 & 896) == 256 ? true : z2;
            Object objU3 = i0Var.U();
            if (z5 || objU3 == w0Var) {
                objU3 = Float.valueOf(Intrinsics.e(bVar, aVar) ? 0.47f : f2);
                i0Var.t0(objU3);
            }
            float fFloatValue = ((Number) objU3).floatValue();
            if (z) {
                i0Var.j0(-1916051988);
                q qVarA3 = j2.a(nVar, fFloatValue);
                in.swiggy.android.dls.icon.compose.b bVar4 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.a(themeType));
                IconColor iconColor2 = zF ? IconColor.COLOR_PRIMARY : null;
                boolean z6 = (i3 & 57344) == 16384 ? true : z2;
                Object objU4 = i0Var.U();
                if (z6 || objU4 == w0Var) {
                    objU4 = new v1(15, function1);
                    i0Var.t0(objU4);
                }
                i0 i0Var3 = i0Var;
                g.a(qVarA3, bVar4, iconColor2, "Add New Address", "Add New Address", 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, (Function0) objU4, i0Var3, 27648, 0, 4064);
                i0Var = i0Var3;
            } else {
                i0Var.j0(-1928146297);
            }
            i0Var.s(z2);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(qVar, z, bVar, function0, function1, i2, 3);
        }
    }

    public static final void c(q qVar, final in.swiggy.address.searchLocation.sources.data.c cVar, in.swiggy.address.ui.addAddress.b bVar, boolean z, Function0 function0, Function0 function1, Function0 function2, m mVar, int i2) {
        cVar.getClass();
        bVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(832757629);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(cVar) ? 32 : 16) | (i0Var.g(bVar) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 16384 : 8192) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function2) ? 1048576 : 524288);
        final int i4 = 0;
        final int i5 = 1;
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            int i6 = i3 & 112;
            boolean z2 = i6 == 32;
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (z2 || objU == w0Var) {
                objU = t.h(new Function0() { // from class: in.swiggy.address.searchLocation.ui.headerButton.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7 = i4;
                        boolean z3 = false;
                        in.swiggy.address.searchLocation.sources.data.c cVar2 = cVar;
                        switch (i7) {
                            case 0:
                                if (cVar2.f28560a && cVar2.b && cVar2.f28561c) {
                                    z3 = true;
                                }
                                return Boolean.valueOf(z3);
                            default:
                                if (cVar2.f28560a && !cVar2.b && !cVar2.f28561c) {
                                    z3 = true;
                                }
                                return Boolean.valueOf(z3);
                        }
                    }
                });
                i0Var.t0(objU);
            }
            y2 y2Var = (y2) objU;
            i4 = i6 == 32 ? 1 : 0;
            Object objU2 = i0Var.U();
            if (i4 != 0 || objU2 == w0Var) {
                objU2 = t.h(new Function0() { // from class: in.swiggy.address.searchLocation.ui.headerButton.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7 = i5;
                        boolean z3 = false;
                        in.swiggy.address.searchLocation.sources.data.c cVar2 = cVar;
                        switch (i7) {
                            case 0:
                                if (cVar2.f28560a && cVar2.b && cVar2.f28561c) {
                                    z3 = true;
                                }
                                return Boolean.valueOf(z3);
                            default:
                                if (cVar2.f28560a && !cVar2.b && !cVar2.f28561c) {
                                    z3 = true;
                                }
                                return Boolean.valueOf(z3);
                        }
                    }
                });
                i0Var.t0(objU2);
            }
            y2 y2Var2 = (y2) objU2;
            z2 z2Var = AndroidCompositionLocals_androidKt.b;
            Context contextThemeWrapper = (Context) i0Var.k(z2Var);
            ThemeType themeType = (ThemeType) i0Var.k(s.f37745a);
            boolean zG = i0Var.g(contextThemeWrapper) | i0Var.e(themeType.ordinal());
            Object objU3 = i0Var.U();
            if (zG || objU3 == w0Var) {
                if (in.swiggy.android.foodcartcommons.services.c.F(themeType)) {
                    contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, u.j0(themeType));
                }
                i0Var.t0(contextThemeWrapper);
                objU3 = contextThemeWrapper;
            }
            androidx.compose.runtime.j.a(z2Var.a((Context) objU3), androidx.compose.runtime.internal.g.d(-701307843, new c(qVar, bVar, function0, z, function1, function2, cVar, y2Var2, y2Var), i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new v(qVar, cVar, bVar, z, function0, function1, function2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d2  */
    public static final void d(q qVar, in.swiggy.address.ui.addAddress.b bVar, Function0 function0, Function0 function1, Function0 function2, m mVar, int i2) {
        float f2;
        boolean z;
        w0 w0Var;
        w0 w0Var2;
        boolean z2;
        Object objU;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2083434955);
        int i3 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(bVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            ThemeType themeType = (ThemeType) i0Var.k(s.f37745a);
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F(themeType);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean zE = Intrinsics.e(bVar, in.swiggy.address.ui.addAddress.a.f28862a);
            n nVar = n.b;
            w0 w0Var3 = l.f6605a;
            if (zE) {
                i0Var.j0(-1612949270);
                q qVarA = j2.a(nVar, 1.0f);
                in.swiggy.android.dls.icon.compose.b bVar2 = zF ? new in.swiggy.android.dls.icon.compose.b(i.dls_location_pin_20dp) : new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.d(themeType));
                IconColor iconColor = zF ? IconColor.COLOR_PRIMARY : null;
                boolean z3 = (i3 & 896) == 256;
                Object objU2 = i0Var.U();
                if (z3 || objU2 == w0Var3) {
                    objU2 = new v1(16, function0);
                    i0Var.t0(objU2);
                }
                f2 = 1.0f;
                z = false;
                f(qVarA, bVar2, iconColor, "Use Current\nLocation", "Use Current\nLocation", (Function0) objU2, i0Var, 27648);
                i0Var.s(false);
                w0Var = w0Var3;
            } else {
                f2 = 1.0f;
                z = false;
                i0Var.j0(-1612383210);
                q qVarA2 = j2.a(nVar, 1.0f);
                in.swiggy.android.dls.icon.compose.b bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.e(themeType));
                boolean z4 = (i3 & 896) == 256;
                Object objU3 = i0Var.U();
                if (z4 || objU3 == w0Var3) {
                    objU3 = new v1(17, function0);
                    i0Var.t0(objU3);
                }
                w0Var = w0Var3;
                f(qVarA2, bVar3, null, "Turn on\nLocation", "Turn on\nLocation", (Function0) objU3, i0Var, 28032);
                i0Var.s(false);
            }
            q qVarA3 = j2.a(nVar, f2);
            in.swiggy.android.dls.icon.compose.b bVar4 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.a(themeType));
            IconColor iconColor2 = zF ? IconColor.COLOR_PRIMARY : null;
            boolean z5 = (i3 & 7168) == 2048 ? true : z;
            Object objU4 = i0Var.U();
            if (z5) {
                w0Var2 = w0Var;
            } else {
                w0Var2 = w0Var;
                if (objU4 == w0Var2) {
                }
                w0 w0Var4 = w0Var2;
                f(qVarA3, bVar4, iconColor2, "Add New\nAddress", "Add New\nAddress", (Function0) objU4, i0Var, 27648);
                q qVarA4 = j2.a(nVar, f2);
                in.swiggy.android.dls.icon.compose.b bVar5 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.address.b.ic_request_whatsapp);
                if ((i3 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU = i0Var.U();
                if (z2 || objU == w0Var4) {
                    objU = new v1(19, function2);
                    i0Var.t0(objU);
                }
                f(qVarA4, bVar5, null, "Request\nAddress", "Request\nAddress", (Function0) objU, i0Var, 28032);
                i0Var.s(true);
            }
            objU4 = new v1(18, function1);
            i0Var.t0(objU4);
            w0 w0Var5 = w0Var2;
            f(qVarA3, bVar4, iconColor2, "Add New\nAddress", "Add New\nAddress", (Function0) objU4, i0Var, 27648);
            q qVarA5 = j2.a(nVar, f2);
            in.swiggy.android.dls.icon.compose.b bVar6 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.address.b.ic_request_whatsapp);
            if ((i3 & 57344) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            objU = i0Var.U();
            if (z2) {
                objU = new v1(19, function2);
                i0Var.t0(objU);
            } else {
                objU = new v1(19, function2);
                i0Var.t0(objU);
            }
            f(qVarA5, bVar6, null, "Request\nAddress", "Request\nAddress", (Function0) objU, i0Var, 28032);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(qVar, bVar, function0, function1, function2, i2, 1);
        }
    }

    public static final void e(q qVar, in.swiggy.address.ui.addAddress.b bVar, Function0 function0, Function0 function1, Function0 function2, m mVar, int i2) {
        i0 i0Var;
        int i3;
        n nVar;
        float f2;
        boolean z;
        w0 w0Var;
        i0 i0Var2;
        Function0 function3 = function2;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-830043208);
        int i4 = i2 | (i0Var3.g(qVar) ? 4 : 2) | (i0Var3.g(bVar) ? 32 : 16) | (i0Var3.i(function0) ? 256 : 128) | (i0Var3.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var3.i(function3) ? 16384 : 8192);
        if (i0Var3.Z(i4 & 1, (i4 & 9363) != 9362)) {
            ThemeType themeType = (ThemeType) i0Var3.k(s.f37745a);
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F(themeType);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(false)), androidx.compose.ui.b.f6887j, i0Var3, 6);
            int iHashCode = Long.hashCode(i0Var3.T);
            k kVarM = i0Var3.m();
            q qVarD = j.d(i0Var3, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function4);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean zE = Intrinsics.e(bVar, in.swiggy.address.ui.addAddress.a.f28862a);
            n nVar2 = n.b;
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.k.f3586a;
            w0 w0Var2 = l.f6605a;
            if (zE) {
                i0Var3.j0(331564565);
                q qVarA = j2.a(nVar2, 1.0f);
                in.swiggy.android.dls.icon.compose.b bVar2 = zF ? new in.swiggy.android.dls.icon.compose.b(i.dls_location_pin_20dp) : new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.d(themeType));
                IconColor iconColor = zF ? IconColor.COLOR_PRIMARY : null;
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                boolean z2 = (i4 & 896) == 256;
                Object objU = i0Var3.U();
                if (z2 || objU == w0Var2) {
                    objU = new v1(10, function0);
                    i0Var3.t0(objU);
                }
                f2 = 1.0f;
                z = false;
                i3 = i4;
                nVar = nVar2;
                g.a(qVarA, bVar2, iconColor, "Use Current Location", "Use Current Location", 0, null, fVar, 64.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, textStyleV2, (Function0) objU, i0Var3, 918580224, 48, 1120);
                i0Var2 = i0Var3;
                i0Var2.s(false);
                w0Var = w0Var2;
            } else {
                i3 = i4;
                nVar = nVar2;
                f2 = 1.0f;
                z = false;
                i0Var3.j0(332329025);
                q qVarA2 = j2.a(nVar, 1.0f);
                in.swiggy.android.dls.icon.compose.b bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.e(themeType));
                TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_BOLD;
                boolean z3 = (i3 & 896) == 256;
                Object objU2 = i0Var3.U();
                if (z3 || objU2 == w0Var2) {
                    objU2 = new v1(11, function0);
                    i0Var3.t0(objU2);
                }
                w0Var = w0Var2;
                g.a(qVarA2, bVar3, null, "Turn on Location", "Turn on Location", 0, null, fVar, 64.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, textStyleV3, (Function0) objU2, i0Var3, 918580608, 48, 1120);
                i0Var2 = i0Var3;
                i0Var2.s(false);
            }
            q qVarA3 = j2.a(nVar, f2);
            in.swiggy.android.dls.icon.compose.b bVar4 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.address.searchLocation.ui.utils.a.a(themeType));
            IconColor iconColor2 = zF ? IconColor.COLOR_PRIMARY : null;
            TextStyleV2 textStyleV4 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            boolean z4 = (i3 & 7168) == 2048 ? true : z;
            Object objU3 = i0Var2.U();
            w0 w0Var3 = w0Var;
            if (z4 || objU3 == w0Var3) {
                objU3 = new v1(12, function1);
                i0Var2.t0(objU3);
            }
            i0 i0Var4 = i0Var2;
            g.a(qVarA3, bVar4, iconColor2, "Add New Address", "Add New Address", 0, null, fVar, 64.0f, 18.0f, 8.0f, textStyleV4, (Function0) objU3, i0Var4, 918580224, 54, 96);
            q qVarA4 = j2.a(nVar, f2);
            in.swiggy.android.dls.icon.compose.b bVar5 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.address.b.ic_request_whatsapp);
            boolean z5 = (i3 & 57344) == 16384;
            Object objU4 = i0Var4.U();
            if (z5 || objU4 == w0Var3) {
                function3 = function2;
                objU4 = new v1(13, function3);
                i0Var4.t0(objU4);
            } else {
                function3 = function2;
            }
            g.a(qVarA4, bVar5, null, "Request Address", "Request Address", 0, null, fVar, 64.0f, 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, textStyleV4, (Function0) objU4, i0Var4, 918580608, 48, 1120);
            i0Var = i0Var4;
            i0Var.s(true);
        } else {
            i0Var = i0Var3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(qVar, bVar, function0, function1, function3, i2, 0);
        }
    }

    public static final void f(q qVar, in.swiggy.android.dls.icon.compose.b bVar, IconColor iconColor, String str, String str2, Function0 function0, m mVar, int i2) {
        long jS;
        long jX1;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1948519889);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(bVar) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= i0Var.e(iconColor == null ? -1 : iconColor.ordinal()) ? 256 : 128;
        }
        int i4 = i3 | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i4 & 1, (73875 & i4) != 73874)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU);
            }
            d0 d0Var = (d0) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            h1 h1VarB = androidx.compose.foundation.interaction.e.b(lVar, i0Var);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(1.0f);
                i0Var.t0(objU3);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU3;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) h1VarB.getValue()).booleanValue() ? 0.95f : 1.0f, null, "scale", null, i0Var, 3072, 22);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var.k(s.f37745a));
            Boolean bool = (Boolean) h1VarB.getValue();
            bool.getClass();
            boolean zG = i0Var.g(h1VarB) | i0Var.i(view);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                objU4 = new OutlinedAddressTileKt$OutlinedAddressTile$1$1(view, h1VarB, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var, bool, (Function2) objU4);
            q qVarG = n2.g(qVar, 86.0f);
            boolean zI = i0Var.i(d0Var) | i0Var.i(bVar2) | i0Var.i(view) | ((i4 & 458752) == 131072);
            Object objU5 = i0Var.U();
            if (zI || objU5 == w0Var) {
                objU5 = new d(d0Var, bVar2, view, function0, 1);
                i0Var.t0(objU5);
            }
            q qVarI = o.I(o.I(p.i(qVarG, lVar, null, false, null, null, (Function0) objU5, 28), ((Number) y2VarB.getValue()).floatValue()), ((Number) bVar2.d()).floatValue());
            if (zF) {
                i0Var.j0(1874491669);
                i0Var.j0(468356887);
                jS = com.airbnb.lottie.compose.a.a(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), r17);
            } else {
                i0Var.j0(1874557203);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(r17);
                jS = wVar.s();
                i0Var.s(r17);
            }
            i0Var.j0(49132942);
            x xVar = (x) i0Var.k(y.f44895a);
            i0Var.s(r17);
            xVar.getClass();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
            if (zF) {
                i0Var.j0(1874786448);
                i0Var.j0(468356887);
                w wVar2 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(r17);
                jX1 = wVar2.m1();
                i0Var.s(r17);
            } else {
                i0Var.j0(1874856911);
                i0Var.j0(468356887);
                w wVar3 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(r17);
                jX1 = wVar3.X1();
                i0Var.s(r17);
            }
            u.b(qVarI, fVarB, jS, 0L, com.facebook.appevents.j.a(jX1, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(969539597, new androidx.compose.foundation.j(18, str2, iconColor, bVar), i0Var), i0Var, 1769472, 8);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(qVar, bVar, iconColor, str, str2, function0, i2, 6);
        }
    }
}
