package in.swiggy.android.widget.instamart.tooltip.compose;

import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.h;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_tooltip_kit.n0;
import in.swiggy.android.instamart_tooltip_kit.p0;
import in.swiggy.android.instamart_tooltip_kit.s0;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import in.swiggy.android.widget.instamart.tooltip.compose.kit.c;
import in.swiggy.android.widget.instamart.tooltip.compose.kit.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ImageBucket f74455a = ImageBucket.PASSIVE;
    public static final float b = 240.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f74456c = 114.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f74457d = 78.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f74458e = 24.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f74459f = 16.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f74460g = 6.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f74461h = 32.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f74462i = 4.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f74463j = 8.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f74464k = 20.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f74465l = 15.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f74466m = 8.0f;
    public static final float n = 6.0f;
    public static final float o = 240.0f;
    public static final float p = 240.0f / 1.92f;
    public static final float q = 28.0f;
    public static final float r = 120.0f;
    public static final float s = 15.0f;
    public static final float t = 6.0f;
    public static final float u = 16.0f;
    public static final float v = 20.0f;
    public static final float w = 16.0f;
    public static final float x = 8.0f;
    public static final float y = 2.0f;
    public static final long z = i0.c(4278279702L);

    public static final void a(String str, float f2, float f3, q qVar, m mVar, int i2) {
        int i3;
        str.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(573057528);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(f3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            q qVarG = n2.g(n2.s(qVar, f2), f3);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarG);
            g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            androidx.compose.runtime.j.q(i0Var, f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            e(str, o.f7684g, n2.f3607c, i0Var, (i3 & 14) | 432);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.b(str, f2, f3, qVar, i2, 1);
        }
    }

    public static final void b(d dVar, q qVar, m mVar, int i2) {
        int i3;
        dVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-619059128);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            boolean z2 = dVar instanceof in.swiggy.android.widget.instamart.tooltip.compose.kit.a;
            n nVar = n.b;
            if (z2) {
                i0Var.j0(2084637797);
                in.swiggy.android.widget.instamart.tooltip.compose.kit.a aVar = (in.swiggy.android.widget.instamart.tooltip.compose.kit.a) dVar;
                a(aVar.f74467a, aVar.b, aVar.f74468c, nVar, i0Var, (i4 << 6) & 7168);
                i0Var.s(false);
            } else if (dVar instanceof in.swiggy.android.widget.instamart.tooltip.compose.kit.b) {
                i0Var.j0(2084645568);
                in.swiggy.android.widget.instamart.tooltip.compose.kit.b bVar = (in.swiggy.android.widget.instamart.tooltip.compose.kit.b) dVar;
                c(bVar.f74469a, bVar.b, bVar.f74470c, nVar, i0Var, (i4 << 6) & 7168);
                i0Var.s(false);
            } else {
                if (!(dVar instanceof c)) {
                    throw w.y(2084636248, i0Var, false);
                }
                i0Var.j0(2084653137);
                c cVar = (c) dVar;
                d((i4 << 6) & 7168, i0Var, nVar, cVar.f74471a, cVar.b, cVar.f74472c);
                i0Var = i0Var;
                nVar = nVar;
                i0Var.s(false);
            }
            qVar = nVar;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(dVar, qVar, i2, 26);
        }
    }

    public static final void c(String str, int i2, boolean z2, q qVar, m mVar, int i3) {
        int i4;
        String strZ;
        str.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(206070437);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.h(z2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            String strI = l.i(i2, "₹");
            if (z2) {
                i0Var.j0(1536313180);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, s0.you_ve_unlocked_lowest_prices_exclamation_mark);
                i0Var.s(false);
            } else {
                i0Var.j0(1536414984);
                strZ = in.swiggy.android.widget.instamart.grid.di.a.z(s0.shop_for_unlock_lowest_prices, new Object[]{Integer.valueOf(i2)}, i0Var);
                i0Var.s(false);
            }
            boolean zG = i0Var.g(strZ) | i0Var.g(strI);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                int iR = StringsKt.R(strZ, strI, 0, false, 6);
                androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
                int i5 = dVar.i(new androidx.compose.ui.text.s0(z, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                try {
                    if (iR >= 0) {
                        dVar.c(strZ.substring(0, iR));
                        i5 = dVar.i(new androidx.compose.ui.text.s0(0L, 0L, t.f8456j, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531));
                        dVar.c(strZ.substring(iR, strI.length() + iR));
                        dVar.f(i5);
                        dVar.c(strZ.substring(iR + strI.length()));
                    } else {
                        dVar.c(strZ);
                    }
                    dVar.f(i5);
                    objU = dVar.j();
                    i0Var.t0(objU);
                } catch (Throwable th) {
                    throw th;
                } finally {
                    dVar.f(i5);
                }
            }
            h hVar = (h) objU;
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, z2 ? s0.awesome_got_it_exclamation : s0.ok_got_it_tooltip);
            q qVarG = n2.g(n2.s(qVar, o), p);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarG);
            g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            k0 k0Var = n2.f3607c;
            e(str, o.f7684g, k0Var, i0Var, (i4 & 14) | 432);
            e eVar = androidx.compose.ui.b.n;
            float f2 = q;
            q qVarO = androidx.compose.foundation.layout.k.o(k0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(p0.maxsaver_logo, i0Var, 0);
            float f3 = r;
            n nVar = n.b;
            p.a(cVarA0, null, n2.g(n2.s(nVar, f3), s), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            n1.a(i0Var, n2.g(nVar, t));
            x.d(null, hVar, TextStyleV2.BODY3_NEUTRAL_REGULAR, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, null, false, i0Var, 384, 2009);
            i0Var.s(true);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            q qVarL = androidx.compose.foundation.layout.k.l(p.d(androidx.compose.ui.draw.n.a(n2.g(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, u, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 5), v), androidx.compose.foundation.shape.g.b(w)), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, n0.max_saverr_btn), i0.b), x, y);
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            k kVarM3 = i0Var.m();
            q qVarD3 = j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            x.g(strA, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.m(i2, i3, qVar, str, z2);
        }
    }

    public static final void d(int i2, m mVar, q qVar, String str, String str2, String str3) {
        int i3;
        String str4;
        androidx.compose.runtime.i0 i0Var;
        str.getClass();
        str2.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1907750739);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            str4 = str3;
            i3 |= i0Var2.g(str4) ? 256 : 128;
        } else {
            str4 = str3;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, s0.ok_got_it_tooltip);
            q qVarG = n2.g(n2.s(qVar, b), f74456c);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarG);
            g.N0.getClass();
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
            k0 k0Var = n2.f3607c;
            e(str, o.f7679a, k0Var, i0Var2, (i3 & 14) | 432);
            int i4 = i3;
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            k kVarM2 = i0Var2.m();
            q qVarD2 = j.d(i0Var2, k0Var);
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
            float f2 = f74459f;
            n nVar = n.b;
            n1.a(i0Var2, n2.g(nVar, f2));
            e(str2, o.b, n2.g(n2.s(nVar, f74457d), f74458e), i0Var2, ((i4 >> 3) & 14) | 432);
            n1.a(i0Var2, n2.g(nVar, f74460g));
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            x.g(str4, textStyleV2, textColor, androidx.compose.foundation.layout.k.m(f74461h, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), 2, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var2, ((i4 >> 6) & 14) | 1600944, 0, 8064);
            i0Var2.s(true);
            q qVarL = androidx.compose.foundation.layout.k.l(p.d(androidx.compose.ui.draw.n.a(n2.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f74464k, 1, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f74462i, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f74463j, 5)), androidx.compose.foundation.shape.g.b(f74465l)), androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, i0Var2), i0.b), f74466m, n);
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            k kVarM3 = i0Var2.m();
            q qVarD3 = j.d(i0Var2, qVarL);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
            x.g(strA, TextStyleV2.OVERLINE_NEUTRAL_BOLD, textColor, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
            i0Var = i0Var2;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 12, str, str2, str3, qVar);
        }
    }

    public static final void e(String str, androidx.compose.ui.layout.p pVar, q qVar, m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(548650250);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(pVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            coil.compose.l.a(in.swiggy.android.utils.toolargetool.d.C(str, f74455a, i0Var, (i3 & 14) | 48), null, qVar, null, null, pVar, null, i0Var, (i3 & 896) | 48 | ((i3 << 15) & 3670016), 952);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(str, pVar, qVar, i2, 0);
        }
    }
}
