package in.swiggy.android.widget.restaurant.card.compose;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil.request.CachePolicy;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class t1 implements in.swiggy.android.widget.compose.kit.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77100a;

    public /* synthetic */ t1(int i2) {
        this.f77100a = i2;
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(final c2 c2Var, final in.swiggy.android.widget.compose.kit.k0 k0Var, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        int i4;
        y1 y1VarW;
        Function2 function2;
        int i5 = this.f77100a;
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        switch (i5) {
            case 0:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                i0Var2.l0(1400308544);
                if ((i2 & 6) == 0) {
                    i3 = i2 | (i0Var2.g(c2Var) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 384) == 0) {
                    i3 |= i0Var2.g(yVar) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i3 |= i0Var2.g(this) ? Barcode.FORMAT_PDF417 : 1024;
                }
                if (i0Var2.Z(i3 & 1, (i3 & 1155) != 1154)) {
                    x1 x1Var = (x1) c2Var;
                    _COROUTINE.a aVar = x1Var.H;
                    String str = x1Var.f77143c;
                    String str2 = x1Var.f77145e;
                    boolean z = aVar instanceof u1;
                    boolean z2 = x1Var.f77146f || (aVar instanceof v1);
                    boolean z3 = z || z2;
                    String str3 = x1Var.t;
                    boolean z4 = (str3 == null || StringsKt.T(str3) || z3) ? false : true;
                    boolean z5 = (str2 == null || StringsKt.T(str2) || !z4) ? false : true;
                    boolean z6 = (str2 == null || StringsKt.T(str2) || !x1Var.z) ? false : true;
                    int i6 = i3 & 896;
                    boolean zG = (i6 == 256) | i0Var2.g(str);
                    Object objU = i0Var2.U();
                    if (zG || objU == w0Var) {
                        objU = new i1(yVar, x1Var, 0);
                        i0Var2.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    Object objU2 = i0Var2.U();
                    if (objU2 == w0Var) {
                        objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
                    int i7 = i3;
                    boolean z7 = z3;
                    boolean z8 = z6;
                    y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var2).getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, new androidx.compose.animation.core.s(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f), 2), "restaurant-list-card-press", null, i0Var2, 3120, 20);
                    i0Var = i0Var2;
                    Object[] objArr = {str, Boolean.valueOf(x1Var.P), Boolean.valueOf(z5), Boolean.valueOf(z8)};
                    boolean zH = ((i7 & 14) == 4) | (i6 == 256) | i0Var.h(z5) | i0Var.h(z8);
                    Object objU3 = i0Var.U();
                    if (zH || objU3 == w0Var) {
                        RestaurantListCardRenderer$Render$1$1 restaurantListCardRenderer$Render$1$1 = new RestaurantListCardRenderer$Render$1$1(x1Var, yVar, z5, z8, null);
                        i0Var.t0(restaurantListCardRenderer$Render$1$1);
                        objU3 = restaurantListCardRenderer$Render$1$1;
                    }
                    androidx.compose.runtime.j.j(objArr, (Function2) objU3, i0Var);
                    com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(582422891, new l1(this, x1Var, z2, lVar, function0, y2VarB, yVar, z7, z4, 0), i0Var), i0Var, 54);
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                }
                y1 y1VarW2 = i0Var.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 16, this, c2Var, k0Var, yVar);
                    return;
                }
                return;
            default:
                com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
                i0Var3.l0(-1292928);
                if ((i2 & 6) == 0) {
                    i4 = (i0Var3.g(c2Var) ? 4 : 2) | i2;
                } else {
                    i4 = i2;
                }
                if ((i2 & 384) == 0) {
                    i4 |= i0Var3.g(yVar) ? 256 : 128;
                }
                if (i0Var3.Z(i4 & 1, (i4 & 131) != 130)) {
                    m mVar2 = c2Var instanceof m ? (m) c2Var : null;
                    if (mVar2 == null) {
                        y1VarW = i0Var3.w();
                        if (y1VarW == null) {
                            return;
                        }
                        final int i8 = 0;
                        function2 = new Function2(this) { // from class: in.swiggy.android.widget.restaurant.card.compose.i
                            public final /* synthetic */ t1 b;

                            {
                                this.b = this;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                int i9 = i8;
                                int i10 = i2;
                                switch (i9) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i10 | 1));
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i10 | 1));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    } else {
                        HiddenRestaurantCardState hiddenRestaurantCardState = mVar2.f77004g;
                        androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
                        androidx.compose.ui.q qVarB = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.ui.draw.n.e(androidx.compose.foundation.layout.k.l(in.swiggy.android.widget.compose.kit.e.j(qVarB, "fl_super_hide_resto_layout"), 16.0f, 12.0f), 8.0f, fVarB, false, 0L, 0L, 28), fVarB);
                        i0Var3.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var3.s(false);
                        androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(qVarA, wVar.Q1(), androidx.compose.ui.graphics.i0.b), 0.5f, androidx.compose.ui.graphics.i0.b(637666828), fVarB);
                        if (hiddenRestaurantCardState == HiddenRestaurantCardState.Hidden) {
                            i0Var3.j0(137747019);
                            boolean zG2 = i0Var3.g(mVar2);
                            Object objU4 = i0Var3.U();
                            if (zG2 || objU4 == w0Var) {
                                objU4 = new in.swiggy.android.widget.menu.header.compose.a0(mVar2, 5);
                                i0Var3.t0(objU4);
                            }
                            qVarB = androidx.compose.ui.semantics.r.b(qVarB, false, (Function1) objU4);
                            i0Var3.s(false);
                        } else {
                            i0Var3.j0(137869066);
                            i0Var3.s(false);
                        }
                        androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(qVarF.then(qVarB), 16.0f);
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
                        int iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarK);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var3.n0();
                        if (i0Var3.S) {
                            i0Var3.l(function1);
                        } else {
                            i0Var3.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                        int i9 = j.f76964a[hiddenRestaurantCardState.ordinal()];
                        if (i9 == 1) {
                            i0Var3.j0(-417708241);
                            y0.c(mVar2, yVar, i0Var3, (i4 >> 3) & 112);
                            i0Var3.s(false);
                        } else {
                            if (i9 != 2) {
                                throw defpackage.w.y(-417710359, i0Var3, false);
                            }
                            i0Var3.j0(-417705041);
                            y0.b(mVar2, yVar, i0Var3, (i4 >> 3) & 112);
                            i0Var3.s(false);
                        }
                        i0Var3.s(true);
                    }
                    y1VarW.f6839d = function2;
                    return;
                }
                i0Var3.c0();
                y1VarW = i0Var3.w();
                if (y1VarW != null) {
                    final int i10 = 1;
                    function2 = new Function2(this) { // from class: in.swiggy.android.widget.restaurant.card.compose.i
                        public final /* synthetic */ t1 b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i11 = i10;
                            int i12 = i2;
                            switch (i11) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i12 | 1));
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    this.b.a(c2Var, k0Var, yVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i12 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW.f6839d = function2;
                    return;
                }
                return;
        }
    }

    public void b(x1 x1Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.n nVar;
        int i3;
        boolean z;
        t1 t1Var = this;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(389228123);
        int i4 = (i2 & 6) == 0 ? (i0Var2.g(x1Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.g(t1Var) ? 32 : 16;
        }
        int i5 = i4;
        boolean z2 = true;
        boolean z3 = false;
        if (!i0Var2.Z(i5 & 1, (i5 & 19) != 18)) {
            i0Var2.c0();
            i0Var = i0Var2;
        } else {
            if (x1Var.K.isEmpty()) {
                y1 y1VarW = i0Var2.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new k1(t1Var, x1Var, i2, 2);
                    return;
                }
                return;
            }
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar2, "list_item_badge_slot_above_title");
            int i6 = 1043118094;
            i0Var2.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var2.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 7);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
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
            i0Var2.j0(-2145593360);
            t1 t1Var2 = t1Var;
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            for (a aVar : CollectionsKt.w0(x1Var.K, 2)) {
                String str = aVar.f76815a;
                String str2 = null;
                if (str == null || StringsKt.T(str)) {
                    str = null;
                }
                if (str == null) {
                    i0Var3.j0(-1902238489);
                } else {
                    i0Var3.j0(-1902238488);
                    t1Var2.c(str, i0Var3, i5 & 112);
                }
                i0Var3.s(z3);
                String str3 = aVar.b;
                if (str3 != null && !StringsKt.T(str3)) {
                    str2 = str3;
                }
                if (str2 == null) {
                    i0Var3.j0(-1902084853);
                    i0Var3.s(z3);
                    i3 = i6;
                    z = z3;
                    nVar = nVar2;
                } else {
                    i0Var3.j0(-1902084852);
                    String str4 = aVar.f76815a;
                    if (str4 == null || StringsKt.T(str4)) {
                        i0Var3.j0(-832279965);
                    } else {
                        i0Var3.j0(-803809100);
                        i0Var3.j0(i6);
                        in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var3.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                        i0Var3.s(z3);
                        d0Var2.getClass();
                        androidx.compose.foundation.layout.n1.a(i0Var3, n2.s(nVar2, 2.0f));
                    }
                    i0Var3.s(z3);
                    androidx.compose.runtime.i0 i0Var4 = i0Var3;
                    nVar = nVar2;
                    i3 = i6;
                    z = z3;
                    com.facebook.internal.x.g(str2, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.COLOR_POSITIVE, null, 1, null, 2, false, null, false, null, null, null, i0Var4, 1597872, 0, 8104);
                    i0Var3 = i0Var4;
                    i0Var3.s(z);
                }
                z2 = true;
                z3 = z;
                nVar2 = nVar;
                i6 = i3;
                t1Var2 = this;
                i0Var3 = i0Var3;
            }
            i0Var3.s(z3);
            i0Var3.s(true);
            i0Var = i0Var3;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new k1(this, x1Var, i2, 3);
        }
    }

    public void c(String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        int i4;
        int i5;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-2113388860);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            int iS = ((androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h)).S(18.0f);
            int i6 = i3 & 14;
            boolean zE = (i6 == 4) | i0Var2.e(iS);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zE || objU == w0Var2) {
                i5 = i6;
                w0Var = w0Var2;
                objU = in.swiggy.android.widget.compose.kit.r.a(0, iS, 248, null, str, false, false, false, false);
                i0Var2.t0(objU);
            } else {
                i5 = i6;
                w0Var = w0Var2;
            }
            String str2 = (String) objU;
            boolean z = i5 == 4;
            Object objU2 = i0Var2.U();
            if (z || objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU2;
            coil.request.i iVar = new coil.request.i((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b));
            iVar.f13340c = str2;
            in.swiggy.android.utils.toolargetool.d.V(iVar, ImageBucket.PASSIVE);
            iVar.c(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
            iVar.n = Boolean.TRUE;
            CachePolicy cachePolicy = CachePolicy.ENABLED;
            iVar.q = cachePolicy;
            iVar.p = cachePolicy;
            coil.request.k kVarB = iVar.b();
            androidx.compose.ui.q qVarA = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(qVarA, 18.0f);
            if (((Number) h1Var.getValue()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                qVarA = androidx.compose.foundation.layout.c.a(((Number) h1Var.getValue()).floatValue(), qVarA, true);
            }
            androidx.compose.ui.q qVarThen = qVarG.then(qVarA);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
            boolean zG = i0Var2.g(h1Var);
            Object objU3 = i0Var2.U();
            if (zG || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(9, h1Var);
                i0Var2.t0(objU3);
            }
            i0Var = i0Var2;
            i4 = 2;
            coil.compose.l.b(kVarB, null, qVarThen, null, null, null, (Function1) objU3, null, gVar, androidx.compose.ui.layout.o.f7680c, null, i0Var, 805306416, 6, 14712);
        } else {
            i0Var = i0Var2;
            i4 = 2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p1(this, str, i2, i4);
        }
    }

    public void d(String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1986887211);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), androidx.compose.foundation.shape.g.d(24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 6)), com.moengage.pushbase.a.A(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294767343L))), new Pair(Float.valueOf(1.0f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294967295L)))}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), 6.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_one_blck_badge, i0Var, 0), null, n2.g(nVar, 20.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 4.0f));
            i0Var = i0Var;
            com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.COLOR_PRIMARY_ONE_BLCK, new androidx.compose.foundation.layout.r1(1.0f, true), 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597872, 0, 8096);
            i4 = 1;
            i0Var.s(true);
        } else {
            i4 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p1(this, str, i2, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [in.swiggy.android.widget.restaurant.card.compose.t1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v1, types: [in.swiggy.android.widget.restaurant.card.compose.t1] */
    /* JADX WARN: Type inference failed for: r0v10, types: [in.swiggy.android.widget.restaurant.card.compose.t1] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [in.swiggy.android.widget.restaurant.card.compose.t1] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    public void e(x1 x1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        ?? r0;
        y1 y1VarW;
        k1 k1Var;
        ?? r1;
        ?? r2;
        ?? r3 = this;
        ?? r5 = (androidx.compose.runtime.i0) mVar;
        r5.l0(904683763);
        if ((i2 & 6) == 0) {
            i3 = (r5.g(x1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= r5.g(r3) ? 32 : 16;
        }
        if (r5.Z(i3 & 1, (i3 & 19) != 18)) {
            k.a aVar = x1Var.x;
            if (aVar == null) {
                y1VarW = r5.w();
                if (y1VarW == null) {
                    return;
                } else {
                    k1Var = new k1(r3, x1Var, i2, 0);
                }
            } else {
                r5.j0(1043118094);
                z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) r5.k(z2Var);
                r5.s(false);
                d0Var.getClass();
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, r5, 0);
                int iHashCode = Long.hashCode(r5.T);
                androidx.compose.runtime.internal.k kVarM = r5.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(r5, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                r5.n0();
                if (r5.S) {
                    r5.l(function0);
                } else {
                    r5.w0();
                }
                androidx.compose.runtime.j.r(r5, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(r5, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(r5, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(r5, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(r5, qVarD, androidx.compose.ui.node.f.f7794d);
                r5.j0(1043118094);
                androidx.compose.foundation.layout.n1.a(r5, com.swiggy.gandalf.widgets.v2.h.k(r5, false, (in.swiggy.android.dls.compose.theme.d0) r5.k(z2Var), nVar, 8.0f));
                if (aVar instanceof u) {
                    r5.j0(-697165972);
                    r3.l(((u) aVar).f77101d, r5, i3 & 112);
                    r5.s(false);
                    r2 = r3;
                } else {
                    if (!(aVar instanceof v)) {
                        throw defpackage.w.y(-697166520, r5, false);
                    }
                    r5.j0(-137168468);
                    boolean z = ((Configuration) r5.k(AndroidCompositionLocals_androidKt.f7932a)).smallestScreenWidthDp > 380;
                    v vVar = (v) aVar;
                    int i5 = s1.f77098a[vVar.f77120g.ordinal()];
                    if (i5 == 1) {
                        r5.j0(-697151220);
                        r3.d(vVar.f77117d, r5, i3 & 112);
                        r5.s(false);
                        r1 = r3;
                    } else if (i5 == 2) {
                        r5.j0(-697148255);
                        ?? r4 = this;
                        r4.p(vVar, in.swiggy.android.dls.i.ic_now_on_one_background_light, in.swiggy.dls.componentkit.f.dls_ck_now_on_one, z, r5, 57344 & (i3 << 9));
                        r5.s(false);
                        r1 = r4;
                    } else if (i5 == 3) {
                        r5.j0(-697136723);
                        ?? r6 = this;
                        r6.p(vVar, in.swiggy.android.dls.i.ic_now_on_one_background_light, in.swiggy.dls.componentkit.f.dls_ck_one_lite_vertical_logo, z, r5, 57344 & (i3 << 9));
                        r5.s(false);
                        r1 = r6;
                    } else {
                        if (i5 != 4 && i5 != 5) {
                            throw defpackage.w.y(-697152106, r5, false);
                        }
                        r5.j0(-697122430);
                        r3.p(vVar, in.swiggy.android.dls.i.ic_one_label_background_light, in.swiggy.dls.componentkit.f.dls_ck_one_benefits, z, r5, 57344 & (i3 << 9));
                        r5.s(false);
                        r1 = this;
                    }
                    r5.s(false);
                    r2 = r1;
                }
                i4 = 1;
                r5.s(true);
                r0 = r2;
            }
            y1VarW.f6839d = k1Var;
        }
        i4 = 1;
        r5.c0();
        r0 = r3;
        y1VarW = r5.w();
        if (y1VarW != null) {
            k1Var = new k1(r0, x1Var, i2, i4);
            y1VarW.f6839d = k1Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0117  */
    /* JADX WARN: Code duplicated, block: B:101:0x0119  */
    /* JADX WARN: Code duplicated, block: B:103:0x011c  */
    /* JADX WARN: Code duplicated, block: B:104:0x011f  */
    /* JADX WARN: Code duplicated, block: B:107:0x012f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0136  */
    /* JADX WARN: Code duplicated, block: B:111:0x0138  */
    /* JADX WARN: Code duplicated, block: B:114:0x013e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:118:0x0152  */
    /* JADX WARN: Code duplicated, block: B:119:0x0154  */
    /* JADX WARN: Code duplicated, block: B:122:0x015c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0165  */
    /* JADX WARN: Code duplicated, block: B:129:0x017f  */
    /* JADX WARN: Code duplicated, block: B:130:0x018b  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:135:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0107  */
    /* JADX WARN: Code duplicated, block: B:94:0x010a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0110  */
    /* JADX WARN: Code duplicated, block: B:98:0x0113  */
    /* JADX WARN: Failed to calculate best type for var: r0v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v0 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v1 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v2 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v2 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v3 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v3 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v4 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r24v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r24v4 ??, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v1 androidx.compose.runtime.i0, new type: androidx.compose.runtime.i0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    public void f(final String str, final float f2, final float f3, final androidx.compose.ui.layout.p pVar, final androidx.compose.ui.q qVar, androidx.compose.ui.graphics.b0 b0Var, boolean z, Integer num, ImageBucket imageBucket, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.layout.p pVar2;
        androidx.compose.ui.q qVar2;
        androidx.compose.ui.graphics.b0 b0Var2;
        int i5;
        boolean z2;
        int i6;
        int i7;
        Integer num2;
        int i8;
        int i9;
        int iOrdinal;
        int i10;
        boolean z3;
        final ImageBucket imageBucket2;
        final androidx.compose.ui.graphics.b0 b0Var3;
        final Integer num3;
        final boolean z4;
        androidx.compose.runtime.i0 i0Var;
        y1 y1VarW;
        androidx.compose.ui.graphics.b0 b0Var4;
        boolean z5;
        Integer num4;
        ImageBucket imageBucket3;
        int iS;
        int iS2;
        int i11;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objU;
        androidx.compose.ui.graphics.painter.c cVar;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1148617467);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var2.d(f3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            pVar2 = pVar;
            i4 |= i0Var2.g(pVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            pVar2 = pVar;
        }
        if ((i2 & 24576) == 0) {
            qVar2 = qVar;
            i4 |= i0Var2.g(qVar2) ? 16384 : 8192;
        } else {
            qVar2 = qVar;
        }
        int i12 = i3 & 32;
        if (i12 == 0) {
            if ((196608 & i2) == 0) {
                b0Var2 = b0Var;
                i4 |= i0Var2.g(b0Var2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
            }
            i5 = i3 & 64;
            if (i5 != 0) {
                if ((1572864 & i2) == 0) {
                    z2 = z;
                    if (i0Var2.h(z2)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 128;
                if (i7 != 0) {
                    i4 |= 12582912;
                    num2 = num;
                } else {
                    num2 = num;
                    if ((i2 & 12582912) == 0) {
                        if (i0Var2.g(num2)) {
                            i8 = 8388608;
                        } else {
                            i8 = 4194304;
                        }
                        i4 |= i8;
                    }
                }
                i9 = i3 & 256;
                if (i9 != 0) {
                    i4 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (imageBucket == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = imageBucket.ordinal();
                    }
                    if (i0Var2.e(iOrdinal)) {
                        i10 = 67108864;
                    } else {
                        i10 = 33554432;
                    }
                    i4 |= i10;
                }
                if ((38347923 & i4) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (i0Var2.Z(i4 & 1, z3)) {
                    if (i12 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    if (i5 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i7 != 0) {
                        num4 = null;
                    } else {
                        num4 = num2;
                    }
                    if (i9 != 0) {
                        imageBucket3 = ImageBucket.MODERATE_HIGH;
                    } else {
                        imageBucket3 = imageBucket;
                    }
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
                    iS = dVar.S(f2);
                    if (iS < 0) {
                        iS = 0;
                    }
                    iS2 = dVar.S(f3);
                    if (iS2 < 0) {
                        i11 = 0;
                    } else {
                        i11 = iS2;
                    }
                    if ((i4 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zE = z6 | i0Var2.e(iS) | i0Var2.e(i11);
                    if ((3670016 & i4) == 1048576) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = zE | z7;
                    objU = i0Var2.U();
                    if (z8 || objU == androidx.compose.runtime.l.f6605a) {
                        objU = in.swiggy.android.widget.compose.kit.r.a(iS, i11, 232, null, str, z5, false, false, false);
                        i0Var2.t0(objU);
                    }
                    String str2 = (String) objU;
                    if (num4 == null) {
                        i0Var2.j0(459401835);
                        i0Var2.s(false);
                        cVar = null;
                    } else {
                        i0Var2.j0(459401836);
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, r15);
                        i0Var2.s(r15);
                        cVar = cVarA0;
                    }
                    coil.request.i iVar = new coil.request.i((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b));
                    iVar.f13340c = str2;
                    in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket3);
                    iVar.c(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
                    iVar.n = Boolean.TRUE;
                    CachePolicy cachePolicy = CachePolicy.ENABLED;
                    iVar.q = cachePolicy;
                    iVar.p = cachePolicy;
                    androidx.compose.runtime.i0 i0Var3 = i0Var2;
                    coil.compose.l.b(iVar.b(), null, qVar2, cVar, cVar, null, null, null, null, pVar2, b0Var4, i0Var3, ((i4 >> 6) & 896) | 36912, (i4 >> 9) & 910, 11232);
                    ImageBucket imageBucket4 = imageBucket3;
                    num3 = num4;
                    z4 = z5;
                    imageBucket2 = imageBucket4;
                    b0Var3 = b0Var4;
                    i0Var = i0Var3;
                } else {
                    androidx.compose.runtime.i0 i0Var4 = i0Var2;
                    i0Var4.c0();
                    imageBucket2 = imageBucket;
                    b0Var3 = b0Var2;
                    num3 = num2;
                    z4 = z2;
                    i0Var = i0Var4;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.m1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            this.f77019a.f(str, f2, f3, pVar, qVar, b0Var3, z4, num3, imageBucket2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            z2 = z;
            i7 = i3 & 128;
            if (i7 != 0) {
                i4 |= 12582912;
                num2 = num;
            } else {
                num2 = num;
                if ((i2 & 12582912) == 0) {
                    if (i0Var2.g(num2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 256;
            if (i9 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (imageBucket == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = imageBucket.ordinal();
                }
                if (i0Var2.e(iOrdinal)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i4 |= i10;
            }
            if ((38347923 & i4) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i4 & 1, z3)) {
                if (i12 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i7 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i9 != 0) {
                    imageBucket3 = ImageBucket.MODERATE_HIGH;
                } else {
                    imageBucket3 = imageBucket;
                }
                androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
                iS = dVar2.S(f2);
                if (iS < 0) {
                    iS = 0;
                }
                iS2 = dVar2.S(f3);
                if (iS2 < 0) {
                    i11 = 0;
                } else {
                    i11 = iS2;
                }
                if ((i4 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zE2 = z6 | i0Var2.e(iS) | i0Var2.e(i11);
                if ((3670016 & i4) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zE2 | z7;
                objU = i0Var2.U();
                if (z8) {
                    objU = in.swiggy.android.widget.compose.kit.r.a(iS, i11, 232, null, str, z5, false, false, false);
                    i0Var2.t0(objU);
                } else {
                    objU = in.swiggy.android.widget.compose.kit.r.a(iS, i11, 232, null, str, z5, false, false, false);
                    i0Var2.t0(objU);
                }
                String str3 = (String) objU;
                if (num4 == null) {
                    i0Var2.j0(459401835);
                    i0Var2.s(false);
                    cVar = null;
                } else {
                    i0Var2.j0(459401836);
                    androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, r15);
                    i0Var2.s(r15);
                    cVar = cVarA1;
                }
                coil.request.i iVar2 = new coil.request.i((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b));
                iVar2.f13340c = str3;
                in.swiggy.android.utils.toolargetool.d.V(iVar2, imageBucket3);
                iVar2.c(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
                iVar2.n = Boolean.TRUE;
                CachePolicy cachePolicy2 = CachePolicy.ENABLED;
                iVar2.q = cachePolicy2;
                iVar2.p = cachePolicy2;
                androidx.compose.runtime.i0 i0Var5 = i0Var2;
                coil.compose.l.b(iVar2.b(), null, qVar2, cVar, cVar, null, null, null, null, pVar2, b0Var4, i0Var5, ((i4 >> 6) & 896) | 36912, (i4 >> 9) & 910, 11232);
                ImageBucket imageBucket5 = imageBucket3;
                num3 = num4;
                z4 = z5;
                imageBucket2 = imageBucket5;
                b0Var3 = b0Var4;
                i0Var = i0Var5;
            } else {
                androidx.compose.runtime.i0 i0Var6 = i0Var2;
                i0Var6.c0();
                imageBucket2 = imageBucket;
                b0Var3 = b0Var2;
                num3 = num2;
                z4 = z2;
                i0Var = i0Var6;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.m1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.f77019a.f(str, f2, f3, pVar, qVar, b0Var3, z4, num3, imageBucket2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 196608;
        b0Var2 = b0Var;
        i5 = i3 & 64;
        if (i5 != 0) {
            if ((1572864 & i2) == 0) {
                z2 = z;
                if (i0Var2.h(z2)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                i4 |= 12582912;
                num2 = num;
            } else {
                num2 = num;
                if ((i2 & 12582912) == 0) {
                    if (i0Var2.g(num2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 256;
            if (i9 != 0) {
                i4 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (imageBucket == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = imageBucket.ordinal();
                }
                if (i0Var2.e(iOrdinal)) {
                    i10 = 67108864;
                } else {
                    i10 = 33554432;
                }
                i4 |= i10;
            }
            if ((38347923 & i4) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (i0Var2.Z(i4 & 1, z3)) {
                if (i12 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                if (i5 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i7 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (i9 != 0) {
                    imageBucket3 = ImageBucket.MODERATE_HIGH;
                } else {
                    imageBucket3 = imageBucket;
                }
                androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
                iS = dVar3.S(f2);
                if (iS < 0) {
                    iS = 0;
                }
                iS2 = dVar3.S(f3);
                if (iS2 < 0) {
                    i11 = 0;
                } else {
                    i11 = iS2;
                }
                if ((i4 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zE3 = z6 | i0Var2.e(iS) | i0Var2.e(i11);
                if ((3670016 & i4) == 1048576) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zE3 | z7;
                objU = i0Var2.U();
                if (z8) {
                    objU = in.swiggy.android.widget.compose.kit.r.a(iS, i11, 232, null, str, z5, false, false, false);
                    i0Var2.t0(objU);
                } else {
                    objU = in.swiggy.android.widget.compose.kit.r.a(iS, i11, 232, null, str, z5, false, false, false);
                    i0Var2.t0(objU);
                }
                String str4 = (String) objU;
                if (num4 == null) {
                    i0Var2.j0(459401835);
                    i0Var2.s(false);
                    cVar = null;
                } else {
                    i0Var2.j0(459401836);
                    androidx.compose.ui.graphics.painter.c cVarA2 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, r15);
                    i0Var2.s(r15);
                    cVar = cVarA2;
                }
                coil.request.i iVar3 = new coil.request.i((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b));
                iVar3.f13340c = str4;
                in.swiggy.android.utils.toolargetool.d.V(iVar3, imageBucket3);
                iVar3.c(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
                iVar3.n = Boolean.TRUE;
                CachePolicy cachePolicy3 = CachePolicy.ENABLED;
                iVar3.q = cachePolicy3;
                iVar3.p = cachePolicy3;
                androidx.compose.runtime.i0 i0Var7 = i0Var2;
                coil.compose.l.b(iVar3.b(), null, qVar2, cVar, cVar, null, null, null, null, pVar2, b0Var4, i0Var7, ((i4 >> 6) & 896) | 36912, (i4 >> 9) & 910, 11232);
                ImageBucket imageBucket6 = imageBucket3;
                num3 = num4;
                z4 = z5;
                imageBucket2 = imageBucket6;
                b0Var3 = b0Var4;
                i0Var = i0Var7;
            } else {
                androidx.compose.runtime.i0 i0Var8 = i0Var2;
                i0Var8.c0();
                imageBucket2 = imageBucket;
                b0Var3 = b0Var2;
                num3 = num2;
                z4 = z2;
                i0Var = i0Var8;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.m1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.f77019a.f(str, f2, f3, pVar, qVar, b0Var3, z4, num3, imageBucket2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 1572864;
        z2 = z;
        i7 = i3 & 128;
        if (i7 != 0) {
            i4 |= 12582912;
            num2 = num;
        } else {
            num2 = num;
            if ((i2 & 12582912) == 0) {
                if (i0Var2.g(num2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
        }
        i9 = i3 & 256;
        if (i9 != 0) {
            i4 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (imageBucket == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = imageBucket.ordinal();
            }
            if (i0Var2.e(iOrdinal)) {
                i10 = 67108864;
            } else {
                i10 = 33554432;
            }
            i4 |= i10;
        }
        if ((38347923 & i4) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i0Var2.Z(i4 & 1, z3)) {
            if (i12 != 0) {
                b0Var4 = null;
            } else {
                b0Var4 = b0Var2;
            }
            if (i5 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i7 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            if (i9 != 0) {
                imageBucket3 = ImageBucket.MODERATE_HIGH;
            } else {
                imageBucket3 = imageBucket;
            }
            androidx.compose.ui.unit.d dVar4 = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
            iS = dVar4.S(f2);
            if (iS < 0) {
                iS = 0;
            }
            iS2 = dVar4.S(f3);
            if (iS2 < 0) {
                i11 = 0;
            } else {
                i11 = iS2;
            }
            if ((i4 & 14) == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zE4 = z6 | i0Var2.e(iS) | i0Var2.e(i11);
            if ((3670016 & i4) == 1048576) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = zE4 | z7;
            objU = i0Var2.U();
            if (z8) {
                objU = in.swiggy.android.widget.compose.kit.r.a(iS, i11, 232, null, str, z5, false, false, false);
                i0Var2.t0(objU);
            } else {
                objU = in.swiggy.android.widget.compose.kit.r.a(iS, i11, 232, null, str, z5, false, false, false);
                i0Var2.t0(objU);
            }
            String str5 = (String) objU;
            if (num4 == null) {
                i0Var2.j0(459401835);
                i0Var2.s(false);
                cVar = null;
            } else {
                i0Var2.j0(459401836);
                androidx.compose.ui.graphics.painter.c cVarA3 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, r15);
                i0Var2.s(r15);
                cVar = cVarA3;
            }
            coil.request.i iVar4 = new coil.request.i((Context) i0Var2.k(AndroidCompositionLocals_androidKt.b));
            iVar4.f13340c = str5;
            in.swiggy.android.utils.toolargetool.d.V(iVar4, imageBucket3);
            iVar4.c(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
            iVar4.n = Boolean.TRUE;
            CachePolicy cachePolicy4 = CachePolicy.ENABLED;
            iVar4.q = cachePolicy4;
            iVar4.p = cachePolicy4;
            androidx.compose.runtime.i0 i0Var9 = i0Var2;
            coil.compose.l.b(iVar4.b(), null, qVar2, cVar, cVar, null, null, null, null, pVar2, b0Var4, i0Var9, ((i4 >> 6) & 896) | 36912, (i4 >> 9) & 910, 11232);
            ImageBucket imageBucket7 = imageBucket3;
            num3 = num4;
            z4 = z5;
            imageBucket2 = imageBucket7;
            b0Var3 = b0Var4;
            i0Var = i0Var9;
        } else {
            androidx.compose.runtime.i0 i0Var10 = i0Var2;
            i0Var10.c0();
            imageBucket2 = imageBucket;
            b0Var3 = b0Var2;
            num3 = num2;
            z4 = z2;
            i0Var = i0Var10;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.f77019a.f(str, f2, f3, pVar, qVar, b0Var3, z4, num3, imageBucket2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public void g(x1 x1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        x1 x1Var2;
        boolean z;
        androidx.compose.ui.n nVar;
        int i4;
        int i5;
        c cVar;
        String str;
        int i6;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1494606524);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(x1Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(this) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z2 = x1Var.f77146f || (x1Var.H instanceof v1);
            TextColor textColor = z2 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS;
            in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = x1Var.f77148h;
            boolean z3 = hVar instanceof c;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (z3) {
                i0Var.j0(103570093);
                c cVar2 = (c) hVar;
                if (StringsKt.T(cVar2.b)) {
                    z = false;
                    nVar = nVar2;
                    i4 = 1043118094;
                    i5 = 64832958;
                    i0Var.j0(64832958);
                    i0Var.s(false);
                } else {
                    i0Var.j0(103613865);
                    i0Var.j0(1043118094);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                    androidx.compose.foundation.layout.n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), nVar2, 4.0f));
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar2);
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
                    int i7 = i3;
                    String str2 = cVar2.f76821a;
                    if (z2 || str2 == null || StringsKt.T(str2)) {
                        cVar = cVar2;
                        nVar = nVar2;
                        str = "list_item_description_1";
                        z = false;
                        i6 = 1043118094;
                        i0Var.j0(-799035051);
                    } else {
                        i0Var.j0(-759933108);
                        cVar = cVar2;
                        str = "list_item_description_1";
                        z = false;
                        i6 = 1043118094;
                        f(str2, 20.0f, 20.0f, androidx.compose.ui.layout.o.b, n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar2, "list_item_badge_icon"), 20.0f), null, true, null, ImageBucket.PASSIVE, i0Var, ((i7 << 24) & 1879048192) | 102239664, 160);
                        i0Var.j0(1043118094);
                        in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
                        i0Var.s(false);
                        d0Var.getClass();
                        nVar = nVar2;
                        androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 4.0f));
                    }
                    i0Var.s(z);
                    i4 = i6;
                    com.facebook.internal.x.g(cVar.b, TextStyleV2.BODY2_NEUTRAL_REGULAR, textColor, in.swiggy.android.widget.compose.kit.e.j(nVar, str), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                    i0Var.s(true);
                    i0Var.s(z);
                    i5 = 64832958;
                }
                i0Var.s(z);
            } else {
                z = false;
                nVar = nVar2;
                i4 = 1043118094;
                i5 = 64832958;
                if (!(hVar instanceof b)) {
                    throw defpackage.w.y(-1797776392, i0Var, false);
                }
                i0Var.j0(105401480);
                String str3 = ((b) hVar).f76818a;
                if (StringsKt.T(str3)) {
                    i0Var.j0(64832958);
                } else {
                    i0Var.j0(105445252);
                    i0Var.j0(1043118094);
                    androidx.compose.foundation.layout.n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), nVar, 4.0f));
                    com.facebook.internal.x.g(str3, TextStyleV2.BODY2_NEUTRAL_REGULAR, textColor, in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_description_1"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
                }
                i0Var.s(false);
                i0Var.s(false);
            }
            x1Var2 = x1Var;
            String str4 = x1Var2.f77149i;
            if (str4 == null || StringsKt.T(str4)) {
                i0Var.j0(i5);
            } else {
                i0Var.j0(106059176);
                i0Var.j0(i4);
                androidx.compose.foundation.layout.n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, z, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), nVar, 2.0f));
                com.facebook.internal.x.g(str4, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_desc2_info_text_1"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597824, 0, 8096);
            }
            i0Var.s(z);
        } else {
            x1Var2 = x1Var;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k1(this, x1Var2, i2, 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:102:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:117:0x0360  */
    /* JADX WARN: Code duplicated, block: B:80:0x0242  */
    /* JADX WARN: Code duplicated, block: B:82:0x0268  */
    /* JADX WARN: Code duplicated, block: B:89:0x0291  */
    /* JADX WARN: Code duplicated, block: B:92:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:93:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:95:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:96:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:98:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:99:0x02af  */
    public void h(x1 x1Var, boolean z, boolean z2, boolean z3, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z4;
        boolean z5;
        float f2;
        _COROUTINE.a aVar;
        androidx.compose.ui.n nVar;
        boolean z6;
        boolean z7;
        String str;
        u1 u1Var;
        String str2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(277909621);
        int i3 = i2 | (i0Var.g(x1Var) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.h(z2) ? 256 : 128) | (i0Var.h(z3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.g(this) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (590995 & i3) != 590994)) {
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(qVar, "list_item_detail_container");
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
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
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a aVar2 = x1Var.y;
            List list = x1Var.K;
            _COROUTINE.a aVar3 = x1Var.H;
            boolean z8 = (aVar2 instanceof o) || !list.isEmpty();
            boolean z9 = aVar2 instanceof o;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (z9 || !list.isEmpty()) {
                i0Var.j0(903885701);
                androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(nVar2, "list_item_brand_header_container");
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarJ2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                if (z9) {
                    i0Var.j0(-260674119);
                    n(x1Var, i0Var, (i3 & 14) | ((i3 >> 15) & 112));
                    z4 = false;
                    i0Var.s(false);
                } else {
                    z4 = false;
                    i0Var.j0(-260600401);
                    b(x1Var, i0Var, (i3 & 14) | ((i3 >> 15) & 112));
                    i0Var.s(false);
                }
                z5 = true;
                i0Var.s(true);
                i0Var.s(z4);
            } else {
                i0Var.j0(881957975);
                z4 = false;
                i0Var.s(false);
                z5 = true;
            }
            String str3 = x1Var.f77144d;
            if (z8) {
                i0Var.j0(904778315);
                i0Var.s(z4);
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                i0Var.j0(904829496);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, z4, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), z4);
                f2 = 20.0f;
            }
            r(str3, z2, f2, i0Var, (57344 & (i3 >> 6)) | (i3 & 896));
            int i4 = i3 & 14;
            q(x1Var, !z, i0Var, ((i3 >> 12) & 896) | i4);
            String str4 = x1Var.r;
            if (str4 == null || StringsKt.T(str4) || z) {
                aVar = aVar3;
            } else {
                aVar = aVar3;
                if (!(aVar instanceof u1)) {
                    i0Var.j0(905382381);
                    i0Var.j0(1043118094);
                    androidx.compose.foundation.layout.n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), nVar2, 4.0f));
                    nVar = nVar2;
                    z6 = false;
                    com.facebook.internal.x.g(str4, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.COLOR_POSITIVE, in.swiggy.android.widget.compose.kit.e.j(nVar2, "pre_order_text"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                    i0Var = i0Var;
                }
                i0Var.s(z6);
                if (aVar2 instanceof n) {
                    i0Var.j0(905935545);
                    i0Var.j0(1043118094);
                    androidx.compose.foundation.layout.n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, z6, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), nVar, 2.0f));
                    n(x1Var, i0Var, ((i3 >> 15) & 112) | i4);
                } else {
                    i0Var.j0(881957975);
                }
                i0Var.s(z6);
                int i5 = ((i3 >> 15) & 112) | i4;
                g(x1Var, i0Var, i5);
                if (z3 || x1Var.x == null) {
                    i0Var.j0(881957975);
                } else {
                    i0Var.j0(906158993);
                    androidx.compose.foundation.layout.n1.a(i0Var, new androidx.compose.foundation.layout.r1(1.0f, z5));
                }
                i0Var.s(z6);
                e(x1Var, i0Var, i5);
                z7 = aVar instanceof u1;
                str = null;
                if (z7) {
                    u1Var = (u1) aVar;
                } else {
                    u1Var = null;
                }
                if (u1Var != null) {
                    str2 = u1Var.f77116g;
                } else {
                    str2 = null;
                }
                if (z7) {
                    str = str2;
                } else if (aVar instanceof v1) {
                    str = x1Var.f77147g;
                } else if (!Intrinsics.e(aVar, w1.f77140e)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                if (str != null || StringsKt.T(str)) {
                    i0Var = i0Var;
                    i0Var.j0(881957975);
                } else {
                    i0Var.j0(906992893);
                    i0Var.j0(1043118094);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                    androidx.compose.foundation.layout.n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, z6, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), nVar, 8.0f));
                    androidx.compose.ui.q qVarG = n2.g(n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_divider"), 1.0f), 1.0f);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(z6);
                    androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.p.d(qVarG, wVar.w1(), androidx.compose.ui.graphics.i0.b));
                    i0Var.j0(1043118094);
                    androidx.compose.foundation.layout.n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, z6, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), nVar, 8.0f));
                    androidx.compose.runtime.i0 i0Var2 = i0Var;
                    com.facebook.internal.x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, aVar instanceof v1 ? TextColor.COLOR_NEGATIVE : TextColor.TEXT_COLOR_MED_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_inactive_description"), 2, null, 2, false, null, false, null, null, null, i0Var2, 1597440, 0, 8096);
                    i0Var = i0Var2;
                }
                i0Var.s(z6);
                i0Var.s(z5);
            }
            nVar = nVar2;
            z6 = false;
            i0Var.j0(881957975);
            i0Var.s(z6);
            if (aVar2 instanceof n) {
                i0Var.j0(905935545);
                i0Var.j0(1043118094);
                androidx.compose.foundation.layout.n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, z6, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), nVar, 2.0f));
                n(x1Var, i0Var, ((i3 >> 15) & 112) | i4);
            } else {
                i0Var.j0(881957975);
            }
            i0Var.s(z6);
            int i6 = ((i3 >> 15) & 112) | i4;
            g(x1Var, i0Var, i6);
            if (z3) {
                i0Var.j0(881957975);
            } else {
                i0Var.j0(881957975);
            }
            i0Var.s(z6);
            e(x1Var, i0Var, i6);
            z7 = aVar instanceof u1;
            str = null;
            if (z7) {
                u1Var = (u1) aVar;
            } else {
                u1Var = null;
            }
            if (u1Var != null) {
                str2 = u1Var.f77116g;
            } else {
                str2 = null;
            }
            if (z7) {
                str = str2;
            } else if (aVar instanceof v1) {
                str = x1Var.f77147g;
            } else if (!Intrinsics.e(aVar, w1.f77140e)) {
                androidx.work.impl.model.p.j();
                return;
            }
            if (str != null) {
                i0Var = i0Var;
                i0Var.j0(881957975);
            } else {
                i0Var = i0Var;
                i0Var.j0(881957975);
            }
            i0Var.s(z6);
            i0Var.s(z5);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.e(this, x1Var, z, z2, z3, yVar, qVar, i2);
        }
    }

    public void i(String str, String str2, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1471490127);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            str.getClass();
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
            com.airbnb.lottie.j value = lVarG.getValue();
            boolean zG = ((i3 & 896) == 256) | i0Var.g(lVarG) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new RestaurantListCardRenderer$ExpressLottieOverlay$1$1(yVar, str2, lVarG, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, value, (Function2) objU);
            if (lVarG.getValue() != null) {
                i0Var.j0(-1568351131);
                com.airbnb.lottie.compose.c.b(lVarG.getValue(), qVar, false, null, 1, false, null, false, i0Var, ((i3 >> 6) & 112) | 1572864, 0, 4194236);
            } else {
                i0Var.j0(-1625584013);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.r1(this, str, str2, yVar, qVar, i2, 17);
        }
    }

    public void j(x1 x1Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-695074692);
        int i3 = i2 | (i0Var2.g(x1Var) ? 4 : 2) | (i0Var2.g(yVar) ? 32 : 16) | (i0Var2.g(qVar) ? 256 : 128);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            List list = x1Var.D;
            kotlinx.coroutines.flow.p0 p0Var = x1Var.E;
            kotlinx.coroutines.flow.p0 p0Var2 = x1Var.F;
            RestaurantExtraActionsMenuStyle restaurantExtraActionsMenuStyle = RestaurantExtraActionsMenuStyle.ListCard;
            String str = x1Var.G;
            IconColor iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new i1(yVar, x1Var, 1);
                i0Var2.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            boolean z2 = (i4 == 32) | (i5 == 4);
            Object objU2 = i0Var2.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new i1(yVar, x1Var, 2);
                i0Var2.t0(objU2);
            }
            Function0 function1 = (Function0) objU2;
            boolean z3 = (i4 == 32) | (i5 == 4);
            Object objU3 = i0Var2.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(27, yVar, x1Var);
                i0Var2.t0(objU3);
            }
            i0Var = i0Var2;
            y0.e(list, p0Var, p0Var2, restaurantExtraActionsMenuStyle, str, iconColor, function0, function1, (Function1) objU3, in.swiggy.android.widget.compose.kit.e.j(qVar, "extra_actions_layout"), i0Var, 199680);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.dish.compose.v(i2, 8, this, x1Var, yVar, qVar);
        }
    }

    public void k(x1 x1Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        Object restaurantListCardRenderer$FavouriteIcon$2$1;
        int i3;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1881486306);
        int i4 = i2 | (i0Var2.g(x1Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.g(yVar) ? 32 : 16;
        }
        int i5 = i4 | (i0Var2.g(qVar) ? 256 : 128);
        if (i0Var2.Z(i5 & 1, (i5 & 147) != 146)) {
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.dls.o.imagecard_like_animation), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.l lVarG2 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.dls.o.imagecard_unlike_animation), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.f fVarB = com.airbnb.lottie.compose.b.b(i0Var2);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            com.airbnb.lottie.j value = x1Var.A ? lVarG.getValue() : lVarG2.getValue();
            boolean zI = i0Var2.i(value) | i0Var2.g(fVarB);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new RestaurantListCardRenderer$FavouriteIcon$1$1(value, h1Var, fVarB, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var2, value, (Function2) objU2);
            Boolean boolValueOf = Boolean.valueOf(x1Var.A);
            int i6 = i5 & 14;
            boolean zG = (i6 == 4) | i0Var2.g(lVarG) | i0Var2.g(lVarG2) | i0Var2.g(fVarB);
            Object objU3 = i0Var2.U();
            if (zG || objU3 == w0Var) {
                i3 = i6;
                restaurantListCardRenderer$FavouriteIcon$2$1 = new RestaurantListCardRenderer$FavouriteIcon$2$1(h1Var, x1Var, fVarB, lVarG, lVarG2, null);
                i0Var2.t0(restaurantListCardRenderer$FavouriteIcon$2$1);
            } else {
                i3 = i6;
                restaurantListCardRenderer$FavouriteIcon$2$1 = objU3;
            }
            androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) restaurantListCardRenderer$FavouriteIcon$2$1);
            com.airbnb.lottie.j jVarF = fVarB.f();
            boolean zG2 = i0Var2.g(fVarB);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.compose.search.cart.b(fVarB, 9);
                i0Var2.t0(objU4);
            }
            Function0 function0 = (Function0) objU4;
            boolean z = ((i5 & 112) == 32) | (i3 == 4);
            Object objU5 = i0Var2.U();
            if (z || objU5 == w0Var) {
                objU5 = new i1(yVar, x1Var, 3);
                i0Var2.t0(objU5);
            }
            i0Var = i0Var2;
            com.airbnb.lottie.compose.c.c(jVarF, function0, in.swiggy.android.widget.compose.kit.e.c(qVar, (Function0) objU5), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 0, 0, 131064);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(this, x1Var, yVar, qVar, i2, 15);
        }
    }

    public void l(String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-464732245);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            float fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_spacing_6);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_free_delivery_container"), 1.0f), androidx.compose.foundation.shape.g.d(24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 6)), com.moengage.pushbase.a.A(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(4294962660L))), new Pair(Float.valueOf(0.5f), new androidx.compose.ui.graphics.a0(jQ1)), new Pair(Float.valueOf(1.0f), new androidx.compose.ui.graphics.a0(jQ1))}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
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
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_free_del_20dp_orange, i0Var, 0);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_free_del_icon");
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.foundation.layout.k.n(qVarJ, fJ, fJ, 4.0f, fJ), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            Locale locale = Locale.ROOT;
            String strQ = o6.q(locale, str, locale);
            TextStyleV2 textStyleV2I0 = com.facebook.appevents.c.I0(TextStyle.DISCOUNT_HEADER4);
            TextColor textColor = TextColor.COLOR_PRIMARY;
            androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_free_del_description");
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            i0Var = i0Var;
            com.facebook.internal.x.g(strQ, textStyleV2I0, textColor, androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1, qVarJ2), 2, null, 2, false, null, false, null, null, null, i0Var, 1597824, 0, 8096);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p1(this, str, i2, 0);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r3v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v10 ??, new type: in.swiggy.android.dls.textview.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v10 ??, new type: in.swiggy.android.dls.textview.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v12 ??, new type: in.swiggy.android.dls.textview.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r4v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v17 ??, new type: in.swiggy.android.dls.textview.q
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v10 ??, new type: in.swiggy.dls.componentkit.overlay.v2.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v11 ??, new type: in.swiggy.dls.componentkit.overlay.v2.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v6 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v7 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v8 ??, new type: in.swiggy.dls.componentkit.overlay.v2.a
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v9 ??, new type: java.lang.String
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v4 ??, new type: in.swiggy.dls.componentkit.overlay.OverlayGradient
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v5 ??, new type: in.swiggy.dls.componentkit.overlay.OverlayGradient
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v6 ??, new type: in.swiggy.dls.componentkit.overlay.OverlayGradient
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r9v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: in.swiggy.dls.componentkit.overlay.OverlayGradient
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v10 ??, new type: java.lang.Object
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderAllow(TypeUpdate.java:66)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryWiderObjects(FixTypesVisitor.java:795)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:249)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public void m(in.swiggy.android.widget.restaurant.card.compose.x1 r19, boolean r20, androidx.compose.ui.q r21, androidx.compose.runtime.m r22, int r23) {
        /*
            Method dump skipped, instruction units count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.widget.restaurant.card.compose.t1.m(in.swiggy.android.widget.restaurant.card.compose.x1, boolean, androidx.compose.ui.q, androidx.compose.runtime.m, int):void");
    }

    public void n(x1 x1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        t1 t1Var;
        boolean z;
        t1 t1Var2 = this;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(577285578);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(x1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(t1Var2) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.widget_item_large_dinersone_restaurant.di.a aVar = x1Var.y;
            boolean z2 = aVar instanceof o;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.layout.p pVar = androidx.compose.ui.layout.o.b;
            if (z2) {
                i0Var.j0(865738377);
                String str = ((o) aVar).f77040a;
                androidx.compose.ui.q qVarG = n2.g(in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_store_logo"), 24.0f);
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                t1Var2.f(str, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, pVar, androidx.compose.foundation.layout.k.o(qVarG, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 7), null, true, null, ImageBucket.PASSIVE, i0Var, ((i3 << 24) & 1879048192) | 102239664, 160);
                i0Var.s(false);
                i4 = 4;
                t1Var = this;
            } else if (aVar instanceof n) {
                i0Var.j0(866413712);
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                i0Var.j0(1043118094);
                androidx.compose.runtime.v1 v1Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(v1Var);
                i0Var.s(false);
                d0Var2.getClass();
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 7);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
                t1 t1Var3 = this;
                t1Var3.f(((n) aVar).f77030a, 24.0f, 24.0f, pVar, n2.g(in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_item_logo"), 24.0f), null, true, null, ImageBucket.PASSIVE, i0Var, ((i3 << 24) & 1879048192) | 102239664, 160);
                if (StringsKt.T("")) {
                    i4 = 4;
                    z = false;
                    i0Var.j0(235689533);
                } else {
                    i0Var.j0(268072381);
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(v1Var);
                    i0Var.s(false);
                    d0Var3.getClass();
                    androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 2.0f));
                    i4 = 4;
                    com.facebook.internal.x.g("", TextStyleV2.BODY1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_item_logo_description"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597824, 0, 8096);
                    z = false;
                }
                i0Var.s(z);
                i0Var.s(true);
                i0Var.s(z);
                t1Var = t1Var3;
            } else {
                i4 = 4;
                t1Var = this;
                if (aVar != null) {
                    throw defpackage.w.y(720663498, i0Var, false);
                }
                i0Var.j0(720740430);
                i0Var.s(false);
            }
        } else {
            i4 = 4;
            i0Var.c0();
            t1Var = t1Var2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k1(t1Var, x1Var, i2, i4);
        }
    }

    public void o(final x1 x1Var, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-930621914);
        int i3 = i2 | (i0Var.g(x1Var) ? 4 : 2) | (i0Var.g(yVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = x1Var.I;
            if (str == null) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2(this, x1Var, yVar, i2, i4) { // from class: in.swiggy.android.widget.restaurant.card.compose.q1

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f77077a;
                    public final /* synthetic */ t1 b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ x1 f77078c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f77079d;

                    {
                        this.f77077a = i4;
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = this.f77077a;
                        in.swiggy.android.widget.compose.kit.y yVar2 = this.f77079d;
                        x1 x1Var2 = this.f77078c;
                        t1 t1Var = this.b;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i5) {
                            case 0:
                                t1Var.o(x1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            case 1:
                                t1Var.o(x1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            default:
                                t1Var.o(x1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else if (x1Var.f77146f || (x1Var.H instanceof v1)) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 1;
                function2 = new Function2(this, x1Var, yVar, i2, i5) { // from class: in.swiggy.android.widget.restaurant.card.compose.q1

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f77077a;
                    public final /* synthetic */ t1 b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ x1 f77078c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f77079d;

                    {
                        this.f77077a = i5;
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = this.f77077a;
                        in.swiggy.android.widget.compose.kit.y yVar2 = this.f77079d;
                        x1 x1Var2 = this.f77078c;
                        t1 t1Var = this.b;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i6) {
                            case 0:
                                t1Var.o(x1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            case 1:
                                t1Var.o(x1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            default:
                                t1Var.o(x1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                Function2 function3 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
                Function2 function4 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function4);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function5 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function1);
                Function2 function6 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function6);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.p.d(n2.g(com.swiggy.gandalf.widgets.v2.h.l(nVar, 8.0f, i0Var, nVar, 1.0f), 1.0f), in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.dls.g.slateAlpha05), androidx.compose.ui.graphics.i0.b));
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, 12.0f));
                View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
                androidx.compose.ui.q qVarE = n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_more_outlets_layout"), 1.0f);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
                boolean zI = ((i3 & 14) == 4) | ((i3 & 112) == 32) | i0Var.i(view);
                Object objU = i0Var.U();
                if (zI || objU == androidx.compose.runtime.l.f6605a) {
                    z = false;
                    objU = new r1(0, view, yVar, x1Var);
                    i0Var.t0(objU);
                } else {
                    z = false;
                }
                androidx.compose.ui.q qVarC = in.swiggy.android.widget.compose.kit.e.c(qVarO, (Function0) objU);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6888k, i0Var, 54);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarC);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.appcompat.widget.a1.h(1.0f, in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_more_outlets_text"), true), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_chevron_right_16dp, i0Var, 0), null, n2.o(nVar, 16.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(com.google.android.gms.dynamite.f.b0(i0Var).I(), 5), i0Var, 440, 56);
                i0Var.s(true);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 2;
            function2 = new Function2(this, x1Var, yVar, i2, i6) { // from class: in.swiggy.android.widget.restaurant.card.compose.q1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f77077a;
                public final /* synthetic */ t1 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ x1 f77078c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f77079d;

                {
                    this.f77077a = i6;
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = this.f77077a;
                    in.swiggy.android.widget.compose.kit.y yVar2 = this.f77079d;
                    x1 x1Var2 = this.f77078c;
                    t1 t1Var = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            t1Var.o(x1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        case 1:
                            t1Var.o(x1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            t1Var.o(x1Var2, yVar2, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x021c A[PHI: r6
  0x021c: PHI (r6v13 java.lang.String) = (r6v12 java.lang.String), (r6v16 java.lang.String) binds: [B:75:0x0207, B:77:0x021a] A[DONT_GENERATE, DONT_INLINE]] */
    public void p(v vVar, int i2, int i3, boolean z, androidx.compose.runtime.m mVar, int i4) {
        int i5;
        String string;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(805059288);
        if ((i4 & 6) == 0) {
            i5 = (i0Var.g(vVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.e(i2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var.e(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= i0Var.g(this) ? 16384 : 8192;
        }
        if (i0Var.Z(i5 & 1, (i5 & 9363) != 9362)) {
            TextStyleV2 textStyleV2 = z ? TextStyleV2.BODY1_NEUTRAL_BLACK : TextStyleV2.BODY2_NEUTRAL_BOLD;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarC = androidx.compose.ui.draw.n.c(n2.g(n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_one_label_container"), 1.0f), 52.0f), com.google.android.play.core.appupdate.b.A0(i2, i0Var, (i5 >> 3) & 14), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 54);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarC);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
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
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            int i6 = i5;
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(k0Var, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.foundation.layout.r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function5, 1.0f, false);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(r1VarH, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            String str = vVar.f77117d;
            Locale locale = Locale.ROOT;
            String strQ = o6.q(locale, str, locale);
            TextColor textColor = TextColor.COLOR_SWIGGY_ONE;
            com.facebook.internal.x.g(strQ, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_one_label_title"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597824, 0, 8096);
            i0Var = i0Var;
            String str2 = vVar.f77118e;
            String str3 = null;
            if (str2 != null && (string = StringsKt.u0(str2).toString()) != null) {
                if (StringsKt.T(string)) {
                    string = null;
                }
                if (string != null && !string.equalsIgnoreCase("null")) {
                    if (kotlin.text.x.x(string, "null ", true)) {
                        string = StringsKt.u0(string.substring(5)).toString();
                        if (!StringsKt.T(string)) {
                            str3 = string;
                        }
                    } else {
                        str3 = string;
                    }
                }
            }
            if (str3 == null || StringsKt.T(str3)) {
                i0Var.j0(1074497898);
            } else {
                com.swiggy.assure.v1.x0.D(i0Var, 1121151875, nVar, 2.0f, i0Var);
                String upperCase = str3.toUpperCase(locale);
                upperCase.getClass();
                com.facebook.internal.x.g(upperCase, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var, (i6 >> 6) & 14), null, null, null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.combo.item.compose.c(this, vVar, i2, i3, z, i4);
        }
    }

    public void q(final x1 x1Var, final boolean z, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        String str;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        float f2;
        boolean z5;
        int i4;
        long jB;
        String str3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(180327817);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(x1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(this) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            String str4 = x1Var.f77150j;
            String str5 = x1Var.n;
            boolean z6 = x1Var.f77153m;
            boolean z7 = x1Var.p;
            boolean z8 = x1Var.q;
            if ((str4 == null || StringsKt.T(str4)) && (str5 == null || StringsKt.T(str5))) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2(this) { // from class: in.swiggy.android.widget.restaurant.card.compose.n1
                    public final /* synthetic */ t1 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = i5;
                        int i7 = i2;
                        boolean z9 = z;
                        x1 x1Var2 = x1Var;
                        t1 t1Var = this.b;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i6) {
                            case 0:
                                t1Var.q(x1Var2, z9, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                break;
                            default:
                                t1Var.q(x1Var2, z9, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, 4.0f));
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_rating_layout");
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                Function2 function3 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
                Function2 function4 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function4);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function5 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
                Function1 function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function1);
                Function2 function6 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function6);
                String str6 = x1Var.f77150j;
                if (str6 == null || StringsKt.T(str6)) {
                    str = str5;
                    z2 = z8;
                    z3 = z7;
                    str2 = str6;
                    z4 = z6;
                    f2 = 4.0f;
                    z5 = false;
                    i4 = 1627699581;
                    i0Var.j0(1627699581);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1661681781);
                    float f3 = !z6 ? 20.0f : 16.0f;
                    androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.o(nVar, f3), androidx.compose.foundation.shape.g.f4514a);
                    RatingAssetBracket ratingAssetBracket = x1Var.f77152l;
                    if (z) {
                        str3 = str5;
                        if (ratingAssetBracket == RatingAssetBracket.EXPERIMENT_OFF || ratingAssetBracket == RatingAssetBracket.NEW) {
                            ratingAssetBracket = RatingAssetBracket.GREEN_2;
                        }
                    } else {
                        ratingAssetBracket = RatingAssetBracket.GREY;
                        str3 = str5;
                    }
                    androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVarA, in.swiggy.android.instamart_widgets.di.b.D(ratingAssetBracket, i0Var), androidx.compose.ui.graphics.i0.b);
                    androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
                    i0Var.n0();
                    z3 = z7;
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, function3);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                    androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
                    z4 = z6;
                    f2 = 4.0f;
                    z2 = z8;
                    str = str3;
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_rating_star, i0Var, 0), null, androidx.compose.foundation.layout.k.n(n2.o(nVar, f3), 3.0f, 2.0f, 3.0f, 3.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                    i0Var.s(true);
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 4.0f));
                    str2 = str6;
                    com.facebook.internal.x.g(str2, z4 ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_subtext1"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597824, 0, 8096);
                    i0Var = i0Var;
                    z5 = false;
                    i0Var.s(false);
                    i4 = 1627699581;
                }
                if (str == null || StringsKt.T(str)) {
                    z5 = z5;
                    i0Var.j0(i4);
                } else {
                    i0Var.j0(1663260115);
                    if (str2 == null || StringsKt.T(str2)) {
                        i0Var.j0(i4);
                    } else {
                        i0Var.j0(1663261634);
                        String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.dls_ck_subtitle_text_separator);
                        TextStyleV2 textStyleV2 = z4 ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_BOLD;
                        TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        androidx.compose.runtime.i0 i0Var2 = i0Var;
                        com.facebook.internal.x.g(strA, textStyleV2, textColor, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.k.m(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), "list_item_text_separator"), 1, null, 0, false, null, false, null, null, null, i0Var2, 24960, 0, 8160);
                        i0Var = i0Var2;
                    }
                    i0Var.s(z5);
                    androidx.compose.runtime.i0 i0Var3 = i0Var;
                    com.facebook.internal.x.g(str, z4 ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_BOLD, (z2 && z3) ? TextColor.COLOR_SECONDARY_ONE_BLCK : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar, "list_item_subtext2"), 1, null, 2, false, null, false, null, null, null, i0Var3, 1597440, 0, 8096);
                    i0Var = i0Var3;
                    if (z3) {
                        i0Var.j0(1664574112);
                        com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                        androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 2.0f));
                        androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(Icon.ONE_BLCK_EXPRESS_12_DP.getResId(), i0Var, z5);
                        androidx.compose.ui.q qVarO = n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "sla_icon"), 12.0f);
                        if (z2) {
                            i0Var.j0(1665071290);
                            jB = com.google.android.gms.dynamite.f.b0(i0Var).b1();
                            i0Var.s(z5);
                        } else {
                            i0Var.j0(1665175543);
                            jB = com.google.android.gms.dynamite.f.b0(i0Var).B();
                            i0Var.s(z5);
                        }
                        androidx.compose.foundation.p.a(cVarA0, null, qVarO, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jB, 5), i0Var, 56, 56);
                        i0Var.s(z5);
                    } else {
                        if (x1Var.o) {
                            i0Var.j0(1665381569);
                            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                            androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 2.0f));
                            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_bolt_12dp, i0Var, z5), null, n2.o(nVar, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(com.google.android.gms.dynamite.f.b0(i0Var).B(), 5), i0Var, 440, 56);
                        } else {
                            i0Var.j0(1627699581);
                        }
                        i0Var.s(z5);
                    }
                }
                i0Var.s(z5);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            function2 = new Function2(this) { // from class: in.swiggy.android.widget.restaurant.card.compose.n1
                public final /* synthetic */ t1 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = i6;
                    int i8 = i2;
                    boolean z9 = z;
                    x1 x1Var2 = x1Var;
                    t1 t1Var = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            t1Var.q(x1Var2, z9, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                            break;
                        default:
                            t1Var.q(x1Var2, z9, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public void r(String str, boolean z, float f2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float f3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(2099120014);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.h(false) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            f3 = f2;
            i3 |= i0Var2.d(f3) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            f3 = f2;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            androidx.compose.ui.q qVarO = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(qVarO, "list_item_title"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            if (z) {
                qVarO = androidx.compose.foundation.layout.k.o(qVarO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
            }
            i0Var = i0Var2;
            com.facebook.internal.x.g(str, textStyleV2, textColor, qVarO2.then(qVarO), 1, null, 2, false, null, false, null, null, null, i0Var, (i3 & 14) | 1597824, 0, 8096);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.entity.masthead.compose.j(this, str, z, f2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    public void s(final x1 x1Var, final float f2, final boolean z, final boolean z2, final boolean z3, final in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.graphics.b0 c0Var;
        boolean z4;
        int i3;
        androidx.compose.ui.n nVar;
        boolean z5;
        androidx.compose.ui.q qVar;
        ?? r15;
        androidx.compose.runtime.i0 i0Var2;
        androidx.compose.runtime.i0 i0Var3;
        androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
        i0Var4.l0(-1468290599);
        int i4 = i2 | (i0Var4.g(x1Var) ? 4 : 2) | (i0Var4.d(f2) ? 32 : 16) | (i0Var4.h(z) ? 256 : 128) | (i0Var4.h(z2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var4.h(z3) ? 16384 : 8192) | (i0Var4.g(yVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var4.g(this) ? 1048576 : 524288);
        if (i0Var4.Z(i4 & 1, (i4 & 599187) != 599186)) {
            x1Var.getClass();
            if (z) {
                float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                in.swiggy.android.accounts.utils.b.C(fArrG);
                c0Var = new androidx.compose.ui.graphics.c0(fArrG);
            } else {
                c0Var = null;
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = n2.g(n2.s(in.swiggy.android.widget.compose.kit.e.j(nVar2, "list_item_image_card"), 136.0f), f2);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM = i0Var4.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var4, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var4, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var4, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var4, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var4, qVarD, function5);
            androidx.compose.ui.q qVar2 = n2.f3607c;
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(qVar2, androidx.compose.foundation.shape.g.b(16.0f));
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var4, qVarA);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function0);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var4, function4, i0Var4, function1);
            androidx.compose.runtime.j.r(i0Var4, qVarD2, function5);
            String str = x1Var.f77145e;
            int i5 = i4 & 14;
            if (x1Var.f77146f) {
                z4 = false;
                i0Var4.j0(-1361854336);
                i0Var4.s(false);
                i3 = in.swiggy.dls.componentkit.f.dls_ck_disabled_restaurant_placeholder;
            } else {
                _COROUTINE.a aVar = x1Var.H;
                if (aVar instanceof v1) {
                    z4 = false;
                    i0Var4.j0(-1361854336);
                    i0Var4.s(false);
                    i3 = in.swiggy.dls.componentkit.f.dls_ck_disabled_restaurant_placeholder;
                } else {
                    boolean z6 = aVar instanceof u1;
                    if (!(x1Var.y == null && x1Var.L.isEmpty()) && (x1Var.x != null || z6)) {
                        z4 = false;
                        i0Var4.j0(-1361851165);
                        i0Var4.s(false);
                        i3 = in.swiggy.dls.componentkit.f.dls_ck_imagecard_placeholder_medium_light;
                    } else {
                        i0Var4.j0(-1361848395);
                        i0Var4.j0(1866375751);
                        in.swiggy.android.dls.compose.theme.b0 b0Var = (in.swiggy.android.dls.compose.theme.b0) i0Var4.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
                        z4 = false;
                        i0Var4.s(false);
                        i3 = b0Var.f44669a;
                        i0Var4.s(false);
                    }
                }
            }
            androidx.compose.ui.layout.p pVar = androidx.compose.ui.layout.o.f7679a;
            if (str == null || StringsKt.T(str)) {
                boolean z7 = z4;
                nVar = nVar2;
                z5 = true;
                i0Var4.j0(-311417906);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i3, i0Var4, z7 ? 1 : 0), null, qVar2, null, pVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                qVar = qVar2;
                androidx.compose.runtime.i0 i0Var5 = i0Var4;
                i0Var5.s(z7);
                i0Var2 = i0Var5;
                r15 = z7;
            } else {
                i0Var4.j0(-311868026);
                nVar = nVar2;
                boolean z8 = z4;
                qVar = qVar2;
                f(str, 136.0f, f2, pVar, qVar, c0Var, false, Integer.valueOf(i3), null, i0Var4, ((i4 << 3) & 896) | 27648 | ((i4 << 9) & 1879048192), 320);
                androidx.compose.runtime.i0 i0Var6 = i0Var4;
                i0Var6.s(z8);
                z5 = true;
                i0Var2 = i0Var6;
                r15 = z8;
            }
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6884g;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            int i6 = i4 >> 9;
            int i7 = i6 & 7168;
            androidx.compose.ui.n nVar3 = nVar;
            m(x1Var, z3, wVar.a(nVar, gVar2), i0Var2, i5 | (i6 & 112) | i7);
            d dVar = x1Var.J;
            String str2 = dVar != null ? dVar.b : null;
            if (dVar == null || dVar.f76825a != z5 || str2 == null || StringsKt.T(str2)) {
                i0Var2.j0(-326481643);
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(-310734728);
                androidx.compose.runtime.i0 i0Var7 = i0Var2;
                i(str2, x1Var.f77143c, yVar, wVar.a(nVar3, androidx.compose.ui.b.f6882e).then(qVar), i0Var7, (i6 & 896) | (57344 & (i4 >> 6)));
                i0Var3 = i0Var7;
            }
            i0Var3.s(r15);
            i0Var3.s(z5);
            if (!x1Var.B || z2) {
                i0Var3.j0(1941491087);
            } else {
                i0Var3.j0(1957818539);
                androidx.compose.ui.q qVarC = androidx.compose.ui.draw.n.c(n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar3, "list_item_fav_icon_overlay"), 80.0f), com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_fav_overlay, i0Var3, r15), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                androidx.compose.ui.g gVar3 = androidx.compose.ui.b.f6880c;
                androidx.compose.foundation.layout.r.a(wVar.a(qVarC, gVar3), i0Var3, r15);
                k(x1Var, yVar, androidx.compose.foundation.layout.n1.g(n2.o(wVar.a(in.swiggy.android.widget.compose.kit.e.j(nVar3, "list_item_fav_icon"), gVar3), 48.0f), 4.0f, -4.0f), i0Var3, i5 | ((i4 >> 12) & 112) | i7);
            }
            i0Var3.s(r15);
            i0Var3.s(z5);
            i0Var = i0Var3;
        } else {
            i0Var4.c0();
            i0Var = i0Var4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(x1Var, f2, z, z2, z3, yVar, i2) { // from class: in.swiggy.android.widget.restaurant.card.compose.j1
                public final /* synthetic */ x1 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f76969c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f76970d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f76971e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f76972f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f76973g;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    this.f76968a.s(this.b, this.f76969c, this.f76970d, this.f76971e, this.f76972f, this.f76973g, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
