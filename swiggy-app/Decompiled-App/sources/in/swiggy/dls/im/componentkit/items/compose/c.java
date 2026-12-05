package in.swiggy.dls.im.componentkit.items.compose;

import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.material.q5;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.e;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.unit.d;
import com.google.android.gms.ads.y;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.x;
import in.swiggy.android.widget.im.cross.sell.compose.h;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {
    static {
        in.swiggy.android.accounts.utils.b.C(in.swiggy.android.accounts.utils.b.g());
    }

    public static final void a(a aVar, q qVar, m mVar, int i2) {
        a aVar2;
        i0 i0Var;
        q qVar2;
        float f2;
        TextStyleV2 textStyleV2;
        int i3;
        boolean z;
        long j2;
        String upperCase;
        String strZ;
        boolean z2;
        aVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(51823992);
        int i4 = i2 | (i0Var2.g(aVar) ? 4 : 2) | 48;
        if (i0Var2.Z(i4 & 1, (i4 & 19) != 18)) {
            String str = aVar.f83788f;
            boolean z3 = aVar.f83785c;
            boolean z4 = aVar.f83787e;
            int i5 = aVar.f83784a;
            if (i5 < 0 || i5 >= 1000) {
                f2 = (1000 > i5 || i5 >= 10000) ? 8.0f : 10.0f;
            } else {
                f2 = 12.0f;
            }
            if (i5 < 0 || i5 >= 1000) {
                textStyleV2 = (1000 > i5 || i5 >= 10000) ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_BOLD;
            } else {
                textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            }
            TextStyleV2 textStyleV3 = textStyleV2;
            boolean z5 = z4 || !z3;
            if (z4) {
                i3 = in.swiggy.dls.im.componentkit.c.im_ck_instarush_background_v2;
            } else {
                i3 = i5 >= 1000 ? in.swiggy.dls.im.componentkit.c.im_ck_max_saver_background_v2_small : in.swiggy.dls.im.componentkit.c.im_ck_max_saver_background_v2;
            }
            int i6 = z4 ? in.swiggy.dls.im.componentkit.c.im_ck_deal_rush_tag_icon : in.swiggy.dls.im.componentkit.c.im_ck_max_saver_locked;
            float f3 = (z4 || i5 >= 1000) ? 68.0f : 67.0f;
            float f4 = z4 ? 38.0f : 39.0f;
            long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.dls.im.componentkit.a.im_ck_color_max_saver_primary);
            long jC = a0.c(0.75f, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.dls.im.componentkit.a.im_ck_color_instarush), 14);
            i0Var2.j0(1996926930);
            i0Var2.s(false);
            n nVar = n.b;
            q qVarThen = n2.l(nVar, f3, f4).then(nVar);
            g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            int i7 = i6;
            Function0 function0 = f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
            Function2 function3 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            Function2 function5 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            float f5 = f2;
            qVar2 = nVar;
            p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var2, 0), null, n2.f3607c, null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            e eVar = androidx.compose.ui.b.f6890m;
            q qVarO = androidx.compose.foundation.layout.k.o(w.f3660a.a(qVar2, gVar), 8.0f, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            k kVarM2 = i0Var2.m();
            q qVarD2 = j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar2);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            k kVarM3 = i0Var2.m();
            q qVarD3 = j.d(i0Var2, qVarH);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
            if (z5) {
                i0Var2.j0(1507990349);
                z = false;
                p.a(com.google.android.play.core.appupdate.b.A0(i7, i0Var2, 0), null, n2.o(qVar2, f5), null, o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            } else {
                z = false;
                i0Var2.j0(1502473930);
            }
            i0Var2.s(z);
            if (z4) {
                i0Var2.j0(1508301992);
                c(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_price, new Object[]{Integer.valueOf(i5)}, i0Var2), textStyleV3, TextColor.PERISHABLE_DEAL_RUSH_PRIMARY, null, null, false, i0Var2, 196992, 24);
                i0Var = i0Var2;
                i0Var.s(false);
                j2 = jN;
            } else {
                i0Var2.j0(1508660321);
                j2 = jN;
                c(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_price, new Object[]{Integer.valueOf(i5)}, i0Var2), textStyleV3, TextColor.MAX_SAVER_PRIMARY, null, new a0(j2), false, i0Var2, 196992, 8);
                i0Var = i0Var2;
                i0Var.s(false);
            }
            i0Var.s(true);
            if (z4 && (str == null || StringsKt.T(str))) {
                i0Var.j0(444490510);
                i0Var.s(false);
                z2 = true;
                aVar2 = aVar;
            } else {
                i0Var.j0(451176807);
                if (z4) {
                    i0Var.j0(568746566);
                    upperCase = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.im.componentkit.g.im_ck_instarush_only_till);
                    i0Var.s(false);
                } else if (z3) {
                    i0Var.j0(568752479);
                    upperCase = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.im.componentkit.g.im_ck_max_saver_unlocked_tagline_top).toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    i0Var.s(false);
                } else {
                    i0Var.j0(568755807);
                    upperCase = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.im.componentkit.g.im_ck_max_saver_locked_tagline_top).toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    i0Var.s(false);
                }
                if (z4) {
                    i0Var.j0(568759844);
                    i0Var.s(false);
                    aVar2 = aVar;
                    strZ = str;
                } else if (z3) {
                    i0Var.j0(451746121);
                    i0Var.s(false);
                    strZ = null;
                    aVar2 = aVar;
                } else {
                    i0Var.j0(568763024);
                    aVar2 = aVar;
                    strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.dls.im.componentkit.g.im_ck_max_saver_price_v2, new Object[]{Integer.valueOf(aVar2.b)}, i0Var);
                    i0Var.s(false);
                }
                long j3 = z4 ? jC : j2;
                z2 = true;
                d(upperCase, strZ, j3, !z4, i0Var, 0);
                i0Var.s(false);
            }
            i0Var.s(z2);
            i0Var.s(z2);
        } else {
            aVar2 = aVar;
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(aVar2, qVar2, i2, 29);
        }
    }

    public static final void b(b bVar, q qVar, m mVar, int i2) {
        i0 i0Var;
        q qVar2;
        bVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(216264824);
        int i3 = (i0Var2.g(bVar) ? 4 : 2) | i2 | 48;
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            qVar2 = n.b;
            q qVarJ = y.j(n2.p(qVar2, 72.0f, 39.0f), bVar.b ? 1.0f : 0.5f);
            g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, f.f7794d);
            p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_ck_pass_price_background, i0Var2, 0), null, n2.f3607c, null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            String strI = l.i(bVar.f83789a, "₹");
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            TextColor textColor = TextColor.ITEM_PASS_PRIMARY;
            c(strI, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(qVar2, 12.0f, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), null, false, i0Var2, 3504, 48);
            e(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.dls.im.componentkit.g.im_ck_pass_price_label), textColor, y.j(n1.g(w.f3660a.a(qVar2, gVar), 10.0f, 24.0f), 0.9f), false, false, i0Var2, 24624);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.restaurant.collection.header.compose.a(bVar, qVar2, i2, 28);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public static final void c(String str, TextStyleV2 textStyleV2, TextColor textColor, q qVar, a0 a0Var, boolean z, m mVar, int i2, int i3) {
        q qVar2;
        int i4;
        a0 a0Var2;
        int i5;
        int i6;
        int i7;
        boolean z2;
        int i8;
        boolean z3;
        q qVar3;
        boolean z4;
        y1 y1VarW;
        boolean z5;
        q qVar4;
        a0 a0Var3;
        boolean z6;
        Context context;
        boolean zG;
        Object objU;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-809870378);
        int i9 = (i0Var.g(str) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i9 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        int i10 = i3 & 8;
        if (i10 == 0) {
            if ((i2 & 3072) == 0) {
                qVar2 = qVar;
                i9 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i4 = i3 & 16;
            if (i4 != 0) {
                i6 = i9 | 24576;
                a0Var2 = a0Var;
            } else {
                a0Var2 = a0Var;
                if (i0Var.g(a0Var2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i6 = i9 | i5;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                if ((196608 & i2) == 0) {
                    z2 = z;
                    if (i0Var.h(z2)) {
                        i8 = 131072;
                    } else {
                        i8 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i6 |= i8;
                }
                if ((74899 & i6) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var.Z(i6 & 1, z3)) {
                    if (i10 != 0) {
                        qVar4 = n.b;
                        z5 = true;
                    } else {
                        z5 = true;
                        qVar4 = qVar2;
                    }
                    if (i4 != 0) {
                        a0Var3 = null;
                    } else {
                        a0Var3 = a0Var2;
                    }
                    if (i7 != 0) {
                        z6 = z5;
                    } else {
                        z6 = z2;
                    }
                    z2 z2Var = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(894288022, new in.swiggy.android.accounts.components.ui.screen.a(str, textStyleV2, textColor, qVar4, z6, a0Var3), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    z4 = z6;
                    a0Var2 = a0Var3;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    z4 = z2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.c(str, textStyleV2, textColor, qVar3, a0Var2, z4, i2, i3);
                }
            }
            i6 |= 196608;
            z2 = z;
            if ((74899 & i6) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var.Z(i6 & 1, z3)) {
                if (i10 != 0) {
                    qVar4 = n.b;
                    z5 = true;
                } else {
                    z5 = true;
                    qVar4 = qVar2;
                }
                if (i4 != 0) {
                    a0Var3 = null;
                } else {
                    a0Var3 = a0Var2;
                }
                if (i7 != 0) {
                    z6 = z5;
                } else {
                    z6 = z2;
                }
                z2 z2Var2 = AndroidCompositionLocals_androidKt.b;
                context = (Context) i0Var.k(z2Var2);
                zG = i0Var.g(context);
                objU = i0Var.U();
                if (zG) {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                } else {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.a(z2Var2.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(894288022, new in.swiggy.android.accounts.components.ui.screen.a(str, textStyleV2, textColor, qVar4, z6, a0Var3), i0Var), i0Var, 56);
                qVar3 = qVar4;
                z4 = z6;
                a0Var2 = a0Var3;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                z4 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.c(str, textStyleV2, textColor, qVar3, a0Var2, z4, i2, i3);
            }
        }
        i9 |= 3072;
        qVar2 = qVar;
        i4 = i3 & 16;
        if (i4 != 0) {
            i6 = i9 | 24576;
            a0Var2 = a0Var;
        } else {
            a0Var2 = a0Var;
            if (i0Var.g(a0Var2)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i6 = i9 | i5;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            if ((196608 & i2) == 0) {
                z2 = z;
                if (i0Var.h(z2)) {
                    i8 = 131072;
                } else {
                    i8 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i6 |= i8;
            }
            if ((74899 & i6) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var.Z(i6 & 1, z3)) {
                if (i10 != 0) {
                    qVar4 = n.b;
                    z5 = true;
                } else {
                    z5 = true;
                    qVar4 = qVar2;
                }
                if (i4 != 0) {
                    a0Var3 = null;
                } else {
                    a0Var3 = a0Var2;
                }
                if (i7 != 0) {
                    z6 = z5;
                } else {
                    z6 = z2;
                }
                z2 z2Var3 = AndroidCompositionLocals_androidKt.b;
                context = (Context) i0Var.k(z2Var3);
                zG = i0Var.g(context);
                objU = i0Var.U();
                if (zG) {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                } else {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.a(z2Var3.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(894288022, new in.swiggy.android.accounts.components.ui.screen.a(str, textStyleV2, textColor, qVar4, z6, a0Var3), i0Var), i0Var, 56);
                qVar3 = qVar4;
                z4 = z6;
                a0Var2 = a0Var3;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                z4 = z2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.c(str, textStyleV2, textColor, qVar3, a0Var2, z4, i2, i3);
            }
        }
        i6 |= 196608;
        z2 = z;
        if ((74899 & i6) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var.Z(i6 & 1, z3)) {
            if (i10 != 0) {
                qVar4 = n.b;
                z5 = true;
            } else {
                z5 = true;
                qVar4 = qVar2;
            }
            if (i4 != 0) {
                a0Var3 = null;
            } else {
                a0Var3 = a0Var2;
            }
            if (i7 != 0) {
                z6 = z5;
            } else {
                z6 = z2;
            }
            z2 z2Var4 = AndroidCompositionLocals_androidKt.b;
            context = (Context) i0Var.k(z2Var4);
            zG = i0Var.g(context);
            objU = i0Var.U();
            if (zG) {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                i0Var.t0(objU);
            } else {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.a(z2Var4.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(894288022, new in.swiggy.android.accounts.components.ui.screen.a(str, textStyleV2, textColor, qVar4, z6, a0Var3), i0Var), i0Var, 56);
            qVar3 = qVar4;
            z4 = z6;
            a0Var2 = a0Var3;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            z4 = z2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.c(str, textStyleV2, textColor, qVar3, a0Var2, z4, i2, i3);
        }
    }

    public static final void d(String str, String str2, long j2, boolean z, m mVar, int i2) {
        boolean z2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(623050985);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.f(j2) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            d dVar = (d) i0Var.k(i1.f8066h);
            long jF0 = com.google.android.gms.dynamite.f.F0(4294967296L, 7.0f / dVar.s0());
            long jF1 = com.google.android.gms.dynamite.f.F0(4294967296L, 9.0f / dVar.s0());
            TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD;
            b1 b1VarB = b1.b(androidx.compose.ui.text.android.k.f(textStyleV2, i0Var), j2, jF0, null, null, com.google.android.gms.dynamite.f.F0(8589934592L, -0.02f), 0, jF1, new h0(true), null, 16121724);
            b1 b1VarB2 = b1.b(androidx.compose.ui.text.android.k.f(textStyleV2, i0Var), j2, jF0, null, null, z ? com.google.android.gms.dynamite.f.F0(8589934592L, 0.03f) : com.google.android.gms.dynamite.f.F0(8589934592L, -0.02f), 0, jF1, new h0(true), null, 16121724);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            n nVar = n.b;
            q qVarD = j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            androidx.compose.runtime.j.q(i0Var, f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            q5.b(str, null, 0L, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, b1VarB, i0Var, i3 & 14, 3072, 57342);
            i0Var = i0Var;
            if (str2 == null) {
                i0Var.j0(369396025);
                i0Var.s(false);
                z2 = true;
            } else {
                i0Var.j0(369396026);
                q5.b(str2, androidx.compose.foundation.layout.k.o(nVar, 1.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0L, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, b1VarB2, i0Var, 48, 3072, 57340);
                i0Var = i0Var;
                i0Var.s(false);
                z2 = true;
            }
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.selection.e(str, str2, j2, z, i2);
        }
    }

    public static final void e(String str, TextColor textColor, q qVar, boolean z, boolean z2, m mVar, int i2) {
        TextColor textColor2;
        String str2;
        boolean z3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2079884734);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 256 : 128) | 199680;
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_SMALL_NEUTRAL_BOLD;
            x xVar = TextStyleV2.Companion;
            q qVarZ = n2.z(qVar, null, 1);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarZ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            androidx.compose.runtime.j.q(i0Var, f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            if (!z) {
                textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
            }
            textColor2 = textColor;
            f(str, textColor2, textStyleV2, null, i0Var, i3 & 126, 8);
            str2 = str;
            i0Var.j0(-1069754244);
            i0Var.s(false);
            i0Var.s(true);
            z3 = true;
        } else {
            textColor2 = textColor;
            str2 = str;
            i0Var.c0();
            z3 = z2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.x(str2, textColor2, qVar, z, z3, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    public static final void f(String str, TextColor textColor, TextStyleV2 textStyleV2, q qVar, m mVar, int i2, int i3) {
        String str2;
        int i4;
        q qVar2;
        boolean z;
        i0 i0Var;
        y1 y1VarW;
        q qVar3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(570156499);
        if ((i2 & 6) == 0) {
            str2 = str;
            i4 = (i0Var2.g(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.e(textColor.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.e(textStyleV2.ordinal()) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                qVar2 = qVar;
                i4 |= i0Var2.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i4 & 1, z)) {
                if (i5 != 0) {
                    qVar3 = n.b;
                } else {
                    qVar3 = qVar2;
                }
                i0Var = i0Var2;
                com.facebook.internal.x.g(str2, textStyleV2, textColor, n2.z(qVar3, null, 1), 1, null, 0, false, null, false, null, null, null, i0Var, (i4 & 14) | 24576 | ((i4 >> 3) & 112) | ((i4 << 3) & 896), 0, 8160);
                qVar2 = qVar3;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new h(str, textColor, textStyleV2, qVar2, i2, i3);
            }
        }
        i4 |= 3072;
        qVar2 = qVar;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var2.Z(i4 & 1, z)) {
            if (i5 != 0) {
                qVar3 = n.b;
            } else {
                qVar3 = qVar2;
            }
            i0Var = i0Var2;
            com.facebook.internal.x.g(str2, textStyleV2, textColor, n2.z(qVar3, null, 1), 1, null, 0, false, null, false, null, null, null, i0Var, (i4 & 14) | 24576 | ((i4 >> 3) & 112) | ((i4 << 3) & 896), 0, 8160);
            qVar2 = qVar3;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(str, textColor, textStyleV2, qVar2, i2, i3);
        }
    }
}
