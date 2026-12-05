package in.swiggy.android.dodigitalmenu.ui.compose;

import android.content.res.Configuration;
import androidx.compose.foundation.e0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import in.swiggy.android.dls.compose.superbutton.f0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static final void a(final in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar, final m mVar, final boolean z, final Function0 function0, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar2, final int i2) {
        y1 y1VarW;
        Function2 function2;
        in.swiggy.dls.common_component_kit.model.l lVar;
        function0.getClass();
        i0 i0Var = (i0) mVar2;
        i0Var.l0(1413137104);
        int i3 = i2 | (i0Var.g(aVar) ? 4 : 2) | (i0Var.g(mVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z2 = mVar.f46186c;
            in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d dVar = mVar.f46185a;
            if (!z2 || dVar == null) {
                i0Var.j0(-501687003);
                fVar.invoke(Boolean.FALSE, i0Var, 54);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2(aVar, mVar, z, function0, fVar, i2, i4) { // from class: in.swiggy.android.dodigitalmenu.ui.compose.a

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f46135a;
                    public final /* synthetic */ in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ m f46136c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ boolean f46137d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Function0 f46138e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.runtime.internal.f f46139f;

                    {
                        this.f46135a = i4;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f46135a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(24577);
                                b.a(this.b, this.f46136c, this.f46137d, this.f46138e, this.f46139f, (androidx.compose.runtime.m) obj, iT);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(24577);
                                b.a(this.b, this.f46136c, this.f46137d, this.f46138e, this.f46139f, (androidx.compose.runtime.m) obj, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(-504488814);
                i0Var.s(false);
                int size = aVar.f82441a.size();
                int i5 = mVar.b;
                float f2 = ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp;
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.g gVar = aVar.f82444e;
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.j jVar = gVar != null ? gVar.b : null;
                float f3 = ((f2 - (jVar != null ? jVar.f82423a : 0)) - (jVar != null ? jVar.f82424c : 0)) - 82.0f;
                float f4 = (gVar == null || (lVar = gVar.f82414a) == null) ? 8.0f : lVar.f79671a;
                float f5 = f3 - (f4 * 2.0f);
                float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                float f7 = size > 0 ? f5 / size : 0.0f;
                if (i5 >= 0) {
                    f6 = (f7 / 2.0f) + (i5 * f7) + f4;
                }
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.j jVar2 = gVar != null ? gVar.b : null;
                float f8 = jVar2 != null ? jVar2.f82423a : 0;
                float f9 = jVar2 != null ? jVar2.f82424c : 0;
                DoTextInfoV2 doTextInfoV2 = dVar.f82390a;
                Object objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = t.p(Boolean.FALSE);
                    i0Var.t0(objU);
                }
                h1 h1Var = (h1) objU;
                Boolean boolValueOf = Boolean.valueOf(z);
                int i6 = i3 & 896;
                boolean z3 = i6 == 256;
                Object objU2 = i0Var.U();
                if (z3 || objU2 == w0Var) {
                    objU2 = new DMBottomBarTooltipKt$BottomBarWithTooltip$2$1(z, h1Var, null);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.g(i0Var, boolValueOf, (Function2) objU2);
                n nVar = n.b;
                l.b(n2.e(nVar, 1.0f), androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f9 + 82.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), z, f6, null, androidx.compose.runtime.internal.g.d(384002419, new in.swiggy.android.composer.feature.calendar.e(21, mVar, doTextInfoV2, function0), i0Var), androidx.compose.runtime.internal.g.d(-1701840396, new in.swiggy.android.customisationsheets.sheets.viewmodels.h(7, fVar, h1Var), i0Var), i0Var, i6 | 1769478);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i7 = 1;
            function2 = new Function2(aVar, mVar, z, function0, fVar, i2, i7) { // from class: in.swiggy.android.dodigitalmenu.ui.compose.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f46135a;
                public final /* synthetic */ in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ m f46136c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f46137d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f46138e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f46139f;

                {
                    this.f46135a = i7;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f46135a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(24577);
                            b.a(this.b, this.f46136c, this.f46137d, this.f46138e, this.f46139f, (androidx.compose.runtime.m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(24577);
                            b.a(this.b, this.f46136c, this.f46137d, this.f46138e, this.f46139f, (androidx.compose.runtime.m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    public static final void b(DoTextInfoV2 doTextInfoV2, q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        q qVar2;
        boolean z;
        i0 i0Var;
        q qVar3;
        y1 y1VarW;
        q qVar4;
        String str;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(2098268852);
        if ((i2 & 6) == 0) {
            i4 = i2 | ((i2 & 8) == 0 ? i0Var2.g(doTextInfoV2) : i0Var2.i(doTextInfoV2) ? 4 : 2);
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 == 0) {
            if ((i2 & 48) == 0) {
                qVar2 = qVar;
                i4 |= i0Var2.g(qVar2) ? 32 : 16;
            }
            if ((i4 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var2.Z(i4 & 1, z)) {
                if (i5 != 0) {
                    qVar4 = n.b;
                } else {
                    qVar4 = qVar2;
                }
                str = doTextInfoV2.f79601a;
                if (str == null) {
                    str = "";
                }
                String str2 = str;
                textStyleV2 = doTextInfoV2.f79602c;
                if (textStyleV2 == null) {
                    textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                }
                TextStyleV2 textStyleV3 = textStyleV2;
                textColor = doTextInfoV2.b;
                if (textColor == null) {
                    textColor = TextColor.TEXT_COLOR_OVERLAY_HEADING;
                }
                i0Var = i0Var2;
                x.g(str2, textStyleV3, textColor, h2.g(qVar4, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.dls.dodigitalmenu.f.dm_tooltip_body)), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
                qVar3 = qVar4;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new f0(i2, i3, 2, doTextInfoV2, qVar3);
            }
        }
        i4 |= 48;
        qVar2 = qVar;
        if ((i4 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var2.Z(i4 & 1, z)) {
            if (i5 != 0) {
                qVar4 = n.b;
            } else {
                qVar4 = qVar2;
            }
            str = doTextInfoV2.f79601a;
            if (str == null) {
                str = "";
            }
            String str3 = str;
            textStyleV2 = doTextInfoV2.f79602c;
            if (textStyleV2 == null) {
                textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            TextStyleV2 textStyleV4 = textStyleV2;
            textColor = doTextInfoV2.b;
            if (textColor == null) {
                textColor = TextColor.TEXT_COLOR_OVERLAY_HEADING;
            }
            i0Var = i0Var2;
            x.g(str3, textStyleV4, textColor, h2.g(qVar4, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.dls.dodigitalmenu.f.dm_tooltip_body)), 0, null, 0, false, null, false, null, null, null, i0Var, 0, 0, 8176);
            qVar3 = qVar4;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f0(i2, i3, 2, doTextInfoV2, qVar3);
        }
    }

    public static final void c(String str, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        String str2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1722394028);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            str2 = str;
            coil.compose.l.a(str2, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.commonsui.ui.n.close), androidx.compose.ui.j.a(h2.g(n2.o(n.b, 16.0f), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.dodigitalmenu.f.dm_tooltip_close)), t1.a(), new e0(0, function0)), null, null, null, null, i0Var, i3 & 14, 1016);
        } else {
            str2 = str;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.h(str2, function0, i2, 2);
        }
    }

    public static final void d(in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.d dVar, DoTextInfoV2 doTextInfoV2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1464729174);
        int i3 = i2 | (i0Var.g(dVar) ? 4 : 2) | (i0Var.g(doTextInfoV2) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            String str = dVar.b;
            boolean z = str == null || str.length() == 0;
            n nVar = n.b;
            q qVarN = androidx.compose.foundation.layout.k.n(n2.e(nVar, 1.0f), 10.0f, 8.0f, 8.0f, 8.0f);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            if (z) {
                i0Var.j0(-876705736);
                f(dVar.f82391c, doTextInfoV2, dVar.f82392d, function0, i0Var, (i3 & 112) | ((i3 << 3) & 7168));
                i0Var.s(false);
            } else {
                i0Var.j0(-877037622);
                String str2 = dVar.b;
                if (str2 == null) {
                    str2 = "";
                }
                e(str2, dVar.f82392d, function0, i0Var, i3 & 896);
                n1.a(i0Var, n2.g(nVar, 4.0f));
                b(doTextInfoV2, null, i0Var, (i3 >> 3) & 14, 2);
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(dVar, doTextInfoV2, function0, i2, 22);
        }
    }

    public static final void e(String str, String str2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1271499588);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            coil.compose.l.a(str, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.commonsui.ui.n.nux_title), n2.g(nVar, 16.0f), null, null, null, null, i0Var, (i3 & 14) | 384, 1016);
            n1.a(i0Var, new r1(1.0f, true));
            c(str2, function0, i0Var, (i3 >> 3) & 126);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(str, str2, function0, i2, 20);
        }
    }

    public static final void f(String str, DoTextInfoV2 doTextInfoV2, String str2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1175704932);
        int i4 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(doTextInfoV2) ? 32 : 16) | (i0Var.g(str2) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            n nVar = n.b;
            q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iJ = t.j(i0Var);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            Function2 function2 = androidx.compose.ui.node.f.f7800j;
            if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                w.A(iJ, i0Var, iJ, function2);
            }
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String str3 = null;
            if (str != null && str.length() > 0) {
                str3 = str;
            }
            if (str3 == null) {
                i0Var.j0(-233636821);
                i0Var.s(false);
                z = true;
                i3 = 0;
            } else {
                i0Var.j0(-233636820);
                i3 = 0;
                z = true;
                coil.compose.l.a(str3, null, n2.o(nVar, 16.0f), null, null, null, null, i0Var, 432, 1016);
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 6.0f, i0Var, false);
            }
            b(doTextInfoV2, new r1(1.0f, z), i0Var, (i4 >> 3) & 14, i3);
            n1.a(i0Var, n2.s(nVar, 8.0f));
            c(str2, function0, i0Var, (i4 >> 6) & 126);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 23, str, doTextInfoV2, str2, function0);
        }
    }
}
