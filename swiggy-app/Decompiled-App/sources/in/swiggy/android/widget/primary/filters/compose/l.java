package in.swiggy.android.widget.primary.filters.compose;

import android.graphics.Color;
import android.view.View;
import androidx.appcompat.app.c0;
import androidx.compose.animation.core.c1;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.lazy.s;
import androidx.compose.foundation.lazy.v;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.android.dw.renderer.compose.view.u;
import in.swiggy.android.composer.feature.referral.ui.pop.t;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterVegModeState;
import in.swiggy.android.widget.primary.filters.compose.kit.PrimaryFilterViewType;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f76400a = a0.j(Integer.valueOf(in.swiggy.android.commonsui.ui.h.red_placeholder), Integer.valueOf(in.swiggy.android.commonsui.ui.h.green_placeholder), Integer.valueOf(in.swiggy.android.commonsui.ui.h.blue_placeholder), Integer.valueOf(in.swiggy.android.commonsui.ui.h.brown_placeholder));
    public static final in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c b = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.c(3);

    public static final void a(String str, int i2, boolean z, List list, d0 d0Var, androidx.compose.runtime.m mVar, int i3) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2005280513);
        int i4 = i3 | (i0Var.g(str) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.i(list) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(d0Var) ? 16384 : 8192);
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            Object[] objArr = {str, Integer.valueOf(i2), list, Boolean.valueOf(z)};
            boolean zI = ((i4 & 14) == 4) | i0Var.i(list) | ((i4 & 896) == 256) | ((i4 & 57344) == 16384);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                PrimaryFiltersRendererKt$CenterSelectedFacet$1$1 primaryFiltersRendererKt$CenterSelectedFacet$1$1 = new PrimaryFiltersRendererKt$CenterSelectedFacet$1$1(list, z, d0Var, str, null);
                i0Var.t0(primaryFiltersRendererKt$CenterSelectedFacet$1$1);
                objU = primaryFiltersRendererKt$CenterSelectedFacet$1$1;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU, i0Var);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.a0(str, i2, z, list, d0Var, i3);
        }
    }

    public static final void b(in.swiggy.android.widget.primary.filters.compose.kit.b bVar, Function0 function0, float f2, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z2;
        in.swiggy.android.widget.primary.filters.compose.kit.b bVar2;
        float f3;
        boolean z3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1741442426);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            float f4 = bVar.f76367m;
            boolean z4 = bVar.f76361g;
            float f5 = f4 * f2;
            float f6 = bVar.n * f2;
            float f7 = f5 * 0.7f;
            float f8 = 0.7f * f6;
            float f9 = bVar.o * f2;
            n nVar = n.b;
            q qVarC = in.swiggy.android.widget.compose.kit.e.c(n2.s(nVar, f9), function0);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            int i4 = i3;
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.s(nVar, f5), f6), "circle_bg");
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            bVar2 = bVar;
            z2 = z;
            d(bVar2, n2.g(n2.s(nVar, z4 ? f7 : f5), z4 ? f8 : f6), z2, i0Var, (i4 & 14) | ((i4 >> 3) & 896));
            if (z4) {
                i0Var.j0(-1879728622);
                q qVarG = n2.g(n2.s(nVar, f5), f6);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                z3 = false;
                i0Var.s(false);
                r.a(p.f(qVarG, 2.0f, wVar.I(), androidx.compose.foundation.shape.g.f4514a), i0Var, 0);
                f3 = f2;
                j(f3, (i4 >> 6) & 14, i0Var, androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c));
            } else {
                f3 = f2;
                z3 = false;
                i0Var.j0(-1903411444);
            }
            i0Var.s(z3);
            i0Var.s(true);
            n1.a(i0Var, n2.g(nVar, 4.0f * f3));
            f(bVar2.b, TextStyleV2.BODY2_NEUTRAL_BOLD, z4 ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_MED_EMPHASIS, bVar2.o, bVar2.p, bVar2.q, f2, null, i0Var, ((i4 << 12) & 3670016) | 48, 128);
            i0Var.s(true);
        } else {
            z2 = z;
            bVar2 = bVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(bVar2, function0, f2, z2, i2, 0);
        }
    }

    public static final void c(final in.swiggy.android.widget.primary.filters.compose.kit.b bVar, final Function0 function0, final float f2, final boolean z, final boolean z2, androidx.compose.runtime.m mVar, final int i2) {
        PrimaryFilterViewType primaryFilterViewType = bVar.f76366l;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-630397426);
        int i3 = i2 | (i0Var.g(bVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | (i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z2) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            int i4 = k.f76349a[primaryFilterViewType.ordinal()];
            if (i4 == 1) {
                i0Var.j0(-221529104);
                m(bVar, function0, f2, z, i0Var, i3 & 8190);
                i0Var.s(false);
            } else if (i4 == 2 || i4 == 3) {
                i0Var.j0(-221517417);
                boolean z3 = primaryFilterViewType == PrimaryFilterViewType.SquareWithChecked;
                int i5 = i3 & 1022;
                int i6 = i3 << 3;
                k(bVar, function0, f2, z3, z, z2, i0Var, i5 | (57344 & i6) | (i6 & 458752));
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                if (i4 != 4) {
                    throw defpackage.w.y(-221530335, i0Var, false);
                }
                i0Var.j0(-221505200);
                b(bVar, function0, f2, z, i0Var, i3 & 8190);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(function0, f2, z, z2, i2) { // from class: in.swiggy.android.widget.primary.filters.compose.e
                public final /* synthetic */ Function0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f76300c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f76301d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f76302e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    l.c(this.f76299a, this.b, this.f76300c, this.f76301d, this.f76302e, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d(final in.swiggy.android.widget.primary.filters.compose.kit.b bVar, final q qVar, final boolean z, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        i0 i0Var;
        y1 y1VarW;
        Function2 function2;
        int iIntValue;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(750799390);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.h(z) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            String str = bVar.f76356a;
            String str2 = bVar.f76360f;
            boolean zG = ((i3 & 896) == 256) | i0Var2.g(str);
            Object objU = i0Var2.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                int i4 = k.f76349a[bVar.f76366l.ordinal()];
                if (i4 == 1 || i4 == 2 || i4 == 3) {
                    iIntValue = m.ic_pc_filter_placeholder;
                } else {
                    if (i4 != 4) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    iIntValue = z ? m.gourmet_dark_placeholder : ((Number) CollectionsKt.m0(f76400a, Random.f87473a)).intValue();
                }
                objU = Integer.valueOf(iIntValue);
                i0Var2.t0(objU);
            }
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(((Number) objU).intValue(), i0Var2, 0);
            boolean zT = StringsKt.T(str2);
            androidx.compose.ui.layout.n nVar = o.f7679a;
            if (zT) {
                i0Var2.j0(-1124338688);
                p.a(cVarA0, bVar.u, in.swiggy.android.widget.compose.kit.e.j(qVar, "m_n_image_spec_id"), null, nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24584, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var2.s(false);
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.widget.primary.filters.compose.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = i5;
                        int i7 = i2;
                        boolean z2 = z;
                        q qVar2 = qVar;
                        in.swiggy.android.widget.primary.filters.compose.kit.b bVar2 = bVar;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i6) {
                            case 0:
                                l.d(bVar2, qVar2, z2, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                break;
                            default:
                                l.d(bVar2, qVar2, z2, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var2.j0(-1161958428);
                i0Var2.s(false);
                coil.compose.l.b(in.swiggy.android.utils.toolargetool.d.C(str2, ImageBucket.MODERATE_LOW, i0Var2, 48), bVar.u, in.swiggy.android.widget.compose.kit.e.j(qVar, "m_n_image_spec_id"), cVarA0, cVarA0, null, null, null, null, nVar, null, i0Var2, 36864, 6, 15328);
                i0Var = i0Var2;
            }
            y1VarW.f6839d = function2;
        }
        i0Var = i0Var2;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.widget.primary.filters.compose.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = i6;
                    int i8 = i2;
                    boolean z2 = z;
                    q qVar2 = qVar;
                    in.swiggy.android.widget.primary.filters.compose.kit.b bVar2 = bVar;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            l.d(bVar2, qVar2, z2, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                            break;
                        default:
                            l.d(bVar2, qVar2, z2, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void e(in.swiggy.android.widget.primary.filters.compose.kit.d dVar, float f2, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-182990651);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVar, "text_info_tag_pill");
            i0Var2.j0(468356887);
            w wVar = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            q qVarL = androidx.compose.foundation.layout.k.l(p.d(qVarJ, wVar.I(), androidx.compose.foundation.shape.g.b(8.0f * f2)), 6.0f * f2, 2.0f * f2);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            int i4 = i3;
            String str = dVar.f76370a;
            TextStyleV2 textStyleV2 = dVar.b;
            TextColor textColor = dVar.f76371c;
            boolean z = (i4 & 112) == 32;
            Object objU = i0Var2.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new u(f2, 14);
                i0Var2.t0(objU);
            }
            x.g(str, textStyleV2, textColor, androidx.compose.ui.graphics.i0.h(n.b, (Function1) objU), 1, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.l(dVar, f2, qVar, i2, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:84:0x0129  */
    /* JADX WARN: Code duplicated, block: B:85:0x012d  */
    /* JADX WARN: Code duplicated, block: B:88:0x016d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0179  */
    /* JADX WARN: Code duplicated, block: B:94:0x019d  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b6  */
    public static final void f(final String str, final TextStyleV2 textStyleV2, final TextColor textColor, final float f2, final int i2, final boolean z, final float f3, q qVar, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        String str2;
        int i5;
        q qVar2;
        boolean z2;
        i0 i0Var;
        final q qVar3;
        y1 y1VarW;
        n nVar;
        q qVar4;
        androidx.compose.ui.unit.d dVar;
        boolean z3;
        boolean z4;
        Object objU;
        Function0 function0;
        boolean z5;
        in.swiggy.android.dls.icon.compose.b bVar;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-92341820);
        if ((i3 & 6) == 0) {
            str2 = str;
            i5 = (i0Var2.g(str2) ? 4 : 2) | i3;
        } else {
            str2 = str;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= i0Var2.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= i0Var2.e(textColor.ordinal()) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= i0Var2.d(f2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= i0Var2.e(i2) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i5 |= i0Var2.h(z) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i3) == 0) {
            i5 |= i0Var2.d(f3) ? 1048576 : 524288;
        }
        int i6 = i4 & 128;
        if (i6 == 0) {
            if ((12582912 & i3) == 0) {
                qVar2 = qVar;
                i5 |= i0Var2.g(qVar2) ? 8388608 : 4194304;
            }
            if ((4793491 & i5) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (i0Var2.Z(i5 & 1, z2)) {
                nVar = n.b;
                if (i6 != 0) {
                    qVar4 = nVar;
                } else {
                    qVar4 = qVar2;
                }
                z2 z2Var = i1.f8066h;
                dVar = (androidx.compose.ui.unit.d) i0Var2.k(z2Var);
                boolean zD = i0Var2.d(dVar.l0());
                if ((i5 & 3670016) == 1048576) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | zD;
                objU = i0Var2.U();
                if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new androidx.compose.ui.unit.e(dVar.l0(), f3);
                    i0Var2.t0(objU);
                }
                androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) objU;
                q qVarS = n2.s(qVar4, f2 * f3);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var2, 54);
                int iHashCode = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                q qVarD = androidx.compose.ui.j.d(i0Var2, qVarS);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                q qVar5 = qVar4;
                androidx.compose.runtime.j.a(z2Var.a(dVar2), androidx.compose.runtime.internal.g.d(-1902277400, new androidx.compose.material.a0(str2, textStyleV2, z, textColor, i2, 13), i0Var2), i0Var2, 56);
                if (z) {
                    i0Var2.j0(1846013356);
                    bVar = androidx.transition.o.f12124c;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp);
                        androidx.transition.o.f12124c = bVar;
                    }
                    i0Var = i0Var2;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(nVar, 12.0f * f3), IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var, 3120, 16);
                    z5 = false;
                } else {
                    i0Var = i0Var2;
                    z5 = false;
                    i0Var.j0(1809373402);
                }
                i0Var.s(z5);
                i0Var.s(true);
                qVar3 = qVar5;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.primary.filters.compose.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        l.f(str, textStyleV2, textColor, f2, i2, z, f3, qVar3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 12582912;
        qVar2 = qVar;
        if ((4793491 & i5) != 4793490) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i0Var2.Z(i5 & 1, z2)) {
            nVar = n.b;
            if (i6 != 0) {
                qVar4 = nVar;
            } else {
                qVar4 = qVar2;
            }
            z2 z2Var2 = i1.f8066h;
            dVar = (androidx.compose.ui.unit.d) i0Var2.k(z2Var2);
            boolean zD2 = i0Var2.d(dVar.l0());
            if ((i5 & 3670016) == 1048576) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | zD2;
            objU = i0Var2.U();
            if (z4) {
                objU = new androidx.compose.ui.unit.e(dVar.l0(), f3);
                i0Var2.t0(objU);
            } else {
                objU = new androidx.compose.ui.unit.e(dVar.l0(), f3);
                i0Var2.t0(objU);
            }
            androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) objU;
            q qVarS2 = n2.s(qVar4, f2 * f3);
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var2, 54);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarS2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            q qVar6 = qVar4;
            androidx.compose.runtime.j.a(z2Var2.a(dVar3), androidx.compose.runtime.internal.g.d(-1902277400, new androidx.compose.material.a0(str2, textStyleV2, z, textColor, i2, 13), i0Var2), i0Var2, 56);
            if (z) {
                i0Var2.j0(1846013356);
                bVar = androidx.transition.o.f12124c;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp);
                    androidx.transition.o.f12124c = bVar;
                }
                i0Var = i0Var2;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(nVar, 12.0f * f3), IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var, 3120, 16);
                z5 = false;
            } else {
                i0Var = i0Var2;
                z5 = false;
                i0Var.j0(1809373402);
            }
            i0Var.s(z5);
            i0Var.s(true);
            qVar3 = qVar6;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.primary.filters.compose.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l.f(str, textStyleV2, textColor, f2, i2, z, f3, qVar3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void g(in.swiggy.android.widget.primary.filters.compose.kit.e eVar, Function0 function0, float f2, androidx.compose.runtime.m mVar, int i2) {
        long jA;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-929529779);
        int i3 = (i0Var.g(eVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            boolean z = eVar.f76373c != PrimaryFilterVegModeState.None;
            n nVar = n.b;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "veg_toggle");
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var.k(z2Var);
            i0Var.s(false);
            float f3 = 16.0f * f2;
            q qVarF = p.f(qVarJ, 1.0f, wVar.w1(), androidx.compose.foundation.shape.g.b(f3));
            if (z) {
                i0Var.j0(75093952);
                i0Var.j0(468356887);
                w wVar2 = (w) i0Var.k(z2Var);
                i0Var.s(false);
                jA = wVar2.r0();
                i0Var.s(false);
            } else {
                i0Var.j0(75095358);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (w) i0Var.k(z2Var), false);
            }
            q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.layout.k.l(p.d(qVarF, jA, androidx.compose.foundation.shape.g.b(f3)), 10.0f * f2, 6.0f * f2), function0);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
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
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String str = eVar.b;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            TextColor textColor = z ? TextColor.COLOR_POSITIVE : TextColor.TEXT_COLOR_MED_EMPHASIS;
            q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(nVar, "toggle_title");
            boolean z2 = (i3 & 896) == 256;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new u(f2, 13);
                i0Var.t0(objU);
            }
            x.g(str, textStyleV2, textColor, androidx.compose.ui.graphics.i0.h(qVarJ2, (Function1) objU), 1, null, 2, false, null, false, null, null, null, i0Var, 1597488, 0, 8096);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.common.a(eVar, function0, f2, i2);
        }
    }

    public static final void h(final in.swiggy.android.widget.primary.filters.compose.kit.l lVar, final Function1 function1, final Function0 function0, final Function1 function2, final Function1 function3, q qVar, final float f2, final boolean z, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        Function1 function4;
        Function1 function5;
        float f3;
        i0 i0Var;
        final q qVar2;
        y1 y1VarW;
        Function2 cVar;
        lVar.getClass();
        function1.getClass();
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-471033098);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function4 = function2;
            i3 |= i0Var2.i(function4) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function4 = function2;
        }
        if ((i2 & 24576) == 0) {
            function5 = function3;
            i3 |= i0Var2.i(function5) ? 16384 : 8192;
        } else {
            function5 = function3;
        }
        int i4 = i3 | 196608;
        if ((1572864 & i2) == 0) {
            f3 = f2;
            i4 |= i0Var2.d(f3) ? 1048576 : 524288;
        } else {
            f3 = f2;
        }
        if ((12582912 & i2) == 0) {
            i4 |= i0Var2.h(z) ? 8388608 : 4194304;
        }
        if (i0Var2.Z(i4 & 1, (4793491 & i4) != 4793490)) {
            if (lVar.f76394h.isEmpty() && lVar.f76395i == null) {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                } else {
                    cVar = new c(lVar, function1, function0, function4, function5, f3, z, i2, 0);
                }
            } else {
                ThemeColorMode themeColorMode = lVar.f76393g;
                if (themeColorMode == null) {
                    i0Var2.j0(-888350489);
                    i(lVar, function1, function0, function2, function3, f2, z, i0Var2, i4 & 33554430);
                    i0Var = i0Var2;
                    i0Var.s(false);
                } else {
                    i0Var = i0Var2;
                    i0Var.j0(-887987014);
                    com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1002381542, new t(lVar, function1, function0, function2, function3, f2, z), i0Var), i0Var, 48);
                    i0Var.s(false);
                }
                qVar2 = n.b;
            }
            y1VarW.f6839d = cVar;
        }
        i0Var = i0Var2;
        i0Var.c0();
        qVar2 = qVar;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            cVar = new Function2() { // from class: in.swiggy.android.widget.primary.filters.compose.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l.h(lVar, function1, function0, function2, function3, qVar2, f2, z, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = cVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0111  */
    public static final void i(in.swiggy.android.widget.primary.filters.compose.kit.l lVar, Function1 function1, Function0 function0, Function1 function2, Function1 function3, float f2, boolean z, androidx.compose.runtime.m mVar, int i2) {
        Object failure;
        long jA;
        n nVar;
        w0 w0Var;
        int i3;
        y2 y2VarCollectAsStateWithLifecycle;
        in.swiggy.android.widget.primary.filters.compose.kit.j jVar;
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2112423421);
        int i5 = (i2 & 6) == 0 ? (i0Var.g(lVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i5 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= i0Var.i(function3) ? 16384 : 8192;
        }
        int i6 = 196608 & i2;
        n nVar2 = n.b;
        if (i6 == 0) {
            i5 |= i0Var.g(nVar2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i5 |= i0Var.d(f2) ? 1048576 : 524288;
        }
        int i7 = i5;
        if (i0Var.Z(i7 & 1, (599187 & i7) != 599186)) {
            float fC = kotlin.ranges.r.c(f2, 0.9f, 1.0f);
            String str = lVar.f76392f;
            in.swiggy.android.widget.primary.filters.compose.kit.k kVar = lVar.f76390d;
            List list = lVar.f76394h;
            in.swiggy.android.widget.primary.filters.compose.kit.e eVar = lVar.f76395i;
            boolean zG = i0Var.g(str);
            Object objU = i0Var.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var2) {
                String strConcat = lVar.f76392f;
                if (strConcat == null) {
                    objU = null;
                } else {
                    if (StringsKt.T(strConcat)) {
                        strConcat = null;
                    }
                    if (strConcat == null) {
                        objU = null;
                    } else {
                        if (!kotlin.text.x.x(strConcat, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
                            strConcat = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(strConcat);
                        }
                        try {
                            kotlin.k kVar2 = Result.b;
                            failure = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(strConcat)));
                        } catch (Throwable th) {
                            kotlin.k kVar3 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        if (failure instanceof Result.Failure) {
                            failure = null;
                        }
                        objU = (androidx.compose.ui.graphics.a0) failure;
                    }
                }
                i0Var.t0(objU);
            }
            androidx.compose.ui.graphics.a0 a0Var = (androidx.compose.ui.graphics.a0) objU;
            if (a0Var == null) {
                i0Var.j0(1480644244);
                i0Var.j0(468356887);
                jA = com.airbnb.lottie.compose.a.a(i0Var, false, (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
            } else {
                i0Var.j0(1480642570);
                i0Var.s(false);
                jA = a0Var.f7017a;
            }
            int size = list.size() + (eVar == null ? 0 : 1);
            ListBuilder listBuilderB = kotlin.collections.z.b();
            if (eVar != null) {
                listBuilderB.add(eVar.f76372a);
            }
            for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                listBuilderB.add(((in.swiggy.android.widget.primary.filters.compose.kit.b) it.next()).f76356a);
            }
            ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
            p0 p0Var = lVar.f76397k;
            if (p0Var == null) {
                i0Var.j0(-1344457023);
                i0Var.s(false);
                y2VarCollectAsStateWithLifecycle = null;
                w0Var = w0Var2;
                i3 = i7;
                nVar = nVar2;
            } else {
                i0Var.j0(1480651072);
                nVar = nVar2;
                w0Var = w0Var2;
                i3 = i7;
                y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(p0Var, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
                i0Var.s(false);
            }
            if (y2VarCollectAsStateWithLifecycle == null || (jVar = (in.swiggy.android.widget.primary.filters.compose.kit.j) y2VarCollectAsStateWithLifecycle.getValue()) == null) {
                jVar = new in.swiggy.android.widget.primary.filters.compose.kit.j();
            }
            in.swiggy.android.widget.primary.filters.compose.kit.j jVar2 = jVar;
            in.swiggy.android.widget.primary.filters.compose.kit.j jVarP = p(jVar2, listBuilderA);
            boolean z2 = jVarP.f76385d;
            int iQ = (!z2 || listBuilderA.isEmpty()) ? q(jVarP, listBuilderA) : listBuilderA.size() - 1;
            if (z2 || (i4 = jVarP.f76383a) < 0) {
                i4 = 0;
            }
            d0 d0VarA = g0.a(iQ, i4, i0Var, 0);
            l(size, listBuilderA, d0VarA, jVar2, p0Var != null, function2, i0Var, (i3 << 6) & 458752);
            a(lVar.f76399m, lVar.n, eVar != null, lVar.f76394h, d0VarA, i0Var, 0);
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(p.d(n2.e(nVar, 1.0f), jA, androidx.compose.ui.graphics.i0.b), "root_primary_filters");
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            q qVarO = androidx.compose.foundation.layout.k.o(n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "list_subcontainer"), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kVar.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kVar.f76388d, 5);
            c2 c2VarC = androidx.compose.foundation.layout.k.c(kVar.f76386a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kVar.f76387c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(lVar.f76391e, true, new c0(false));
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            boolean zD = ((i3 & 14) == 4) | ((57344 & i3) == 16384) | ((i3 & 896) == 256) | i0Var.d(fC) | ((i3 & 112) == 32);
            Object objU2 = i0Var.U();
            if (zD || objU2 == w0Var) {
                c1 c1Var = new c1(lVar, function3, function0, fC, function1);
                i0Var.t0(c1Var);
                objU2 = c1Var;
            }
            s.c(qVarO, d0VarA, c2VarC, hVar, fVar, null, false, null, (Function1) objU2, i0Var, 196608, 456);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(lVar, function1, function0, function2, function3, f2, z, i2, 1);
        }
    }

    public static final void j(float f2, int i2, androidx.compose.runtime.m mVar, q qVar) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2098022964);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarA = androidx.compose.ui.draw.n.a(n2.o(qVar, 20.0f * f2), androidx.compose.foundation.shape.g.f4514a);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = p.d(qVarA, wVar.I(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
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
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.orderdetails.utils.b.f61197a;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_tick_12dp);
                in.swiggy.android.orderdetails.utils.b.f61197a = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, n2.o(n.b, 12.0f * f2), IconColor.COLOR_BACKGROUND_PRIMARY, false, i0Var, 3120, 16);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.toing.w(f2, qVar, i2, 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0315  */
    /* JADX WARN: Code duplicated, block: B:126:0x031a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0321  */
    /* JADX WARN: Code duplicated, block: B:130:0x0324  */
    /* JADX WARN: Code duplicated, block: B:133:0x0358  */
    /* JADX WARN: Code duplicated, block: B:136:0x0363  */
    /* JADX WARN: Code duplicated, block: B:139:0x0372  */
    /* JADX WARN: Code duplicated, block: B:140:0x0374  */
    /* JADX WARN: Code duplicated, block: B:143:0x037b  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:147:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:156:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:157:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:160:0x0404  */
    /* JADX WARN: Code duplicated, block: B:162:0x0408  */
    /* JADX WARN: Code duplicated, block: B:165:0x042d  */
    public static final void k(in.swiggy.android.widget.primary.filters.compose.kit.b bVar, Function0 function0, float f2, boolean z, boolean z2, boolean z3, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z4;
        Function0 function1;
        boolean z5;
        i0 i0Var;
        TextStyleV2 textStyleV2;
        Object primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1;
        androidx.compose.animation.core.b bVar2;
        int i4;
        in.swiggy.android.widget.primary.filters.compose.kit.b bVar3;
        boolean z6;
        w0 w0Var;
        TextColor textColor;
        float f3;
        boolean z7;
        float f4;
        boolean z8;
        boolean z9;
        Object objU;
        int i5;
        float f5 = bVar.f76367m;
        boolean z10 = bVar.f76361g;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-2049120619);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.d(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            z4 = z3;
            i3 |= i0Var2.h(z4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            z4 = z3;
        }
        int i6 = i3;
        if (i0Var2.Z(i6 & 1, (i6 & 74899) != 74898)) {
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            if (z) {
                textStyleV2 = z10 ? TextStyleV2.BODY3_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_REGULAR;
            } else {
                textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BLACK;
            }
            TextStyleV2 textStyleV3 = textStyleV2;
            float fL0 = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).l0();
            String str = bVar.f76356a;
            float f6 = (((bVar.q ? 12.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + 10.0f) / fL0) + (f5 * 0.79f);
            boolean zG = i0Var2.g(str);
            Object objU2 = i0Var2.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zG || objU2 == w0Var2) {
                objU2 = androidx.compose.animation.core.c.a(z10 ? 1.05f : 1.0f);
                i0Var2.t0(objU2);
            }
            androidx.compose.animation.core.b bVar4 = (androidx.compose.animation.core.b) objU2;
            boolean zG2 = i0Var2.g(str);
            Object objU3 = i0Var2.U();
            if (zG2 || objU3 == w0Var2) {
                objU3 = androidx.compose.animation.core.c.a(z10 ? -5.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU3);
            }
            androidx.compose.animation.core.b bVar5 = (androidx.compose.animation.core.b) objU3;
            boolean zG3 = i0Var2.g(str);
            Object objU4 = i0Var2.U();
            if (zG3 || objU4 == w0Var2) {
                objU4 = com.airbnb.lottie.compose.a.c(z10, i0Var2);
            }
            h1 h1Var = (h1) objU4;
            Boolean boolValueOf = Boolean.valueOf(z10);
            Boolean boolValueOf2 = Boolean.valueOf(z4);
            int i7 = i6 & 14;
            boolean zG4 = i0Var2.g(h1Var) | (i7 == 4) | i0Var2.i(bVar4) | i0Var2.i(bVar5) | ((i6 & 458752) == 131072);
            Object objU5 = i0Var2.U();
            if (zG4 || objU5 == w0Var2) {
                bVar2 = bVar4;
                i4 = 2;
                primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1 = new PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1(h1Var, bVar, z4, bVar5, bVar2, null);
                bVar3 = bVar;
                i0Var2.t0(primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1);
            } else {
                primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1 = objU5;
                bVar2 = bVar4;
                i4 = 2;
                bVar3 = bVar;
            }
            androidx.compose.runtime.j.i(boolValueOf, boolValueOf2, (Function2) primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1, i0Var2);
            n nVar = n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(bVar3.f76366l == PrimaryFilterViewType.SquareWithChecked ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 6.0f * f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i4, in.swiggy.android.widget.compose.kit.e.c(nVar, function0));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function7);
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            if (z10) {
                i0Var2.j0(-367070533);
                androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(12.0f * f2);
                q qVarG = p.g(p.c(androidx.compose.foundation.layout.k.o(wVar.b(nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f * f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), com.moengage.pushbase.a.W(a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294959570L)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(16769490))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), fVarB, 4), 1.0f, com.moengage.pushbase.a.X(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(872370688))), new Pair(Float.valueOf(0.65f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(16732672)))}), fVarB);
                z6 = false;
                r.a(qVarG, i0Var2, 0);
            } else {
                z6 = false;
                i0Var2.j0(-397575897);
            }
            i0Var2.s(z6);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function7);
            androidx.compose.animation.core.b bVar6 = bVar2;
            boolean zI = i0Var2.i(bVar6) | i0Var2.i(bVar5);
            Object objU6 = i0Var2.U();
            if (zI) {
                w0Var = w0Var2;
            } else {
                w0Var = w0Var2;
                if (objU6 == w0Var) {
                }
                z5 = z2;
                d(bVar, n2.g(n2.s(androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU6), f5 * 0.79f * f2), bVar.n * 0.79f * f2), z5, i0Var2, i7 | ((i6 >> 6) & 896));
                String str2 = bVar.b;
                if (z10 != 0) {
                    textColor = TextColor.COLOR_PRIMARY;
                } else {
                    textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                TextColor textColor2 = textColor;
                boolean z11 = bVar.q;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = f2;
                }
                f(str2, textStyleV3, textColor2, f6, 1, z11, f3, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f * f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var2, 24576, 0);
                i0Var = i0Var2;
                i0Var.s(true);
                if (z10) {
                    i0Var.j0(-364493782);
                    float f7 = z ? 12.0f : 16.0f;
                    q qVarA = wVar.a(nVar, androidx.compose.ui.b.f6880c);
                    if (z) {
                        f4 = 2.0f;
                    } else {
                        f4 = 8.0f;
                    }
                    q qVarA2 = androidx.compose.ui.draw.n.a(n2.o(n1.g(qVarA, f4, z ? 2.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), f7), androidx.compose.foundation.shape.g.f4514a);
                    i0Var.j0(468356887);
                    w wVar2 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(z6);
                    q qVarD3 = p.d(qVarA2, wVar2.I(), androidx.compose.ui.graphics.i0.b);
                    boolean zI2 = i0Var.i(view);
                    if ((i6 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | zI2;
                    objU = i0Var.U();
                    if (!z9 || objU == w0Var) {
                        function1 = function0;
                        objU = new in.swiggy.address.formV2.ui.buildingPhoto.f(25, view, function1);
                        i0Var.t0(objU);
                    } else {
                        function1 = function0;
                    }
                    q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarD3, (Function0) objU);
                    z0 z0VarD2 = r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarC);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function2);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function3);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function4);
                    androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function7);
                    if (z) {
                        i5 = m.ic_white_tick_bold;
                    } else {
                        i5 = m.ic_white_cross_bold;
                    }
                    z6 = false;
                    p.a(com.google.android.play.core.appupdate.b.A0(i5, i0Var, 0), null, n2.o(nVar, f7), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                    z7 = true;
                    i0Var.s(true);
                } else {
                    function1 = function0;
                    z7 = true;
                    i0Var.j0(-397575897);
                }
                i0Var.s(z6);
                i0Var.s(z7);
            }
            objU6 = new in.swiggy.android.compose.search.result.overlays.i0(bVar6, bVar5, 2);
            i0Var2.t0(objU6);
            z5 = z2;
            d(bVar, n2.g(n2.s(androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU6), f5 * 0.79f * f2), bVar.n * 0.79f * f2), z5, i0Var2, i7 | ((i6 >> 6) & 896));
            String str3 = bVar.b;
            if (z10 != 0) {
                textColor = TextColor.COLOR_PRIMARY;
            } else {
                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            }
            TextColor textColor3 = textColor;
            boolean z12 = bVar.q;
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = f2;
            }
            f(str3, textStyleV3, textColor3, f6, 1, z12, f3, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f * f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var2, 24576, 0);
            i0Var = i0Var2;
            i0Var.s(true);
            if (z10) {
                i0Var.j0(-364493782);
                float f8 = z ? 12.0f : 16.0f;
                q qVarA3 = wVar.a(nVar, androidx.compose.ui.b.f6880c);
                if (z) {
                    f4 = 2.0f;
                } else {
                    f4 = 8.0f;
                }
                q qVarA4 = androidx.compose.ui.draw.n.a(n2.o(n1.g(qVarA3, f4, z ? 2.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), f8), androidx.compose.foundation.shape.g.f4514a);
                i0Var.j0(468356887);
                w wVar3 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(z6);
                q qVarD5 = p.d(qVarA4, wVar3.I(), androidx.compose.ui.graphics.i0.b);
                boolean zI3 = i0Var.i(view);
                if ((i6 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z8 | zI3;
                objU = i0Var.U();
                if (z9) {
                    function1 = function0;
                    objU = new in.swiggy.address.formV2.ui.buildingPhoto.f(25, view, function1);
                    i0Var.t0(objU);
                } else {
                    function1 = function0;
                    objU = new in.swiggy.address.formV2.ui.buildingPhoto.f(25, view, function1);
                    i0Var.t0(objU);
                }
                q qVarC2 = in.swiggy.android.widget.compose.kit.e.c(qVarD5, (Function0) objU);
                z0 z0VarD3 = r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarC2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD3, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function4);
                androidx.activity.a.u(iHashCode4, i0Var, function5, i0Var, function6);
                androidx.compose.runtime.j.r(i0Var, qVarD6, function7);
                if (z) {
                    i5 = m.ic_white_tick_bold;
                } else {
                    i5 = m.ic_white_cross_bold;
                }
                z6 = false;
                p.a(com.google.android.play.core.appupdate.b.A0(i5, i0Var, 0), null, n2.o(nVar, f8), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                z7 = true;
                i0Var.s(true);
            } else {
                function1 = function0;
                z7 = true;
                i0Var.j0(-397575897);
            }
            i0Var.s(z6);
            i0Var.s(z7);
        } else {
            function1 = function0;
            z5 = z2;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.open.item.v4.compose.l(bVar, function1, f2, z, z5, z3, i2);
        }
    }

    public static final void l(final int i2, final ListBuilder listBuilder, d0 d0Var, final in.swiggy.android.widget.primary.filters.compose.kit.j jVar, final boolean z, final Function1 function1, androidx.compose.runtime.m mVar, final int i3) {
        int i4;
        in.swiggy.android.widget.primary.filters.compose.kit.j jVar2;
        Function1 function2;
        y1 y1VarW;
        Function2 function3;
        Object jVar3;
        int i5;
        d0 d0Var2;
        Object primaryFiltersRendererKt$SyncHorizontalScrollState$3$1;
        Object[] objArr;
        int i6;
        h1 h1Var;
        final d0 d0Var3 = d0Var;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1810175930);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.i(listBuilder) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.g(d0Var3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var.g(jVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i7 = i4;
        if (i0Var.Z(i7 & 1, (74899 & i7) != 74898)) {
            if (z) {
                jVar2 = jVar;
                function2 = function1;
                h1 h1VarW = androidx.compose.runtime.t.w(function2, i0Var);
                in.swiggy.android.widget.primary.filters.compose.kit.j jVarP = p(jVar2, listBuilder);
                h1 h1VarW2 = androidx.compose.runtime.t.w(jVarP, i0Var);
                h1 h1VarW3 = androidx.compose.runtime.t.w(listBuilder, i0Var);
                int i8 = i7 & 896;
                boolean z2 = i8 == 256;
                Object objU = i0Var.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (z2 || objU == w0Var) {
                    objU = new b();
                    i0Var.t0(objU);
                }
                b bVar = (b) objU;
                boolean zI = i0Var.i(bVar) | i0Var.g(h1VarW) | (i8 == 256) | i0Var.g(h1VarW3);
                Object objU2 = i0Var.U();
                if (zI || objU2 == w0Var) {
                    i5 = i8;
                    jVar3 = new in.swiggy.android.widget.grid.dish.first.compose.factory.j(bVar, d0Var, h1VarW, h1VarW3, 4);
                    d0Var2 = d0Var;
                    i0Var.t0(jVar3);
                } else {
                    i5 = i8;
                    jVar3 = objU2;
                    d0Var2 = d0Var;
                }
                androidx.compose.runtime.j.e(d0Var2, (Function1) jVar3, i0Var);
                Object[] objArr2 = {d0Var2, Integer.valueOf(i2), listBuilder, jVarP};
                int i9 = i7 & 14;
                int i10 = i5;
                boolean zG = (i9 == 4) | (i10 == 256) | i0Var.g(jVarP) | i0Var.i(listBuilder) | i0Var.i(bVar) | i0Var.g(h1VarW);
                Object objU3 = i0Var.U();
                if (zG || objU3 == w0Var) {
                    objArr = objArr2;
                    i6 = i10;
                    h1Var = h1VarW;
                    primaryFiltersRendererKt$SyncHorizontalScrollState$3$1 = new PrimaryFiltersRendererKt$SyncHorizontalScrollState$3$1(i2, jVarP, listBuilder, d0Var2, bVar, h1Var, null);
                    i0Var.t0(primaryFiltersRendererKt$SyncHorizontalScrollState$3$1);
                } else {
                    objArr = objArr2;
                    h1Var = h1VarW;
                    i6 = i10;
                    primaryFiltersRendererKt$SyncHorizontalScrollState$3$1 = objU3;
                }
                androidx.compose.runtime.j.j(objArr, (Function2) primaryFiltersRendererKt$SyncHorizontalScrollState$3$1, i0Var);
                Integer numValueOf = Integer.valueOf(i2);
                boolean zG2 = (i9 == 4) | (i6 == 256) | i0Var.g(h1VarW3) | i0Var.i(bVar) | i0Var.g(h1VarW2) | i0Var.g(h1Var);
                Object objU4 = i0Var.U();
                if (zG2 || objU4 == w0Var) {
                    PrimaryFiltersRendererKt$SyncHorizontalScrollState$4$1 primaryFiltersRendererKt$SyncHorizontalScrollState$4$1 = new PrimaryFiltersRendererKt$SyncHorizontalScrollState$4$1(i2, d0Var, h1VarW3, bVar, h1VarW2, h1Var, null);
                    d0Var3 = d0Var;
                    i0Var.t0(primaryFiltersRendererKt$SyncHorizontalScrollState$4$1);
                    objU4 = primaryFiltersRendererKt$SyncHorizontalScrollState$4$1;
                } else {
                    d0Var3 = d0Var;
                }
                androidx.compose.runtime.j.i(d0Var3, numValueOf, (Function2) objU4, i0Var);
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i11 = 1;
                function3 = new Function2() { // from class: in.swiggy.android.widget.primary.filters.compose.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i12 = i11;
                        int i13 = i3;
                        switch (i12) {
                            case 0:
                                ((Integer) obj2).getClass();
                                l.l(i2, listBuilder, d0Var3, jVar, z, function1, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i13 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                l.l(i2, listBuilder, d0Var3, jVar, z, function1, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i13 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function3;
        }
        jVar2 = jVar;
        function2 = function1;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i12 = 0;
            final in.swiggy.android.widget.primary.filters.compose.kit.j jVar4 = jVar2;
            final Function1 function4 = function2;
            function3 = new Function2() { // from class: in.swiggy.android.widget.primary.filters.compose.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i13 = i12;
                    int i14 = i3;
                    switch (i13) {
                        case 0:
                            ((Integer) obj2).getClass();
                            l.l(i2, listBuilder, d0Var3, jVar4, z, function4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i14 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            l.l(i2, listBuilder, d0Var3, jVar4, z, function4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i14 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function3;
        }
    }

    public static final void m(in.swiggy.android.widget.primary.filters.compose.kit.b bVar, Function0 function0, float f2, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z2;
        in.swiggy.android.widget.primary.filters.compose.kit.b bVar2;
        q qVarF;
        boolean z3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(211845886);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(f2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            float f3 = bVar.f76367m;
            float f4 = bVar.n;
            float f5 = bVar.o;
            boolean z4 = bVar.f76361g;
            float f6 = f3 * 0.79f * f2;
            float f7 = 0.79f * f4 * f2;
            float f8 = 12.0f * f2;
            n nVar = n.b;
            if (z4) {
                i0Var.j0(1794223410);
                i0Var.j0(468356887);
                z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                w wVar = (w) i0Var.k(z2Var);
                i0Var.s(false);
                q qVarD = p.d(nVar, wVar.r0(), androidx.compose.foundation.shape.g.b(f8));
                i0Var.j0(468356887);
                w wVar2 = (w) i0Var.k(z2Var);
                i0Var.s(false);
                qVarF = p.f(qVarD, 1.0f, wVar2.I(), androidx.compose.foundation.shape.g.b(f8));
                i0Var.s(false);
            } else {
                i0Var.j0(1794431916);
                i0Var.s(false);
                qVarF = nVar;
            }
            float f9 = f5 * f2;
            q qVarC = in.swiggy.android.widget.compose.kit.e.c(androidx.compose.foundation.layout.k.o(n2.u(f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar).then(qVarF), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f * f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), function0);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            int i4 = i3;
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.g(n2.s(nVar, f9), f4 * f2), "circle_bg");
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarJ);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            int i5 = i4 >> 3;
            bVar2 = bVar;
            z2 = z;
            d(bVar2, n2.g(n2.s(nVar, f6), f7), z2, i0Var, (i4 & 14) | (i5 & 896));
            in.swiggy.android.widget.primary.filters.compose.kit.d dVar = bVar2.v;
            if (dVar == null) {
                i0Var.j0(-487342480);
                z3 = false;
            } else {
                z3 = false;
                i0Var.j0(-487342479);
                e(dVar, f2, androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), i0Var, i5 & 112);
            }
            i0Var.s(z3);
            i0Var.s(true);
            boolean z5 = z3;
            f(bVar2.b, TextStyleV2.OVERLINE_NEUTRAL_BLACK, z4 ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_MED_EMPHASIS, bVar2.o, 1, bVar2.q, f2, androidx.compose.foundation.layout.k.m(6.0f * f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), i0Var, ((i4 << 12) & 3670016) | 24624, 0);
            if (z4) {
                i0Var.j0(-1690016887);
                float f10 = 1.0f * f2;
                q qVarG = n2.g(in.swiggy.android.widget.compose.kit.e.j(n2.s(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f10, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), f5 * 0.6f * f2), "m_n_rectangle_spec_id"), 2.0f * f2);
                i0Var.j0(468356887);
                w wVar3 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(z5);
                r.a(p.d(qVarG, wVar3.I(), androidx.compose.foundation.shape.g.b(f10)), i0Var, z5 ? 1 : 0);
            } else {
                i0Var.j0(-1716869490);
            }
            i0Var.s(z5);
            i0Var.s(true);
        } else {
            z2 = z;
            bVar2 = bVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(bVar2, function0, f2, z2, i2, 1);
        }
    }

    public static final Object n(d0 d0Var, v vVar, kotlin.coroutines.d dVar) {
        androidx.compose.foundation.lazy.u uVarI = d0Var.i();
        float f2 = ((vVar.p / 2.0f) + vVar.o) - ((uVarI.f4271l + uVarI.f4272m) / 2.0f);
        Object objD = androidx.compose.foundation.gestures.d0.d(d0Var, f2, androidx.compose.animation.core.c.i(kotlin.ranges.r.d((int) (Math.abs(f2) * 3.0f), 500, 1000), 0, b, 2), (ContinuationImpl) dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public static final in.swiggy.android.widget.primary.filters.compose.kit.j o(d0 d0Var, List list) {
        int iA = d0Var.f3759e.a();
        int i2 = a0.i(list);
        if (i2 < 0) {
            i2 = 0;
        }
        int iD = kotlin.ranges.r.d(iA, 0, i2);
        int iB = d0Var.f3759e.b();
        return new in.swiggy.android.widget.primary.filters.compose.kit.j(iB >= 0 ? iB : 0, iD, (String) CollectionsKt.W(iD, list), !d0Var.d());
    }

    public static final in.swiggy.android.widget.primary.filters.compose.kit.j p(in.swiggy.android.widget.primary.filters.compose.kit.j jVar, ListBuilder listBuilder) {
        listBuilder.getClass();
        int iQ = q(jVar, listBuilder);
        int i2 = jVar.f76383a;
        if (i2 < 0) {
            i2 = 0;
        }
        return new in.swiggy.android.widget.primary.filters.compose.kit.j(i2, iQ, (String) CollectionsKt.W(iQ, listBuilder), jVar.f76385d);
    }

    public static final int q(in.swiggy.android.widget.primary.filters.compose.kit.j jVar, List list) {
        list.getClass();
        if (list.isEmpty()) {
            return 0;
        }
        String str = jVar.f76384c;
        Integer num = null;
        if (str != null) {
            int iIndexOf = list.indexOf(str);
            Integer numValueOf = Integer.valueOf(iIndexOf);
            if (iIndexOf >= 0) {
                num = numValueOf;
            }
        }
        return kotlin.ranges.r.d(num != null ? num.intValue() : jVar.b, 0, list.size() - 1);
    }
}
