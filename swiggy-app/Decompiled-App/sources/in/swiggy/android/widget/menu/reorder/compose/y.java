package in.swiggy.android.widget.menu.reorder.compose;

import android.text.Html;
import android.text.Spanned;
import android.text.style.SuperscriptSpan;
import androidx.compose.foundation.layout.a3;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.s0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menu.common.components.compose.MenuItemGradientDirection;
import in.swiggy.android.widget.compose.kit.m0;
import in.swiggy.android.widget.instamart.item.component.l0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class y {
    public static final void a(final MenuReorderDietaryType menuReorderDietaryType, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1644442256);
        int i4 = (i0Var.e(menuReorderDietaryType.ordinal()) ? 4 : 2) | i2;
        final int i5 = 0;
        final int i6 = 1;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            int i7 = x.f75841c[menuReorderDietaryType.ordinal()];
            if (i7 == 1) {
                i3 = in.swiggy.android.dls.i.dls_ic_veg_16dp;
            } else {
                if (i7 != 2) {
                    if (i7 == 3) {
                        i3 = in.swiggy.android.dls.i.dls_ic_egg_16dp;
                    } else {
                        if (i7 != 4) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW == null) {
                            return;
                        } else {
                            function2 = new Function2(menuReorderDietaryType, i2, i5) { // from class: in.swiggy.android.widget.menu.reorder.compose.q

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ int f75810a;
                                public final /* synthetic */ MenuReorderDietaryType b;

                                {
                                    this.f75810a = i5;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    int i8 = this.f75810a;
                                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                                    ((Integer) obj2).getClass();
                                    switch (i8) {
                                        case 0:
                                            y.a(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                            break;
                                        default:
                                            y.a(this.b, mVar2, androidx.compose.runtime.j.t(1));
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    y1VarW.f6839d = function2;
                }
                i3 = in.swiggy.android.dls.i.dls_ic_non_veg_16dp;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0), null, n2.o(androidx.compose.ui.n.b, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
        } else {
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(menuReorderDietaryType, i2, i6) { // from class: in.swiggy.android.widget.menu.reorder.compose.q

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f75810a;
                public final /* synthetic */ MenuReorderDietaryType b;

                {
                    this.f75810a = i6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i8 = this.f75810a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i8) {
                        case 0:
                            y.a(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            y.a(this.b, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9, types: [boolean, int] */
    public static final void b(a0 a0Var, androidx.compose.ui.q qVar, final Function1 function1, final Function1 function2, final Function1 function3, final Function1 function4, final Function1 function5, final Function1 function6, final Function1 function7, final Function2 function8, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        i0 i0Var;
        char c2;
        char c3;
        boolean z;
        ?? r12;
        m0 m0Var;
        androidx.compose.foundation.lazy.d0 d0Var;
        boolean z2;
        androidx.compose.ui.n nVar;
        int i4;
        int i5;
        boolean z3;
        i0 i0Var2;
        float f2;
        i0 i0Var3;
        final a0 a0Var2 = a0Var;
        a0Var2.getClass();
        i0 i0Var4 = (i0) mVar;
        i0Var4.l0(-852497026);
        if ((i2 & 6) == 0) {
            i3 = (i0Var4.g(a0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i6 = i3 | 48;
        if ((i2 & 384) == 0) {
            i6 |= i0Var4.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i6 |= i0Var4.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i6 |= i0Var4.i(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i6 |= i0Var4.i(function4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i6 |= i0Var4.i(function5) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i6 |= i0Var4.i(function6) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i6 |= i0Var4.i(function7) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i6 |= i0Var4.i(function8) ? 536870912 : 268435456;
        }
        if (i0Var4.Z(i6 & 1, (i6 & 306783379) != 306783378)) {
            androidx.compose.foundation.lazy.d0 d0VarA = g0.a(0, 0, i0Var4, 3);
            m0 m0Var2 = (m0) i0Var4.k(in.swiggy.android.widget.compose.kit.z.f70004a);
            Object[] objArr = {a0Var2.f75713c};
            Object objU = i0Var4.U();
            Object obj = androidx.compose.runtime.l.f6605a;
            if (objU == obj) {
                objU = new l0(17);
                i0Var4.t0(objU);
            }
            u2 u2Var = (u2) androidx.compose.runtime.saveable.k.d(objArr, (Function0) objU, i0Var4, 48);
            List list = a0Var2.f75716f;
            int i7 = i6 & 14;
            int i8 = i6;
            boolean zG = i0Var4.g(m0Var2) | (i7 == 4) | i0Var4.g(u2Var) | i0Var4.g(d0VarA);
            Object objU2 = i0Var4.U();
            if (zG || objU2 == obj) {
                c2 = 0;
                c3 = 0;
                z = true;
                r12 = 0;
                objU2 = new MenuReorderRendererKt$MenuReorder$9$1(m0Var2, a0Var2, d0VarA, u2Var, null);
                m0Var = m0Var2;
                a0Var2 = a0Var2;
                d0Var = d0VarA;
                i0Var4.t0(objU2);
            } else {
                d0Var = d0VarA;
                m0Var = m0Var2;
                r12 = 0;
                c2 = 0;
                c3 = 0;
                z = true;
            }
            androidx.compose.runtime.j.i(m0Var, list, (Function2) objU2, i0Var4);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
            i0Var4.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(z2Var);
            i0Var4.s(r12);
            long jQ1 = wVar.Q1();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarE, jQ1, u0Var);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var4, r12);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var4, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var4, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (a0Var2.f75718h) {
                i0Var4.j0(1351228570);
                androidx.compose.ui.q qVarG = n2.g(n2.e(nVar2, 1.0f), 1.0f);
                i0Var4.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(z2Var);
                z2 = false;
                i0Var4.s(false);
                n1.a(i0Var4, androidx.compose.foundation.p.d(qVarG, wVar2.w1(), u0Var));
            } else {
                z2 = false;
                i0Var4.j0(1343534990);
            }
            i0Var4.s(z2);
            String str = a0Var2.f75714d;
            String str2 = (str == null || StringsKt.T(str)) ? null : str;
            if (str2 == null) {
                i0Var4.j0(1351495696);
                i0Var4.s(false);
                nVar = nVar2;
                i0Var2 = i0Var4;
                i4 = i8;
                i5 = i7;
                z3 = false;
            } else {
                i0Var4.j0(1351495697);
                TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, 16.0f, 18.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                nVar = nVar2;
                i4 = i8;
                i5 = i7;
                z3 = false;
                com.facebook.internal.x.g(str2, textStyleV2, textColor, qVarO, 2, null, 2, false, null, false, null, null, null, i0Var4, 1600944, 0, 8096);
                i0 i0Var5 = i0Var4;
                i0Var5.s(false);
                i0Var2 = i0Var5;
            }
            String str3 = a0Var2.f75715e;
            if (str3 == null || StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                i0Var2.j0(1352018728);
                i0Var2.s(z3);
                f2 = 16.0f;
                i0Var3 = i0Var2;
            } else {
                x0.D(i0Var2, 1352018729, nVar, 4.0f, i0Var2);
                i0 i0Var6 = i0Var2;
                f2 = 16.0f;
                com.facebook.internal.x.g(str3, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 2, null, 2, false, null, false, null, null, null, i0Var6, 1600944, 0, 8096);
                i0 i0Var7 = i0Var6;
                i0Var7.s(z3);
                i0Var3 = i0Var7;
            }
            n1.a(i0Var3, n2.g(nVar, f2));
            c2 c2VarB = androidx.compose.foundation.layout.k.b(8.0f, 2);
            boolean z4 = ((234881024 & i4) == 67108864 ? true : z3) | (i5 == 4 ? true : z3) | ((i4 & 896) == 256 ? true : z3) | ((i4 & 7168) == 2048 ? true : z3) | ((57344 & i4) == 16384 ? true : z3) | ((458752 & i4) == 131072 ? true : z3) | ((3670016 & i4) == 1048576 ? true : z3) | ((29360128 & i4) == 8388608 ? true : z3) | ((i4 & 1879048192) == 536870912 ? true : z3);
            Object objU3 = i0Var3.U();
            if (z4 || objU3 == obj) {
                Object obj2 = new Function1() { // from class: in.swiggy.android.widget.menu.reorder.compose.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj3;
                        lVar.getClass();
                        a0 a0Var3 = a0Var2;
                        List list2 = a0Var3.f75716f;
                        MenuReorderRendererKt$MenuReorder$10$5$1$1 menuReorderRendererKt$MenuReorder$10$5$1$1 = MenuReorderRendererKt$MenuReorder$10$5$1$1.b;
                        lVar.n(list2.size(), new v(list2), new in.swiggy.address.ui.editaddressV2.j(list2, 18), new androidx.compose.runtime.internal.f(new w(list2, function7, a0Var3, function1, function2, function3, function4, function5, function6, function8), true, 802480018));
                        return Unit.f87273a;
                    }
                };
                i0Var3.t0(obj2);
                objU3 = obj2;
            }
            i0 i0Var8 = i0Var3;
            androidx.compose.foundation.lazy.s.c(null, d0Var, c2VarB, null, null, null, false, null, (Function1) objU3, i0Var8, 384, 505);
            i0 i0Var9 = i0Var8;
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 8.0f, i0Var9, true);
            qVar2 = nVar;
            i0Var = i0Var9;
        } else {
            i0 i0Var10 = i0Var4;
            i0Var10.c0();
            qVar2 = qVar;
            i0Var = i0Var10;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.l(a0Var, qVar2, function1, function2, function3, function4, function5, function6, function7, function8, i2);
        }
    }

    public static final void c(j jVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function1 function6, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        Function1 function7;
        float f2;
        Function2 function8;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(2122374060);
        int i3 = i2 | (i0Var2.g(jVar) ? 4 : 2) | (i0Var2.h(z) ? 32 : 16) | (i0Var2.i(function0) ? 256 : 128) | (i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function4) ? 1048576 : 524288) | (i0Var2.i(function5) ? 8388608 : 4194304) | (i0Var2.i(function6) ? 67108864 : 33554432);
        if (i0Var2.Z(i3 & 1, (i3 & 38339731) != 38339730)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(12.0f);
            float f3 = z ? 191.0f : 178.0f;
            String str = jVar.f75780g;
            List list = jVar.z;
            boolean z6 = str == null || StringsKt.T(str);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            float f4 = f3;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var2).getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), "menu-reorder-card-press", null, i0Var2, 3120, 20);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarP = n2.p(androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 312.0f, f4);
            boolean zG = i0Var2.g(y2VarB);
            Object objU2 = i0Var2.U();
            if (zG || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.menu.header.compose.s(y2VarB, 1);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.graphics.i0.h(qVarP, (Function1) objU2), fVarB);
            i0Var2.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
            i0Var2.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarA, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
            i0Var2.s(false);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.i(androidx.compose.foundation.p.f(qVarD, 1.0f, wVar2.w1(), fVarB), lVar, null, false, null, null, function0, 28), 12.0f, 12.0f, 12.0f, 12.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function9 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function9);
            } else {
                i0Var2.w0();
            }
            Function2 function10 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function11);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function12 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function12);
            Function1 function13 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function13);
            Function2 function14 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function14);
            androidx.compose.ui.q qVarC = n2.c(n2.s(nVar, !z6 ? 168.0f : 264.0f), 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarC);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function9);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function10);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function11);
            androidx.activity.a.u(iHashCode2, i0Var2, function12, i0Var2, function13);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function14);
            n1.a(i0Var2, n2.g(nVar, 6.0f));
            int i4 = i3 & 14;
            i(jVar, i0Var2, i4);
            n1.a(i0Var2, n2.g(nVar, 8.0f));
            com.facebook.internal.x.d(null, new androidx.compose.ui.text.h(jVar.b), TextStyleV2.BODY1_NEUTRAL_BOLD, jVar.t ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS, 2, null, 2, false, null, null, false, i0Var2, 1597824, 1953);
            i0Var = i0Var2;
            z zVar = (z) CollectionsKt.firstOrNull(list);
            if (zVar == null) {
                i0Var.j0(-529180026);
                z3 = false;
                i0Var.s(false);
                function8 = function12;
                f2 = 4.0f;
                z2 = true;
            } else {
                x0.D(i0Var, -529180025, nVar, 4.0f, i0Var);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function9);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function10);
                androidx.compose.runtime.j.r(i0Var, kVarM3, function11);
                androidx.activity.a.u(iHashCode3, i0Var, function12, i0Var, function13);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function14);
                String str2 = zVar.f75842a;
                TextStyleV2 textStyleV2 = zVar.f75843c;
                TextColor textColor = zVar.b;
                androidx.compose.ui.layout.s sVar = androidx.compose.ui.layout.b.f7615a;
                a3 a3Var = new a3(sVar);
                if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
                }
                f2 = 4.0f;
                function8 = function12;
                com.facebook.internal.x.g(str2, textStyleV2, textColor, a3Var.then(new r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false)), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                i0Var = i0Var;
                z zVar2 = (z) CollectionsKt.W(1, list);
                if (zVar2 == null) {
                    i0Var.j0(2138695194);
                    z3 = false;
                    i0Var.s(false);
                    z2 = true;
                } else {
                    i0Var.j0(2138695195);
                    String strK = defpackage.w.k(" • ", zVar2.f75842a);
                    TextStyleV2 textStyleV3 = zVar2.f75843c;
                    TextColor textColor2 = zVar2.b;
                    androidx.compose.ui.q qVarA2 = j2.a(new a3(sVar), 1.0f);
                    z2 = true;
                    com.facebook.internal.x.g(strK, textStyleV3, textColor2, qVarA2, 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                    i0Var = i0Var;
                    z3 = false;
                    i0Var.s(false);
                }
                i0Var.s(z2);
                i0Var.s(z3);
            }
            if (jVar.D.isEmpty()) {
                i0Var.j0(-541833326);
            } else {
                x0.D(i0Var, -527879265, nVar, f2, i0Var);
                e(jVar, i0Var, i4);
            }
            i0Var.s(z3);
            String str3 = jVar.f75783j;
            if (str3 == null || StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                i0Var.j0(-527711277);
                z4 = false;
            } else {
                z4 = false;
                x0.D(i0Var, -527711276, nVar, 8.0f, i0Var);
                f(jVar, i0Var, i4);
            }
            i0Var.s(z4);
            n1.a(i0Var, new r1(1.0f, z2));
            d(jVar, i0Var, i4);
            String strB0 = CollectionsKt.b0(kotlin.collections.x.v(new String[]{jVar.B, jVar.C}), " ", null, null, null, 62);
            if (StringsKt.T(strB0)) {
                strB0 = null;
            }
            if (strB0 == null) {
                i0Var.j0(-527336084);
                i0Var.s(false);
                z5 = false;
            } else {
                x0.D(i0Var, -527336083, nVar, 3.0f, i0Var);
                i0 i0Var3 = i0Var;
                com.facebook.internal.x.g(strB0, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.COLOR_POSITIVE, null, 1, null, 2, false, null, false, null, null, null, i0Var3, 1597872, 0, 8104);
                i0Var = i0Var3;
                z5 = false;
                i0Var.s(false);
            }
            b0 b0Var = jVar.G;
            if (b0Var != null) {
                i0Var.j0(-526649030);
                androidx.compose.ui.q qVarI = n2.i(25.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
                z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6884g, z5);
                Function2 function15 = function8;
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarI);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function9);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function10);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function11);
                androidx.activity.a.u(iHashCode4, i0Var, function15, i0Var, function13);
                androidx.compose.runtime.j.r(i0Var, qVarD5, function14);
                function7 = function6;
                j(b0Var, function7, i0Var, (i3 >> 21) & 112);
                i0Var.s(z2);
                i0Var.s(false);
            } else {
                function7 = function6;
                x0.D(i0Var, -526371766, nVar, 6.0f, i0Var);
                i0Var.s(z5);
            }
            i0Var.s(z2);
            int i5 = i3 >> 6;
            g(jVar, f4, function1, function3, function4, function5, androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), i0Var, ((i3 >> 3) & 896) | i4 | (i5 & 7168) | (57344 & i5) | (i5 & 458752));
            i0Var.s(z2);
        } else {
            i0Var = i0Var2;
            function7 = function6;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.searchLocation.ui.headerButton.c(jVar, z, function0, function1, function2, function3, function4, function5, function7, i2);
        }
    }

    public static final void d(j jVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1165450525);
        int i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jM1 = wVar.M1();
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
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
            String str = jVar.f75776c;
            String str2 = jVar.f75777d;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            TextColor textColor = jVar.t ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_LOW_EMPHASIS;
            androidx.compose.ui.layout.s sVar = androidx.compose.ui.layout.b.f7615a;
            h(str, str2, textStyleV2, textColor, new a3(sVar), i0Var, 384);
            String str3 = jVar.f75778e;
            if (str3 == null || StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                i0Var.j0(1425707552);
                i0Var.s(false);
                z = true;
            } else {
                x0.t(i0Var, 1425707553, nVar, 4.0f, i0Var);
                TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                a3 a3Var = new a3(sVar);
                boolean zF = i0Var.f(jM1);
                Object objU = i0Var.U();
                if (zF || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new in.swiggy.android.widget.grid.open.item.v4.compose.o(jM1, 6);
                    i0Var.t0(objU);
                }
                com.facebook.internal.x.g(str3, textStyleV3, textColor2, androidx.compose.ui.draw.h.c(a3Var, (Function1) objU), 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
                i0Var.s(false);
                z = true;
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(jVar, i2, 3);
        }
    }

    public static final void e(j jVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var;
        boolean z;
        androidx.compose.ui.n nVar;
        i0 i0Var2;
        o oVar;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-2131112095);
        int i4 = (i0Var3.g(jVar) ? 4 : 2) | i2;
        if (i0Var3.Z(i4 & 1, (i4 & 3) != 2)) {
            String str = jVar.f75775a;
            List list = jVar.D;
            boolean zG = i0Var3.g(str) | i0Var3.g(list);
            Object objU = i0Var3.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.j.p(0);
                i0Var3.t0(objU);
            }
            g1 g1Var = (g1) objU;
            Boolean boolValueOf = Boolean.valueOf(jVar.E);
            boolean zG2 = ((i4 & 14) == 4) | i0Var3.g(g1Var);
            Object objU2 = i0Var3.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new MenuReorderRendererKt$PriceComparisonStrip$1$1(jVar, g1Var, null);
                i0Var3.t0(objU2);
            }
            androidx.compose.runtime.j.i(list, boolValueOf, (Function2) objU2, i0Var3);
            o oVar2 = (o) list.get(kotlin.ranges.r.e(((s2) g1Var).i(), kotlin.collections.a0.h(list)));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var3, 48);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, nVar2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
            String str2 = oVar2.f75804a;
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                i0Var3.j0(-1028180093);
                i0Var3.s(false);
                i0Var2 = i0Var3;
                oVar = oVar2;
            } else {
                i0Var3.j0(-1028180092);
                boolean zG3 = i0Var3.g(str2);
                Object objU3 = i0Var3.U();
                if (zG3 || objU3 == w0Var) {
                    objU3 = in.swiggy.android.widget.compose.kit.r.a(12, 12, 232, null, str2, true, false, false, false);
                    i0Var3.t0(objU3);
                }
                String str3 = (String) objU3;
                boolean z2 = oVar2.b;
                androidx.compose.ui.layout.n nVar3 = androidx.compose.ui.layout.o.b;
                if (z2) {
                    i0Var3.j0(993519002);
                    str3.getClass();
                    oVar = oVar2;
                    nVar = nVar2;
                    z = false;
                    com.airbnb.lottie.compose.c.b(com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str3), null, i0Var3, 0, 62).getValue(), n2.o(nVar2, 12.0f), false, null, 1, false, nVar3, false, i0Var3, 1572912, 1572864, 4128700);
                    i0Var2 = i0Var3;
                    i0Var2.s(false);
                } else {
                    z = false;
                    nVar = nVar2;
                    i0Var2 = i0Var3;
                    oVar = oVar2;
                    i0Var2.j0(993888863);
                    coil.compose.l.a(str3, null, n2.o(nVar, 12.0f), null, null, nVar3, null, i0Var2, 1573296, 952);
                    i0Var2.s(false);
                }
                com.swiggy.gandalf.widgets.v2.h.v(nVar, 3.0f, i0Var2, z);
            }
            String str4 = oVar.f75805c;
            TextStyleV2 textStyleV2 = oVar.f75807e;
            TextColor textColor = oVar.f75806d;
            int i5 = oVar.f75808f;
            i0 i0Var4 = i0Var2;
            i3 = 2;
            com.facebook.internal.x.g(str4, textStyleV2, textColor, null, i5, null, 2, false, null, false, null, null, null, i0Var4, 1572864, 0, 8104);
            i0Var = i0Var4;
            i0Var.s(true);
        } else {
            i3 = 2;
            i0Var = i0Var3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(jVar, i2, i3);
        }
    }

    public static final void f(j jVar, androidx.compose.runtime.m mVar, int i2) {
        MenuItemGradientDirection menuItemGradientDirection;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-870450319);
        int i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String str = jVar.f75783j;
            if (str == null) {
                str = "";
            }
            String strZ = StringsKt.Z(str, ".0");
            String str2 = jVar.f75784k;
            String strD = null;
            if (str2 != null) {
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    strD = defpackage.w.D("(", str2, ")");
                }
            }
            String str3 = strD;
            List list = jVar.f75785l;
            switch (x.b[jVar.f75786m.ordinal()]) {
                case 1:
                    menuItemGradientDirection = MenuItemGradientDirection.LEFT_TO_RIGHT;
                    break;
                case 2:
                    menuItemGradientDirection = MenuItemGradientDirection.RIGHT_TO_LEFT;
                    break;
                case 3:
                    menuItemGradientDirection = MenuItemGradientDirection.TOP_TO_BOTTOM;
                    break;
                case 4:
                    menuItemGradientDirection = MenuItemGradientDirection.BOTTOM_TO_TOP;
                    break;
                case 5:
                    menuItemGradientDirection = MenuItemGradientDirection.TOP_LEFT_TO_BOTTOM_RIGHT;
                    break;
                case 6:
                    menuItemGradientDirection = MenuItemGradientDirection.TOP_RIGHT_TO_BOTTOM_LEFT;
                    break;
                case 7:
                    menuItemGradientDirection = MenuItemGradientDirection.BOTTOM_RIGHT_TO_TOP_LEFT;
                    break;
                case 8:
                    menuItemGradientDirection = MenuItemGradientDirection.BOTTOM_LEFT_TO_TOP_RIGHT;
                    break;
                default:
                    androidx.work.impl.model.p.j();
                    return;
            }
            org.slf4j.helpers.g.f(strZ, str3, list, menuItemGradientDirection, jVar.n, jVar.o, jVar.p, jVar.q, jVar.r, jVar.s, null, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(jVar, i2, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v13 */
    public static final void g(final j jVar, final float f2, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        i0 i0Var;
        androidx.compose.ui.graphics.c0 c0Var;
        ?? r5;
        boolean z;
        i0 i0Var2;
        i0 i0Var3;
        i0 i0Var4;
        boolean z2 = jVar.t;
        i0 i0Var5 = (i0) mVar;
        i0Var5.l0(-1921306506);
        int i3 = (i0Var5.g(jVar) ? 4 : 2) | i2 | (i0Var5.d(f2) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= i0Var5.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var5.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var5.i(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var5.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3 | (i0Var5.g(qVar) ? 1048576 : 524288);
        if (i0Var5.Z(i4 & 1, (599187 & i4) != 599186)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var5.k(i1.f8066h);
            int iS = dVar.S(120.0f);
            String strA = null;
            if (z2) {
                c0Var = null;
            } else {
                float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                in.swiggy.android.accounts.utils.b.C(fArrG);
                c0Var = new androidx.compose.ui.graphics.c0(fArrG);
            }
            Object objU = i0Var5.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var5);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            androidx.compose.ui.q qVarC = n2.c(n2.s(qVar, 120.0f), 1.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM = i0Var5.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var5, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function4);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var5, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var5, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var5, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var5, qVarD, androidx.compose.ui.node.f.f7794d);
            String str = jVar.f75780g;
            String str2 = (str == null || StringsKt.T(str)) ? null : str;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            if (str2 == null) {
                i0Var5.j0(1824929740);
                i0Var5.s(false);
                z = false;
                r5 = 1;
                i0Var3 = i0Var5;
            } else {
                i0Var5.j0(1824929741);
                String strA2 = in.swiggy.android.widget.compose.kit.r.a(iS, iS, 232, null, str2, false, false, false, false);
                String str3 = jVar.b;
                androidx.compose.ui.g gVar = androidx.compose.ui.b.f6880c;
                androidx.compose.ui.q qVarI = com.swiggy.gandalf.widgets.v2.h.i(12.0f, n2.o(wVar.a(nVar, gVar), 120.0f), i0Var5, 468356887);
                v1 v1Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(v1Var);
                i0Var5.s(false);
                androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarI, wVar2.r0(), androidx.compose.ui.graphics.i0.b);
                i0Var5.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var5.k(v1Var);
                i0Var5.s(false);
                androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarD2, 1.0f, wVar3.X1(), androidx.compose.foundation.shape.g.b(12.0f));
                r5 = 1;
                z = false;
                coil.compose.l.a(strA2, str3, androidx.compose.foundation.p.i(qVarF, lVar, null, false, null, null, function0, 28), null, null, androidx.compose.ui.layout.o.f7679a, c0Var, i0Var5, 1572864, 696);
                i0 i0Var6 = i0Var5;
                n nVar2 = jVar.A;
                if (nVar2 == null) {
                    i0Var6.j0(523832613);
                    i0Var2 = i0Var6;
                } else {
                    i0Var6.j0(523832614);
                    float f3 = nVar2.b * 120.0f;
                    float f4 = nVar2.f75799c * f3;
                    coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(dVar.S(f3), dVar.S(f4), 232, null, nVar2.f75798a, true, false, false, false), null, n2.p(androidx.compose.foundation.layout.k.n(wVar.a(nVar, gVar), nVar2.f75800d, nVar2.f75801e, nVar2.f75802f, nVar2.f75803g), f3, f4), null, null, androidx.compose.ui.layout.o.b, null, i0Var6, 1572912, 952);
                    i0Var2 = i0Var6;
                }
                i0Var2.s(false);
                i0Var2.s(false);
                i0Var3 = i0Var2;
            }
            androidx.compose.ui.q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (0.62f * f2) - 15.0f, r5, wVar.a(nVar, androidx.compose.ui.b.b));
            if (z2) {
                i0Var3.j0(1827420994);
                i0 i0Var7 = i0Var3;
                in.swiggy.android.dls.compose.addbutton.p.a(new in.swiggy.android.dls.compose.addbutton.a(function2, function3, function1, jVar.v ? in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, f0.menu_reorder_customisable) : null, 0, null, null, false, 240), jVar.w, qVarH, ItemButtonSize.SMALL, null, true, i0Var7, 199680, 16);
                i0 i0Var8 = i0Var7;
                i0Var8.s(z);
                i0Var4 = i0Var8;
            } else {
                i0Var3.j0(1828016845);
                ItemButtonSize itemButtonSize = ItemButtonSize.SMALL;
                String str4 = jVar.u;
                if (str4 != null && !StringsKt.T(str4)) {
                    strA = str4;
                }
                if (strA == null) {
                    i0Var3.j0(-218121043);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, f0.menu_reorder_unavailable);
                    i0Var3.s(z);
                } else {
                    i0Var3.j0(-218123275);
                    i0Var3.s(z);
                }
                in.swiggy.android.dls.compose.addbutton.p.d(qVarH, itemButtonSize, strA, i0Var3, 48, 248);
                i0Var3.s(z);
                i0Var4 = i0Var3;
            }
            i0Var4.s(r5);
            i0Var = i0Var4;
        } else {
            i0Var5.c0();
            i0Var = i0Var5;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.menu.reorder.compose.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    y.g(jVar, f2, function0, function1, function2, function3, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void h(String str, String str2, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(541760201);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.e(textColor.ordinal()) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(qVar) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                if (str2 != null) {
                    Spanned spannedFromHtml = Html.fromHtml(str2, 63);
                    spannedFromHtml.getClass();
                    StringBuilder sb = new StringBuilder(16);
                    new ArrayList();
                    ArrayList arrayList = new ArrayList();
                    new ArrayList();
                    sb.append(spannedFromHtml.toString());
                    Object[] spans = spannedFromHtml.getSpans(0, spannedFromHtml.length(), SuperscriptSpan.class);
                    spans.getClass();
                    for (Object obj : spans) {
                        SuperscriptSpan superscriptSpan = (SuperscriptSpan) obj;
                        s0 s0Var = new s0(0L, com.google.android.gms.dynamite.f.o0(10), null, null, null, null, null, 0L, new androidx.compose.ui.text.style.a(0.5f), null, null, 0L, null, null, 65277);
                        int spanStart = spannedFromHtml.getSpanStart(superscriptSpan);
                        int i4 = spanStart < 0 ? 0 : spanStart;
                        int spanEnd = spannedFromHtml.getSpanEnd(superscriptSpan);
                        int length = spannedFromHtml.length();
                        arrayList.add(new androidx.compose.ui.text.c(null, i4, spanEnd > length ? length : spanEnd, 8, s0Var));
                    }
                    String string = sb.toString();
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size = arrayList.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i5)).a(sb.length()));
                    }
                    objU = new androidx.compose.ui.text.h(string, arrayList2);
                } else {
                    objU = new androidx.compose.ui.text.h(str);
                }
                i0Var.t0(objU);
            }
            com.facebook.internal.x.d(qVar, (androidx.compose.ui.text.h) objU, textStyleV2, textColor, 1, null, 1, false, null, null, false, i0Var, ((i3 >> 12) & 14) | 1597824 | (i3 & 7168), 1952);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(str, str2, textStyleV2, textColor, qVar, i2, 21);
        }
    }

    public static final void i(j jVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        androidx.compose.ui.n nVar;
        float f2;
        MenuReorderBuyMoreSaveMoreTag menuReorderBuyMoreSaveMoreTag;
        androidx.compose.ui.n nVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(538282767);
        int i3 = (i0Var.g(jVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            int iS = dVar.S(49.0f);
            int iS2 = dVar.S(12.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar3);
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
            MenuReorderDietaryType menuReorderDietaryType = jVar.f75779f;
            boolean z2 = jVar.f75782i;
            MenuReorderBuyMoreSaveMoreTag menuReorderBuyMoreSaveMoreTag2 = jVar.y;
            a(menuReorderDietaryType, i0Var, 0);
            if (z2) {
                x0.t(i0Var, -964320302, nVar3, 4.0f, i0Var);
                z = z2;
                nVar = nVar3;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller, i0Var, 0), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, f0.menu_reorder_bestseller), n2.g(nVar3, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 392, 120);
            } else {
                z = z2;
                nVar = nVar3;
                i0Var.j0(-980561481);
            }
            i0Var.s(false);
            int i4 = x.f75840a[menuReorderBuyMoreSaveMoreTag2.ordinal()];
            if (i4 == 1 || i4 == 2) {
                androidx.compose.ui.n nVar4 = nVar;
                f2 = 4.0f;
                x0.t(i0Var, -963851303, nVar4, 4.0f, i0Var);
                menuReorderBuyMoreSaveMoreTag = menuReorderBuyMoreSaveMoreTag2;
                nVar2 = nVar4;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(menuReorderBuyMoreSaveMoreTag2 == MenuReorderBuyMoreSaveMoreTag.B1G1 ? in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1 : in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1, i0Var, 0), null, n2.g(nVar4, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
                i0Var.s(false);
            } else {
                if (i4 != 3) {
                    throw defpackage.w.y(-1555116627, i0Var, false);
                }
                i0Var.j0(-1555093201);
                i0Var.s(false);
                menuReorderBuyMoreSaveMoreTag = menuReorderBuyMoreSaveMoreTag2;
                nVar2 = nVar;
                f2 = 4.0f;
            }
            String str = jVar.f75781h;
            if (str == null || StringsKt.T(str) || (z && menuReorderBuyMoreSaveMoreTag != MenuReorderBuyMoreSaveMoreTag.NONE)) {
                i0Var.j0(-980561481);
            } else {
                x0.t(i0Var, -963060679, nVar2, f2, i0Var);
                coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(iS, iS2, 232, null, jVar.f75781h, true, false, false, false), null, n2.p(nVar2, 49.0f, 12.0f), null, androidx.compose.ui.b.f6881d, androidx.compose.ui.layout.o.b, null, i0Var, 1769904, 920);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p(jVar, i2, 0);
        }
    }

    public static final void j(b0 b0Var, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1669865807);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(b0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.q qVarG = in.swiggy.android.widget.compose.kit.e.g(!b0Var.f75724c, function1, i0Var, i3 & 112);
            String str = b0Var.f75723a;
            String str2 = b0Var.b;
            com.google.android.play.core.splitinstall.l.d(str, str2, str2, b0Var.f75724c, qVarG, false, b0Var.f75728g, i0Var, 0, 32);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(b0Var, function1, i2, 6);
        }
    }
}
