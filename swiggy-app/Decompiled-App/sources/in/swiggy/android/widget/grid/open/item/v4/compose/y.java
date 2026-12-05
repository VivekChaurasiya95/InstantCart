package in.swiggy.android.widget.grid.open.item.v4.compose;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.camera.camera2.internal.u1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.material.b3;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.u2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.layout.j1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.b9;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4ActualPricePosition;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4BadgeType;
import in.swiggy.android.widget.grid.open.item.v4.compose.kit.OpenItemV4Classifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f72821a = androidx.compose.ui.graphics.i0.b(1293312255);
    public static final long b = androidx.compose.ui.graphics.i0.c(4293585649L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f72822c = 16.5f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f72823d = 4.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f72824e = 5.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f72825f = 4.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f72826g = 17.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f72827h = 13.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.compose.foundation.shape.f f72828i = androidx.compose.foundation.shape.g.b(3.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f72829j = new androidx.compose.animation.core.x(29);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f72830k = 31.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f72831l = 73.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f72832m = 8.0f;
    public static final float n = 1.0f;
    public static final float o = 4.0f;
    public static final float p = 8.0f;
    public static final float q = 19.0f;
    public static final long r = androidx.compose.ui.graphics.i0.c(4278202009L);
    public static final androidx.compose.foundation.shape.f s = androidx.compose.foundation.shape.g.b(8.0f);

    public static final androidx.compose.ui.q A(androidx.compose.ui.q qVar, in.swiggy.android.widget.grid.open.item.v4.compose.kit.s sVar, z0 z0Var, androidx.compose.runtime.m mVar, int i2) {
        Object objW;
        androidx.compose.ui.graphics.m0 m0Var;
        qVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(-951107903);
        z0 z0Var2 = (i2 & 2) != 0 ? androidx.compose.ui.graphics.i0.b : z0Var;
        if (sVar == null) {
            i0Var.j0(-556137635);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVar, wVar.l1(), z0Var2);
            i0Var.s(false);
            i0Var.s(false);
            return qVarD;
        }
        i0Var.j0(-582691615);
        i0Var.s(false);
        boolean zG = i0Var.g(sVar);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            kotlinx.collections.immutable.b bVar = sVar.f72690a;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(bVar, 10));
            Iterator<E> it = bVar.iterator();
            while (it.hasNext()) {
                arrayList.add(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(((Number) it.next()).intValue())));
            }
            if (arrayList.isEmpty()) {
                objU = null;
            } else {
                if (arrayList.size() == 1) {
                    objW = new b1(((androidx.compose.ui.graphics.a0) CollectionsKt.U(arrayList)).f7017a);
                } else {
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        long j2 = ((androidx.compose.ui.graphics.a0) it2.next()).f7017a;
                        arrayList2.add(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(androidx.compose.ui.graphics.a0.e(j2) * 0.2f, j2, 14)));
                    }
                    switch (x.f72820a[sVar.b.ordinal()]) {
                        case 1:
                            objW = com.moengage.pushbase.a.W(arrayList2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 2:
                            objW = com.moengage.pushbase.a.W(CollectionsKt.n0(arrayList2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 3:
                            objW = com.moengage.pushbase.a.z(arrayList2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 4:
                            objW = com.moengage.pushbase.a.z(CollectionsKt.n0(arrayList2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            break;
                        case 5:
                            m0Var = new androidx.compose.ui.graphics.m0(0, 0L, 9187343241974906880L, null, arrayList2);
                            objU = m0Var;
                            break;
                        case 6:
                            objU = new androidx.compose.ui.graphics.m0(0, 0L, 9187343241974906880L, null, CollectionsKt.n0(arrayList2));
                            break;
                        case 7:
                            m0Var = new androidx.compose.ui.graphics.m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), null, arrayList2);
                            objU = m0Var;
                            break;
                        case 8:
                            m0Var = new androidx.compose.ui.graphics.m0(0, (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L), null, arrayList2);
                            objU = m0Var;
                            break;
                        default:
                            androidx.work.impl.model.p.j();
                            return null;
                    }
                }
                objU = objW;
            }
            i0Var.t0(objU);
        }
        androidx.compose.ui.graphics.w wVar2 = (androidx.compose.ui.graphics.w) objU;
        if (wVar2 != null) {
            i0Var.j0(813346842);
            i0Var.s(false);
            androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(qVar, wVar2, z0Var2, 4);
            i0Var.s(false);
            return qVarC;
        }
        i0Var.j0(-556000739);
        i0Var.j0(468356887);
        in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
        i0Var.s(false);
        androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(qVar, wVar3.l1(), z0Var2);
        i0Var.s(false);
        i0Var.s(false);
        return qVarD2;
    }

    public static final boolean B(in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar, in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar, boolean z) {
        yVar.getClass();
        if (z || yVar.f72727k != null) {
            return true;
        }
        if ((nVar != null ? nVar.f72672g : null) != OpenItemV4BadgeType.HANDPICKED) {
            return (nVar != null ? nVar.f72672g : null) == OpenItemV4BadgeType.GOURMET;
        }
        return true;
    }

    public static final r0 C(String str, final boolean z, boolean z2, androidx.compose.runtime.m mVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.g0(-451694448, str);
        final int i2 = 1;
        final int i3 = 0;
        final boolean z3 = z || z2;
        float f2 = z3 ? 1.0f : 0.0f;
        boolean zH = i0Var.h(z3);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (zH || objU == w0Var) {
            objU = new androidx.compose.animation.core.w() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.d
                @Override // androidx.compose.animation.core.w
                public final float a(float f3) {
                    switch (i3) {
                        case 0:
                            return (z3 ? new PathInterpolator(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f) : new PathInterpolator(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f)).getInterpolation(f3);
                        default:
                            return (z3 ? new PathInterpolator(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f) : new PathInterpolator(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f)).getInterpolation(f3);
                    }
                }
            };
            i0Var.t0(objU);
        }
        y2 y2VarB = androidx.compose.animation.core.e.b(f2, androidx.compose.animation.core.c.i(350, 0, (androidx.compose.animation.core.w) objU, 2), "switchAttributeFtue", null, i0Var, 3072, 20);
        float f3 = z ? 1.0f : 0.0f;
        boolean zH2 = i0Var.h(z);
        Object objU2 = i0Var.U();
        if (zH2 || objU2 == w0Var) {
            objU2 = new androidx.compose.animation.core.w() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.d
                @Override // androidx.compose.animation.core.w
                public final float a(float f4) {
                    switch (i2) {
                        case 0:
                            return (z ? new PathInterpolator(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f) : new PathInterpolator(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f)).getInterpolation(f4);
                        default:
                            return (z ? new PathInterpolator(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.58f, 1.0f) : new PathInterpolator(0.42f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f)).getInterpolation(f4);
                    }
                }
            };
            i0Var.t0(objU2);
        }
        r0 r0Var = new r0(((Number) y2VarB.getValue()).floatValue(), ((Number) androidx.compose.animation.core.e.b(f3, androidx.compose.animation.core.c.i(350, 0, (androidx.compose.animation.core.w) objU2, 2), "switchPriceFtue", null, i0Var, 3072, 20).getValue()).floatValue());
        i0Var.s(false);
        return r0Var;
    }

    public static final void a(androidx.compose.ui.text.h hVar, TextStyleV2 textStyleV2, TextColor textColor, Map map, androidx.compose.ui.q qVar, int i2, androidx.compose.ui.text.style.j jVar, androidx.compose.runtime.m mVar, int i3) {
        hVar.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        map.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(522044419);
        int i4 = i3 | (i0Var.g(hVar) ? 4 : 2) | (i0Var.i(map) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(jVar) ? 8388608 : 4194304);
        if (i0Var.Z(i4 & 1, (4793491 & i4) != 4793490)) {
            z2 z2Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) i0Var.k(z2Var);
            boolean zG = i0Var.g(context);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.a(z2Var.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(-1012021053, new m(qVar, hVar, textStyleV2, textColor, jVar, i2, map), i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m(hVar, textStyleV2, textColor, map, qVar, i2, jVar, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0115  */
    /* JADX WARN: Code duplicated, block: B:103:0x0129  */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:107:0x015c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0169  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:93:0x0101  */
    /* JADX WARN: Code duplicated, block: B:94:0x0104  */
    /* JADX WARN: Code duplicated, block: B:96:0x0108  */
    /* JADX WARN: Code duplicated, block: B:97:0x010c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0110  */
    public static final void b(String str, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.q qVar, int i2, int i3, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.text.style.k kVar, androidx.compose.runtime.m mVar, int i4, int i5) {
        int i6;
        androidx.compose.ui.q qVar2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        androidx.compose.ui.graphics.a0 a0Var2;
        int i14;
        int i15;
        androidx.compose.ui.text.style.k kVar2;
        int i16;
        int i17;
        boolean z;
        androidx.compose.ui.q qVar3;
        int i18;
        androidx.compose.ui.graphics.a0 a0Var3;
        androidx.compose.ui.text.style.k kVar3;
        y1 y1VarW;
        androidx.compose.ui.q qVar4;
        int i19;
        androidx.compose.ui.graphics.a0 a0Var4;
        androidx.compose.ui.text.style.k kVar4;
        Context context;
        boolean zG;
        Object objU;
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(279063381);
        if ((i4 & 6) == 0) {
            i6 = (i0Var.g(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var.e(textColor.ordinal()) ? 256 : 128;
        }
        int i20 = i5 & 8;
        if (i20 == 0) {
            if ((i4 & 3072) == 0) {
                qVar2 = qVar;
                i6 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            i7 = i5 & 16;
            if (i7 != 0) {
                if ((i4 & 24576) == 0) {
                    i8 = i2;
                    if (i0Var.e(i8)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i6 |= i9;
                }
                i10 = i5 & 32;
                if (i10 != 0) {
                    if ((196608 & i4) == 0) {
                        i11 = i3;
                        if (i0Var.e(i11)) {
                            i12 = 131072;
                        } else {
                            i12 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i6 |= i12;
                    }
                    i13 = i5 & 64;
                    if (i13 != 0) {
                        if ((1572864 & i4) == 0) {
                            a0Var2 = a0Var;
                            if (i0Var.g(a0Var2)) {
                                i14 = 1048576;
                            } else {
                                i14 = 524288;
                            }
                            i6 |= i14;
                        }
                        i15 = i5 & 128;
                        if (i15 != 0) {
                            if ((12582912 & i4) == 0) {
                                kVar2 = kVar;
                                if (i0Var.g(kVar2)) {
                                    i16 = 8388608;
                                } else {
                                    i16 = 4194304;
                                }
                                i6 |= i16;
                            }
                            i17 = i6;
                            if ((4793491 & i6) != 4793490) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (i0Var.Z(i17 & 1, z)) {
                                if (i20 != 0) {
                                    qVar4 = androidx.compose.ui.n.b;
                                } else {
                                    qVar4 = qVar2;
                                }
                                int i21 = i7 == 0 ? i8 : 1;
                                if (i10 != 0) {
                                    i19 = 1;
                                } else {
                                    i19 = i11;
                                }
                                if (i13 != 0) {
                                    a0Var4 = null;
                                } else {
                                    a0Var4 = a0Var2;
                                }
                                if (i15 != 0) {
                                    kVar4 = androidx.compose.ui.text.style.k.b;
                                } else {
                                    kVar4 = kVar2;
                                }
                                z2 z2Var = AndroidCompositionLocals_androidKt.b;
                                context = (Context) i0Var.k(z2Var);
                                zG = i0Var.g(context);
                                objU = i0Var.U();
                                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                                    i0Var.t0(objU);
                                }
                                androidx.compose.runtime.j.a(z2Var.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                                qVar3 = qVar4;
                                i8 = i21;
                                i18 = i19;
                                a0Var3 = a0Var4;
                                kVar3 = kVar4;
                            } else {
                                i0Var.c0();
                                qVar3 = qVar2;
                                i18 = i11;
                                a0Var3 = a0Var2;
                                kVar3 = kVar2;
                            }
                            y1VarW = i0Var.w();
                            if (y1VarW != null) {
                                y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                            }
                        }
                        i6 |= 12582912;
                        kVar2 = kVar;
                        i17 = i6;
                        if ((4793491 & i6) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i17 & 1, z)) {
                            if (i20 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i7 == 0) {
                            }
                            if (i10 != 0) {
                                i19 = 1;
                            } else {
                                i19 = i11;
                            }
                            if (i13 != 0) {
                                a0Var4 = null;
                            } else {
                                a0Var4 = a0Var2;
                            }
                            if (i15 != 0) {
                                kVar4 = androidx.compose.ui.text.style.k.b;
                            } else {
                                kVar4 = kVar2;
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
                            androidx.compose.runtime.j.a(z2Var2.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                            qVar3 = qVar4;
                            i8 = i21;
                            i18 = i19;
                            a0Var3 = a0Var4;
                            kVar3 = kVar4;
                        } else {
                            i0Var.c0();
                            qVar3 = qVar2;
                            i18 = i11;
                            a0Var3 = a0Var2;
                            kVar3 = kVar2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                        }
                    }
                    i6 |= 1572864;
                    a0Var2 = a0Var;
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        if ((12582912 & i4) == 0) {
                            kVar2 = kVar;
                            if (i0Var.g(kVar2)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i6 |= i16;
                        }
                        i17 = i6;
                        if ((4793491 & i6) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i17 & 1, z)) {
                            if (i20 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i7 == 0) {
                            }
                            if (i10 != 0) {
                                i19 = 1;
                            } else {
                                i19 = i11;
                            }
                            if (i13 != 0) {
                                a0Var4 = null;
                            } else {
                                a0Var4 = a0Var2;
                            }
                            if (i15 != 0) {
                                kVar4 = androidx.compose.ui.text.style.k.b;
                            } else {
                                kVar4 = kVar2;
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
                            androidx.compose.runtime.j.a(z2Var3.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                            qVar3 = qVar4;
                            i8 = i21;
                            i18 = i19;
                            a0Var3 = a0Var4;
                            kVar3 = kVar4;
                        } else {
                            i0Var.c0();
                            qVar3 = qVar2;
                            i18 = i11;
                            a0Var3 = a0Var2;
                            kVar3 = kVar2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                        }
                    }
                    i6 |= 12582912;
                    kVar2 = kVar;
                    i17 = i6;
                    if ((4793491 & i6) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i17 & 1, z)) {
                        if (i20 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i7 == 0) {
                        }
                        if (i10 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i11;
                        }
                        if (i13 != 0) {
                            a0Var4 = null;
                        } else {
                            a0Var4 = a0Var2;
                        }
                        if (i15 != 0) {
                            kVar4 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar4 = kVar2;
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
                        androidx.compose.runtime.j.a(z2Var4.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                        qVar3 = qVar4;
                        i8 = i21;
                        i18 = i19;
                        a0Var3 = a0Var4;
                        kVar3 = kVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        i18 = i11;
                        a0Var3 = a0Var2;
                        kVar3 = kVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                    }
                }
                i6 |= 196608;
                i11 = i3;
                i13 = i5 & 64;
                if (i13 != 0) {
                    if ((1572864 & i4) == 0) {
                        a0Var2 = a0Var;
                        if (i0Var.g(a0Var2)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        if ((12582912 & i4) == 0) {
                            kVar2 = kVar;
                            if (i0Var.g(kVar2)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i6 |= i16;
                        }
                        i17 = i6;
                        if ((4793491 & i6) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i17 & 1, z)) {
                            if (i20 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i7 == 0) {
                            }
                            if (i10 != 0) {
                                i19 = 1;
                            } else {
                                i19 = i11;
                            }
                            if (i13 != 0) {
                                a0Var4 = null;
                            } else {
                                a0Var4 = a0Var2;
                            }
                            if (i15 != 0) {
                                kVar4 = androidx.compose.ui.text.style.k.b;
                            } else {
                                kVar4 = kVar2;
                            }
                            z2 z2Var5 = AndroidCompositionLocals_androidKt.b;
                            context = (Context) i0Var.k(z2Var5);
                            zG = i0Var.g(context);
                            objU = i0Var.U();
                            if (zG) {
                                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                                i0Var.t0(objU);
                            } else {
                                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                                i0Var.t0(objU);
                            }
                            androidx.compose.runtime.j.a(z2Var5.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                            qVar3 = qVar4;
                            i8 = i21;
                            i18 = i19;
                            a0Var3 = a0Var4;
                            kVar3 = kVar4;
                        } else {
                            i0Var.c0();
                            qVar3 = qVar2;
                            i18 = i11;
                            a0Var3 = a0Var2;
                            kVar3 = kVar2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                        }
                    }
                    i6 |= 12582912;
                    kVar2 = kVar;
                    i17 = i6;
                    if ((4793491 & i6) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i17 & 1, z)) {
                        if (i20 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i7 == 0) {
                        }
                        if (i10 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i11;
                        }
                        if (i13 != 0) {
                            a0Var4 = null;
                        } else {
                            a0Var4 = a0Var2;
                        }
                        if (i15 != 0) {
                            kVar4 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar4 = kVar2;
                        }
                        z2 z2Var6 = AndroidCompositionLocals_androidKt.b;
                        context = (Context) i0Var.k(z2Var6);
                        zG = i0Var.g(context);
                        objU = i0Var.U();
                        if (zG) {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        } else {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        }
                        androidx.compose.runtime.j.a(z2Var6.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                        qVar3 = qVar4;
                        i8 = i21;
                        i18 = i19;
                        a0Var3 = a0Var4;
                        kVar3 = kVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        i18 = i11;
                        a0Var3 = a0Var2;
                        kVar3 = kVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                    }
                }
                i6 |= 1572864;
                a0Var2 = a0Var;
                i15 = i5 & 128;
                if (i15 != 0) {
                    if ((12582912 & i4) == 0) {
                        kVar2 = kVar;
                        if (i0Var.g(kVar2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i6;
                    if ((4793491 & i6) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i17 & 1, z)) {
                        if (i20 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i7 == 0) {
                        }
                        if (i10 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i11;
                        }
                        if (i13 != 0) {
                            a0Var4 = null;
                        } else {
                            a0Var4 = a0Var2;
                        }
                        if (i15 != 0) {
                            kVar4 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar4 = kVar2;
                        }
                        z2 z2Var7 = AndroidCompositionLocals_androidKt.b;
                        context = (Context) i0Var.k(z2Var7);
                        zG = i0Var.g(context);
                        objU = i0Var.U();
                        if (zG) {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        } else {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        }
                        androidx.compose.runtime.j.a(z2Var7.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                        qVar3 = qVar4;
                        i8 = i21;
                        i18 = i19;
                        a0Var3 = a0Var4;
                        kVar3 = kVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        i18 = i11;
                        a0Var3 = a0Var2;
                        kVar3 = kVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                    }
                }
                i6 |= 12582912;
                kVar2 = kVar;
                i17 = i6;
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i17 & 1, z)) {
                    if (i20 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 == 0) {
                    }
                    if (i10 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i11;
                    }
                    if (i13 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    if (i15 != 0) {
                        kVar4 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar4 = kVar2;
                    }
                    z2 z2Var8 = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var8);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    } else {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var8.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    i8 = i21;
                    i18 = i19;
                    a0Var3 = a0Var4;
                    kVar3 = kVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i18 = i11;
                    a0Var3 = a0Var2;
                    kVar3 = kVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                }
            }
            i6 |= 24576;
            i8 = i2;
            i10 = i5 & 32;
            if (i10 != 0) {
                if ((196608 & i4) == 0) {
                    i11 = i3;
                    if (i0Var.e(i11)) {
                        i12 = 131072;
                    } else {
                        i12 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    if ((1572864 & i4) == 0) {
                        a0Var2 = a0Var;
                        if (i0Var.g(a0Var2)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        if ((12582912 & i4) == 0) {
                            kVar2 = kVar;
                            if (i0Var.g(kVar2)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i6 |= i16;
                        }
                        i17 = i6;
                        if ((4793491 & i6) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i17 & 1, z)) {
                            if (i20 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i7 == 0) {
                            }
                            if (i10 != 0) {
                                i19 = 1;
                            } else {
                                i19 = i11;
                            }
                            if (i13 != 0) {
                                a0Var4 = null;
                            } else {
                                a0Var4 = a0Var2;
                            }
                            if (i15 != 0) {
                                kVar4 = androidx.compose.ui.text.style.k.b;
                            } else {
                                kVar4 = kVar2;
                            }
                            z2 z2Var9 = AndroidCompositionLocals_androidKt.b;
                            context = (Context) i0Var.k(z2Var9);
                            zG = i0Var.g(context);
                            objU = i0Var.U();
                            if (zG) {
                                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                                i0Var.t0(objU);
                            } else {
                                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                                i0Var.t0(objU);
                            }
                            androidx.compose.runtime.j.a(z2Var9.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                            qVar3 = qVar4;
                            i8 = i21;
                            i18 = i19;
                            a0Var3 = a0Var4;
                            kVar3 = kVar4;
                        } else {
                            i0Var.c0();
                            qVar3 = qVar2;
                            i18 = i11;
                            a0Var3 = a0Var2;
                            kVar3 = kVar2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                        }
                    }
                    i6 |= 12582912;
                    kVar2 = kVar;
                    i17 = i6;
                    if ((4793491 & i6) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i17 & 1, z)) {
                        if (i20 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i7 == 0) {
                        }
                        if (i10 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i11;
                        }
                        if (i13 != 0) {
                            a0Var4 = null;
                        } else {
                            a0Var4 = a0Var2;
                        }
                        if (i15 != 0) {
                            kVar4 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar4 = kVar2;
                        }
                        z2 z2Var10 = AndroidCompositionLocals_androidKt.b;
                        context = (Context) i0Var.k(z2Var10);
                        zG = i0Var.g(context);
                        objU = i0Var.U();
                        if (zG) {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        } else {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        }
                        androidx.compose.runtime.j.a(z2Var10.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                        qVar3 = qVar4;
                        i8 = i21;
                        i18 = i19;
                        a0Var3 = a0Var4;
                        kVar3 = kVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        i18 = i11;
                        a0Var3 = a0Var2;
                        kVar3 = kVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                    }
                }
                i6 |= 1572864;
                a0Var2 = a0Var;
                i15 = i5 & 128;
                if (i15 != 0) {
                    if ((12582912 & i4) == 0) {
                        kVar2 = kVar;
                        if (i0Var.g(kVar2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i6;
                    if ((4793491 & i6) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i17 & 1, z)) {
                        if (i20 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i7 == 0) {
                        }
                        if (i10 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i11;
                        }
                        if (i13 != 0) {
                            a0Var4 = null;
                        } else {
                            a0Var4 = a0Var2;
                        }
                        if (i15 != 0) {
                            kVar4 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar4 = kVar2;
                        }
                        z2 z2Var11 = AndroidCompositionLocals_androidKt.b;
                        context = (Context) i0Var.k(z2Var11);
                        zG = i0Var.g(context);
                        objU = i0Var.U();
                        if (zG) {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        } else {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        }
                        androidx.compose.runtime.j.a(z2Var11.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                        qVar3 = qVar4;
                        i8 = i21;
                        i18 = i19;
                        a0Var3 = a0Var4;
                        kVar3 = kVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        i18 = i11;
                        a0Var3 = a0Var2;
                        kVar3 = kVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                    }
                }
                i6 |= 12582912;
                kVar2 = kVar;
                i17 = i6;
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i17 & 1, z)) {
                    if (i20 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 == 0) {
                    }
                    if (i10 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i11;
                    }
                    if (i13 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    if (i15 != 0) {
                        kVar4 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar4 = kVar2;
                    }
                    z2 z2Var12 = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var12);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    } else {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var12.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    i8 = i21;
                    i18 = i19;
                    a0Var3 = a0Var4;
                    kVar3 = kVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i18 = i11;
                    a0Var3 = a0Var2;
                    kVar3 = kVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                }
            }
            i6 |= 196608;
            i11 = i3;
            i13 = i5 & 64;
            if (i13 != 0) {
                if ((1572864 & i4) == 0) {
                    a0Var2 = a0Var;
                    if (i0Var.g(a0Var2)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    if ((12582912 & i4) == 0) {
                        kVar2 = kVar;
                        if (i0Var.g(kVar2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i6;
                    if ((4793491 & i6) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i17 & 1, z)) {
                        if (i20 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i7 == 0) {
                        }
                        if (i10 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i11;
                        }
                        if (i13 != 0) {
                            a0Var4 = null;
                        } else {
                            a0Var4 = a0Var2;
                        }
                        if (i15 != 0) {
                            kVar4 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar4 = kVar2;
                        }
                        z2 z2Var13 = AndroidCompositionLocals_androidKt.b;
                        context = (Context) i0Var.k(z2Var13);
                        zG = i0Var.g(context);
                        objU = i0Var.U();
                        if (zG) {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        } else {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        }
                        androidx.compose.runtime.j.a(z2Var13.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                        qVar3 = qVar4;
                        i8 = i21;
                        i18 = i19;
                        a0Var3 = a0Var4;
                        kVar3 = kVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        i18 = i11;
                        a0Var3 = a0Var2;
                        kVar3 = kVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                    }
                }
                i6 |= 12582912;
                kVar2 = kVar;
                i17 = i6;
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i17 & 1, z)) {
                    if (i20 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 == 0) {
                    }
                    if (i10 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i11;
                    }
                    if (i13 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    if (i15 != 0) {
                        kVar4 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar4 = kVar2;
                    }
                    z2 z2Var14 = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var14);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    } else {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var14.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    i8 = i21;
                    i18 = i19;
                    a0Var3 = a0Var4;
                    kVar3 = kVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i18 = i11;
                    a0Var3 = a0Var2;
                    kVar3 = kVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                }
            }
            i6 |= 1572864;
            a0Var2 = a0Var;
            i15 = i5 & 128;
            if (i15 != 0) {
                if ((12582912 & i4) == 0) {
                    kVar2 = kVar;
                    if (i0Var.g(kVar2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i6;
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i17 & 1, z)) {
                    if (i20 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 == 0) {
                    }
                    if (i10 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i11;
                    }
                    if (i13 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    if (i15 != 0) {
                        kVar4 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar4 = kVar2;
                    }
                    z2 z2Var15 = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var15);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    } else {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var15.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    i8 = i21;
                    i18 = i19;
                    a0Var3 = a0Var4;
                    kVar3 = kVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i18 = i11;
                    a0Var3 = a0Var2;
                    kVar3 = kVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                }
            }
            i6 |= 12582912;
            kVar2 = kVar;
            i17 = i6;
            if ((4793491 & i6) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i17 & 1, z)) {
                if (i20 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i7 == 0) {
                }
                if (i10 != 0) {
                    i19 = 1;
                } else {
                    i19 = i11;
                }
                if (i13 != 0) {
                    a0Var4 = null;
                } else {
                    a0Var4 = a0Var2;
                }
                if (i15 != 0) {
                    kVar4 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar4 = kVar2;
                }
                z2 z2Var16 = AndroidCompositionLocals_androidKt.b;
                context = (Context) i0Var.k(z2Var16);
                zG = i0Var.g(context);
                objU = i0Var.U();
                if (zG) {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                } else {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.a(z2Var16.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                qVar3 = qVar4;
                i8 = i21;
                i18 = i19;
                a0Var3 = a0Var4;
                kVar3 = kVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                i18 = i11;
                a0Var3 = a0Var2;
                kVar3 = kVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
            }
        }
        i6 |= 3072;
        qVar2 = qVar;
        i7 = i5 & 16;
        if (i7 != 0) {
            if ((i4 & 24576) == 0) {
                i8 = i2;
                if (i0Var.e(i8)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i6 |= i9;
            }
            i10 = i5 & 32;
            if (i10 != 0) {
                if ((196608 & i4) == 0) {
                    i11 = i3;
                    if (i0Var.e(i11)) {
                        i12 = 131072;
                    } else {
                        i12 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i6 |= i12;
                }
                i13 = i5 & 64;
                if (i13 != 0) {
                    if ((1572864 & i4) == 0) {
                        a0Var2 = a0Var;
                        if (i0Var.g(a0Var2)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i6 |= i14;
                    }
                    i15 = i5 & 128;
                    if (i15 != 0) {
                        if ((12582912 & i4) == 0) {
                            kVar2 = kVar;
                            if (i0Var.g(kVar2)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i6 |= i16;
                        }
                        i17 = i6;
                        if ((4793491 & i6) != 4793490) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (i0Var.Z(i17 & 1, z)) {
                            if (i20 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i7 == 0) {
                            }
                            if (i10 != 0) {
                                i19 = 1;
                            } else {
                                i19 = i11;
                            }
                            if (i13 != 0) {
                                a0Var4 = null;
                            } else {
                                a0Var4 = a0Var2;
                            }
                            if (i15 != 0) {
                                kVar4 = androidx.compose.ui.text.style.k.b;
                            } else {
                                kVar4 = kVar2;
                            }
                            z2 z2Var17 = AndroidCompositionLocals_androidKt.b;
                            context = (Context) i0Var.k(z2Var17);
                            zG = i0Var.g(context);
                            objU = i0Var.U();
                            if (zG) {
                                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                                i0Var.t0(objU);
                            } else {
                                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                                i0Var.t0(objU);
                            }
                            androidx.compose.runtime.j.a(z2Var17.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                            qVar3 = qVar4;
                            i8 = i21;
                            i18 = i19;
                            a0Var3 = a0Var4;
                            kVar3 = kVar4;
                        } else {
                            i0Var.c0();
                            qVar3 = qVar2;
                            i18 = i11;
                            a0Var3 = a0Var2;
                            kVar3 = kVar2;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                        }
                    }
                    i6 |= 12582912;
                    kVar2 = kVar;
                    i17 = i6;
                    if ((4793491 & i6) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i17 & 1, z)) {
                        if (i20 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i7 == 0) {
                        }
                        if (i10 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i11;
                        }
                        if (i13 != 0) {
                            a0Var4 = null;
                        } else {
                            a0Var4 = a0Var2;
                        }
                        if (i15 != 0) {
                            kVar4 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar4 = kVar2;
                        }
                        z2 z2Var18 = AndroidCompositionLocals_androidKt.b;
                        context = (Context) i0Var.k(z2Var18);
                        zG = i0Var.g(context);
                        objU = i0Var.U();
                        if (zG) {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        } else {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        }
                        androidx.compose.runtime.j.a(z2Var18.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                        qVar3 = qVar4;
                        i8 = i21;
                        i18 = i19;
                        a0Var3 = a0Var4;
                        kVar3 = kVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        i18 = i11;
                        a0Var3 = a0Var2;
                        kVar3 = kVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                    }
                }
                i6 |= 1572864;
                a0Var2 = a0Var;
                i15 = i5 & 128;
                if (i15 != 0) {
                    if ((12582912 & i4) == 0) {
                        kVar2 = kVar;
                        if (i0Var.g(kVar2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i6;
                    if ((4793491 & i6) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i17 & 1, z)) {
                        if (i20 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i7 == 0) {
                        }
                        if (i10 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i11;
                        }
                        if (i13 != 0) {
                            a0Var4 = null;
                        } else {
                            a0Var4 = a0Var2;
                        }
                        if (i15 != 0) {
                            kVar4 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar4 = kVar2;
                        }
                        z2 z2Var19 = AndroidCompositionLocals_androidKt.b;
                        context = (Context) i0Var.k(z2Var19);
                        zG = i0Var.g(context);
                        objU = i0Var.U();
                        if (zG) {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        } else {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        }
                        androidx.compose.runtime.j.a(z2Var19.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                        qVar3 = qVar4;
                        i8 = i21;
                        i18 = i19;
                        a0Var3 = a0Var4;
                        kVar3 = kVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        i18 = i11;
                        a0Var3 = a0Var2;
                        kVar3 = kVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                    }
                }
                i6 |= 12582912;
                kVar2 = kVar;
                i17 = i6;
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i17 & 1, z)) {
                    if (i20 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 == 0) {
                    }
                    if (i10 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i11;
                    }
                    if (i13 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    if (i15 != 0) {
                        kVar4 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar4 = kVar2;
                    }
                    z2 z2Var110 = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var110);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    } else {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var110.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    i8 = i21;
                    i18 = i19;
                    a0Var3 = a0Var4;
                    kVar3 = kVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i18 = i11;
                    a0Var3 = a0Var2;
                    kVar3 = kVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                }
            }
            i6 |= 196608;
            i11 = i3;
            i13 = i5 & 64;
            if (i13 != 0) {
                if ((1572864 & i4) == 0) {
                    a0Var2 = a0Var;
                    if (i0Var.g(a0Var2)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    if ((12582912 & i4) == 0) {
                        kVar2 = kVar;
                        if (i0Var.g(kVar2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i6;
                    if ((4793491 & i6) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i17 & 1, z)) {
                        if (i20 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i7 == 0) {
                        }
                        if (i10 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i11;
                        }
                        if (i13 != 0) {
                            a0Var4 = null;
                        } else {
                            a0Var4 = a0Var2;
                        }
                        if (i15 != 0) {
                            kVar4 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar4 = kVar2;
                        }
                        z2 z2Var111 = AndroidCompositionLocals_androidKt.b;
                        context = (Context) i0Var.k(z2Var111);
                        zG = i0Var.g(context);
                        objU = i0Var.U();
                        if (zG) {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        } else {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        }
                        androidx.compose.runtime.j.a(z2Var111.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                        qVar3 = qVar4;
                        i8 = i21;
                        i18 = i19;
                        a0Var3 = a0Var4;
                        kVar3 = kVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        i18 = i11;
                        a0Var3 = a0Var2;
                        kVar3 = kVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                    }
                }
                i6 |= 12582912;
                kVar2 = kVar;
                i17 = i6;
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i17 & 1, z)) {
                    if (i20 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 == 0) {
                    }
                    if (i10 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i11;
                    }
                    if (i13 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    if (i15 != 0) {
                        kVar4 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar4 = kVar2;
                    }
                    z2 z2Var112 = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var112);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    } else {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var112.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    i8 = i21;
                    i18 = i19;
                    a0Var3 = a0Var4;
                    kVar3 = kVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i18 = i11;
                    a0Var3 = a0Var2;
                    kVar3 = kVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                }
            }
            i6 |= 1572864;
            a0Var2 = a0Var;
            i15 = i5 & 128;
            if (i15 != 0) {
                if ((12582912 & i4) == 0) {
                    kVar2 = kVar;
                    if (i0Var.g(kVar2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i6;
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i17 & 1, z)) {
                    if (i20 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 == 0) {
                    }
                    if (i10 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i11;
                    }
                    if (i13 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    if (i15 != 0) {
                        kVar4 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar4 = kVar2;
                    }
                    z2 z2Var113 = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var113);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    } else {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var113.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    i8 = i21;
                    i18 = i19;
                    a0Var3 = a0Var4;
                    kVar3 = kVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i18 = i11;
                    a0Var3 = a0Var2;
                    kVar3 = kVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                }
            }
            i6 |= 12582912;
            kVar2 = kVar;
            i17 = i6;
            if ((4793491 & i6) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i17 & 1, z)) {
                if (i20 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i7 == 0) {
                }
                if (i10 != 0) {
                    i19 = 1;
                } else {
                    i19 = i11;
                }
                if (i13 != 0) {
                    a0Var4 = null;
                } else {
                    a0Var4 = a0Var2;
                }
                if (i15 != 0) {
                    kVar4 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar4 = kVar2;
                }
                z2 z2Var114 = AndroidCompositionLocals_androidKt.b;
                context = (Context) i0Var.k(z2Var114);
                zG = i0Var.g(context);
                objU = i0Var.U();
                if (zG) {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                } else {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.a(z2Var114.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                qVar3 = qVar4;
                i8 = i21;
                i18 = i19;
                a0Var3 = a0Var4;
                kVar3 = kVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                i18 = i11;
                a0Var3 = a0Var2;
                kVar3 = kVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
            }
        }
        i6 |= 24576;
        i8 = i2;
        i10 = i5 & 32;
        if (i10 != 0) {
            if ((196608 & i4) == 0) {
                i11 = i3;
                if (i0Var.e(i11)) {
                    i12 = 131072;
                } else {
                    i12 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i6 |= i12;
            }
            i13 = i5 & 64;
            if (i13 != 0) {
                if ((1572864 & i4) == 0) {
                    a0Var2 = a0Var;
                    if (i0Var.g(a0Var2)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i6 |= i14;
                }
                i15 = i5 & 128;
                if (i15 != 0) {
                    if ((12582912 & i4) == 0) {
                        kVar2 = kVar;
                        if (i0Var.g(kVar2)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i6 |= i16;
                    }
                    i17 = i6;
                    if ((4793491 & i6) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i17 & 1, z)) {
                        if (i20 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i7 == 0) {
                        }
                        if (i10 != 0) {
                            i19 = 1;
                        } else {
                            i19 = i11;
                        }
                        if (i13 != 0) {
                            a0Var4 = null;
                        } else {
                            a0Var4 = a0Var2;
                        }
                        if (i15 != 0) {
                            kVar4 = androidx.compose.ui.text.style.k.b;
                        } else {
                            kVar4 = kVar2;
                        }
                        z2 z2Var115 = AndroidCompositionLocals_androidKt.b;
                        context = (Context) i0Var.k(z2Var115);
                        zG = i0Var.g(context);
                        objU = i0Var.U();
                        if (zG) {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        } else {
                            objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                            i0Var.t0(objU);
                        }
                        androidx.compose.runtime.j.a(z2Var115.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                        qVar3 = qVar4;
                        i8 = i21;
                        i18 = i19;
                        a0Var3 = a0Var4;
                        kVar3 = kVar4;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        i18 = i11;
                        a0Var3 = a0Var2;
                        kVar3 = kVar2;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                    }
                }
                i6 |= 12582912;
                kVar2 = kVar;
                i17 = i6;
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i17 & 1, z)) {
                    if (i20 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 == 0) {
                    }
                    if (i10 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i11;
                    }
                    if (i13 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    if (i15 != 0) {
                        kVar4 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar4 = kVar2;
                    }
                    z2 z2Var116 = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var116);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    } else {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var116.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    i8 = i21;
                    i18 = i19;
                    a0Var3 = a0Var4;
                    kVar3 = kVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i18 = i11;
                    a0Var3 = a0Var2;
                    kVar3 = kVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                }
            }
            i6 |= 1572864;
            a0Var2 = a0Var;
            i15 = i5 & 128;
            if (i15 != 0) {
                if ((12582912 & i4) == 0) {
                    kVar2 = kVar;
                    if (i0Var.g(kVar2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i6;
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i17 & 1, z)) {
                    if (i20 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 == 0) {
                    }
                    if (i10 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i11;
                    }
                    if (i13 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    if (i15 != 0) {
                        kVar4 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar4 = kVar2;
                    }
                    z2 z2Var117 = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var117);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    } else {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var117.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    i8 = i21;
                    i18 = i19;
                    a0Var3 = a0Var4;
                    kVar3 = kVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i18 = i11;
                    a0Var3 = a0Var2;
                    kVar3 = kVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                }
            }
            i6 |= 12582912;
            kVar2 = kVar;
            i17 = i6;
            if ((4793491 & i6) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i17 & 1, z)) {
                if (i20 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i7 == 0) {
                }
                if (i10 != 0) {
                    i19 = 1;
                } else {
                    i19 = i11;
                }
                if (i13 != 0) {
                    a0Var4 = null;
                } else {
                    a0Var4 = a0Var2;
                }
                if (i15 != 0) {
                    kVar4 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar4 = kVar2;
                }
                z2 z2Var118 = AndroidCompositionLocals_androidKt.b;
                context = (Context) i0Var.k(z2Var118);
                zG = i0Var.g(context);
                objU = i0Var.U();
                if (zG) {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                } else {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.a(z2Var118.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                qVar3 = qVar4;
                i8 = i21;
                i18 = i19;
                a0Var3 = a0Var4;
                kVar3 = kVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                i18 = i11;
                a0Var3 = a0Var2;
                kVar3 = kVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
            }
        }
        i6 |= 196608;
        i11 = i3;
        i13 = i5 & 64;
        if (i13 != 0) {
            if ((1572864 & i4) == 0) {
                a0Var2 = a0Var;
                if (i0Var.g(a0Var2)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i6 |= i14;
            }
            i15 = i5 & 128;
            if (i15 != 0) {
                if ((12582912 & i4) == 0) {
                    kVar2 = kVar;
                    if (i0Var.g(kVar2)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i6 |= i16;
                }
                i17 = i6;
                if ((4793491 & i6) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i17 & 1, z)) {
                    if (i20 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 == 0) {
                    }
                    if (i10 != 0) {
                        i19 = 1;
                    } else {
                        i19 = i11;
                    }
                    if (i13 != 0) {
                        a0Var4 = null;
                    } else {
                        a0Var4 = a0Var2;
                    }
                    if (i15 != 0) {
                        kVar4 = androidx.compose.ui.text.style.k.b;
                    } else {
                        kVar4 = kVar2;
                    }
                    z2 z2Var119 = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var119);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    } else {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var119.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    i8 = i21;
                    i18 = i19;
                    a0Var3 = a0Var4;
                    kVar3 = kVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i18 = i11;
                    a0Var3 = a0Var2;
                    kVar3 = kVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
                }
            }
            i6 |= 12582912;
            kVar2 = kVar;
            i17 = i6;
            if ((4793491 & i6) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i17 & 1, z)) {
                if (i20 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i7 == 0) {
                }
                if (i10 != 0) {
                    i19 = 1;
                } else {
                    i19 = i11;
                }
                if (i13 != 0) {
                    a0Var4 = null;
                } else {
                    a0Var4 = a0Var2;
                }
                if (i15 != 0) {
                    kVar4 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar4 = kVar2;
                }
                z2 z2Var1110 = AndroidCompositionLocals_androidKt.b;
                context = (Context) i0Var.k(z2Var1110);
                zG = i0Var.g(context);
                objU = i0Var.U();
                if (zG) {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                } else {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.a(z2Var1110.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                qVar3 = qVar4;
                i8 = i21;
                i18 = i19;
                a0Var3 = a0Var4;
                kVar3 = kVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                i18 = i11;
                a0Var3 = a0Var2;
                kVar3 = kVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
            }
        }
        i6 |= 1572864;
        a0Var2 = a0Var;
        i15 = i5 & 128;
        if (i15 != 0) {
            if ((12582912 & i4) == 0) {
                kVar2 = kVar;
                if (i0Var.g(kVar2)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i6 |= i16;
            }
            i17 = i6;
            if ((4793491 & i6) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i17 & 1, z)) {
                if (i20 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i7 == 0) {
                }
                if (i10 != 0) {
                    i19 = 1;
                } else {
                    i19 = i11;
                }
                if (i13 != 0) {
                    a0Var4 = null;
                } else {
                    a0Var4 = a0Var2;
                }
                if (i15 != 0) {
                    kVar4 = androidx.compose.ui.text.style.k.b;
                } else {
                    kVar4 = kVar2;
                }
                z2 z2Var1111 = AndroidCompositionLocals_androidKt.b;
                context = (Context) i0Var.k(z2Var1111);
                zG = i0Var.g(context);
                objU = i0Var.U();
                if (zG) {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                } else {
                    objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.j.a(z2Var1111.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
                qVar3 = qVar4;
                i8 = i21;
                i18 = i19;
                a0Var3 = a0Var4;
                kVar3 = kVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                i18 = i11;
                a0Var3 = a0Var2;
                kVar3 = kVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
            }
        }
        i6 |= 12582912;
        kVar2 = kVar;
        i17 = i6;
        if ((4793491 & i6) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i17 & 1, z)) {
            if (i20 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            if (i7 == 0) {
            }
            if (i10 != 0) {
                i19 = 1;
            } else {
                i19 = i11;
            }
            if (i13 != 0) {
                a0Var4 = null;
            } else {
                a0Var4 = a0Var2;
            }
            if (i15 != 0) {
                kVar4 = androidx.compose.ui.text.style.k.b;
            } else {
                kVar4 = kVar2;
            }
            z2 z2Var1112 = AndroidCompositionLocals_androidKt.b;
            context = (Context) i0Var.k(z2Var1112);
            zG = i0Var.g(context);
            objU = i0Var.U();
            if (zG) {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                i0Var.t0(objU);
            } else {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.a(z2Var1112.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1306893973, new in.swiggy.android.compose.instamart.print.composable.common.b(str, textStyleV2, textColor, qVar4, i21, i19, a0Var4, kVar4), i0Var), i0Var, 56);
            qVar3 = qVar4;
            i8 = i21;
            i18 = i19;
            a0Var3 = a0Var4;
            kVar3 = kVar4;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            i18 = i11;
            a0Var3 = a0Var2;
            kVar3 = kVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b9(str, textStyleV2, textColor, qVar3, i8, i18, a0Var3, kVar3, i4, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    public static final void c(String str, in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        boolean z;
        androidx.compose.ui.q qVar3;
        y1 y1VarW;
        androidx.compose.ui.q qVar4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1563526647);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(yVar) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 == 0) {
            if ((i2 & 384) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i5 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                b(str, yVar.f72723g, yVar.f72724h, qVar4, 1, 0, null, androidx.compose.ui.text.style.k.f8661d, i0Var, (i4 & 14) | 12607488 | ((i4 << 3) & 7168), 96);
                qVar3 = qVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new y0(str, yVar, qVar3, i2, i3, 16);
            }
        }
        i4 |= 384;
        qVar2 = qVar;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i5 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            b(str, yVar.f72723g, yVar.f72724h, qVar4, 1, 0, null, androidx.compose.ui.text.style.k.f8661d, i0Var, (i4 & 14) | 12607488 | ((i4 << 3) & 7168), 96);
            qVar3 = qVar4;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(str, yVar, qVar3, i2, i3, 16);
        }
    }

    public static final void d(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(612815416);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.im.componentkit.g.im_ck_ad_text);
            TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            b(strA, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVar, wVar.z0(), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9)), 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, 1.0f, 2), 1, 0, null, null, i0Var, 25008, 224);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.e0(qVar, i2, 14);
        }
    }

    public static final void e(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.l lVar, final float f2, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        long jR0;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1530066617);
        int i3 = (i0Var.g(lVar) ? 4 : 2) | i2 | (i0Var.d(f2) ? 32 : 16);
        final int i4 = 1;
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            if (lVar.f72665f) {
                i0Var.j0(273449992);
                w(lVar, f2, i0Var, i3 & 126);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(lVar, f2, i2, i5) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.e

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72457a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.kit.l b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ float f72458c;

                        {
                            this.f72457a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f72457a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    y.e(this.b, this.f72458c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    y.e(this.b, this.f72458c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                i0Var.j0(220727579);
                i0Var.s(false);
                Integer num = lVar.f72664e;
                androidx.compose.ui.graphics.a0 a0Var = num != null ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(num.intValue())) : null;
                if (a0Var == null) {
                    i0Var.j0(-1515193990);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jR0 = wVar.r0();
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1515196160);
                    i0Var.s(false);
                    jR0 = a0Var.f7017a;
                }
                androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 18.0f), androidx.compose.foundation.shape.g.b(3.0f)), jR0, androidx.compose.ui.graphics.i0.b), 6.0f, 2.0f, 6.0f, 2.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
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
                String str = lVar.b;
                if (str == null || StringsKt.T(str)) {
                    str = null;
                }
                if (str == null) {
                    i0Var.j0(-2082210518);
                } else {
                    i0Var.j0(-2082210517);
                    coil.compose.l.a(str, null, n2.o(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 12.0f), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1573296, 952);
                }
                i0Var.s(false);
                b(lVar.f72661a, lVar.f72662c, lVar.f72663d, null, 1, 2, null, null, i0Var, 221184, 200);
                i0Var = i0Var;
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(lVar, f2, i2, i4) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.e

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72457a;
                public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.kit.l b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f72458c;

                {
                    this.f72457a = i4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = this.f72457a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i6) {
                        case 0:
                            y.e(this.b, this.f72458c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            y.e(this.b, this.f72458c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void f(in.swiggy.android.widget.grid.open.item.v4.compose.kit.k kVar, Function1 function1, y2 y2Var, Function1 function2, Function1 function3, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function1 function4;
        androidx.compose.runtime.i0 i0Var;
        String strO;
        androidx.compose.ui.q qVarB;
        in.swiggy.android.widget.compose.kit.x xVar;
        kotlin.reflect.f fVar;
        Object obj;
        r0 r0Var;
        boolean z;
        Object obj2;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.k kVar2 = kVar;
        kVar2.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1812771392);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(kVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(y2Var) ? 256 : 128;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.i(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (i4 & 73875) != 73874)) {
            int i5 = i4 & 14;
            in.swiggy.android.widget.compose.kit.x xVarD = in.swiggy.android.restaurantlistingpage.repeatitems.e.D(kVar2, function3, i0Var2, ((i4 >> 9) & 112) | i5);
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar = kVar2.f72657j;
            String str = kVar2.r;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar = kVar2.f72654g;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.m mVar2 = kVar2.f72653f;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.z zVar = kVar2.f72652e;
            boolean zB = B(nVar, yVar, kVar2.s);
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.r rVar = yVar.f72727k;
            String strI = yVar.f72718a;
            boolean zG = i0Var2.g(str);
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            Object obj3 = objU;
            if (zG || objU == w0Var) {
                h1 h1VarP = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var2.t0(h1VarP);
                obj3 = h1VarP;
            }
            h1 h1Var = (h1) obj3;
            r0 r0VarC = C(str, kVar2.f72655h.f72677f, ((Boolean) h1Var.getValue()).booleanValue(), i0Var2);
            u1 u1VarD = q0.d(q0.c(kVar2.f72651d), i0Var2);
            String str2 = zVar.f72730a;
            String str3 = zVar.f72730a;
            boolean z2 = mVar2.f72666a;
            boolean z3 = mVar2.f72666a;
            boolean zH = i0Var2.h(z2) | i0Var2.g(str2) | i0Var2.g(strI) | i0Var2.g(rVar != null ? Integer.valueOf(rVar.f72685a) : null);
            Object objU2 = i0Var2.U();
            if (zH || objU2 == w0Var) {
                if (z3) {
                    if (strI == null) {
                        strI = rVar != null ? androidx.camera.camera2.internal.l.i(rVar.f72685a, "₹") : null;
                        if (strI == null) {
                            strI = "";
                        }
                    }
                    strO = defpackage.w.m(str3, ", ", strI);
                } else {
                    strO = androidx.camera.camera2.internal.l.o(str3, ", sold out");
                }
                objU2 = strO;
                i0Var2.t0(objU2);
            }
            String str4 = (String) objU2;
            androidx.compose.ui.q qVarE = n2.e(qVar, 1.0f);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (zB) {
                i0Var2.j0(647992458);
                boolean zI = i0Var2.i(xVarD);
                Object objU3 = i0Var2.U();
                if (zI || objU3 == w0Var) {
                    z = false;
                    c cVar = new c(xVarD, false ? 1 : 0);
                    i0Var2.t0(cVar);
                    obj2 = cVar;
                } else {
                    z = false;
                    obj2 = objU3;
                }
                qVarB = j1.b(nVar2, (Function1) obj2);
                i0Var2.s(z);
            } else {
                i0Var2.j0(1683476872);
                i0Var2.s(false);
                qVarB = nVar2;
            }
            androidx.compose.ui.q qVarThen = qVarE.then(qVarB);
            boolean zG2 = i0Var2.g(str4) | (i5 == 4);
            Object objU4 = i0Var2.U();
            Object obj4 = objU4;
            if (zG2 || objU4 == w0Var) {
                in.swiggy.android.widget.animated.carousel.compose.factory.a aVar = new in.swiggy.android.widget.animated.carousel.compose.factory.a(8, str4, kVar2);
                i0Var2.t0(aVar);
                obj4 = aVar;
            }
            androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarThen, false, (Function1) obj4);
            androidx.compose.ui.semantics.k kVar3 = new androidx.compose.ui.semantics.k(0);
            int i6 = i4 & 112;
            boolean zG3 = i0Var2.g(u1VarD) | (i6 == 32);
            Object objU5 = i0Var2.U();
            Object obj5 = objU5;
            if (zG3 || objU5 == w0Var) {
                j jVar = new j(u1VarD, function1, 0);
                i0Var2.t0(jVar);
                obj5 = jVar;
            }
            androidx.compose.ui.q qVarThen2 = com.google.android.gms.ads.y.j(in.swiggy.android.swiggylynx.utils.f.f(qVarB2, kVar3, (Function0) obj5, 7), z3 ? 1.0f : 0.5f).then((androidx.compose.ui.q) u1VarD.f1238c);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarThen2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function9);
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar = kVar2.f72651d;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar3 = kVar2.f72657j;
            boolean z4 = kVar2.f72658k;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar2 = kVar2.f72656i;
            Integer num = kVar2.t;
            OpenItemV4Classifier openItemV4Classifier = zVar.f72732d;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.m mVar3 = kVar2.f72653f;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.o oVar = kVar2.f72655h;
            if (zB) {
                i0Var2.j0(1456512009);
                boolean zI2 = i0Var2.i(xVarD);
                Object objU6 = i0Var2.U();
                if (zI2 || objU6 == w0Var) {
                    xVar = xVarD;
                    objU6 = new OpenItemV4CardKt$OpenItemV4Card$6$1$1(1, xVar, in.swiggy.android.widget.compose.kit.x.class, "onPrimaryPositioned", "onPrimaryPositioned(Landroidx/compose/ui/geometry/Rect;)V", 0);
                    i0Var2.t0(objU6);
                } else {
                    xVar = xVarD;
                }
                fVar = (kotlin.reflect.f) objU6;
                i0Var2.s(false);
            } else {
                xVar = xVarD;
                i0Var2.j0(1456551719);
                i0Var2.s(false);
                fVar = null;
            }
            boolean z5 = u1VarD.b;
            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
            boolean z6 = kVar2.s;
            Function1 function10 = (Function1) fVar;
            boolean zG4 = i0Var2.g(h1Var);
            Object objU7 = i0Var2.U();
            if (zG4 || objU7 == w0Var) {
                in.swiggy.android.dls.compose.filterchip.dropdown.k kVar4 = new in.swiggy.android.dls.compose.filterchip.dropdown.k(23, h1Var);
                i0Var2.t0(kVar4);
                obj = kVar4;
            } else {
                obj = objU7;
            }
            in.swiggy.android.widget.compose.kit.x xVar2 = xVar;
            k(tVar, nVar3, z4, qVar2, openItemV4Classifier, mVar3, oVar, function1, function10, num, (Function1) obj, z5, zBooleanValue, z6, i0Var2, (i4 << 18) & 29360128);
            function4 = function1;
            androidx.compose.runtime.i0 i0Var3 = i0Var2;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var3, 0);
            int iHashCode2 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarO);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, a0VarA2, function5);
            androidx.compose.runtime.j.r(i0Var3, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var3, function7, i0Var3, function8);
            androidx.compose.runtime.j.r(i0Var3, qVarD2, function9);
            String str5 = mVar2.b;
            if (str5 == null) {
                i0Var3.j0(326600978);
                i0Var3.s(false);
            } else {
                i0Var3.j0(326600979);
                b(str5, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, 2, null, null, i0Var3, 221616, 200);
                com.swiggy.gandalf.widgets.v2.h.D(nVar2, 2.0f, i0Var3, false);
            }
            kVar2 = kVar;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0 a0Var = kVar2.f72659l;
            if (a0Var == null) {
                i0Var3.j0(327013960);
            } else {
                i0Var3.j0(327013961);
                s(a0Var, false, 2.0f, i0Var3, 432, 0);
            }
            i0Var3.s(false);
            q(48, i0Var3, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), str3);
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.l lVar = kVar2.f72660m;
            if (lVar == null) {
                i0Var3.j0(327556088);
                i0Var3.s(false);
                r0Var = r0VarC;
            } else {
                i0Var3.j0(327556089);
                r0Var = r0VarC;
                e(lVar, r0Var.f72786a, i0Var3, 0);
                i0Var3.s(false);
            }
            p(kVar2, i0Var3, i5);
            l(kVar2.o, y2Var, 6.0f, i0Var3, ((i4 >> 3) & 112) | 384, 0);
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar2 = kVar2.f72654g;
            float f2 = kVar2.o.isEmpty() ? 8.0f : 2.0f;
            boolean zI3 = i0Var3.i(xVar2);
            Object objU8 = i0Var3.U();
            if (zI3 || objU8 == w0Var) {
                objU8 = new OpenItemV4CardKt$OpenItemV4Card$6$3$4$1(1, xVar2, in.swiggy.android.widget.compose.kit.x.class, "onSecondaryPositioned", "onSecondaryPositioned(Landroidx/compose/ui/geometry/Rect;)V", 0);
                i0Var3.t0(objU8);
            }
            n(yVar2, f2, true, (Function1) ((kotlin.reflect.f) objU8), kVar2.s, kVar2.u, r0Var.b, false, i0Var3, 384, 128);
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.p pVar = kVar2.p;
            if (pVar == null) {
                i0Var3.j0(328330933);
            } else {
                i0Var3.j0(328330934);
                boolean zG5 = i0Var3.g(pVar) | (i6 == 32);
                Object objU9 = i0Var3.U();
                Object obj6 = objU9;
                if (zG5 || objU9 == w0Var) {
                    in.swiggy.android.widget.cart.crouton.compose.p pVar2 = new in.swiggy.android.widget.cart.crouton.compose.p(12, (Object) pVar, (Object) function4);
                    i0Var3.t0(pVar2);
                    obj6 = pVar2;
                }
                h(pVar, (Function0) obj6, i0Var3, 0);
            }
            i0Var3.s(false);
            String str6 = kVar2.q;
            if (str6 == null || StringsKt.T(str6)) {
                str6 = null;
            }
            if (str6 == null) {
                i0Var3.j0(328673142);
            } else {
                i0Var3.j0(328673143);
                j(str6, i0Var3, 0);
            }
            i0Var3.s(false);
            i0Var3.s(true);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            function4 = function1;
            i0Var2.c0();
            i0Var = i0Var2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(kVar2, function4, y2Var, function2, function3, qVar, i2, 14);
        }
    }

    public static final void g(final OpenItemV4Classifier openItemV4Classifier, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        Pair pair;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(851752369);
        int i3 = (i0Var.e(openItemV4Classifier == null ? -1 : openItemV4Classifier.ordinal()) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        final int i4 = 1;
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int i6 = openItemV4Classifier == null ? -1 : x.b[openItemV4Classifier.ordinal()];
            if (i6 != -1) {
                if (i6 == 1) {
                    pair = new Pair(Integer.valueOf(in.swiggy.android.dls.i.dls_ic_veg_12dp), Integer.valueOf(in.swiggy.dls.im.componentkit.c.veg_classifier_bg));
                } else if (i6 == 2) {
                    pair = new Pair(Integer.valueOf(in.swiggy.android.dls.i.dls_ic_non_veg_12dp), Integer.valueOf(in.swiggy.dls.im.componentkit.c.veg_classifier_bg));
                } else {
                    if (i6 != 3) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    pair = new Pair(Integer.valueOf(in.swiggy.dls.im.componentkit.c.egg_tag), Integer.valueOf(in.swiggy.dls.im.componentkit.c.egg_classifier_bg));
                }
                int iIntValue = ((Number) pair.f87263a).intValue();
                int iIntValue2 = ((Number) pair.b).intValue();
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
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
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(iIntValue2, i0Var, 0);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.foundation.p.a(cVarA0, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(wVar.Q1(), 5), i0Var, 56, 60);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(iIntValue, i0Var, 0), openItemV4Classifier.name(), androidx.compose.foundation.layout.k.n(androidx.compose.ui.n.b, 3.0f, 11.0f, 9.0f, 3.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 392, 120);
                i0Var.s(true);
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2(openItemV4Classifier, qVar, i2, i5) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.r

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72784a;
                        public final /* synthetic */ OpenItemV4Classifier b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.q f72785c;

                        {
                            this.f72784a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i7 = this.f72784a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i7) {
                                case 0:
                                    y.g(this.b, this.f72785c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    y.g(this.b, this.f72785c, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2(openItemV4Classifier, qVar, i2, i4) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.r

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72784a;
                public final /* synthetic */ OpenItemV4Classifier b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f72785c;

                {
                    this.f72784a = i4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = this.f72784a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            y.g(this.b, this.f72785c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            y.g(this.b, this.f72785c, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void h(in.swiggy.android.widget.grid.open.item.v4.compose.kit.p pVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        Function2 function2;
        Function0 function1;
        Function2 function3;
        Function2 function4;
        androidx.compose.runtime.i0 i0Var2;
        Function0 function5;
        androidx.compose.ui.n nVar;
        Function1 function6;
        float f2;
        androidx.compose.ui.q qVarK;
        boolean z;
        pVar.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(356055093);
        int i3 = i2 | (i0Var3.g(pVar) ? 4 : 2) | (i0Var3.i(function0) ? 32 : 16);
        if (i0Var3.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function7);
            } else {
                i0Var3.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function12);
            String str = pVar.b;
            String str2 = pVar.f72679c;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                i0Var3.j0(-854204517);
                i0Var3.s(false);
                function3 = function9;
                function2 = function10;
                function4 = function12;
                i0Var2 = i0Var3;
                function1 = function7;
            } else {
                i0Var3.j0(-854204516);
                function2 = function10;
                function1 = function7;
                String str3 = str;
                function3 = function9;
                function4 = function12;
                b(str3, pVar.f72682f, pVar.f72683g, null, 1, 2, null, null, i0Var3, 221184, 200);
                i0Var2 = i0Var3;
                i0Var2.s(false);
            }
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            if (str2 == 0 || StringsKt.T(str2)) {
                function5 = function1;
                nVar = nVar2;
                function6 = function11;
                f2 = 1.0f;
                qVarK = nVar;
            } else {
                Function0 function13 = function1;
                nVar = nVar2;
                function6 = function11;
                function5 = function13;
                f2 = 1.0f;
                qVarK = androidx.compose.foundation.p.k(nVar, false, null, new androidx.compose.ui.semantics.k(0), null, function0, 11);
            }
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarK);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function5);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function8);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function2, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function4);
            androidx.compose.runtime.i0 i0Var4 = i0Var2;
            b(pVar.f72678a, pVar.f72680d, pVar.f72681e, null, 2, 2, null, null, i0Var4, 221184, 200);
            i0Var = i0Var4;
            if (str2 == 0 || StringsKt.T(str2)) {
                z = false;
                i0Var.j0(868808807);
            } else {
                i0Var.j0(948391108);
                n1.a(i0Var, n2.p(nVar, 4.0f, f2));
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_chevron_right_8dp, i0Var, 0), null, n2.p(nVar, 5.0f, 8.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(pVar.f72681e, i0Var), 5), i0Var, 440, 56);
                i0Var = i0Var;
                z = false;
            }
            i0Var.s(z);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var = i0Var3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.e0(pVar, function0, i2, 7);
        }
    }

    public static final void i(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar, Function0 function0, androidx.compose.ui.q qVar2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        w0 w0Var;
        h1 h1Var;
        h1 h1Var2;
        com.airbnb.lottie.j jVar;
        com.airbnb.lottie.compose.f fVar;
        com.airbnb.lottie.compose.l lVar;
        com.airbnb.lottie.compose.f fVar2;
        com.airbnb.lottie.compose.l lVar2;
        qVar.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-67726042);
        int i3 = i2 | (i0Var2.g(qVar) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | (i0Var2.g(qVar2) ? 256 : 128);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            final int i4 = in.swiggy.dls.im.componentkit.f.add_wishlist_webp;
            final int i5 = in.swiggy.dls.im.componentkit.f.remove_wishlist_webp;
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(i4), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.l lVarG2 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(i5), null, i0Var2, 0, 62);
            boolean z = qVar.b;
            int i6 = z ? i5 : i4;
            Object objU = i0Var2.U();
            w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var2) {
                objU = androidx.compose.runtime.j.p(i6);
                i0Var2.t0(objU);
            }
            final g1 g1Var = (g1) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var2) {
                objU2 = androidx.compose.runtime.j.p(0);
                i0Var2.t0(objU2);
            }
            final g1 g1Var2 = (g1) objU2;
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var2) {
                objU3 = androidx.compose.runtime.j.p(0);
                i0Var2.t0(objU3);
            }
            g1 g1Var3 = (g1) objU3;
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var2) {
                objU4 = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU4);
            }
            final h1 h1Var3 = (h1) objU4;
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var2) {
                objU5 = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU5);
            }
            h1 h1Var4 = (h1) objU5;
            Object objU6 = i0Var2.U();
            if (objU6 == w0Var2) {
                objU6 = com.airbnb.lottie.compose.a.c(z, i0Var2);
            }
            h1 h1Var5 = (h1) objU6;
            Object objU7 = i0Var2.U();
            if (objU7 == w0Var2) {
                objU7 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var2.t0(objU7);
            }
            h1 h1Var6 = (h1) objU7;
            h1 h1VarW = androidx.compose.runtime.t.w(function0, i0Var2);
            final View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            PointF pointF = com.airbnb.lottie.b0.f14127a;
            com.airbnb.lottie.compose.t tVarC = com.airbnb.lottie.compose.b.c(new com.airbnb.lottie.compose.u[]{com.airbnb.lottie.compose.b.d(4, 0, new String[]{"PDP_border", "**", "Stroke 1"}, i0Var2, 54)}, i0Var2);
            String str = z ? "Remove from wishlist" : "Add to wishlist";
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean bool = (Boolean) h1Var4.getValue();
            int i7 = i3 & 14;
            String str2 = str;
            boolean zE = (i7 == 4) | i0Var2.e(i5) | i0Var2.e(i4);
            Object objU8 = i0Var2.U();
            if (zE || objU8 == w0Var2) {
                w0Var = w0Var2;
                h1Var = h1Var4;
                objU8 = new OpenItemV4CardKt$OpenItemV4FavouriteButton$1$1(qVar, i5, i4, h1Var, h1Var5, g1Var, g1Var3, null);
                i0Var2.t0(objU8);
            } else {
                w0Var = w0Var2;
                h1Var = h1Var4;
            }
            androidx.compose.runtime.j.i(boolValueOf, bool, (Function2) objU8, i0Var2);
            s2 s2Var = (s2) g1Var;
            i0Var2.g0(-660130165, Integer.valueOf(s2Var.i()));
            com.airbnb.lottie.compose.f fVarB = com.airbnb.lottie.compose.b.b(i0Var2);
            com.airbnb.lottie.j value = s2Var.i() == i4 ? lVarG.getValue() : lVarG2.getValue();
            Integer numValueOf = Integer.valueOf(((s2) g1Var3).i());
            boolean zI = i0Var2.i(value) | i0Var2.g(fVarB);
            Object objU9 = i0Var2.U();
            if (zI || objU9 == w0Var) {
                h1Var2 = h1Var6;
                com.airbnb.lottie.j jVar2 = value;
                objU9 = new OpenItemV4CardKt$OpenItemV4FavouriteButton$2$1(jVar2, fVarB, h1Var3, h1Var2, null);
                jVar = jVar2;
                fVar = fVarB;
                i0Var2.t0(objU9);
            } else {
                jVar = value;
                fVar = fVarB;
                h1Var2 = h1Var6;
            }
            androidx.compose.runtime.j.i(jVar, numValueOf, (Function2) objU9, i0Var2);
            Integer numValueOf2 = Integer.valueOf(((s2) g1Var2).i());
            boolean zG = i0Var2.g(lVarG) | i0Var2.g(lVarG2) | i0Var2.g(fVar) | i0Var2.g(h1VarW);
            Object objU10 = i0Var2.U();
            if (zG || objU10 == w0Var) {
                lVar = lVarG;
                com.airbnb.lottie.compose.f fVar3 = fVar;
                OpenItemV4CardKt$OpenItemV4FavouriteButton$3$1 openItemV4CardKt$OpenItemV4FavouriteButton$3$1 = new OpenItemV4CardKt$OpenItemV4FavouriteButton$3$1(fVar3, g1Var2, h1Var3, lVar, lVarG2, h1Var2, h1Var, h1VarW, null);
                fVar2 = fVar3;
                lVar2 = lVarG2;
                i0Var2.t0(openItemV4CardKt$OpenItemV4FavouriteButton$3$1);
                objU10 = openItemV4CardKt$OpenItemV4FavouriteButton$3$1;
            } else {
                fVar2 = fVar;
                lVar2 = lVarG2;
                lVar = lVarG;
            }
            androidx.compose.runtime.j.g(i0Var2, numValueOf2, (Function2) objU10);
            androidx.compose.ui.q qVarP = n2.p(qVar2, 30.0f, 38.0f);
            boolean zG2 = i0Var2.g(str2);
            Object objU11 = i0Var2.U();
            if (zG2 || objU11 == w0Var) {
                objU11 = new in.swiggy.android.header_widget.c(str2, 17);
                i0Var2.t0(objU11);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarP, false, (Function1) objU11);
            boolean z2 = (((Boolean) h1Var2.getValue()).booleanValue() || lVar.getValue() == null || lVar2.getValue() == null) ? false : true;
            androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
            boolean zI2 = i0Var2.i(view) | (i7 == 4) | i0Var2.e(i4) | i0Var2.e(i5);
            Object objU12 = i0Var2.U();
            if (zI2 || objU12 == w0Var) {
                final h1 h1Var7 = h1Var2;
                Function0 function1 = new Function0() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                        boolean z3 = qVar.b;
                        h1Var3.setValue(Boolean.valueOf(!z3));
                        h1Var7.setValue(Boolean.TRUE);
                        ((s2) g1Var).j(!z3 ? i4 : i5);
                        s2 s2Var2 = (s2) g1Var2;
                        s2Var2.j(s2Var2.i() + 1);
                        return Unit.f87273a;
                    }
                };
                i0Var2.t0(function1);
                objU12 = function1;
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarB, z2, null, kVar, null, (Function0) objU12, 10);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            com.airbnb.lottie.j jVarF = fVar2.f();
            if (jVarF == null) {
                jVarF = jVar;
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.f3607c, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 6);
            boolean zG3 = i0Var2.g(fVar2);
            Object objU13 = i0Var2.U();
            if (zG3 || objU13 == w0Var) {
                objU13 = new in.swiggy.android.compose.search.cart.b(fVar2, 5);
                i0Var2.t0(objU13);
            }
            com.airbnb.lottie.compose.c.c(jVarF, (Function0) objU13, qVarO, false, false, false, false, null, false, tVarC, null, null, false, false, null, null, false, i0Var2, 1073742208, 0, 130552);
            i0Var = i0Var2;
            i0Var.s(true);
            i0Var.s(false);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(qVar, function0, qVar2, i2, 18);
        }
    }

    public static final void j(String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-933517862);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.quantity_left, i0Var, 0), null, n2.p(nVar, 17.0f, 12.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            b(str, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, 2, null, null, i0Var, (i3 & 14) | 224688, 192);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 17);
        }
    }

    public static final void k(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar, final in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar, final boolean z, final in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar, final OpenItemV4Classifier openItemV4Classifier, final in.swiggy.android.widget.grid.open.item.v4.compose.kit.m mVar, final in.swiggy.android.widget.grid.open.item.v4.compose.kit.o oVar, final Function1 function1, final Function1 function2, final Integer num, final Function1 function3, final boolean z2, final boolean z3, final boolean z4, androidx.compose.runtime.m mVar2, final int i2) {
        int i3;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar2;
        boolean z5;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(-1182919492);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(tVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            nVar2 = nVar;
            i3 |= i0Var.g(nVar2) ? 32 : 16;
        } else {
            nVar2 = nVar;
        }
        if ((i2 & 384) == 0) {
            z5 = z;
            i3 |= i0Var.h(z5) ? 256 : 128;
        } else {
            z5 = z;
        }
        if ((i2 & 3072) == 0) {
            qVar2 = qVar;
            i3 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            qVar2 = qVar;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.e(openItemV4Classifier == null ? -1 : openItemV4Classifier.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.g(mVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= i0Var.g(oVar) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= i0Var.i(function1) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= i0Var.i(function2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= i0Var.g(num) ? 536870912 : 268435456;
        }
        if (i0Var.Z(i3 & 1, ((i3 & 306783379) == 306783378 && (((((i0Var.i(function3) ? (char) 4 : (char) 2) | (i0Var.h(z2) ? SafeJsonPrimitive.NULL_CHAR : (char) 16)) | (i0Var.h(z3) ? 256 : 128)) | (i0Var.h(z4) ? Barcode.FORMAT_PDF417 : 1024)) & 1171) == 1170) ? false : true)) {
            androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.c.a(0.8515712f, n2.e(androidx.compose.ui.n.b, 1.0f), false);
            qVarA.getClass();
            if (num != null) {
                qVarA = androidx.compose.ui.draw.h.b(qVarA, new in.swiggy.android.widget.faq.compose.a(num, 6));
            }
            final in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar3 = nVar2;
            final boolean z6 = z5;
            final in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar3 = qVar2;
            androidx.compose.foundation.layout.z2.a(qVarA, null, false, androidx.compose.runtime.internal.g.d(-322557166, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.t
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r13v1 */
                /* JADX WARN: Type inference failed for: r13v10, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r13v16 */
                /* JADX WARN: Type inference failed for: r13v17 */
                /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
                /* JADX WARN: Type inference failed for: r13v9 */
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.ui.q qVarA2;
                    androidx.compose.foundation.layout.k0 k0Var;
                    androidx.compose.ui.n nVar4;
                    boolean z7;
                    androidx.compose.runtime.i0 i0Var2;
                    ?? r13;
                    int i4;
                    ?? r14;
                    boolean z8;
                    androidx.compose.runtime.i0 i0Var3;
                    boolean z9;
                    androidx.compose.ui.q qVarA3;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6884g;
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar3).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar3;
                    if (i0Var4.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float f2 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(yVar.d() - 28.0f))).f8729a;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.t tVar2 = tVar;
                        boolean zC = q0.c(tVar2);
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.s sVar = tVar2.f72694e;
                        boolean z10 = tVar2.f72692c;
                        androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
                        androidx.compose.foundation.layout.k0 k0Var2 = n2.f3607c;
                        androidx.compose.ui.n nVar5 = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarThen = k0Var2.then((zC || !z10) ? androidx.compose.ui.draw.n.a(nVar5, fVarB) : nVar5);
                        if (!z10 || zC) {
                            i0Var4.j0(-1458038664);
                            i0Var4.s(false);
                            qVarA2 = nVar5;
                        } else {
                            i0Var4.j0(-1458144374);
                            qVarA2 = y.A(nVar5, sVar, fVarB, i0Var4, 0);
                            i0Var4.s(false);
                        }
                        androidx.compose.ui.q qVarThen2 = qVarThen.then(qVarA2);
                        i0Var4.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var4.s(false);
                        androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarThen2, 1.0f, wVar.l1(), fVarB);
                        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
                        int iHashCode = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var4.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var4, qVarF);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function0);
                        } else {
                            i0Var4.w0();
                        }
                        Function2 function4 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var4, z0VarD, function4);
                        Function2 function5 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var4, kVarM, function5);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function6 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var4, numValueOf, function6);
                        Function1 function7 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var4, function7);
                        Function2 function8 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var4, qVarD, function8);
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.o oVar2 = oVar;
                        if (z10) {
                            i0Var4.j0(1543098351);
                            boolean z11 = oVar2.f72677f;
                            boolean z12 = !zC;
                            if (zC) {
                                i0Var4.j0(1019622841);
                                qVarA3 = y.A(nVar5, sVar, null, i0Var4, 2);
                                z9 = false;
                                i0Var4.s(false);
                            } else {
                                z9 = false;
                                i0Var4.j0(1019624064);
                                i0Var4.s(false);
                                qVarA3 = nVar5;
                            }
                            androidx.compose.ui.q qVarThen3 = k0Var2.then(qVarA3);
                            z7 = z9;
                            k0Var = k0Var2;
                            nVar4 = nVar5;
                            q0.a(tVar2, z2, z3, z11, z12, qVarThen3, i0Var4, 0);
                            i0Var2 = i0Var4;
                        } else {
                            k0Var = k0Var2;
                            nVar4 = nVar5;
                            z7 = false;
                            i0Var4.j0(1520325162);
                            i0Var2 = i0Var4;
                        }
                        i0Var2.s(z7);
                        i0Var2.s(true);
                        boolean z13 = z6;
                        OpenItemV4Classifier openItemV4Classifier2 = openItemV4Classifier;
                        androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
                        if (z13) {
                            i0Var2.j0(-1457261742);
                            r13 = 0;
                            y.d(androidx.compose.foundation.layout.k.o(wVar2.a(nVar4, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, openItemV4Classifier2 == null ? 5.0f : 20.0f, 7), i0Var2, 0);
                        } else {
                            r13 = 0;
                            i0Var2.j0(-1480596496);
                        }
                        i0Var2.s(r13);
                        y.g(openItemV4Classifier2, wVar2.a(nVar4, gVar), i0Var2, r13);
                        long j2 = oVar2.f72675d;
                        int i5 = oVar2.f72673a;
                        androidx.compose.runtime.i0 i0Var5 = i0Var2;
                        y.z(j2, oVar2.f72676e, z4, null, function3, i0Var5, 0);
                        androidx.compose.runtime.i0 i0Var6 = i0Var5;
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar6 = nVar3;
                        if (nVar6 == null) {
                            i0Var6.j0(-1456032314);
                        } else {
                            i0Var6.j0(-1456032313);
                            androidx.compose.ui.q qVarA4 = androidx.compose.ui.draw.n.a(k0Var, androidx.compose.foundation.shape.g.b(8.0f));
                            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar2, false);
                            int iHashCode2 = Long.hashCode(i0Var6.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var6.m();
                            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var6, qVarA4);
                            i0Var6.n0();
                            if (i0Var6.S) {
                                i0Var6.l(function0);
                            } else {
                                i0Var6.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var6, z0VarD2, function4);
                            androidx.compose.runtime.j.r(i0Var6, kVarM2, function5);
                            androidx.activity.a.u(iHashCode2, i0Var6, function6, i0Var6, function7);
                            androidx.compose.runtime.j.r(i0Var6, qVarD2, function8);
                            y.t(nVar6, new androidx.compose.ui.unit.g(f2), n1.g(nVar4, 6.0f, 6.0f), function2, i0Var6, 3078);
                            i0Var6.s(true);
                        }
                        i0Var6.s(false);
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.q qVar4 = qVar3;
                        boolean z14 = qVar4.f72684a;
                        Function1 function9 = function1;
                        Object obj4 = androidx.compose.runtime.l.f6605a;
                        if (z14) {
                            i0Var6.j0(-1455548620);
                            boolean zG = i0Var6.g(function9);
                            Object objU = i0Var6.U();
                            if (zG || objU == obj4) {
                                objU = new in.swiggy.android.widget.entity.masthead.compose.e(12, function9);
                                i0Var6.t0(objU);
                            }
                            r14 = 0;
                            y.i(qVar4, (Function0) objU, n1.g(wVar2.a(nVar4, androidx.compose.ui.b.f6880c), 2.0f, -3.0f), i0Var6, 0);
                            i0Var6.s(false);
                            i4 = -1480596496;
                        } else {
                            i4 = -1480596496;
                            r14 = 0;
                            i0Var6.j0(-1480596496);
                            i0Var6.s(false);
                        }
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.m mVar4 = mVar;
                        if (mVar4.f72666a) {
                            i0Var6.j0(i4);
                        } else {
                            i0Var6.j0(-1455202722);
                            y.v(i0Var6, r14);
                        }
                        i0Var6.s(r14);
                        if (mVar4.f72666a && oVar2.b) {
                            i0Var6.j0(-1455065950);
                            boolean zE = i0Var6.e(i5);
                            Object objU2 = i0Var6.U();
                            if (zE || objU2 == obj4) {
                                objU2 = new in.swiggy.dls.im.componentkit.addbutton.compose.g(i5);
                                i0Var6.t0(objU2);
                            }
                            in.swiggy.dls.im.componentkit.addbutton.compose.g gVar3 = (in.swiggy.dls.im.componentkit.addbutton.compose.g) objU2;
                            boolean zG2 = i0Var6.g(function9) | i0Var6.g(oVar2);
                            Object objU3 = i0Var6.U();
                            if (zG2 || objU3 == obj4) {
                                objU3 = new in.swiggy.android.widget.cart.crouton.compose.p(11, (Object) oVar2, function9);
                                i0Var6.t0(objU3);
                            }
                            Function0 function10 = (Function0) objU3;
                            boolean zG3 = i0Var6.g(function9);
                            Object objU4 = i0Var6.U();
                            if (zG3 || objU4 == obj4) {
                                objU4 = new in.swiggy.android.widget.entity.masthead.compose.e(13, function9);
                                i0Var6.t0(objU4);
                            }
                            Function0 function11 = (Function0) objU4;
                            boolean zG4 = i0Var6.g(function9);
                            Object objU5 = i0Var6.U();
                            if (zG4 || objU5 == obj4) {
                                objU5 = new in.swiggy.android.widget.entity.masthead.compose.e(14, function9);
                                i0Var6.t0(objU5);
                            }
                            in.swiggy.dls.im.componentkit.addbutton.compose.f.b(gVar3, function10, function11, (Function0) objU5, null, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 1, wVar2.a(nVar4, androidx.compose.ui.b.f6886i)), i0Var6, 0, 16);
                            i0Var3 = i0Var6;
                            z8 = false;
                        } else {
                            z8 = false;
                            i0Var6.j0(-1480596496);
                            i0Var3 = i0Var6;
                        }
                        i0Var3.s(z8);
                    } else {
                        i0Var4.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    y.k(tVar, nVar, z, qVar, openItemV4Classifier, mVar, oVar, function1, function2, num, function3, z2, z3, z4, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:60:0x0142  */
    /* JADX WARN: Code duplicated, block: B:61:0x0146  */
    /* JADX WARN: Code duplicated, block: B:65:0x017a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0182  */
    /* JADX WARN: Code duplicated, block: B:70:0x019a  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void l(List list, y2 y2Var, float f2, androidx.compose.runtime.m mVar, int i2, int i3) {
        y2 y2Var2;
        float f3;
        boolean z;
        float f4;
        y1 y1VarW;
        g gVar;
        float f5;
        int size;
        androidx.compose.ui.n nVar;
        boolean zG;
        Object objU;
        androidx.compose.animation.core.b bVar;
        boolean zBooleanValue;
        boolean zI;
        Object objU2;
        Function0 function0;
        int i4;
        int i5;
        boolean zI2;
        Object objU3;
        float f6;
        list.getClass();
        y2Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-792618125);
        int i6 = (i2 & 6) == 0 ? (i0Var.i(list) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            y2Var2 = y2Var;
            i6 |= i0Var.g(y2Var2) ? 32 : 16;
        } else {
            y2Var2 = y2Var;
        }
        int i7 = i3 & 4;
        if (i7 == 0) {
            if ((i2 & 384) == 0) {
                f3 = f2;
                i6 |= i0Var.d(f3) ? 256 : 128;
            }
            if ((i6 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i6 & 1, z)) {
                if (i7 != 0) {
                    f5 = 2.0f;
                } else {
                    f5 = f3;
                }
                if (list.isEmpty()) {
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        return;
                    } else {
                        gVar = new g(list, y2Var2, f5, i2, i3, 0);
                    }
                } else {
                    size = list.size();
                    nVar = androidx.compose.ui.n.b;
                    if (size == 1) {
                        i0Var.j0(843828137);
                        f6 = f5;
                        m((in.swiggy.android.widget.grid.open.item.v4.compose.kit.u) CollectionsKt.U(list), androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 0);
                        i0Var.s(false);
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            return;
                        } else {
                            gVar = new g(list, y2Var, f6, i2, i3, 1);
                        }
                    } else {
                        i0Var.j0(778741839);
                        i0Var.s(false);
                        zG = i0Var.g(list);
                        objU = i0Var.U();
                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                        if (zG || objU == w0Var) {
                            objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            i0Var.t0(objU);
                        }
                        bVar = (androidx.compose.animation.core.b) objU;
                        Boolean bool = (Boolean) y2Var.getValue();
                        zBooleanValue = bool.booleanValue();
                        zI = i0Var.i(bVar) | i0Var.h(zBooleanValue) | i0Var.i(list);
                        objU2 = i0Var.U();
                        if (zI || objU2 == w0Var) {
                            objU2 = new OpenItemV4CardKt$OpenItemV4OfferFlip$3$1(bVar, zBooleanValue, list, null);
                            i0Var.t0(objU2);
                        }
                        androidx.compose.runtime.j.i(list, bool, (Function2) objU2, i0Var);
                        float f7 = f5;
                        androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 140.0f, 1, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)));
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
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
                        i0Var.j0(162292636);
                        i4 = 0;
                        for (Object obj : list) {
                            i5 = i4 + 1;
                            if (i4 >= 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            in.swiggy.android.widget.grid.open.item.v4.compose.kit.u uVar = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.u) obj;
                            zI2 = i0Var.i(bVar) | i0Var.i(list) | i0Var.e(i4);
                            objU3 = i0Var.U();
                            if (zI2 || objU3 == w0Var) {
                                objU3 = new androidx.compose.foundation.g2(bVar, list, i4, 14);
                                i0Var.t0(objU3);
                            }
                            m(uVar, androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU3), i0Var, 0);
                            i4 = i5;
                        }
                        i0Var.s(false);
                        i0Var.s(true);
                        f4 = f7;
                    }
                }
                y1VarW.f6839d = gVar;
            }
            i0Var.c0();
            f4 = f3;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                gVar = new g(list, y2Var, f4, i2, i3, 2);
                y1VarW.f6839d = gVar;
            }
        }
        i6 |= 384;
        f3 = f2;
        if ((i6 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i6 & 1, z)) {
            if (i7 != 0) {
                f5 = 2.0f;
            } else {
                f5 = f3;
            }
            if (list.isEmpty()) {
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    return;
                } else {
                    gVar = new g(list, y2Var2, f5, i2, i3, 0);
                }
            } else {
                size = list.size();
                nVar = androidx.compose.ui.n.b;
                if (size == 1) {
                    i0Var.j0(843828137);
                    f6 = f5;
                    m((in.swiggy.android.widget.grid.open.item.v4.compose.kit.u) CollectionsKt.U(list), androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), i0Var, 0);
                    i0Var.s(false);
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        return;
                    } else {
                        gVar = new g(list, y2Var, f6, i2, i3, 1);
                    }
                } else {
                    i0Var.j0(778741839);
                    i0Var.s(false);
                    zG = i0Var.g(list);
                    objU = i0Var.U();
                    w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                    if (zG) {
                        objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        i0Var.t0(objU);
                    } else {
                        objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        i0Var.t0(objU);
                    }
                    bVar = (androidx.compose.animation.core.b) objU;
                    Boolean bool2 = (Boolean) y2Var.getValue();
                    zBooleanValue = bool2.booleanValue();
                    zI = i0Var.i(bVar) | i0Var.h(zBooleanValue) | i0Var.i(list);
                    objU2 = i0Var.U();
                    if (zI) {
                        objU2 = new OpenItemV4CardKt$OpenItemV4OfferFlip$3$1(bVar, zBooleanValue, list, null);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new OpenItemV4CardKt$OpenItemV4OfferFlip$3$1(bVar, zBooleanValue, list, null);
                        i0Var.t0(objU2);
                    }
                    androidx.compose.runtime.j.i(list, bool2, (Function2) objU2, i0Var);
                    float f8 = f5;
                    androidx.compose.ui.q qVarB2 = androidx.compose.ui.draw.n.b(n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 140.0f, 1, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)));
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarB2);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    i0Var.j0(162292636);
                    i4 = 0;
                    while (r3.hasNext()) {
                        i5 = i4 + 1;
                        if (i4 >= 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        in.swiggy.android.widget.grid.open.item.v4.compose.kit.u uVar2 = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.u) obj;
                        zI2 = i0Var.i(bVar) | i0Var.i(list) | i0Var.e(i4);
                        objU3 = i0Var.U();
                        if (zI2) {
                            objU3 = new androidx.compose.foundation.g2(bVar, list, i4, 14);
                            i0Var.t0(objU3);
                        } else {
                            objU3 = new androidx.compose.foundation.g2(bVar, list, i4, 14);
                            i0Var.t0(objU3);
                        }
                        m(uVar2, androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU3), i0Var, 0);
                        i4 = i5;
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                    f4 = f8;
                }
            }
            y1VarW.f6839d = gVar;
        }
        i0Var.c0();
        f4 = f3;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            gVar = new g(list, y2Var, f4, i2, i3, 2);
            y1VarW.f6839d = gVar;
        }
    }

    public static final void m(in.swiggy.android.widget.grid.open.item.v4.compose.kit.u uVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1316885593);
        int i3 = (i0Var.g(uVar) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = CollectionsKt.b0(kotlin.collections.x.v(new String[]{uVar.f72698a, uVar.b}), " · ", null, null, null, 62);
                i0Var.t0(objU);
            }
            b((String) objU, uVar.f72699c, uVar.f72700d, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 140.0f, 1, qVar), 1, 2, null, null, i0Var, 221184, 192);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.e0(uVar, qVar, i2, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x024a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0254  */
    /* JADX WARN: Code duplicated, block: B:105:0x0281  */
    /* JADX WARN: Code duplicated, block: B:108:0x028b  */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0088  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:69:0x0140  */
    /* JADX WARN: Code duplicated, block: B:70:0x0144  */
    /* JADX WARN: Code duplicated, block: B:73:0x0183  */
    /* JADX WARN: Code duplicated, block: B:75:0x018d  */
    /* JADX WARN: Code duplicated, block: B:77:0x019d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x019f  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x0204  */
    /* JADX WARN: Code duplicated, block: B:93:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x0216  */
    /* JADX WARN: Code duplicated, block: B:98:0x0241  */
    public static final void n(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar, final float f2, boolean z, final Function1 function1, final boolean z2, final Integer num, final float f3, boolean z3, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        final boolean z4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z5;
        int i10;
        boolean z6;
        final boolean z7;
        y1 y1VarW;
        boolean z8;
        boolean z9;
        androidx.compose.ui.n nVar;
        Function0 function0;
        int i11;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.r rVar;
        boolean zG;
        Object objU;
        boolean z10;
        Object objU2;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.v vVar;
        String str;
        boolean zG2;
        Object objU3;
        boolean z11;
        String str2;
        yVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(213503350);
        int i12 = (i0Var.g(yVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i12 |= i0Var.d(f2) ? 32 : 16;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                z4 = z;
                i12 |= i0Var.h(z4) ? 256 : 128;
            }
            if (i0Var.i(function1)) {
                i4 = Barcode.FORMAT_PDF417;
            } else {
                i4 = 1024;
            }
            int i14 = i12 | i4;
            if (i0Var.h(z2)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            int i15 = i14 | i5;
            if (i0Var.g(num)) {
                i6 = 131072;
            } else {
                i6 = Streams.DEFAULT_BUFFER_SIZE;
            }
            int i16 = i15 | i6;
            if (i0Var.d(f3)) {
                i7 = 1048576;
            } else {
                i7 = 524288;
            }
            i8 = i16 | i7;
            i9 = i3 & 128;
            if (i9 != 0) {
                if ((12582912 & i2) == 0) {
                    z5 = z3;
                    if (i0Var.h(z5)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i8 |= i10;
                }
                if ((i8 & 4793491) != 4793490) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (i0Var.Z(i8 & 1, z6)) {
                    if (i13 != 0) {
                        z8 = false;
                    } else {
                        z8 = z4;
                    }
                    if (i9 != 0) {
                        z9 = false;
                    } else {
                        z9 = z5;
                    }
                    nVar = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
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
                    Function1 function5 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var, function5);
                    Function2 function6 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var, qVarD, function6);
                    boolean z12 = z8;
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
                    i0Var.n0();
                    i11 = i8;
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                    androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                    int i17 = i11 >> 6;
                    u(yVar, z12, z2, num, f3, z9, i0Var, (i11 & 14) | ((i11 >> 3) & 112) | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (i17 & 458752));
                    rVar = yVar.f72727k;
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (rVar == null) {
                        i0Var.j0(-1232569380);
                    } else {
                        i0Var.j0(-1232569379);
                        zG = i0Var.g(rVar);
                        objU = i0Var.U();
                        if (zG || objU == w0Var) {
                            objU = new in.swiggy.dls.im.componentkit.items.compose.a(rVar.f72685a, rVar.b, rVar.f72686c, rVar.f72687d, rVar.f72688e, rVar.f72689f);
                            i0Var.t0(objU);
                        }
                        in.swiggy.dls.im.componentkit.items.compose.a aVar = (in.swiggy.dls.im.componentkit.items.compose.a) objU;
                        if ((i11 & 7168) == 2048) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objU2 = i0Var.U();
                        if (z10 || objU2 == w0Var) {
                            objU2 = new in.swiggy.android.mvvm.lifecycle.b(7, function1);
                            i0Var.t0(objU2);
                        }
                        r(j1.b(nVar, (Function1) objU2), androidx.compose.runtime.internal.g.d(-1270747338, new in.swiggy.android.widget.grid.dish.first.compose.j0(aVar, 1), i0Var), i0Var, 48, 0);
                    }
                    i0Var.s(false);
                    vVar = yVar.f72728l;
                    str = null;
                    if (vVar == null) {
                        i0Var.j0(-1231643534);
                        i0Var.s(false);
                        z11 = true;
                    } else {
                        i0Var.j0(-1231643533);
                        zG2 = i0Var.g(vVar);
                        objU3 = i0Var.U();
                        if (zG2 || objU3 == w0Var) {
                            objU3 = new in.swiggy.dls.im.componentkit.items.compose.b(vVar.f72701a, vVar.b);
                            i0Var.t0(objU3);
                        }
                        androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(1805599502, new in.swiggy.android.widget.grid.dish.first.compose.j0((in.swiggy.dls.im.componentkit.items.compose.b) objU3, 2), i0Var);
                        z11 = true;
                        r(null, fVarD, i0Var, 48, 1);
                        i0Var.s(false);
                    }
                    i0Var.s(z11);
                    str2 = yVar.f72719c;
                    if (str2 != null && !StringsKt.T(str2)) {
                        str = str2;
                    }
                    if (str == null) {
                        i0Var.j0(-576927980);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-576927979);
                        b(str, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, yVar.f72725i, com.google.android.gms.ads.y.j(nVar, yVar.f72726j), 1, 2, null, null, i0Var, 221232, 192);
                        i0Var.s(false);
                    }
                    i0Var.s(z11);
                    z4 = z12;
                    z7 = z9;
                } else {
                    i0Var.c0();
                    z7 = z5;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.h
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            y.n(yVar, f2, z4, function1, z2, num, f3, z7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i8 |= 12582912;
            z5 = z3;
            if ((i8 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (i0Var.Z(i8 & 1, z6)) {
                if (i13 != 0) {
                    z8 = false;
                } else {
                    z8 = z4;
                }
                if (i9 != 0) {
                    z9 = false;
                } else {
                    z9 = z5;
                }
                nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO2);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                Function2 function7 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA2, function7);
                Function2 function8 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM3, function8);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                Function2 function9 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf2, function9);
                Function1 function10 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function10);
                Function2 function11 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD3, function11);
                boolean z13 = z8;
                i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                i11 = i8;
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA2, function7);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function8);
                androidx.activity.a.u(iHashCode4, i0Var, function9, i0Var, function10);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function11);
                int i18 = i11 >> 6;
                u(yVar, z13, z2, num, f3, z9, i0Var, (i11 & 14) | ((i11 >> 3) & 112) | (i18 & 896) | (i18 & 7168) | (57344 & i18) | (i18 & 458752));
                rVar = yVar.f72727k;
                w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                if (rVar == null) {
                    i0Var.j0(-1232569380);
                } else {
                    i0Var.j0(-1232569379);
                    zG = i0Var.g(rVar);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new in.swiggy.dls.im.componentkit.items.compose.a(rVar.f72685a, rVar.b, rVar.f72686c, rVar.f72687d, rVar.f72688e, rVar.f72689f);
                        i0Var.t0(objU);
                    } else {
                        objU = new in.swiggy.dls.im.componentkit.items.compose.a(rVar.f72685a, rVar.b, rVar.f72686c, rVar.f72687d, rVar.f72688e, rVar.f72689f);
                        i0Var.t0(objU);
                    }
                    in.swiggy.dls.im.componentkit.items.compose.a aVar2 = (in.swiggy.dls.im.componentkit.items.compose.a) objU;
                    if ((i11 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU2 = i0Var.U();
                    if (z10) {
                        objU2 = new in.swiggy.android.mvvm.lifecycle.b(7, function1);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new in.swiggy.android.mvvm.lifecycle.b(7, function1);
                        i0Var.t0(objU2);
                    }
                    r(j1.b(nVar, (Function1) objU2), androidx.compose.runtime.internal.g.d(-1270747338, new in.swiggy.android.widget.grid.dish.first.compose.j0(aVar2, 1), i0Var), i0Var, 48, 0);
                }
                i0Var.s(false);
                vVar = yVar.f72728l;
                str = null;
                if (vVar == null) {
                    i0Var.j0(-1231643534);
                    i0Var.s(false);
                    z11 = true;
                } else {
                    i0Var.j0(-1231643533);
                    zG2 = i0Var.g(vVar);
                    objU3 = i0Var.U();
                    if (zG2) {
                        objU3 = new in.swiggy.dls.im.componentkit.items.compose.b(vVar.f72701a, vVar.b);
                        i0Var.t0(objU3);
                    } else {
                        objU3 = new in.swiggy.dls.im.componentkit.items.compose.b(vVar.f72701a, vVar.b);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.runtime.internal.f fVarD2 = androidx.compose.runtime.internal.g.d(1805599502, new in.swiggy.android.widget.grid.dish.first.compose.j0((in.swiggy.dls.im.componentkit.items.compose.b) objU3, 2), i0Var);
                    z11 = true;
                    r(null, fVarD2, i0Var, 48, 1);
                    i0Var.s(false);
                }
                i0Var.s(z11);
                str2 = yVar.f72719c;
                if (str2 != null) {
                    str = str2;
                }
                if (str == null) {
                    i0Var.j0(-576927980);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-576927979);
                    b(str, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, yVar.f72725i, com.google.android.gms.ads.y.j(nVar, yVar.f72726j), 1, 2, null, null, i0Var, 221232, 192);
                    i0Var.s(false);
                }
                i0Var.s(z11);
                z4 = z13;
                z7 = z9;
            } else {
                i0Var.c0();
                z7 = z5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        y.n(yVar, f2, z4, function1, z2, num, f3, z7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i12 |= 384;
        z4 = z;
        if (i0Var.i(function1)) {
            i4 = Barcode.FORMAT_PDF417;
        } else {
            i4 = 1024;
        }
        int i19 = i12 | i4;
        if (i0Var.h(z2)) {
            i5 = 16384;
        } else {
            i5 = 8192;
        }
        int i110 = i19 | i5;
        if (i0Var.g(num)) {
            i6 = 131072;
        } else {
            i6 = Streams.DEFAULT_BUFFER_SIZE;
        }
        int i111 = i110 | i6;
        if (i0Var.d(f3)) {
            i7 = 1048576;
        } else {
            i7 = 524288;
        }
        i8 = i111 | i7;
        i9 = i3 & 128;
        if (i9 != 0) {
            if ((12582912 & i2) == 0) {
                z5 = z3;
                if (i0Var.h(z5)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i8 |= i10;
            }
            if ((i8 & 4793491) != 4793490) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (i0Var.Z(i8 & 1, z6)) {
                if (i13 != 0) {
                    z8 = false;
                } else {
                    z8 = z4;
                }
                if (i9 != 0) {
                    z9 = false;
                } else {
                    z9 = z5;
                }
                nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode5 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarO3);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                Function2 function12 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA3, function12);
                Function2 function13 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM5, function13);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                Function2 function14 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf3, function14);
                Function1 function15 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function15);
                Function2 function16 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD5, function16);
                boolean z14 = z8;
                i2 i2VarA3 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
                int iHashCode6 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                i11 = i8;
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA3, function12);
                androidx.compose.runtime.j.r(i0Var, kVarM6, function13);
                androidx.activity.a.u(iHashCode6, i0Var, function14, i0Var, function15);
                androidx.compose.runtime.j.r(i0Var, qVarD6, function16);
                int i112 = i11 >> 6;
                u(yVar, z14, z2, num, f3, z9, i0Var, (i11 & 14) | ((i11 >> 3) & 112) | (i112 & 896) | (i112 & 7168) | (57344 & i112) | (i112 & 458752));
                rVar = yVar.f72727k;
                w0 w0Var3 = androidx.compose.runtime.l.f6605a;
                if (rVar == null) {
                    i0Var.j0(-1232569380);
                } else {
                    i0Var.j0(-1232569379);
                    zG = i0Var.g(rVar);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new in.swiggy.dls.im.componentkit.items.compose.a(rVar.f72685a, rVar.b, rVar.f72686c, rVar.f72687d, rVar.f72688e, rVar.f72689f);
                        i0Var.t0(objU);
                    } else {
                        objU = new in.swiggy.dls.im.componentkit.items.compose.a(rVar.f72685a, rVar.b, rVar.f72686c, rVar.f72687d, rVar.f72688e, rVar.f72689f);
                        i0Var.t0(objU);
                    }
                    in.swiggy.dls.im.componentkit.items.compose.a aVar3 = (in.swiggy.dls.im.componentkit.items.compose.a) objU;
                    if ((i11 & 7168) == 2048) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objU2 = i0Var.U();
                    if (z10) {
                        objU2 = new in.swiggy.android.mvvm.lifecycle.b(7, function1);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new in.swiggy.android.mvvm.lifecycle.b(7, function1);
                        i0Var.t0(objU2);
                    }
                    r(j1.b(nVar, (Function1) objU2), androidx.compose.runtime.internal.g.d(-1270747338, new in.swiggy.android.widget.grid.dish.first.compose.j0(aVar3, 1), i0Var), i0Var, 48, 0);
                }
                i0Var.s(false);
                vVar = yVar.f72728l;
                str = null;
                if (vVar == null) {
                    i0Var.j0(-1231643534);
                    i0Var.s(false);
                    z11 = true;
                } else {
                    i0Var.j0(-1231643533);
                    zG2 = i0Var.g(vVar);
                    objU3 = i0Var.U();
                    if (zG2) {
                        objU3 = new in.swiggy.dls.im.componentkit.items.compose.b(vVar.f72701a, vVar.b);
                        i0Var.t0(objU3);
                    } else {
                        objU3 = new in.swiggy.dls.im.componentkit.items.compose.b(vVar.f72701a, vVar.b);
                        i0Var.t0(objU3);
                    }
                    androidx.compose.runtime.internal.f fVarD3 = androidx.compose.runtime.internal.g.d(1805599502, new in.swiggy.android.widget.grid.dish.first.compose.j0((in.swiggy.dls.im.componentkit.items.compose.b) objU3, 2), i0Var);
                    z11 = true;
                    r(null, fVarD3, i0Var, 48, 1);
                    i0Var.s(false);
                }
                i0Var.s(z11);
                str2 = yVar.f72719c;
                if (str2 != null) {
                    str = str2;
                }
                if (str == null) {
                    i0Var.j0(-576927980);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-576927979);
                    b(str, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, yVar.f72725i, com.google.android.gms.ads.y.j(nVar, yVar.f72726j), 1, 2, null, null, i0Var, 221232, 192);
                    i0Var.s(false);
                }
                i0Var.s(z11);
                z4 = z14;
                z7 = z9;
            } else {
                i0Var.c0();
                z7 = z5;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.h
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        y.n(yVar, f2, z4, function1, z2, num, f3, z7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i8 |= 12582912;
        z5 = z3;
        if ((i8 & 4793491) != 4793490) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (i0Var.Z(i8 & 1, z6)) {
            if (i13 != 0) {
                z8 = false;
            } else {
                z8 = z4;
            }
            if (i9 != 0) {
                z9 = false;
            } else {
                z9 = z5;
            }
            nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode7 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var, qVarO4);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function17 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA4, function17);
            Function2 function18 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM7, function18);
            Integer numValueOf4 = Integer.valueOf(iHashCode7);
            Function2 function19 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf4, function19);
            Function1 function110 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function110);
            Function2 function111 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD7, function111);
            boolean z15 = z8;
            i2 i2VarA4 = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode8 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM8 = i0Var.m();
            androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            i11 = i8;
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA4, function17);
            androidx.compose.runtime.j.r(i0Var, kVarM8, function18);
            androidx.activity.a.u(iHashCode8, i0Var, function19, i0Var, function110);
            androidx.compose.runtime.j.r(i0Var, qVarD8, function111);
            int i113 = i11 >> 6;
            u(yVar, z15, z2, num, f3, z9, i0Var, (i11 & 14) | ((i11 >> 3) & 112) | (i113 & 896) | (i113 & 7168) | (57344 & i113) | (i113 & 458752));
            rVar = yVar.f72727k;
            w0 w0Var4 = androidx.compose.runtime.l.f6605a;
            if (rVar == null) {
                i0Var.j0(-1232569380);
            } else {
                i0Var.j0(-1232569379);
                zG = i0Var.g(rVar);
                objU = i0Var.U();
                if (zG) {
                    objU = new in.swiggy.dls.im.componentkit.items.compose.a(rVar.f72685a, rVar.b, rVar.f72686c, rVar.f72687d, rVar.f72688e, rVar.f72689f);
                    i0Var.t0(objU);
                } else {
                    objU = new in.swiggy.dls.im.componentkit.items.compose.a(rVar.f72685a, rVar.b, rVar.f72686c, rVar.f72687d, rVar.f72688e, rVar.f72689f);
                    i0Var.t0(objU);
                }
                in.swiggy.dls.im.componentkit.items.compose.a aVar4 = (in.swiggy.dls.im.componentkit.items.compose.a) objU;
                if ((i11 & 7168) == 2048) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objU2 = i0Var.U();
                if (z10) {
                    objU2 = new in.swiggy.android.mvvm.lifecycle.b(7, function1);
                    i0Var.t0(objU2);
                } else {
                    objU2 = new in.swiggy.android.mvvm.lifecycle.b(7, function1);
                    i0Var.t0(objU2);
                }
                r(j1.b(nVar, (Function1) objU2), androidx.compose.runtime.internal.g.d(-1270747338, new in.swiggy.android.widget.grid.dish.first.compose.j0(aVar4, 1), i0Var), i0Var, 48, 0);
            }
            i0Var.s(false);
            vVar = yVar.f72728l;
            str = null;
            if (vVar == null) {
                i0Var.j0(-1231643534);
                i0Var.s(false);
                z11 = true;
            } else {
                i0Var.j0(-1231643533);
                zG2 = i0Var.g(vVar);
                objU3 = i0Var.U();
                if (zG2) {
                    objU3 = new in.swiggy.dls.im.componentkit.items.compose.b(vVar.f72701a, vVar.b);
                    i0Var.t0(objU3);
                } else {
                    objU3 = new in.swiggy.dls.im.componentkit.items.compose.b(vVar.f72701a, vVar.b);
                    i0Var.t0(objU3);
                }
                androidx.compose.runtime.internal.f fVarD4 = androidx.compose.runtime.internal.g.d(1805599502, new in.swiggy.android.widget.grid.dish.first.compose.j0((in.swiggy.dls.im.componentkit.items.compose.b) objU3, 2), i0Var);
                z11 = true;
                r(null, fVarD4, i0Var, 48, 1);
                i0Var.s(false);
            }
            i0Var.s(z11);
            str2 = yVar.f72719c;
            if (str2 != null) {
                str = str2;
            }
            if (str == null) {
                i0Var.j0(-576927980);
                i0Var.s(false);
            } else {
                i0Var.j0(-576927979);
                b(str, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, yVar.f72725i, com.google.android.gms.ads.y.j(nVar, yVar.f72726j), 1, 2, null, null, i0Var, 221232, 192);
                i0Var.s(false);
            }
            i0Var.s(z11);
            z4 = z15;
            z7 = z9;
        } else {
            i0Var.c0();
            z7 = z5;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    y.n(yVar, f2, z4, function1, z2, num, f3, z7, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void o(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar, final androidx.compose.ui.unit.g gVar, final Function1 function1, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.ui.q qVarU;
        androidx.compose.ui.q qVarB;
        long jB;
        nVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1234663878);
        int i3 = (i0Var.g(nVar) ? 32 : 16) | i2 | (i0Var.g(gVar) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = wVar.a(qVar, gVar2);
            if (gVar == null || (qVarU = n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gVar.f8729a, 1, qVar)) == null) {
                qVarU = qVar;
            }
            androidx.compose.ui.q qVarThen = qVarA.then(qVarU);
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (function1 == null) {
                i0Var.j0(-227983579);
                i0Var.s(false);
                qVarB = null;
            } else {
                i0Var.j0(-227983578);
                boolean zG = i0Var.g(function1);
                Object objU = i0Var.U();
                if (zG || objU == w0Var) {
                    objU = new in.swiggy.android.mvvm.lifecycle.b(9, function1);
                    i0Var.t0(objU);
                }
                qVarB = j1.b(qVar, (Function1) objU);
                i0Var.s(false);
            }
            if (qVarB != null) {
                qVar = qVarB;
            }
            androidx.compose.ui.q qVarThen2 = qVarThen.then(qVar);
            String str = nVar.f72669d;
            Float f2 = nVar.f72670e;
            Float f3 = nVar.f72671f;
            if (str != null && f2 != null && f3 != null) {
                i0Var.j0(-227652994);
                coil.compose.l.a(str, nVar.f72667a, n2.p(qVarThen2, f2.floatValue(), f3.floatValue()), null, null, androidx.compose.ui.layout.o.f7684g, null, i0Var, 1572864, 952);
                i0Var.s(false);
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i5 = 0;
                    y1VarW.f6839d = new Function2(nVar, gVar, function1, i2, i5) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.p

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f72777a;
                        public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.kit.n b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.unit.g f72778c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ Function1 f72779d;

                        {
                            this.f72777a = i5;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = this.f72777a;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i6) {
                                case 0:
                                    y.o(this.b, this.f72778c, this.f72779d, mVar2, androidx.compose.runtime.j.t(7));
                                    break;
                                default:
                                    y.o(this.b, this.f72778c, this.f72779d, mVar2, androidx.compose.runtime.j.t(7));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            i0Var.j0(-261014884);
            i0Var.s(false);
            Integer num = nVar.f72668c;
            androidx.compose.ui.graphics.a0 a0Var = num != null ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(num.intValue())) : null;
            if (a0Var == null) {
                i0Var.j0(1101046297);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jB = wVar2.B();
                i0Var.s(false);
            } else {
                i0Var.j0(1101043848);
                i0Var.s(false);
                jB = a0Var.f7017a;
            }
            String str2 = nVar.f72667a;
            TextStyleV2 textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
            TextColor textColor = nVar.b;
            boolean zF = i0Var.f(jB);
            Object objU2 = i0Var.U();
            if (zF || objU2 == w0Var) {
                objU2 = new o(jB, i4);
                i0Var.t0(objU2);
            }
            b(str2, textStyleV2, textColor, androidx.compose.foundation.layout.k.n(androidx.compose.ui.draw.h.b(qVarThen2, (Function1) objU2), 4.0f, 1.75f, 5.0f, 3.25f), 1, 2, null, null, i0Var, 221232, 192);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i6 = 1;
            y1VarW2.f6839d = new Function2(nVar, gVar, function1, i2, i6) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.p

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72777a;
                public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.kit.n b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.unit.g f72778c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f72779d;

                {
                    this.f72777a = i6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = this.f72777a;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            y.o(this.b, this.f72778c, this.f72779d, mVar2, androidx.compose.runtime.j.t(7));
                            break;
                        default:
                            y.o(this.b, this.f72778c, this.f72779d, mVar2, androidx.compose.runtime.j.t(7));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void p(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.k kVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        OpenItemV4ComplianceChip openItemV4ComplianceChip;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(686638319);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(kVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        final int i4 = 1;
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            kotlinx.collections.immutable.b bVar = kVar.n;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.z zVar = kVar.f72652e;
            boolean z = zVar.b;
            boolean z2 = zVar.f72731c;
            if (z) {
                openItemV4ComplianceChip = OpenItemV4ComplianceChip.Rx;
            } else {
                openItemV4ComplianceChip = z2 ? OpenItemV4ComplianceChip.Kyc : OpenItemV4ComplianceChip.None;
            }
            if (bVar.isEmpty() && openItemV4ComplianceChip == OpenItemV4ComplianceChip.None) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.i
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i6) {
                                case 0:
                                    y.p(kVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    y.p(kVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                }
            } else {
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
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
                if (openItemV4ComplianceChip != OpenItemV4ComplianceChip.None) {
                    i0Var.j0(1733551510);
                    k.a.l(openItemV4ComplianceChip, i0Var, 0);
                    if (bVar.isEmpty()) {
                        i0Var.j0(1677587055);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(1733632885);
                        com.swiggy.gandalf.widgets.v2.h.v(nVar, f72824e, i0Var, false);
                    }
                } else {
                    i0Var.j0(1677587055);
                }
                i0Var.s(false);
                if (bVar.isEmpty()) {
                    i0Var.j0(1677587055);
                } else {
                    i0Var.j0(1733765720);
                    x(bVar, new r1(1.0f, false), i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i4;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i6) {
                        case 0:
                            y.p(kVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            y.p(kVar, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void q(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str) {
        androidx.compose.ui.q qVar2;
        String str2;
        str.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1311741052);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            qVar2 = qVar;
            str2 = str;
            b(str2, TextStyleV2.BODY3_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, qVar2, 3, 2, null, null, i0Var, (i3 & 14) | 224688, 192);
        } else {
            qVar2 = qVar;
            str2 = str;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.onboarding.compose.giftreveal.b(str2, qVar2, i2, 8);
        }
    }

    public static final void r(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(49577476);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        }
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            if (i5 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            androidx.compose.ui.q qVar2 = qVar;
            z2 z2Var = i1.f8066h;
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(z2Var)).S(-5.0f);
            int iS2 = ((androidx.compose.ui.unit.d) i0Var.k(z2Var)).S(f72830k);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVar2, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            boolean zE = i0Var.e(iS2) | i0Var.e(iS);
            Object objU = i0Var.U();
            if (zE || objU == androidx.compose.runtime.l.f6605a) {
                objU = new v(iS2, iS);
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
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
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            defpackage.w.B(6, fVar, i0Var, true);
            qVar = qVar2;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.internal.i(qVar, fVar, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024f  */
    /* JADX WARN: Code duplicated, block: B:102:0x025a  */
    /* JADX WARN: Code duplicated, block: B:104:0x026a  */
    /* JADX WARN: Code duplicated, block: B:106:0x026e  */
    /* JADX WARN: Code duplicated, block: B:109:0x029f  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x012e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0132  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:74:0x018e  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:95:0x020a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:98:0x0245  */
    public static final void s(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0 a0Var, boolean z, float f2, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        boolean z2;
        int i4;
        float f3;
        int i5;
        boolean z3;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0 a0Var2;
        androidx.compose.runtime.i0 i0Var;
        final boolean z4;
        final float f4;
        y1 y1VarW;
        Function2 function2;
        final boolean z5;
        final float f5;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z6;
        androidx.compose.ui.n nVar;
        Function0 function0;
        Function2 function3;
        Function2 function4;
        Function2 function5;
        Function1 function1;
        Function2 function6;
        androidx.compose.ui.graphics.q qVar;
        androidx.compose.foundation.layout.k0 k0Var;
        androidx.compose.ui.n nVar2;
        float f6;
        boolean z7;
        TextStyleV2 textStyleV2;
        String str5;
        String strD;
        boolean z8;
        boolean zG;
        Object objU;
        a0Var.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1917141959);
        int i6 = (i0Var2.g(a0Var) ? 4 : 2) | i2;
        int i7 = i3 & 2;
        if (i7 == 0) {
            if ((i2 & 48) == 0) {
                z2 = z;
                i6 |= i0Var2.h(z2) ? 32 : 16;
            }
            i4 = i3 & 4;
            if (i4 != 0) {
                if ((i2 & 384) == 0) {
                    f3 = f2;
                    if (i0Var2.d(f3)) {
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
                    if (i4 != 0) {
                        f5 = 3.0f;
                    } else {
                        f5 = f3;
                    }
                    str = a0Var.f72619a;
                    if (str != null || StringsKt.T(str)) {
                        str2 = null;
                    } else {
                        str2 = str;
                    }
                    str3 = a0Var.f72620c;
                    if (str3 != null || StringsKt.T(str3)) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (str2 == null || str4 != null) {
                        z6 = z5;
                        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
                        nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarG = n2.g(nVar, 12.0f);
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarG);
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        function3 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
                        function4 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        function5 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
                        function1 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function1);
                        function6 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
                        if (str2 == null) {
                            i0Var2.j0(811433468);
                            i0Var2.s(false);
                            a0Var2 = a0Var;
                            f6 = f5;
                            nVar2 = nVar;
                            i0Var = i0Var2;
                            str5 = str2;
                        } else {
                            i0Var2.j0(811433469);
                            androidx.compose.ui.q qVarO = n2.o(nVar, 10.0f);
                            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                            int iHashCode2 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO);
                            i0Var2.n0();
                            float f7 = f5;
                            if (i0Var2.S) {
                                i0Var2.l(function0);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD, function3);
                            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
                            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function1);
                            androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
                            qVar = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(a0Var.f72621d, i0Var2), 5);
                            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_ck_stars, i0Var2, 0);
                            k0Var = n2.f3607c;
                            nVar2 = nVar;
                            f6 = f7;
                            a0Var2 = a0Var;
                            androidx.compose.foundation.p.a(cVarA0, null, k0Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
                            if (z6) {
                                i0Var2.j0(-1067989282);
                                z7 = false;
                                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_ck_border_star, i0Var2, 0), null, k0Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
                            } else {
                                z7 = false;
                                i0Var2.j0(-1116496439);
                            }
                            i0Var2.s(z7);
                            i0Var2.s(true);
                            n1.a(i0Var2, n2.p(nVar2, 2.0f, 1.0f));
                            if (z6) {
                                textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                            } else {
                                textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                            }
                            TextStyleV2 textStyleV3 = textStyleV2;
                            String str6 = str2;
                            b(str6, textStyleV3, a0Var2.f72622e, null, 0, 0, null, null, i0Var2, 0, 248);
                            str5 = str6;
                            i0Var = i0Var2;
                            strD = a0Var2.b;
                            if (strD != null || StringsKt.T(strD)) {
                                strD = null;
                            }
                            if (strD == null) {
                                i0Var.j0(-116894788);
                            } else {
                                i0Var.j0(-116894787);
                                n1.a(i0Var, n2.p(nVar2, f6, 1.0f));
                                if (a0Var2.f72625h) {
                                    strD = defpackage.w.D("[", strD, "]");
                                }
                                b(strD, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, a0Var2.f72623f, null, 0, 0, null, null, i0Var, 48, 248);
                                i0Var = i0Var;
                            }
                            i0Var.s(false);
                            i0Var.s(false);
                        }
                        if (str5 != null || str4 == null) {
                            z8 = false;
                            i0Var.j0(763600965);
                        } else {
                            i0Var.j0(813460559);
                            androidx.compose.ui.q qVarP = n2.p(androidx.compose.foundation.layout.k.m(4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar2), 1.0f, 11.0f);
                            i0Var.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                            z8 = false;
                            i0Var.s(false);
                            n1.a(i0Var, androidx.compose.foundation.p.d(qVarP, wVar.w1(), androidx.compose.ui.graphics.i0.b));
                        }
                        i0Var.s(z8);
                        if (str4 == null) {
                            i0Var.j0(813721175);
                            i0Var.s(z8);
                        } else {
                            i0Var.j0(813721176);
                            zG = i0Var.g(str4);
                            objU = i0Var.U();
                            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                Locale locale = Locale.ROOT;
                                locale.getClass();
                                objU = str4.toUpperCase(locale);
                                objU.getClass();
                                i0Var.t0(objU);
                            }
                            androidx.compose.runtime.i0 i0Var3 = i0Var;
                            b((String) objU, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, a0Var2.f72624g, null, 0, 2, null, null, i0Var3, 196656, 216);
                            i0Var = i0Var3;
                            i0Var.s(false);
                        }
                        i0Var.s(true);
                        f4 = f6;
                        z4 = z6;
                    } else {
                        y1VarW = i0Var2.w();
                        if (y1VarW == null) {
                            return;
                        }
                        final int i8 = 0;
                        function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                switch (i8) {
                                    case 0:
                                        ((Integer) obj2).getClass();
                                        y.s(a0Var, z5, f5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                        break;
                                    default:
                                        ((Integer) obj2).getClass();
                                        y.s(a0Var, z5, f5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                    }
                    y1VarW.f6839d = function2;
                }
                a0Var2 = a0Var;
                i0Var = i0Var2;
                i0Var.c0();
                z4 = z2;
                f4 = f3;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    final int i9 = 1;
                    final in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0 a0Var3 = a0Var2;
                    function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (i9) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    y.s(a0Var3, z4, f4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    y.s(a0Var3, z4, f4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    y1VarW.f6839d = function2;
                }
            }
            i6 |= 384;
            f3 = f2;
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
                if (i4 != 0) {
                    f5 = 3.0f;
                } else {
                    f5 = f3;
                }
                str = a0Var.f72619a;
                if (str != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                str3 = a0Var.f72620c;
                if (str3 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                if (str2 == null) {
                }
                z6 = z5;
                androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
                nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarG2 = n2.g(nVar, 12.0f);
                i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar2, i0Var2, 48);
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarG2);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                function3 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, i2VarA2, function3);
                function4 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM3, function4);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                function5 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf2, function5);
                function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function1);
                function6 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD3, function6);
                if (str2 == null) {
                    i0Var2.j0(811433468);
                    i0Var2.s(false);
                    a0Var2 = a0Var;
                    f6 = f5;
                    nVar2 = nVar;
                    i0Var = i0Var2;
                    str5 = str2;
                } else {
                    i0Var2.j0(811433469);
                    androidx.compose.ui.q qVarO2 = n2.o(nVar, 10.0f);
                    androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode4 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarO2);
                    i0Var2.n0();
                    float f8 = f5;
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD2, function3);
                    androidx.compose.runtime.j.r(i0Var2, kVarM4, function4);
                    androidx.activity.a.u(iHashCode4, i0Var2, function5, i0Var2, function1);
                    androidx.compose.runtime.j.r(i0Var2, qVarD4, function6);
                    qVar = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(a0Var.f72621d, i0Var2), 5);
                    androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_ck_stars, i0Var2, 0);
                    k0Var = n2.f3607c;
                    nVar2 = nVar;
                    f6 = f8;
                    a0Var2 = a0Var;
                    androidx.compose.foundation.p.a(cVarA1, null, k0Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
                    if (z6) {
                        i0Var2.j0(-1067989282);
                        z7 = false;
                        androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_ck_border_star, i0Var2, 0), null, k0Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
                    } else {
                        z7 = false;
                        i0Var2.j0(-1116496439);
                    }
                    i0Var2.s(z7);
                    i0Var2.s(true);
                    n1.a(i0Var2, n2.p(nVar2, 2.0f, 1.0f));
                    if (z6) {
                        textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                    } else {
                        textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                    }
                    TextStyleV2 textStyleV4 = textStyleV2;
                    String str7 = str2;
                    b(str7, textStyleV4, a0Var2.f72622e, null, 0, 0, null, null, i0Var2, 0, 248);
                    str5 = str7;
                    i0Var = i0Var2;
                    strD = a0Var2.b;
                    if (strD != null) {
                        strD = null;
                    } else {
                        strD = null;
                    }
                    if (strD == null) {
                        i0Var.j0(-116894788);
                    } else {
                        i0Var.j0(-116894787);
                        n1.a(i0Var, n2.p(nVar2, f6, 1.0f));
                        if (a0Var2.f72625h) {
                            strD = defpackage.w.D("[", strD, "]");
                        }
                        b(strD, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, a0Var2.f72623f, null, 0, 0, null, null, i0Var, 48, 248);
                        i0Var = i0Var;
                    }
                    i0Var.s(false);
                    i0Var.s(false);
                }
                if (str5 != null) {
                    z8 = false;
                    i0Var.j0(763600965);
                } else {
                    z8 = false;
                    i0Var.j0(763600965);
                }
                i0Var.s(z8);
                if (str4 == null) {
                    i0Var.j0(813721175);
                    i0Var.s(z8);
                } else {
                    i0Var.j0(813721176);
                    zG = i0Var.g(str4);
                    objU = i0Var.U();
                    if (zG) {
                        Locale locale2 = Locale.ROOT;
                        locale2.getClass();
                        objU = str4.toUpperCase(locale2);
                        objU.getClass();
                        i0Var.t0(objU);
                    } else {
                        Locale locale3 = Locale.ROOT;
                        locale3.getClass();
                        objU = str4.toUpperCase(locale3);
                        objU.getClass();
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.i0 i0Var4 = i0Var;
                    b((String) objU, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, a0Var2.f72624g, null, 0, 2, null, null, i0Var4, 196656, 216);
                    i0Var = i0Var4;
                    i0Var.s(false);
                }
                i0Var.s(true);
                f4 = f6;
                z4 = z6;
            } else {
                a0Var2 = a0Var;
                i0Var = i0Var2;
                i0Var.c0();
                z4 = z2;
                f4 = f3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final int i10 = 1;
                final in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0 a0Var4 = a0Var2;
                function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i10) {
                            case 0:
                                ((Integer) obj2).getClass();
                                y.s(a0Var4, z4, f4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                y.s(a0Var4, z4, f4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                y1VarW.f6839d = function2;
            }
        }
        i6 |= 48;
        z2 = z;
        i4 = i3 & 4;
        if (i4 != 0) {
            if ((i2 & 384) == 0) {
                f3 = f2;
                if (i0Var2.d(f3)) {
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
                if (i4 != 0) {
                    f5 = 3.0f;
                } else {
                    f5 = f3;
                }
                str = a0Var.f72619a;
                if (str != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                str3 = a0Var.f72620c;
                if (str3 != null) {
                    str4 = null;
                } else {
                    str4 = null;
                }
                if (str2 == null) {
                }
                z6 = z5;
                androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
                nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarG3 = n2.g(nVar, 12.0f);
                i2 i2VarA3 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar3, i0Var2, 48);
                int iHashCode5 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarG3);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                function3 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var2, i2VarA3, function3);
                function4 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var2, kVarM5, function4);
                Integer numValueOf3 = Integer.valueOf(iHashCode5);
                function5 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var2, numValueOf3, function5);
                function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var2, function1);
                function6 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var2, qVarD5, function6);
                if (str2 == null) {
                    i0Var2.j0(811433468);
                    i0Var2.s(false);
                    a0Var2 = a0Var;
                    f6 = f5;
                    nVar2 = nVar;
                    i0Var = i0Var2;
                    str5 = str2;
                } else {
                    i0Var2.j0(811433469);
                    androidx.compose.ui.q qVarO3 = n2.o(nVar, 10.0f);
                    androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode6 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                    androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarO3);
                    i0Var2.n0();
                    float f9 = f5;
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD3, function3);
                    androidx.compose.runtime.j.r(i0Var2, kVarM6, function4);
                    androidx.activity.a.u(iHashCode6, i0Var2, function5, i0Var2, function1);
                    androidx.compose.runtime.j.r(i0Var2, qVarD6, function6);
                    qVar = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(a0Var.f72621d, i0Var2), 5);
                    androidx.compose.ui.graphics.painter.c cVarA2 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_ck_stars, i0Var2, 0);
                    k0Var = n2.f3607c;
                    nVar2 = nVar;
                    f6 = f9;
                    a0Var2 = a0Var;
                    androidx.compose.foundation.p.a(cVarA2, null, k0Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
                    if (z6) {
                        i0Var2.j0(-1067989282);
                        z7 = false;
                        androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_ck_border_star, i0Var2, 0), null, k0Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
                    } else {
                        z7 = false;
                        i0Var2.j0(-1116496439);
                    }
                    i0Var2.s(z7);
                    i0Var2.s(true);
                    n1.a(i0Var2, n2.p(nVar2, 2.0f, 1.0f));
                    if (z6) {
                        textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                    } else {
                        textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                    }
                    TextStyleV2 textStyleV5 = textStyleV2;
                    String str8 = str2;
                    b(str8, textStyleV5, a0Var2.f72622e, null, 0, 0, null, null, i0Var2, 0, 248);
                    str5 = str8;
                    i0Var = i0Var2;
                    strD = a0Var2.b;
                    if (strD != null) {
                        strD = null;
                    } else {
                        strD = null;
                    }
                    if (strD == null) {
                        i0Var.j0(-116894788);
                    } else {
                        i0Var.j0(-116894787);
                        n1.a(i0Var, n2.p(nVar2, f6, 1.0f));
                        if (a0Var2.f72625h) {
                            strD = defpackage.w.D("[", strD, "]");
                        }
                        b(strD, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, a0Var2.f72623f, null, 0, 0, null, null, i0Var, 48, 248);
                        i0Var = i0Var;
                    }
                    i0Var.s(false);
                    i0Var.s(false);
                }
                if (str5 != null) {
                    z8 = false;
                    i0Var.j0(763600965);
                } else {
                    z8 = false;
                    i0Var.j0(763600965);
                }
                i0Var.s(z8);
                if (str4 == null) {
                    i0Var.j0(813721175);
                    i0Var.s(z8);
                } else {
                    i0Var.j0(813721176);
                    zG = i0Var.g(str4);
                    objU = i0Var.U();
                    if (zG) {
                        Locale locale4 = Locale.ROOT;
                        locale4.getClass();
                        objU = str4.toUpperCase(locale4);
                        objU.getClass();
                        i0Var.t0(objU);
                    } else {
                        Locale locale5 = Locale.ROOT;
                        locale5.getClass();
                        objU = str4.toUpperCase(locale5);
                        objU.getClass();
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.i0 i0Var5 = i0Var;
                    b((String) objU, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, a0Var2.f72624g, null, 0, 2, null, null, i0Var5, 196656, 216);
                    i0Var = i0Var5;
                    i0Var.s(false);
                }
                i0Var.s(true);
                f4 = f6;
                z4 = z6;
            } else {
                a0Var2 = a0Var;
                i0Var = i0Var2;
                i0Var.c0();
                z4 = z2;
                f4 = f3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final int i11 = 1;
                final in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0 a0Var5 = a0Var2;
                function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (i11) {
                            case 0:
                                ((Integer) obj2).getClass();
                                y.s(a0Var5, z4, f4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                y.s(a0Var5, z4, f4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                y1VarW.f6839d = function2;
            }
        }
        i6 |= 384;
        f3 = f2;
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
            if (i4 != 0) {
                f5 = 3.0f;
            } else {
                f5 = f3;
            }
            str = a0Var.f72619a;
            if (str != null) {
                str2 = null;
            } else {
                str2 = null;
            }
            str3 = a0Var.f72620c;
            if (str3 != null) {
                str4 = null;
            } else {
                str4 = null;
            }
            if (str2 == null) {
            }
            z6 = z5;
            androidx.compose.ui.f fVar4 = androidx.compose.ui.b.f6888k;
            nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG4 = n2.g(nVar, 12.0f);
            i2 i2VarA4 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar4, i0Var2, 48);
            int iHashCode7 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM7 = i0Var2.m();
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var2, qVarG4);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, i2VarA4, function3);
            function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM7, function4);
            Integer numValueOf4 = Integer.valueOf(iHashCode7);
            function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf4, function5);
            function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD7, function6);
            if (str2 == null) {
                i0Var2.j0(811433468);
                i0Var2.s(false);
                a0Var2 = a0Var;
                f6 = f5;
                nVar2 = nVar;
                i0Var = i0Var2;
                str5 = str2;
            } else {
                i0Var2.j0(811433469);
                androidx.compose.ui.q qVarO4 = n2.o(nVar, 10.0f);
                androidx.compose.ui.layout.z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode8 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM8 = i0Var2.m();
                androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var2, qVarO4);
                i0Var2.n0();
                float f10 = f5;
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD4, function3);
                androidx.compose.runtime.j.r(i0Var2, kVarM8, function4);
                androidx.activity.a.u(iHashCode8, i0Var2, function5, i0Var2, function1);
                androidx.compose.runtime.j.r(i0Var2, qVarD8, function6);
                qVar = new androidx.compose.ui.graphics.q(androidx.compose.ui.text.android.k.e(a0Var.f72621d, i0Var2), 5);
                androidx.compose.ui.graphics.painter.c cVarA3 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_ck_stars, i0Var2, 0);
                k0Var = n2.f3607c;
                nVar2 = nVar;
                f6 = f10;
                a0Var2 = a0Var;
                androidx.compose.foundation.p.a(cVarA3, null, k0Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
                if (z6) {
                    i0Var2.j0(-1067989282);
                    z7 = false;
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_ck_border_star, i0Var2, 0), null, k0Var, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar, i0Var2, 440, 56);
                } else {
                    z7 = false;
                    i0Var2.j0(-1116496439);
                }
                i0Var2.s(z7);
                i0Var2.s(true);
                n1.a(i0Var2, n2.p(nVar2, 2.0f, 1.0f));
                if (z6) {
                    textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_MEDIUM;
                } else {
                    textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BOLD;
                }
                TextStyleV2 textStyleV6 = textStyleV2;
                String str9 = str2;
                b(str9, textStyleV6, a0Var2.f72622e, null, 0, 0, null, null, i0Var2, 0, 248);
                str5 = str9;
                i0Var = i0Var2;
                strD = a0Var2.b;
                if (strD != null) {
                    strD = null;
                } else {
                    strD = null;
                }
                if (strD == null) {
                    i0Var.j0(-116894788);
                } else {
                    i0Var.j0(-116894787);
                    n1.a(i0Var, n2.p(nVar2, f6, 1.0f));
                    if (a0Var2.f72625h) {
                        strD = defpackage.w.D("[", strD, "]");
                    }
                    b(strD, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, a0Var2.f72623f, null, 0, 0, null, null, i0Var, 48, 248);
                    i0Var = i0Var;
                }
                i0Var.s(false);
                i0Var.s(false);
            }
            if (str5 != null) {
                z8 = false;
                i0Var.j0(763600965);
            } else {
                z8 = false;
                i0Var.j0(763600965);
            }
            i0Var.s(z8);
            if (str4 == null) {
                i0Var.j0(813721175);
                i0Var.s(z8);
            } else {
                i0Var.j0(813721176);
                zG = i0Var.g(str4);
                objU = i0Var.U();
                if (zG) {
                    Locale locale6 = Locale.ROOT;
                    locale6.getClass();
                    objU = str4.toUpperCase(locale6);
                    objU.getClass();
                    i0Var.t0(objU);
                } else {
                    Locale locale7 = Locale.ROOT;
                    locale7.getClass();
                    objU = str4.toUpperCase(locale7);
                    objU.getClass();
                    i0Var.t0(objU);
                }
                androidx.compose.runtime.i0 i0Var6 = i0Var;
                b((String) objU, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, a0Var2.f72624g, null, 0, 2, null, null, i0Var6, 196656, 216);
                i0Var = i0Var6;
                i0Var.s(false);
            }
            i0Var.s(true);
            f4 = f6;
            z4 = z6;
        } else {
            a0Var2 = a0Var;
            i0Var = i0Var2;
            i0Var.c0();
            z4 = z2;
            f4 = f3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i12 = 1;
            final in.swiggy.android.widget.grid.open.item.v4.compose.kit.a0 a0Var6 = a0Var2;
            function2 = new Function2() { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (i12) {
                        case 0:
                            ((Integer) obj2).getClass();
                            y.s(a0Var6, z4, f4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            y.s(a0Var6, z4, f4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void t(final in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar, final androidx.compose.ui.unit.g gVar, final androidx.compose.ui.q qVar, final Function1 function1, androidx.compose.runtime.m mVar, final int i2) {
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar2;
        y1 y1VarW;
        Function2 function2;
        androidx.compose.ui.q qVarU;
        androidx.compose.ui.q qVarB;
        long jB;
        nVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-503796468);
        int i3 = i2 | (i0Var.g(nVar) ? 32 : 16) | (i0Var.g(gVar) ? 256 : 128) | (i0Var.i(function1) ? 16384 : 8192);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = wVar.a(qVar2, gVar2).then(qVar);
            if (gVar == null || (qVarU = n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gVar.f8729a, 1, qVar2)) == null) {
                qVarU = qVar2;
            }
            androidx.compose.ui.q qVarThen2 = qVarThen.then(qVarU);
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (function1 == null) {
                i0Var.j0(-1984237185);
                i0Var.s(false);
                qVarB = null;
            } else {
                i0Var.j0(-1984237184);
                boolean zG = i0Var.g(function1);
                Object objU = i0Var.U();
                if (zG || objU == w0Var) {
                    objU = new in.swiggy.android.mvvm.lifecycle.b(8, function1);
                    i0Var.t0(objU);
                }
                qVarB = j1.b(qVar2, (Function1) objU);
                i0Var.s(false);
            }
            if (qVarB != null) {
                qVar2 = qVarB;
            }
            androidx.compose.ui.q qVarThen3 = qVarThen2.then(qVar2);
            String str = nVar.f72669d;
            Float f2 = nVar.f72670e;
            Float f3 = nVar.f72671f;
            if (str == null || f2 == null || f3 == null) {
                nVar2 = nVar;
                i0Var.j0(-2014994826);
                i0Var.s(false);
                Integer num = nVar2.f72668c;
                androidx.compose.ui.graphics.a0 a0Var = num != null ? new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(num.intValue())) : null;
                if (a0Var == null) {
                    i0Var.j0(1182940863);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jB = wVar2.B();
                    i0Var.s(false);
                } else {
                    i0Var.j0(1182938414);
                    i0Var.s(false);
                    jB = a0Var.f7017a;
                }
                boolean zF = i0Var.f(jB);
                Object objU2 = i0Var.U();
                if (zF || objU2 == w0Var) {
                    objU2 = new o(jB, i4);
                    i0Var.t0(objU2);
                }
                b(nVar2.f72667a, TextStyleV2.CAPTION_NEUTRAL_BOLD, nVar2.b, androidx.compose.foundation.layout.k.n(androidx.compose.ui.draw.h.b(qVarThen3, (Function1) objU2), 4.0f, 1.25f, 5.0f, 1.75f), 1, 2, null, null, i0Var, 221232, 192);
            } else {
                i0Var.j0(-1983906073);
                coil.compose.l.a(str, nVar.f72667a, n2.p(qVarThen3, f2.floatValue(), f3.floatValue()), null, null, androidx.compose.ui.layout.o.f7684g, null, i0Var, 1572864, 952);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2(nVar, gVar, qVar, function1, i2, i5) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.n

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f72761a;
                    public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.kit.n b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.ui.unit.g f72762c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.ui.q f72763d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ Function1 f72764e;

                    {
                        this.f72761a = i5;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.f72761a) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(3079);
                                y.t(this.b, this.f72762c, this.f72763d, this.f72764e, (androidx.compose.runtime.m) obj, iT);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iT2 = androidx.compose.runtime.j.t(3079);
                                y.t(this.b, this.f72762c, this.f72763d, this.f72764e, (androidx.compose.runtime.m) obj, iT2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        nVar2 = nVar;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            final in.swiggy.android.widget.grid.open.item.v4.compose.kit.n nVar3 = nVar2;
            function2 = new Function2(nVar3, gVar, qVar, function1, i2, i6) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.n

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f72761a;
                public final /* synthetic */ in.swiggy.android.widget.grid.open.item.v4.compose.kit.n b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.unit.g f72762c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f72763d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function1 f72764e;

                {
                    this.f72761a = i6;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f72761a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(3079);
                            y.t(this.b, this.f72762c, this.f72763d, this.f72764e, (androidx.compose.runtime.m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(3079);
                            y.t(this.b, this.f72762c, this.f72763d, this.f72764e, (androidx.compose.runtime.m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    public static final void u(in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar, boolean z, boolean z2, Integer num, float f2, boolean z3, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z4;
        boolean z5;
        in.swiggy.android.widget.grid.open.item.v4.compose.kit.y yVar2;
        String str;
        boolean z6;
        androidx.compose.ui.q qVar;
        boolean z7;
        boolean z8;
        androidx.compose.runtime.i0 i0Var;
        boolean z9;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(240054919);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(yVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(num) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.d(f2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.h(z3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (i4 & 74899) != 74898)) {
            String str2 = yVar.f72718a;
            boolean z10 = yVar.f72721e;
            in.swiggy.android.widget.grid.open.item.v4.compose.kit.v vVar = yVar.f72728l;
            OpenItemV4ActualPricePosition openItemV4ActualPricePosition = yVar.f72720d;
            androidx.compose.ui.graphics.a0 a0Var = null;
            String str3 = (str2 == null || StringsKt.T(str2)) ? null : str2;
            String str4 = yVar.b;
            if (str4 == null || StringsKt.T(str4)) {
                str4 = null;
            }
            if (z2 && yVar.f72727k == null) {
                if ((vVar != null ? vVar.f72701a : 0) <= 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            TextColor textColor = z10 ? TextColor.TEXT_COLOR_LOW_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            OpenItemV4ActualPricePosition openItemV4ActualPricePosition2 = OpenItemV4ActualPricePosition.INLINE;
            boolean z11 = openItemV4ActualPricePosition == openItemV4ActualPricePosition2 && str4 != null;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            String str5 = str4;
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function1);
            boolean z12 = z11;
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function5);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, (z3 && z12) ? androidx.compose.ui.b.f6889l : androidx.compose.ui.b.f6888k, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
            if (openItemV4ActualPricePosition == OpenItemV4ActualPricePosition.LEADING) {
                i0Var2.j0(-2012568853);
                if (str5 == null) {
                    i0Var2.j0(2034874998);
                    z5 = false;
                    i0Var2.s(false);
                    yVar2 = yVar;
                    str = str5;
                } else {
                    z5 = false;
                    i0Var2.j0(2034874999);
                    yVar2 = yVar;
                    str = str5;
                    c(str, yVar2, null, i0Var2, (i4 << 3) & 112, 4);
                    i0Var2.s(false);
                }
            } else {
                z5 = false;
                yVar2 = yVar;
                str = str5;
                i0Var2.j0(1961430977);
            }
            i0Var2.s(z5);
            if (str3 == null) {
                i0Var2.j0(2035021132);
                i0Var2.s(z5);
                i0Var = i0Var2;
                z8 = true;
                z7 = false;
            } else {
                i0Var2.j0(2035021133);
                TextStyleV2 textStyleV2 = yVar2.f72722f;
                if (z4 && num != null) {
                    a0Var = new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(in.swiggy.android.widget.rxcards.viewmodels.rig.h.y(f2, num.intValue(), -335544321)));
                }
                androidx.compose.ui.text.style.k kVar = z10 ? androidx.compose.ui.text.style.k.f8661d : androidx.compose.ui.text.style.k.b;
                if (z4) {
                    i0Var2.j0(1217911964);
                    boolean z13 = (i4 & 57344) == 16384;
                    Object objU = i0Var2.U();
                    if (z13 || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new com.swiggy.android.dw.renderer.compose.view.u(f2, 8);
                        i0Var2.t0(objU);
                    }
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.draw.h.b(r26, (Function1) objU), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                    z6 = false;
                    i0Var2.s(false);
                    qVar = qVarO;
                } else {
                    z6 = false;
                    i0Var2.j0(1218722087);
                    i0Var2.s(false);
                    qVar = r26;
                }
                androidx.compose.ui.text.style.k kVar2 = kVar;
                z7 = z6;
                z8 = true;
                b(str3, textStyleV2, textColor, qVar, 0, 0, a0Var, kVar2, i0Var2, 0, 48);
                i0Var = i0Var2;
                i0Var.s(z7);
            }
            if (openItemV4ActualPricePosition == openItemV4ActualPricePosition2) {
                i0Var.j0(-2012491861);
                if (str == null) {
                    i0Var.j0(2037261750);
                    i0Var.s(z7);
                    i0Var2 = i0Var;
                    z9 = z7;
                } else {
                    i0Var.j0(2037261751);
                    i0Var2 = i0Var;
                    z9 = z7;
                    c(str, yVar2, androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z3 ? 3.5f : 0.0f, 6), i0Var2, (i4 << 3) & 112, 0);
                    i0Var2.s(z9);
                }
            } else {
                i0Var2 = i0Var;
                z9 = z7;
                i0Var2.j0(1961430977);
            }
            i0Var2.s(z9);
            i0Var2.s(z8);
            if (openItemV4ActualPricePosition == OpenItemV4ActualPricePosition.BELOW) {
                i0Var2.j0(37721624);
                if (str == null) {
                    i0Var2.j0(1169370345);
                } else {
                    i0Var2.j0(1169370346);
                    c(str, yVar, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -3.0f, z8, r26), i0Var2, ((i4 << 3) & 112) | 384, 0);
                }
                i0Var2.s(z9);
            } else {
                i0Var2.j0(1092272261);
            }
            i0Var2.s(z9);
            i0Var2.s(z8);
        } else {
            i0Var2.c0();
        }
        y1 y1VarW = i0Var2.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l(yVar, z, z2, num, f2, z3, i2);
        }
    }

    public static final void v(androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2086465559);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            boolean zG = i0Var.g(context);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                Drawable drawableQ = com.bumptech.glide.e.q(context, in.swiggy.dls.im.componentkit.c.im_ck_negative_subtle_gradient);
                objU = drawableQ != null ? drawableQ.mutate() : null;
                i0Var.t0(objU);
            }
            Drawable drawable = (Drawable) objU;
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            boolean zI = i0Var.i(drawable);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.text.contextmenu.internal.v(drawable, 4);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.h.b(k0Var, (Function1) objU2);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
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
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f));
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.im.componentkit.c.im_ck_sold_out, i0Var, 0), "Sold out", androidx.compose.foundation.layout.c.a(2.25f, n2.e(n2.t(nVar, 59.0f, 92.0f), 1.0f), false), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i3 = 1;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(i2, i3);
        }
    }

    public static final void w(in.swiggy.android.widget.grid.open.item.v4.compose.kit.l lVar, float f2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1794783539);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            long jB = androidx.compose.ui.graphics.i0.b(in.swiggy.android.widget.rxcards.viewmodels.rig.h.y(f2, androidx.compose.ui.graphics.i0.o(r), -335544321));
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.ui.q qVarI = n2.i(q, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
            boolean z = (i3 & 112) == 32;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new com.swiggy.android.dw.renderer.compose.view.u(f2, 9);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.draw.h.b(qVarI, (Function1) objU), o, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, p, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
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
            b(lVar.f72661a, lVar.f72662c, lVar.f72663d, null, 1, 2, new androidx.compose.ui.graphics.a0(jB), null, i0Var, 221184, 136);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.header_widget.ui.g(lVar, f2, i2, 1);
        }
    }

    public static final void x(List list, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        list.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1839893799);
        int i3 = (i0Var.i(list) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(f72823d);
            boolean zI = i0Var.i(list) | i0Var.e(iS);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new w(list, iS);
                i0Var.t0(objU);
            }
            androidx.compose.ui.layout.z0 z0Var = (androidx.compose.ui.layout.z0) objU;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0Var, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1347708532);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                in.swiggy.android.widget.grid.open.item.v4.compose.kit.b0 b0Var = (in.swiggy.android.widget.grid.open.item.v4.compose.kit.b0) it.next();
                y(b0Var.b, b0Var.f72628c, b0Var.f72629d, null, i0Var, 0, 8);
            }
            i0Var.s(false);
            int size = list.size() - 2;
            if (size < 1) {
                size = 1;
            }
            y(androidx.camera.camera2.internal.l.i(size, "+"), false, null, TextColor.TEXT_COLOR_LOW_EMPHASIS, i0Var, 3120, 4);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(list, qVar, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:78:0x011d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0121  */
    /* JADX WARN: Code duplicated, block: B:82:0x0143  */
    /* JADX WARN: Code duplicated, block: B:83:0x0164  */
    public static final void y(String str, boolean z, Integer num, TextColor textColor, androidx.compose.runtime.m mVar, int i2, int i3) {
        Integer num2;
        int i4;
        Integer num3;
        TextColor textColor2;
        TextColor textColor3;
        boolean z2;
        boolean z3;
        float f2;
        androidx.compose.ui.n nVar;
        long j2;
        float f3;
        float f4;
        Function0 function0;
        int i5;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1749467437);
        int i6 = (i0Var.g(str) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i6 |= i0Var.h(z) ? 32 : 16;
        }
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 = i6 | 384;
            num2 = num;
        } else {
            num2 = num;
            i4 = i6 | (i0Var.g(num2) ? 256 : 128);
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) != 0) {
                i5 = 1024;
            } else {
                if (i0Var.e(textColor == null ? -1 : textColor.ordinal())) {
                    i5 = Barcode.FORMAT_PDF417;
                } else {
                    i5 = 1024;
                }
            }
            i4 |= i5;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                num3 = i7 != 0 ? null : num2;
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                    textColor3 = z ? TextColor.COLOR_PRIMARY : TextColor.TEXT_COLOR_MED_EMPHASIS;
                    z2 = true;
                }
                i0Var.t();
                if (num3 != null) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                if (z3) {
                    f2 = f72826g;
                } else {
                    f2 = f72822c;
                }
                nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarG = n2.g(nVar, f2);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                long jQ1 = wVar.Q1();
                androidx.compose.foundation.shape.f fVar = f72828i;
                androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarG, jQ1, fVar);
                if (z) {
                    j2 = f72821a;
                } else {
                    j2 = b;
                }
                androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(qVarD, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, fVar);
                if (z3) {
                    f3 = 4.0f;
                } else {
                    f3 = 3.0f;
                }
                if (z3) {
                    f4 = 4.0f;
                } else {
                    f4 = 3.0f;
                }
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarF, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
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
                if (num3 != null) {
                    i0Var.j0(-1316185266);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.o(nVar, f72827h), androidx.compose.ui.graphics.i0.b(num3.intValue()), androidx.compose.foundation.shape.g.f4514a), i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1315966127);
                    b(str, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, textColor3, n1.g(nVar, 0.333f, -1.333f), 1, 2, null, null, i0Var, (i4 & 14) | 221232 | ((i4 >> 3) & 896), 192);
                    i0Var.s(false);
                }
                i0Var.s(z2);
                textColor2 = textColor3;
            } else {
                i0Var.c0();
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                }
                num3 = num2;
            }
            z2 = true;
            textColor3 = textColor;
            i0Var.t();
            if (num3 != null) {
                z3 = z2;
            } else {
                z3 = false;
            }
            if (z3) {
                f2 = f72826g;
            } else {
                f2 = f72822c;
            }
            nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG2 = n2.g(nVar, f2);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ2 = wVar2.Q1();
            androidx.compose.foundation.shape.f fVar2 = f72828i;
            androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(qVarG2, jQ2, fVar2);
            if (z) {
                j2 = f72821a;
            } else {
                j2 = b;
            }
            androidx.compose.ui.q qVarF2 = androidx.compose.foundation.p.f(qVarD3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, j2, fVar2);
            if (z3) {
                f3 = 4.0f;
            } else {
                f3 = 3.0f;
            }
            if (z3) {
                f4 = 4.0f;
            } else {
                f4 = 3.0f;
            }
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarF2, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
            if (num3 != null) {
                i0Var.j0(-1316185266);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.o(nVar, f72827h), androidx.compose.ui.graphics.i0.b(num3.intValue()), androidx.compose.foundation.shape.g.f4514a), i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(-1315966127);
                b(str, TextStyleV2.CAPTION_NEUTRAL_MEDIUM, textColor3, n1.g(nVar, 0.333f, -1.333f), 1, 2, null, null, i0Var, (i4 & 14) | 221232 | ((i4 >> 3) & 896), 192);
                i0Var.s(false);
            }
            i0Var.s(z2);
            textColor2 = textColor3;
        } else {
            i0Var.c0();
            num3 = num2;
            textColor2 = textColor;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.x(str, z, num3, textColor2, i2, i3);
        }
    }

    public static final void z(long j2, String str, boolean z, androidx.compose.ui.q qVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        Object openItemV4CardKt$SwitchItemAddOverlay$4$1;
        com.airbnb.lottie.j jVar;
        com.airbnb.lottie.compose.f fVar;
        boolean z2;
        str.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1228808471);
        int i3 = i2 | (i0Var.f(j2) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | 3072 | (i0Var.i(function1) ? 16384 : 8192);
        if (!i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.c0();
            qVar2 = qVar;
        } else {
            if (!z) {
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new androidx.compose.foundation.text.selection.e(j2, str, z, function1, i2);
                    return;
                }
                return;
            }
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            boolean zG = i0Var.g(context);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                Typeface typefaceA = androidx.core.content.res.m.a(context, in.swiggy.android.dls.j.gilroy_medium);
                objU2 = typefaceA != null ? kotlin.collections.o0.b(new Pair("Gilroy for Swiggy", typefaceA)) : null;
                i0Var.t0(objU2);
            }
            Map map = (Map) objU2;
            String str2 = !StringsKt.T(str) ? str : null;
            if (str2 == null) {
                str2 = "Great Choice!";
            }
            com.airbnb.lottie.compose.t tVarC = com.airbnb.lottie.compose.b.c(new com.airbnb.lottie.compose.u[]{com.airbnb.lottie.compose.b.d(com.airbnb.lottie.b0.M, str2, new String[]{"Great Choice!"}, i0Var, 6)}, i0Var);
            com.airbnb.lottie.compose.f fVarB = com.airbnb.lottie.compose.b.b(i0Var);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(1.0f);
                i0Var.t0(objU3);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU3;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU4);
            }
            h1 h1Var2 = (h1) objU4;
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.n(0L);
                i0Var.t0(objU5);
            }
            u2 u2Var = (u2) objU5;
            h1 h1VarW = androidx.compose.runtime.t.w(function1, i0Var);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(context);
            Object objU6 = i0Var.U();
            if (zI || objU6 == w0Var) {
                objU6 = new OpenItemV4CardKt$SwitchItemAddOverlay$3$1(context, h1Var, null);
                i0Var.t0(objU6);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU6);
            Long lValueOf = Long.valueOf(j2);
            com.airbnb.lottie.j jVar2 = (com.airbnb.lottie.j) h1Var.getValue();
            boolean zG2 = ((i3 & 14) == 4) | i0Var.g(h1VarW) | i0Var.i(bVar) | i0Var.g(fVarB);
            Object objU7 = i0Var.U();
            if (zG2 || objU7 == w0Var) {
                jVar = jVar2;
                fVar = fVarB;
                openItemV4CardKt$SwitchItemAddOverlay$4$1 = new OpenItemV4CardKt$SwitchItemAddOverlay$4$1(j2, bVar, fVar, h1Var, u2Var, h1Var2, h1VarW, null);
                i0Var.t0(openItemV4CardKt$SwitchItemAddOverlay$4$1);
            } else {
                jVar = jVar2;
                openItemV4CardKt$SwitchItemAddOverlay$4$1 = objU7;
                fVar = fVarB;
            }
            androidx.compose.runtime.j.i(lValueOf, jVar, (Function2) openItemV4CardKt$SwitchItemAddOverlay$4$1, i0Var);
            if (((Boolean) h1Var2.getValue()).booleanValue()) {
                i0Var.j0(-1424054012);
                com.airbnb.lottie.j jVar3 = (com.airbnb.lottie.j) h1Var.getValue();
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.f3607c, s);
                Object objU8 = i0Var.U();
                if (objU8 == w0Var) {
                    objU8 = new in.swiggy.android.widget.grid.dish.first.compose.b0(4);
                    i0Var.t0(objU8);
                }
                androidx.compose.ui.q qVarJ = com.google.android.gms.ads.y.j(androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) objU8), ((Number) bVar.d()).floatValue());
                boolean zG3 = i0Var.g(fVar);
                Object objU9 = i0Var.U();
                if (zG3 || objU9 == w0Var) {
                    objU9 = new in.swiggy.android.compose.search.cart.b(fVar, 4);
                    i0Var.t0(objU9);
                }
                com.airbnb.lottie.compose.c.c(jVar3, (Function0) objU9, qVarJ, false, false, false, false, null, false, tVarC, null, androidx.compose.ui.layout.o.f7679a, false, false, map, null, false, i0Var, 1073741824, 48, 112120);
                i0Var = i0Var;
                z2 = false;
            } else {
                z2 = false;
                i0Var.j0(-1469098407);
            }
            i0Var.s(z2);
            qVar2 = androidx.compose.ui.n.b;
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new androidx.compose.foundation.text.selection.c(j2, str, z, qVar2, function1, i2);
        }
    }
}
