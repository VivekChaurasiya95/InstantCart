package in.swiggy.android.widget.restaurant.card.compose;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil.request.CachePolicy;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.compose.screen.host.r3;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class u0 implements in.swiggy.android.widget.compose.kit.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f77102a = androidx.compose.ui.graphics.i0.c(3959422975L);
    public static final long b = androidx.compose.ui.graphics.i0.c(2583691263L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f77103c = 12.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f77104d = 18.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f77105e = 32.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f77106f = 40.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f77107g = 116.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f77108h = 18.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final float f77109i = 26.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float f77110j = 14.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final float f77111k = 2.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f77112l = 8.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final float f77113m = 8.0f;
    public static final float n = 12.0f;
    public static final float o = 6.0f;
    public static final float p = 10.0f;
    public static final float q = 2.0f;
    public static final List r = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(921362)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(2567835410L)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.c(3423473426L)));
    public static final long s = androidx.compose.ui.graphics.i0.c(4280002162L);
    public static final long t = androidx.compose.ui.graphics.i0.c(4279330377L);
    public static final long u = androidx.compose.ui.graphics.i0.c(4293305352L);
    public static final long v = androidx.compose.ui.graphics.i0.c(4287664535L);

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        v0 v0Var;
        androidx.compose.foundation.interaction.l lVar;
        String str;
        String str2;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-1035037312);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(yVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.g(this) ? Barcode.FORMAT_PDF417 : 1024;
        }
        boolean z = true;
        if (i0Var2.Z(i3 & 1, (i3 & 1155) != 1154)) {
            v0 v0Var2 = (v0) c2Var;
            boolean z2 = v0Var2.F;
            String str3 = v0Var2.f77121c;
            boolean z3 = v0Var2.x;
            boolean z4 = v0Var2.L;
            boolean z5 = (z2 || z4) ? false : true;
            boolean z6 = z5 || z4;
            boolean z7 = z5 && !(((str = v0Var2.G) == null || StringsKt.T(str)) && ((str2 = v0Var2.H) == null || StringsKt.T(str2)));
            boolean z8 = v0Var2.z && !z4;
            boolean z9 = (!v0Var2.A || v0Var2.B.isEmpty() || z4) ? false : true;
            if (!z3 && !z8 && !z9) {
                z = false;
            }
            boolean zIsEmpty = v0Var2.f77123e.isEmpty();
            boolean z10 = (zIsEmpty || v0Var2.s.isEmpty() || z7 || z4) ? false : true;
            boolean z11 = (!zIsEmpty && z3 && z) ? z : false;
            int i4 = i3 & 896;
            boolean zG = (i4 == 256 ? z : false) | i0Var2.g(str3);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new f0(yVar, v0Var2, 0);
                i0Var2.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var2);
            }
            androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU2;
            int i5 = i3;
            boolean z12 = z10;
            boolean z13 = false;
            boolean z14 = z11;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar2, i0Var2).getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), "restaurant-card-press", null, i0Var2, 3120, 20);
            Object[] objArr = {str3, Boolean.valueOf(v0Var2.v), Boolean.valueOf(z12), Boolean.valueOf(z14)};
            boolean z15 = (i5 & 14) == 4 ? z : false;
            if (i4 == 256) {
                z13 = z;
            }
            boolean zH = z15 | z13 | i0Var2.h(z12) | i0Var2.h(z14);
            Object objU3 = i0Var2.U();
            if (zH || objU3 == w0Var) {
                v0Var = v0Var2;
                lVar = lVar2;
                RestaurantCardRenderer$Render$1$1 restaurantCardRenderer$Render$1$1 = new RestaurantCardRenderer$Render$1$1(v0Var, yVar, z12, z14, null);
                i0Var2.t0(restaurantCardRenderer$Render$1$1);
                objU3 = restaurantCardRenderer$Render$1$1;
            } else {
                v0Var = v0Var2;
                lVar = lVar2;
            }
            androidx.compose.runtime.j.j(objArr, (Function2) objU3, i0Var2);
            i0Var = i0Var2;
            com.facebook.appevents.internal.e.e(v0Var.N ? ThemeColorMode.GourmetDark : ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(1921580715, new in.swiggy.address.searchLocation.ui.i(y2VarB, lVar, v0Var, function0, this, z6, z7, z8, z9, z, yVar), i0Var), i0Var, 48);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 14, this, c2Var, k0Var, yVar);
        }
    }

    public final void b(String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.runtime.w0 w0Var;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1761973508);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
            float f2 = f77104d;
            int iS = dVar.S(f2);
            int i4 = i3 & 14;
            boolean zE = (i4 == 4) | i0Var2.e(iS);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
            if (zE || objU == w0Var2) {
                w0Var = w0Var2;
                objU = in.swiggy.android.widget.compose.kit.r.a(0, iS, 248, null, str, false, false, false, false);
                i0Var2.t0(objU);
            } else {
                w0Var = w0Var2;
            }
            String str2 = (String) objU;
            boolean z = i4 == 4;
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
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = n2.g(nVar, f2).then(((Number) h1Var.getValue()).floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? androidx.compose.foundation.layout.c.a(((Number) h1Var.getValue()).floatValue(), nVar, true) : n2.z(nVar, null, 3));
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6881d;
            boolean zG = i0Var2.g(h1Var);
            Object objU3 = i0Var2.U();
            if (zG || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(6, h1Var);
                i0Var2.t0(objU3);
            }
            i0Var = i0Var2;
            coil.compose.l.b(kVarB, null, qVarThen, null, null, null, (Function1) objU3, null, gVar, androidx.compose.ui.layout.o.f7680c, null, i0Var, 805306416, 6, 14712);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(this, str, i2, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0121  */
    /* JADX WARN: Code duplicated, block: B:103:0x0123  */
    /* JADX WARN: Code duplicated, block: B:105:0x0126  */
    /* JADX WARN: Code duplicated, block: B:106:0x0129  */
    /* JADX WARN: Code duplicated, block: B:108:0x012c  */
    /* JADX WARN: Code duplicated, block: B:109:0x012e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0131  */
    /* JADX WARN: Code duplicated, block: B:112:0x0135  */
    /* JADX WARN: Code duplicated, block: B:114:0x0139  */
    /* JADX WARN: Code duplicated, block: B:115:0x013c  */
    /* JADX WARN: Code duplicated, block: B:117:0x013f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0142  */
    /* JADX WARN: Code duplicated, block: B:120:0x0175  */
    /* JADX WARN: Code duplicated, block: B:123:0x0185  */
    /* JADX WARN: Code duplicated, block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:54:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b A[PHI: r13
  0x009b: PHI (r13v11 int) = (r13v0 int), (r13v5 int), (r13v6 int) binds: [B:58:0x0099, B:68:0x00b1, B:67:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x010b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0113  */
    public final void c(final String str, final v0 v0Var, final androidx.compose.ui.layout.p pVar, final androidx.compose.ui.q qVar, androidx.compose.ui.graphics.b0 b0Var, boolean z, Integer num, ImageBucket imageBucket, boolean z2, boolean z3, androidx.compose.runtime.m mVar, final int i2, final int i3, final int i4) {
        int i5;
        androidx.compose.ui.graphics.b0 b0Var2;
        int i6;
        final boolean z4;
        int i7;
        int i8;
        Integer num2;
        int i9;
        int i10;
        int i11;
        int iOrdinal;
        int i12;
        boolean z5;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z6;
        final boolean z7;
        final androidx.compose.ui.graphics.b0 b0Var3;
        final Integer num3;
        final boolean z8;
        final ImageBucket imageBucket2;
        y1 y1VarW;
        final androidx.compose.ui.graphics.b0 b0Var4;
        final boolean z9;
        final ImageBucket imageBucket3;
        final boolean z10;
        final boolean z11;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1754223047);
        if ((i2 & 6) == 0) {
            i5 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var.g(pVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i18 = i4 & 16;
        if (i18 == 0) {
            if ((i2 & 24576) == 0) {
                b0Var2 = b0Var;
                i5 |= i0Var.g(b0Var2) ? 16384 : 8192;
            }
            i6 = i4 & 32;
            if (i6 != 0) {
                if ((196608 & i2) == 0) {
                    z4 = z;
                    if (i0Var.h(z4)) {
                        i7 = 131072;
                    } else {
                        i7 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i7;
                }
                i8 = i4 & 64;
                if (i8 != 0) {
                    if ((1572864 & i2) == 0) {
                        num2 = num;
                        if (i0Var.g(num2)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i5 |= i9;
                    }
                    i10 = i4 & 128;
                    i11 = 12582912;
                    if (i10 == 0) {
                        i5 |= i11;
                    } else if ((12582912 & i2) == 0) {
                        if (imageBucket == null) {
                            iOrdinal = -1;
                        } else {
                            iOrdinal = imageBucket.ordinal();
                        }
                        if (i0Var.e(iOrdinal)) {
                            i11 = 8388608;
                        } else {
                            i11 = 4194304;
                        }
                        i5 |= i11;
                    }
                    i12 = i4 & 256;
                    if (i12 != 0) {
                        if ((100663296 & i2) == 0) {
                            z5 = z2;
                            if (i0Var.h(z5)) {
                                i13 = 67108864;
                            } else {
                                i13 = 33554432;
                            }
                            i5 |= i13;
                        }
                        i14 = i5;
                        i15 = i4 & 512;
                        if (i15 != 0) {
                            i16 = i14 | 805306368;
                        } else if ((i2 & 805306368) == 0) {
                            if (i0Var.h(z3)) {
                                i17 = 536870912;
                            } else {
                                i17 = 268435456;
                            }
                            i16 = i14 | i17;
                        } else {
                            i16 = i14;
                        }
                        if ((i16 & 306783363) == 306783362 || (i3 & 1) != 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i0Var.Z(i16 & 1, z6)) {
                            if (i18 != 0) {
                                b0Var4 = null;
                            } else {
                                b0Var4 = b0Var2;
                            }
                            if (i6 != 0) {
                                z9 = false;
                            } else {
                                z9 = z4;
                            }
                            if (i8 != 0) {
                                num3 = null;
                            } else {
                                num3 = num2;
                            }
                            if (i10 != 0) {
                                imageBucket3 = ImageBucket.MODERATE_HIGH;
                            } else {
                                imageBucket3 = imageBucket;
                            }
                            if (i12 != 0) {
                                z10 = true;
                            } else {
                                z10 = z5;
                            }
                            if (i15 != 0) {
                                z11 = true;
                            } else {
                                z11 = z3;
                            }
                            z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                                @Override // kotlin.jvm.functions.c
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    androidx.compose.ui.graphics.painter.c cVarA0;
                                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    yVar.getClass();
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                                    }
                                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                        int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                        int i19 = iS < 1 ? 1 : iS;
                                        int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                        int i20 = iS2 < 1 ? 1 : iS2;
                                        Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                        String str2 = str;
                                        boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                        boolean z12 = z9;
                                        boolean zH = zG | i0Var2.h(z12);
                                        ImageBucket imageBucket4 = imageBucket3;
                                        boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                        boolean z13 = z10;
                                        boolean zH2 = zE | i0Var2.h(z13);
                                        boolean z14 = z11;
                                        boolean zH3 = zH2 | i0Var2.h(z14);
                                        Object objU = i0Var2.U();
                                        if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                            String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                            coil.request.i iVar = new coil.request.i(context);
                                            iVar.f13340c = strA;
                                            in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                            iVar.j(i19, i20);
                                            iVar.d(z13);
                                            iVar.n = Boolean.valueOf(z14);
                                            CachePolicy cachePolicy = CachePolicy.ENABLED;
                                            iVar.q = cachePolicy;
                                            iVar.p = cachePolicy;
                                            objU = iVar.b();
                                            i0Var2.t0(objU);
                                        }
                                        coil.request.k kVar = (coil.request.k) objU;
                                        Integer num4 = num3;
                                        if (num4 == null) {
                                            i0Var2.j0(509625891);
                                            i0Var2.s(false);
                                            cVarA0 = null;
                                        } else {
                                            i0Var2.j0(509625892);
                                            cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                            i0Var2.s(false);
                                        }
                                        androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                        coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                                    } else {
                                        i0Var2.c0();
                                    }
                                    return Unit.f87273a;
                                }
                            }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                            androidx.compose.ui.graphics.b0 b0Var5 = b0Var4;
                            z8 = z10;
                            b0Var3 = b0Var5;
                            imageBucket2 = imageBucket3;
                            z7 = z11;
                            z4 = z9;
                        } else {
                            i0Var.c0();
                            z7 = z3;
                            b0Var3 = b0Var2;
                            num3 = num2;
                            z8 = z5;
                            imageBucket2 = imageBucket;
                        }
                        y1VarW = i0Var.w();
                        if (y1VarW != null) {
                            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                                    int iT2 = androidx.compose.runtime.j.t(i3);
                                    this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                                    return Unit.f87273a;
                                }
                            };
                        }
                    }
                    i5 |= 100663296;
                    z5 = z2;
                    i14 = i5;
                    i15 = i4 & 512;
                    if (i15 != 0) {
                        i16 = i14 | 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (i0Var.h(z3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i16 = i14 | i17;
                    } else {
                        i16 = i14;
                    }
                    if ((i16 & 306783363) == 306783362) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (i0Var.Z(i16 & 1, z6)) {
                        if (i18 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        if (i6 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i8 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i10 != 0) {
                            imageBucket3 = ImageBucket.MODERATE_HIGH;
                        } else {
                            imageBucket3 = imageBucket;
                        }
                        if (i12 != 0) {
                            z10 = true;
                        } else {
                            z10 = z5;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                androidx.compose.ui.graphics.painter.c cVarA0;
                                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                yVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                                }
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                    int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                    int i19 = iS < 1 ? 1 : iS;
                                    int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                    int i20 = iS2 < 1 ? 1 : iS2;
                                    Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                    String str2 = str;
                                    boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                    boolean z12 = z9;
                                    boolean zH = zG | i0Var2.h(z12);
                                    ImageBucket imageBucket4 = imageBucket3;
                                    boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                    boolean z13 = z10;
                                    boolean zH2 = zE | i0Var2.h(z13);
                                    boolean z14 = z11;
                                    boolean zH3 = zH2 | i0Var2.h(z14);
                                    Object objU = i0Var2.U();
                                    if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                        String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                        coil.request.i iVar = new coil.request.i(context);
                                        iVar.f13340c = strA;
                                        in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                        iVar.j(i19, i20);
                                        iVar.d(z13);
                                        iVar.n = Boolean.valueOf(z14);
                                        CachePolicy cachePolicy = CachePolicy.ENABLED;
                                        iVar.q = cachePolicy;
                                        iVar.p = cachePolicy;
                                        objU = iVar.b();
                                        i0Var2.t0(objU);
                                    }
                                    coil.request.k kVar = (coil.request.k) objU;
                                    Integer num4 = num3;
                                    if (num4 == null) {
                                        i0Var2.j0(509625891);
                                        i0Var2.s(false);
                                        cVarA0 = null;
                                    } else {
                                        i0Var2.j0(509625892);
                                        cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                        i0Var2.s(false);
                                    }
                                    androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                    coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                                } else {
                                    i0Var2.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                        androidx.compose.ui.graphics.b0 b0Var6 = b0Var4;
                        z8 = z10;
                        b0Var3 = b0Var6;
                        imageBucket2 = imageBucket3;
                        z7 = z11;
                        z4 = z9;
                    } else {
                        i0Var.c0();
                        z7 = z3;
                        b0Var3 = b0Var2;
                        num3 = num2;
                        z8 = z5;
                        imageBucket2 = imageBucket;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i2 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i3);
                                this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 1572864;
                num2 = num;
                i10 = i4 & 128;
                i11 = 12582912;
                if (i10 == 0) {
                    i5 |= i11;
                } else if ((12582912 & i2) == 0) {
                    if (imageBucket == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = imageBucket.ordinal();
                    }
                    if (i0Var.e(iOrdinal)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    if ((100663296 & i2) == 0) {
                        z5 = z2;
                        if (i0Var.h(z5)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    i14 = i5;
                    i15 = i4 & 512;
                    if (i15 != 0) {
                        i16 = i14 | 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (i0Var.h(z3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i16 = i14 | i17;
                    } else {
                        i16 = i14;
                    }
                    if ((i16 & 306783363) == 306783362) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (i0Var.Z(i16 & 1, z6)) {
                        if (i18 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        if (i6 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i8 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i10 != 0) {
                            imageBucket3 = ImageBucket.MODERATE_HIGH;
                        } else {
                            imageBucket3 = imageBucket;
                        }
                        if (i12 != 0) {
                            z10 = true;
                        } else {
                            z10 = z5;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                androidx.compose.ui.graphics.painter.c cVarA0;
                                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                yVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                                }
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                    int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                    int i19 = iS < 1 ? 1 : iS;
                                    int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                    int i20 = iS2 < 1 ? 1 : iS2;
                                    Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                    String str2 = str;
                                    boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                    boolean z12 = z9;
                                    boolean zH = zG | i0Var2.h(z12);
                                    ImageBucket imageBucket4 = imageBucket3;
                                    boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                    boolean z13 = z10;
                                    boolean zH2 = zE | i0Var2.h(z13);
                                    boolean z14 = z11;
                                    boolean zH3 = zH2 | i0Var2.h(z14);
                                    Object objU = i0Var2.U();
                                    if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                        String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                        coil.request.i iVar = new coil.request.i(context);
                                        iVar.f13340c = strA;
                                        in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                        iVar.j(i19, i20);
                                        iVar.d(z13);
                                        iVar.n = Boolean.valueOf(z14);
                                        CachePolicy cachePolicy = CachePolicy.ENABLED;
                                        iVar.q = cachePolicy;
                                        iVar.p = cachePolicy;
                                        objU = iVar.b();
                                        i0Var2.t0(objU);
                                    }
                                    coil.request.k kVar = (coil.request.k) objU;
                                    Integer num4 = num3;
                                    if (num4 == null) {
                                        i0Var2.j0(509625891);
                                        i0Var2.s(false);
                                        cVarA0 = null;
                                    } else {
                                        i0Var2.j0(509625892);
                                        cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                        i0Var2.s(false);
                                    }
                                    androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                    coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                                } else {
                                    i0Var2.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                        androidx.compose.ui.graphics.b0 b0Var7 = b0Var4;
                        z8 = z10;
                        b0Var3 = b0Var7;
                        imageBucket2 = imageBucket3;
                        z7 = z11;
                        z4 = z9;
                    } else {
                        i0Var.c0();
                        z7 = z3;
                        b0Var3 = b0Var2;
                        num3 = num2;
                        z8 = z5;
                        imageBucket2 = imageBucket;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i2 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i3);
                                this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 100663296;
                z5 = z2;
                i14 = i5;
                i15 = i4 & 512;
                if (i15 != 0) {
                    i16 = i14 | 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (i0Var.h(z3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i16 = i14 | i17;
                } else {
                    i16 = i14;
                }
                if ((i16 & 306783363) == 306783362) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (i0Var.Z(i16 & 1, z6)) {
                    if (i18 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    if (i6 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i8 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i10 != 0) {
                        imageBucket3 = ImageBucket.MODERATE_HIGH;
                    } else {
                        imageBucket3 = imageBucket;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z5;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            androidx.compose.ui.graphics.painter.c cVarA0;
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                int i19 = iS < 1 ? 1 : iS;
                                int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                int i20 = iS2 < 1 ? 1 : iS2;
                                Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                String str2 = str;
                                boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                boolean z12 = z9;
                                boolean zH = zG | i0Var2.h(z12);
                                ImageBucket imageBucket4 = imageBucket3;
                                boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                boolean z13 = z10;
                                boolean zH2 = zE | i0Var2.h(z13);
                                boolean z14 = z11;
                                boolean zH3 = zH2 | i0Var2.h(z14);
                                Object objU = i0Var2.U();
                                if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                    String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                    coil.request.i iVar = new coil.request.i(context);
                                    iVar.f13340c = strA;
                                    in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                    iVar.j(i19, i20);
                                    iVar.d(z13);
                                    iVar.n = Boolean.valueOf(z14);
                                    CachePolicy cachePolicy = CachePolicy.ENABLED;
                                    iVar.q = cachePolicy;
                                    iVar.p = cachePolicy;
                                    objU = iVar.b();
                                    i0Var2.t0(objU);
                                }
                                coil.request.k kVar = (coil.request.k) objU;
                                Integer num4 = num3;
                                if (num4 == null) {
                                    i0Var2.j0(509625891);
                                    i0Var2.s(false);
                                    cVarA0 = null;
                                } else {
                                    i0Var2.j0(509625892);
                                    cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                    i0Var2.s(false);
                                }
                                androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                    androidx.compose.ui.graphics.b0 b0Var8 = b0Var4;
                    z8 = z10;
                    b0Var3 = b0Var8;
                    imageBucket2 = imageBucket3;
                    z7 = z11;
                    z4 = z9;
                } else {
                    i0Var.c0();
                    z7 = z3;
                    b0Var3 = b0Var2;
                    num3 = num2;
                    z8 = z5;
                    imageBucket2 = imageBucket;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i3);
                            this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 196608;
            z4 = z;
            i8 = i4 & 64;
            if (i8 != 0) {
                if ((1572864 & i2) == 0) {
                    num2 = num;
                    if (i0Var.g(num2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 128;
                i11 = 12582912;
                if (i10 == 0) {
                    i5 |= i11;
                } else if ((12582912 & i2) == 0) {
                    if (imageBucket == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = imageBucket.ordinal();
                    }
                    if (i0Var.e(iOrdinal)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    if ((100663296 & i2) == 0) {
                        z5 = z2;
                        if (i0Var.h(z5)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    i14 = i5;
                    i15 = i4 & 512;
                    if (i15 != 0) {
                        i16 = i14 | 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (i0Var.h(z3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i16 = i14 | i17;
                    } else {
                        i16 = i14;
                    }
                    if ((i16 & 306783363) == 306783362) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (i0Var.Z(i16 & 1, z6)) {
                        if (i18 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        if (i6 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i8 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i10 != 0) {
                            imageBucket3 = ImageBucket.MODERATE_HIGH;
                        } else {
                            imageBucket3 = imageBucket;
                        }
                        if (i12 != 0) {
                            z10 = true;
                        } else {
                            z10 = z5;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                androidx.compose.ui.graphics.painter.c cVarA0;
                                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                yVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                                }
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                    int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                    int i19 = iS < 1 ? 1 : iS;
                                    int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                    int i20 = iS2 < 1 ? 1 : iS2;
                                    Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                    String str2 = str;
                                    boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                    boolean z12 = z9;
                                    boolean zH = zG | i0Var2.h(z12);
                                    ImageBucket imageBucket4 = imageBucket3;
                                    boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                    boolean z13 = z10;
                                    boolean zH2 = zE | i0Var2.h(z13);
                                    boolean z14 = z11;
                                    boolean zH3 = zH2 | i0Var2.h(z14);
                                    Object objU = i0Var2.U();
                                    if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                        String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                        coil.request.i iVar = new coil.request.i(context);
                                        iVar.f13340c = strA;
                                        in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                        iVar.j(i19, i20);
                                        iVar.d(z13);
                                        iVar.n = Boolean.valueOf(z14);
                                        CachePolicy cachePolicy = CachePolicy.ENABLED;
                                        iVar.q = cachePolicy;
                                        iVar.p = cachePolicy;
                                        objU = iVar.b();
                                        i0Var2.t0(objU);
                                    }
                                    coil.request.k kVar = (coil.request.k) objU;
                                    Integer num4 = num3;
                                    if (num4 == null) {
                                        i0Var2.j0(509625891);
                                        i0Var2.s(false);
                                        cVarA0 = null;
                                    } else {
                                        i0Var2.j0(509625892);
                                        cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                        i0Var2.s(false);
                                    }
                                    androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                    coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                                } else {
                                    i0Var2.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                        androidx.compose.ui.graphics.b0 b0Var9 = b0Var4;
                        z8 = z10;
                        b0Var3 = b0Var9;
                        imageBucket2 = imageBucket3;
                        z7 = z11;
                        z4 = z9;
                    } else {
                        i0Var.c0();
                        z7 = z3;
                        b0Var3 = b0Var2;
                        num3 = num2;
                        z8 = z5;
                        imageBucket2 = imageBucket;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i2 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i3);
                                this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 100663296;
                z5 = z2;
                i14 = i5;
                i15 = i4 & 512;
                if (i15 != 0) {
                    i16 = i14 | 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (i0Var.h(z3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i16 = i14 | i17;
                } else {
                    i16 = i14;
                }
                if ((i16 & 306783363) == 306783362) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (i0Var.Z(i16 & 1, z6)) {
                    if (i18 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    if (i6 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i8 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i10 != 0) {
                        imageBucket3 = ImageBucket.MODERATE_HIGH;
                    } else {
                        imageBucket3 = imageBucket;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z5;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            androidx.compose.ui.graphics.painter.c cVarA0;
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                int i19 = iS < 1 ? 1 : iS;
                                int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                int i20 = iS2 < 1 ? 1 : iS2;
                                Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                String str2 = str;
                                boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                boolean z12 = z9;
                                boolean zH = zG | i0Var2.h(z12);
                                ImageBucket imageBucket4 = imageBucket3;
                                boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                boolean z13 = z10;
                                boolean zH2 = zE | i0Var2.h(z13);
                                boolean z14 = z11;
                                boolean zH3 = zH2 | i0Var2.h(z14);
                                Object objU = i0Var2.U();
                                if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                    String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                    coil.request.i iVar = new coil.request.i(context);
                                    iVar.f13340c = strA;
                                    in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                    iVar.j(i19, i20);
                                    iVar.d(z13);
                                    iVar.n = Boolean.valueOf(z14);
                                    CachePolicy cachePolicy = CachePolicy.ENABLED;
                                    iVar.q = cachePolicy;
                                    iVar.p = cachePolicy;
                                    objU = iVar.b();
                                    i0Var2.t0(objU);
                                }
                                coil.request.k kVar = (coil.request.k) objU;
                                Integer num4 = num3;
                                if (num4 == null) {
                                    i0Var2.j0(509625891);
                                    i0Var2.s(false);
                                    cVarA0 = null;
                                } else {
                                    i0Var2.j0(509625892);
                                    cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                    i0Var2.s(false);
                                }
                                androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                    androidx.compose.ui.graphics.b0 b0Var10 = b0Var4;
                    z8 = z10;
                    b0Var3 = b0Var10;
                    imageBucket2 = imageBucket3;
                    z7 = z11;
                    z4 = z9;
                } else {
                    i0Var.c0();
                    z7 = z3;
                    b0Var3 = b0Var2;
                    num3 = num2;
                    z8 = z5;
                    imageBucket2 = imageBucket;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i3);
                            this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 1572864;
            num2 = num;
            i10 = i4 & 128;
            i11 = 12582912;
            if (i10 == 0) {
                i5 |= i11;
            } else if ((12582912 & i2) == 0) {
                if (imageBucket == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = imageBucket.ordinal();
                }
                if (i0Var.e(iOrdinal)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                if ((100663296 & i2) == 0) {
                    z5 = z2;
                    if (i0Var.h(z5)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                i14 = i5;
                i15 = i4 & 512;
                if (i15 != 0) {
                    i16 = i14 | 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (i0Var.h(z3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i16 = i14 | i17;
                } else {
                    i16 = i14;
                }
                if ((i16 & 306783363) == 306783362) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (i0Var.Z(i16 & 1, z6)) {
                    if (i18 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    if (i6 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i8 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i10 != 0) {
                        imageBucket3 = ImageBucket.MODERATE_HIGH;
                    } else {
                        imageBucket3 = imageBucket;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z5;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            androidx.compose.ui.graphics.painter.c cVarA0;
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                int i19 = iS < 1 ? 1 : iS;
                                int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                int i20 = iS2 < 1 ? 1 : iS2;
                                Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                String str2 = str;
                                boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                boolean z12 = z9;
                                boolean zH = zG | i0Var2.h(z12);
                                ImageBucket imageBucket4 = imageBucket3;
                                boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                boolean z13 = z10;
                                boolean zH2 = zE | i0Var2.h(z13);
                                boolean z14 = z11;
                                boolean zH3 = zH2 | i0Var2.h(z14);
                                Object objU = i0Var2.U();
                                if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                    String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                    coil.request.i iVar = new coil.request.i(context);
                                    iVar.f13340c = strA;
                                    in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                    iVar.j(i19, i20);
                                    iVar.d(z13);
                                    iVar.n = Boolean.valueOf(z14);
                                    CachePolicy cachePolicy = CachePolicy.ENABLED;
                                    iVar.q = cachePolicy;
                                    iVar.p = cachePolicy;
                                    objU = iVar.b();
                                    i0Var2.t0(objU);
                                }
                                coil.request.k kVar = (coil.request.k) objU;
                                Integer num4 = num3;
                                if (num4 == null) {
                                    i0Var2.j0(509625891);
                                    i0Var2.s(false);
                                    cVarA0 = null;
                                } else {
                                    i0Var2.j0(509625892);
                                    cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                    i0Var2.s(false);
                                }
                                androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                    androidx.compose.ui.graphics.b0 b0Var11 = b0Var4;
                    z8 = z10;
                    b0Var3 = b0Var11;
                    imageBucket2 = imageBucket3;
                    z7 = z11;
                    z4 = z9;
                } else {
                    i0Var.c0();
                    z7 = z3;
                    b0Var3 = b0Var2;
                    num3 = num2;
                    z8 = z5;
                    imageBucket2 = imageBucket;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i3);
                            this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 100663296;
            z5 = z2;
            i14 = i5;
            i15 = i4 & 512;
            if (i15 != 0) {
                i16 = i14 | 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (i0Var.h(z3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i16 = i14 | i17;
            } else {
                i16 = i14;
            }
            if ((i16 & 306783363) == 306783362) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (i0Var.Z(i16 & 1, z6)) {
                if (i18 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                if (i6 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i8 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i10 != 0) {
                    imageBucket3 = ImageBucket.MODERATE_HIGH;
                } else {
                    imageBucket3 = imageBucket;
                }
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = z5;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        androidx.compose.ui.graphics.painter.c cVarA0;
                        androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        yVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                        }
                        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                            androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                            int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                            int i19 = iS < 1 ? 1 : iS;
                            int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                            int i20 = iS2 < 1 ? 1 : iS2;
                            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                            String str2 = str;
                            boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                            boolean z12 = z9;
                            boolean zH = zG | i0Var2.h(z12);
                            ImageBucket imageBucket4 = imageBucket3;
                            boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                            boolean z13 = z10;
                            boolean zH2 = zE | i0Var2.h(z13);
                            boolean z14 = z11;
                            boolean zH3 = zH2 | i0Var2.h(z14);
                            Object objU = i0Var2.U();
                            if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                coil.request.i iVar = new coil.request.i(context);
                                iVar.f13340c = strA;
                                in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                iVar.j(i19, i20);
                                iVar.d(z13);
                                iVar.n = Boolean.valueOf(z14);
                                CachePolicy cachePolicy = CachePolicy.ENABLED;
                                iVar.q = cachePolicy;
                                iVar.p = cachePolicy;
                                objU = iVar.b();
                                i0Var2.t0(objU);
                            }
                            coil.request.k kVar = (coil.request.k) objU;
                            Integer num4 = num3;
                            if (num4 == null) {
                                i0Var2.j0(509625891);
                                i0Var2.s(false);
                                cVarA0 = null;
                            } else {
                                i0Var2.j0(509625892);
                                cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                i0Var2.s(false);
                            }
                            androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                            coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                androidx.compose.ui.graphics.b0 b0Var12 = b0Var4;
                z8 = z10;
                b0Var3 = b0Var12;
                imageBucket2 = imageBucket3;
                z7 = z11;
                z4 = z9;
            } else {
                i0Var.c0();
                z7 = z3;
                b0Var3 = b0Var2;
                num3 = num2;
                z8 = z5;
                imageBucket2 = imageBucket;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i3);
                        this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 24576;
        b0Var2 = b0Var;
        i6 = i4 & 32;
        if (i6 != 0) {
            if ((196608 & i2) == 0) {
                z4 = z;
                if (i0Var.h(z4)) {
                    i7 = 131072;
                } else {
                    i7 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i7;
            }
            i8 = i4 & 64;
            if (i8 != 0) {
                if ((1572864 & i2) == 0) {
                    num2 = num;
                    if (i0Var.g(num2)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i5 |= i9;
                }
                i10 = i4 & 128;
                i11 = 12582912;
                if (i10 == 0) {
                    i5 |= i11;
                } else if ((12582912 & i2) == 0) {
                    if (imageBucket == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = imageBucket.ordinal();
                    }
                    if (i0Var.e(iOrdinal)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i5 |= i11;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    if ((100663296 & i2) == 0) {
                        z5 = z2;
                        if (i0Var.h(z5)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i5 |= i13;
                    }
                    i14 = i5;
                    i15 = i4 & 512;
                    if (i15 != 0) {
                        i16 = i14 | 805306368;
                    } else if ((i2 & 805306368) == 0) {
                        if (i0Var.h(z3)) {
                            i17 = 536870912;
                        } else {
                            i17 = 268435456;
                        }
                        i16 = i14 | i17;
                    } else {
                        i16 = i14;
                    }
                    if ((i16 & 306783363) == 306783362) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (i0Var.Z(i16 & 1, z6)) {
                        if (i18 != 0) {
                            b0Var4 = null;
                        } else {
                            b0Var4 = b0Var2;
                        }
                        if (i6 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i8 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i10 != 0) {
                            imageBucket3 = ImageBucket.MODERATE_HIGH;
                        } else {
                            imageBucket3 = imageBucket;
                        }
                        if (i12 != 0) {
                            z10 = true;
                        } else {
                            z10 = z5;
                        }
                        if (i15 != 0) {
                            z11 = true;
                        } else {
                            z11 = z3;
                        }
                        z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                            @Override // kotlin.jvm.functions.c
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                androidx.compose.ui.graphics.painter.c cVarA0;
                                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                yVar.getClass();
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                                }
                                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                                if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                    int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                    int i19 = iS < 1 ? 1 : iS;
                                    int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                    int i20 = iS2 < 1 ? 1 : iS2;
                                    Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                    String str2 = str;
                                    boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                    boolean z12 = z9;
                                    boolean zH = zG | i0Var2.h(z12);
                                    ImageBucket imageBucket4 = imageBucket3;
                                    boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                    boolean z13 = z10;
                                    boolean zH2 = zE | i0Var2.h(z13);
                                    boolean z14 = z11;
                                    boolean zH3 = zH2 | i0Var2.h(z14);
                                    Object objU = i0Var2.U();
                                    if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                        String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                        coil.request.i iVar = new coil.request.i(context);
                                        iVar.f13340c = strA;
                                        in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                        iVar.j(i19, i20);
                                        iVar.d(z13);
                                        iVar.n = Boolean.valueOf(z14);
                                        CachePolicy cachePolicy = CachePolicy.ENABLED;
                                        iVar.q = cachePolicy;
                                        iVar.p = cachePolicy;
                                        objU = iVar.b();
                                        i0Var2.t0(objU);
                                    }
                                    coil.request.k kVar = (coil.request.k) objU;
                                    Integer num4 = num3;
                                    if (num4 == null) {
                                        i0Var2.j0(509625891);
                                        i0Var2.s(false);
                                        cVarA0 = null;
                                    } else {
                                        i0Var2.j0(509625892);
                                        cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                        i0Var2.s(false);
                                    }
                                    androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                    coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                                } else {
                                    i0Var2.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                        androidx.compose.ui.graphics.b0 b0Var13 = b0Var4;
                        z8 = z10;
                        b0Var3 = b0Var13;
                        imageBucket2 = imageBucket3;
                        z7 = z11;
                        z4 = z9;
                    } else {
                        i0Var.c0();
                        z7 = z3;
                        b0Var3 = b0Var2;
                        num3 = num2;
                        z8 = z5;
                        imageBucket2 = imageBucket;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iT = androidx.compose.runtime.j.t(i2 | 1);
                                int iT2 = androidx.compose.runtime.j.t(i3);
                                this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i5 |= 100663296;
                z5 = z2;
                i14 = i5;
                i15 = i4 & 512;
                if (i15 != 0) {
                    i16 = i14 | 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (i0Var.h(z3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i16 = i14 | i17;
                } else {
                    i16 = i14;
                }
                if ((i16 & 306783363) == 306783362) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (i0Var.Z(i16 & 1, z6)) {
                    if (i18 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    if (i6 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i8 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i10 != 0) {
                        imageBucket3 = ImageBucket.MODERATE_HIGH;
                    } else {
                        imageBucket3 = imageBucket;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z5;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            androidx.compose.ui.graphics.painter.c cVarA0;
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                int i19 = iS < 1 ? 1 : iS;
                                int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                int i20 = iS2 < 1 ? 1 : iS2;
                                Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                String str2 = str;
                                boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                boolean z12 = z9;
                                boolean zH = zG | i0Var2.h(z12);
                                ImageBucket imageBucket4 = imageBucket3;
                                boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                boolean z13 = z10;
                                boolean zH2 = zE | i0Var2.h(z13);
                                boolean z14 = z11;
                                boolean zH3 = zH2 | i0Var2.h(z14);
                                Object objU = i0Var2.U();
                                if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                    String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                    coil.request.i iVar = new coil.request.i(context);
                                    iVar.f13340c = strA;
                                    in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                    iVar.j(i19, i20);
                                    iVar.d(z13);
                                    iVar.n = Boolean.valueOf(z14);
                                    CachePolicy cachePolicy = CachePolicy.ENABLED;
                                    iVar.q = cachePolicy;
                                    iVar.p = cachePolicy;
                                    objU = iVar.b();
                                    i0Var2.t0(objU);
                                }
                                coil.request.k kVar = (coil.request.k) objU;
                                Integer num4 = num3;
                                if (num4 == null) {
                                    i0Var2.j0(509625891);
                                    i0Var2.s(false);
                                    cVarA0 = null;
                                } else {
                                    i0Var2.j0(509625892);
                                    cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                    i0Var2.s(false);
                                }
                                androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                    androidx.compose.ui.graphics.b0 b0Var14 = b0Var4;
                    z8 = z10;
                    b0Var3 = b0Var14;
                    imageBucket2 = imageBucket3;
                    z7 = z11;
                    z4 = z9;
                } else {
                    i0Var.c0();
                    z7 = z3;
                    b0Var3 = b0Var2;
                    num3 = num2;
                    z8 = z5;
                    imageBucket2 = imageBucket;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i3);
                            this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 1572864;
            num2 = num;
            i10 = i4 & 128;
            i11 = 12582912;
            if (i10 == 0) {
                i5 |= i11;
            } else if ((12582912 & i2) == 0) {
                if (imageBucket == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = imageBucket.ordinal();
                }
                if (i0Var.e(iOrdinal)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                if ((100663296 & i2) == 0) {
                    z5 = z2;
                    if (i0Var.h(z5)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                i14 = i5;
                i15 = i4 & 512;
                if (i15 != 0) {
                    i16 = i14 | 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (i0Var.h(z3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i16 = i14 | i17;
                } else {
                    i16 = i14;
                }
                if ((i16 & 306783363) == 306783362) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (i0Var.Z(i16 & 1, z6)) {
                    if (i18 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    if (i6 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i8 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i10 != 0) {
                        imageBucket3 = ImageBucket.MODERATE_HIGH;
                    } else {
                        imageBucket3 = imageBucket;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z5;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            androidx.compose.ui.graphics.painter.c cVarA0;
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                int i19 = iS < 1 ? 1 : iS;
                                int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                int i20 = iS2 < 1 ? 1 : iS2;
                                Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                String str2 = str;
                                boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                boolean z12 = z9;
                                boolean zH = zG | i0Var2.h(z12);
                                ImageBucket imageBucket4 = imageBucket3;
                                boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                boolean z13 = z10;
                                boolean zH2 = zE | i0Var2.h(z13);
                                boolean z14 = z11;
                                boolean zH3 = zH2 | i0Var2.h(z14);
                                Object objU = i0Var2.U();
                                if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                    String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                    coil.request.i iVar = new coil.request.i(context);
                                    iVar.f13340c = strA;
                                    in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                    iVar.j(i19, i20);
                                    iVar.d(z13);
                                    iVar.n = Boolean.valueOf(z14);
                                    CachePolicy cachePolicy = CachePolicy.ENABLED;
                                    iVar.q = cachePolicy;
                                    iVar.p = cachePolicy;
                                    objU = iVar.b();
                                    i0Var2.t0(objU);
                                }
                                coil.request.k kVar = (coil.request.k) objU;
                                Integer num4 = num3;
                                if (num4 == null) {
                                    i0Var2.j0(509625891);
                                    i0Var2.s(false);
                                    cVarA0 = null;
                                } else {
                                    i0Var2.j0(509625892);
                                    cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                    i0Var2.s(false);
                                }
                                androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                    androidx.compose.ui.graphics.b0 b0Var15 = b0Var4;
                    z8 = z10;
                    b0Var3 = b0Var15;
                    imageBucket2 = imageBucket3;
                    z7 = z11;
                    z4 = z9;
                } else {
                    i0Var.c0();
                    z7 = z3;
                    b0Var3 = b0Var2;
                    num3 = num2;
                    z8 = z5;
                    imageBucket2 = imageBucket;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i3);
                            this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 100663296;
            z5 = z2;
            i14 = i5;
            i15 = i4 & 512;
            if (i15 != 0) {
                i16 = i14 | 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (i0Var.h(z3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i16 = i14 | i17;
            } else {
                i16 = i14;
            }
            if ((i16 & 306783363) == 306783362) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (i0Var.Z(i16 & 1, z6)) {
                if (i18 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                if (i6 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i8 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i10 != 0) {
                    imageBucket3 = ImageBucket.MODERATE_HIGH;
                } else {
                    imageBucket3 = imageBucket;
                }
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = z5;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        androidx.compose.ui.graphics.painter.c cVarA0;
                        androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        yVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                        }
                        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                            androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                            int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                            int i19 = iS < 1 ? 1 : iS;
                            int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                            int i20 = iS2 < 1 ? 1 : iS2;
                            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                            String str2 = str;
                            boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                            boolean z12 = z9;
                            boolean zH = zG | i0Var2.h(z12);
                            ImageBucket imageBucket4 = imageBucket3;
                            boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                            boolean z13 = z10;
                            boolean zH2 = zE | i0Var2.h(z13);
                            boolean z14 = z11;
                            boolean zH3 = zH2 | i0Var2.h(z14);
                            Object objU = i0Var2.U();
                            if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                coil.request.i iVar = new coil.request.i(context);
                                iVar.f13340c = strA;
                                in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                iVar.j(i19, i20);
                                iVar.d(z13);
                                iVar.n = Boolean.valueOf(z14);
                                CachePolicy cachePolicy = CachePolicy.ENABLED;
                                iVar.q = cachePolicy;
                                iVar.p = cachePolicy;
                                objU = iVar.b();
                                i0Var2.t0(objU);
                            }
                            coil.request.k kVar = (coil.request.k) objU;
                            Integer num4 = num3;
                            if (num4 == null) {
                                i0Var2.j0(509625891);
                                i0Var2.s(false);
                                cVarA0 = null;
                            } else {
                                i0Var2.j0(509625892);
                                cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                i0Var2.s(false);
                            }
                            androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                            coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                androidx.compose.ui.graphics.b0 b0Var16 = b0Var4;
                z8 = z10;
                b0Var3 = b0Var16;
                imageBucket2 = imageBucket3;
                z7 = z11;
                z4 = z9;
            } else {
                i0Var.c0();
                z7 = z3;
                b0Var3 = b0Var2;
                num3 = num2;
                z8 = z5;
                imageBucket2 = imageBucket;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i3);
                        this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 196608;
        z4 = z;
        i8 = i4 & 64;
        if (i8 != 0) {
            if ((1572864 & i2) == 0) {
                num2 = num;
                if (i0Var.g(num2)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i5 |= i9;
            }
            i10 = i4 & 128;
            i11 = 12582912;
            if (i10 == 0) {
                i5 |= i11;
            } else if ((12582912 & i2) == 0) {
                if (imageBucket == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = imageBucket.ordinal();
                }
                if (i0Var.e(iOrdinal)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i5 |= i11;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                if ((100663296 & i2) == 0) {
                    z5 = z2;
                    if (i0Var.h(z5)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i5 |= i13;
                }
                i14 = i5;
                i15 = i4 & 512;
                if (i15 != 0) {
                    i16 = i14 | 805306368;
                } else if ((i2 & 805306368) == 0) {
                    if (i0Var.h(z3)) {
                        i17 = 536870912;
                    } else {
                        i17 = 268435456;
                    }
                    i16 = i14 | i17;
                } else {
                    i16 = i14;
                }
                if ((i16 & 306783363) == 306783362) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (i0Var.Z(i16 & 1, z6)) {
                    if (i18 != 0) {
                        b0Var4 = null;
                    } else {
                        b0Var4 = b0Var2;
                    }
                    if (i6 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i8 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i10 != 0) {
                        imageBucket3 = ImageBucket.MODERATE_HIGH;
                    } else {
                        imageBucket3 = imageBucket;
                    }
                    if (i12 != 0) {
                        z10 = true;
                    } else {
                        z10 = z5;
                    }
                    if (i15 != 0) {
                        z11 = true;
                    } else {
                        z11 = z3;
                    }
                    z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                        @Override // kotlin.jvm.functions.c
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            androidx.compose.ui.graphics.painter.c cVarA0;
                            androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            yVar.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                            }
                            androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                                androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                                int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                                int i19 = iS < 1 ? 1 : iS;
                                int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                                int i20 = iS2 < 1 ? 1 : iS2;
                                Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                                String str2 = str;
                                boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                                boolean z12 = z9;
                                boolean zH = zG | i0Var2.h(z12);
                                ImageBucket imageBucket4 = imageBucket3;
                                boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                                boolean z13 = z10;
                                boolean zH2 = zE | i0Var2.h(z13);
                                boolean z14 = z11;
                                boolean zH3 = zH2 | i0Var2.h(z14);
                                Object objU = i0Var2.U();
                                if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                    String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                    coil.request.i iVar = new coil.request.i(context);
                                    iVar.f13340c = strA;
                                    in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                    iVar.j(i19, i20);
                                    iVar.d(z13);
                                    iVar.n = Boolean.valueOf(z14);
                                    CachePolicy cachePolicy = CachePolicy.ENABLED;
                                    iVar.q = cachePolicy;
                                    iVar.p = cachePolicy;
                                    objU = iVar.b();
                                    i0Var2.t0(objU);
                                }
                                coil.request.k kVar = (coil.request.k) objU;
                                Integer num4 = num3;
                                if (num4 == null) {
                                    i0Var2.j0(509625891);
                                    i0Var2.s(false);
                                    cVarA0 = null;
                                } else {
                                    i0Var2.j0(509625892);
                                    cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                    i0Var2.s(false);
                                }
                                androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                                coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                            } else {
                                i0Var2.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                    androidx.compose.ui.graphics.b0 b0Var17 = b0Var4;
                    z8 = z10;
                    b0Var3 = b0Var17;
                    imageBucket2 = imageBucket3;
                    z7 = z11;
                    z4 = z9;
                } else {
                    i0Var.c0();
                    z7 = z3;
                    b0Var3 = b0Var2;
                    num3 = num2;
                    z8 = z5;
                    imageBucket2 = imageBucket;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(i2 | 1);
                            int iT2 = androidx.compose.runtime.j.t(i3);
                            this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i5 |= 100663296;
            z5 = z2;
            i14 = i5;
            i15 = i4 & 512;
            if (i15 != 0) {
                i16 = i14 | 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (i0Var.h(z3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i16 = i14 | i17;
            } else {
                i16 = i14;
            }
            if ((i16 & 306783363) == 306783362) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (i0Var.Z(i16 & 1, z6)) {
                if (i18 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                if (i6 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i8 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i10 != 0) {
                    imageBucket3 = ImageBucket.MODERATE_HIGH;
                } else {
                    imageBucket3 = imageBucket;
                }
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = z5;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        androidx.compose.ui.graphics.painter.c cVarA0;
                        androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        yVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                        }
                        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                            androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                            int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                            int i19 = iS < 1 ? 1 : iS;
                            int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                            int i20 = iS2 < 1 ? 1 : iS2;
                            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                            String str2 = str;
                            boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                            boolean z12 = z9;
                            boolean zH = zG | i0Var2.h(z12);
                            ImageBucket imageBucket4 = imageBucket3;
                            boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                            boolean z13 = z10;
                            boolean zH2 = zE | i0Var2.h(z13);
                            boolean z14 = z11;
                            boolean zH3 = zH2 | i0Var2.h(z14);
                            Object objU = i0Var2.U();
                            if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                coil.request.i iVar = new coil.request.i(context);
                                iVar.f13340c = strA;
                                in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                iVar.j(i19, i20);
                                iVar.d(z13);
                                iVar.n = Boolean.valueOf(z14);
                                CachePolicy cachePolicy = CachePolicy.ENABLED;
                                iVar.q = cachePolicy;
                                iVar.p = cachePolicy;
                                objU = iVar.b();
                                i0Var2.t0(objU);
                            }
                            coil.request.k kVar = (coil.request.k) objU;
                            Integer num4 = num3;
                            if (num4 == null) {
                                i0Var2.j0(509625891);
                                i0Var2.s(false);
                                cVarA0 = null;
                            } else {
                                i0Var2.j0(509625892);
                                cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                i0Var2.s(false);
                            }
                            androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                            coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                androidx.compose.ui.graphics.b0 b0Var18 = b0Var4;
                z8 = z10;
                b0Var3 = b0Var18;
                imageBucket2 = imageBucket3;
                z7 = z11;
                z4 = z9;
            } else {
                i0Var.c0();
                z7 = z3;
                b0Var3 = b0Var2;
                num3 = num2;
                z8 = z5;
                imageBucket2 = imageBucket;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i3);
                        this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 1572864;
        num2 = num;
        i10 = i4 & 128;
        i11 = 12582912;
        if (i10 == 0) {
            i5 |= i11;
        } else if ((12582912 & i2) == 0) {
            if (imageBucket == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = imageBucket.ordinal();
            }
            if (i0Var.e(iOrdinal)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i5 |= i11;
        }
        i12 = i4 & 256;
        if (i12 != 0) {
            if ((100663296 & i2) == 0) {
                z5 = z2;
                if (i0Var.h(z5)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i5 |= i13;
            }
            i14 = i5;
            i15 = i4 & 512;
            if (i15 != 0) {
                i16 = i14 | 805306368;
            } else if ((i2 & 805306368) == 0) {
                if (i0Var.h(z3)) {
                    i17 = 536870912;
                } else {
                    i17 = 268435456;
                }
                i16 = i14 | i17;
            } else {
                i16 = i14;
            }
            if ((i16 & 306783363) == 306783362) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (i0Var.Z(i16 & 1, z6)) {
                if (i18 != 0) {
                    b0Var4 = null;
                } else {
                    b0Var4 = b0Var2;
                }
                if (i6 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i8 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i10 != 0) {
                    imageBucket3 = ImageBucket.MODERATE_HIGH;
                } else {
                    imageBucket3 = imageBucket;
                }
                if (i12 != 0) {
                    z10 = true;
                } else {
                    z10 = z5;
                }
                if (i15 != 0) {
                    z11 = true;
                } else {
                    z11 = z3;
                }
                z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        androidx.compose.ui.graphics.painter.c cVarA0;
                        androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        yVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                        }
                        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                        if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                            androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                            int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                            int i19 = iS < 1 ? 1 : iS;
                            int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                            int i20 = iS2 < 1 ? 1 : iS2;
                            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                            String str2 = str;
                            boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                            boolean z12 = z9;
                            boolean zH = zG | i0Var2.h(z12);
                            ImageBucket imageBucket4 = imageBucket3;
                            boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                            boolean z13 = z10;
                            boolean zH2 = zE | i0Var2.h(z13);
                            boolean z14 = z11;
                            boolean zH3 = zH2 | i0Var2.h(z14);
                            Object objU = i0Var2.U();
                            if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                                String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                                coil.request.i iVar = new coil.request.i(context);
                                iVar.f13340c = strA;
                                in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                                iVar.j(i19, i20);
                                iVar.d(z13);
                                iVar.n = Boolean.valueOf(z14);
                                CachePolicy cachePolicy = CachePolicy.ENABLED;
                                iVar.q = cachePolicy;
                                iVar.p = cachePolicy;
                                objU = iVar.b();
                                i0Var2.t0(objU);
                            }
                            coil.request.k kVar = (coil.request.k) objU;
                            Integer num4 = num3;
                            if (num4 == null) {
                                i0Var2.j0(509625891);
                                i0Var2.s(false);
                                cVarA0 = null;
                            } else {
                                i0Var2.j0(509625892);
                                cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                                i0Var2.s(false);
                            }
                            androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                            coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                        } else {
                            i0Var2.c0();
                        }
                        return Unit.f87273a;
                    }
                }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
                androidx.compose.ui.graphics.b0 b0Var19 = b0Var4;
                z8 = z10;
                b0Var3 = b0Var19;
                imageBucket2 = imageBucket3;
                z7 = z11;
                z4 = z9;
            } else {
                i0Var.c0();
                z7 = z3;
                b0Var3 = b0Var2;
                num3 = num2;
                z8 = z5;
                imageBucket2 = imageBucket;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iT = androidx.compose.runtime.j.t(i2 | 1);
                        int iT2 = androidx.compose.runtime.j.t(i3);
                        this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 100663296;
        z5 = z2;
        i14 = i5;
        i15 = i4 & 512;
        if (i15 != 0) {
            i16 = i14 | 805306368;
        } else if ((i2 & 805306368) == 0) {
            if (i0Var.h(z3)) {
                i17 = 536870912;
            } else {
                i17 = 268435456;
            }
            i16 = i14 | i17;
        } else {
            i16 = i14;
        }
        if ((i16 & 306783363) == 306783362) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (i0Var.Z(i16 & 1, z6)) {
            if (i18 != 0) {
                b0Var4 = null;
            } else {
                b0Var4 = b0Var2;
            }
            if (i6 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (i8 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            if (i10 != 0) {
                imageBucket3 = ImageBucket.MODERATE_HIGH;
            } else {
                imageBucket3 = imageBucket;
            }
            if (i12 != 0) {
                z10 = true;
            } else {
                z10 = z5;
            }
            if (i15 != 0) {
                z11 = true;
            } else {
                z11 = z3;
            }
            z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(54945827, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.widget.restaurant.card.compose.o0
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.ui.graphics.painter.c cVarA0;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        androidx.compose.runtime.z2 z2Var = androidx.compose.ui.platform.i1.f8066h;
                        int iS = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.d());
                        int i19 = iS < 1 ? 1 : iS;
                        int iS2 = ((androidx.compose.ui.unit.d) i0Var2.k(z2Var)).S(yVar.c());
                        int i20 = iS2 < 1 ? 1 : iS2;
                        Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
                        String str2 = str;
                        boolean zG = i0Var2.g(str2) | i0Var2.e(i19) | i0Var2.e(i20);
                        boolean z12 = z9;
                        boolean zH = zG | i0Var2.h(z12);
                        ImageBucket imageBucket4 = imageBucket3;
                        boolean zE = zH | i0Var2.e(imageBucket4.ordinal());
                        boolean z13 = z10;
                        boolean zH2 = zE | i0Var2.h(z13);
                        boolean z14 = z11;
                        boolean zH3 = zH2 | i0Var2.h(z14);
                        Object objU = i0Var2.U();
                        if (zH3 || objU == androidx.compose.runtime.l.f6605a) {
                            String strA = in.swiggy.android.widget.compose.kit.r.a(i19, i20, 232, null, str2, z12, false, false, false);
                            coil.request.i iVar = new coil.request.i(context);
                            iVar.f13340c = strA;
                            in.swiggy.android.utils.toolargetool.d.V(iVar, imageBucket4);
                            iVar.j(i19, i20);
                            iVar.d(z13);
                            iVar.n = Boolean.valueOf(z14);
                            CachePolicy cachePolicy = CachePolicy.ENABLED;
                            iVar.q = cachePolicy;
                            iVar.p = cachePolicy;
                            objU = iVar.b();
                            i0Var2.t0(objU);
                        }
                        coil.request.k kVar = (coil.request.k) objU;
                        Integer num4 = num3;
                        if (num4 == null) {
                            i0Var2.j0(509625891);
                            i0Var2.s(false);
                            cVarA0 = null;
                        } else {
                            i0Var2.j0(509625892);
                            cVarA0 = com.google.android.play.core.appupdate.b.A0(num4.intValue(), i0Var2, 0);
                            i0Var2.s(false);
                        }
                        androidx.compose.ui.graphics.painter.c cVar = cVarA0;
                        coil.compose.l.b(kVar, null, n2.f3607c, cVar, cVar, null, null, null, null, pVar, b0Var4, i0Var2, 37296, 0, 11232);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, ((i16 >> 9) & 14) | 3072, 6);
            androidx.compose.ui.graphics.b0 b0Var110 = b0Var4;
            z8 = z10;
            b0Var3 = b0Var110;
            imageBucket2 = imageBucket3;
            z7 = z11;
            z4 = z9;
        } else {
            i0Var.c0();
            z7 = z3;
            b0Var3 = b0Var2;
            num3 = num2;
            z8 = z5;
            imageBucket2 = imageBucket;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    int iT2 = androidx.compose.runtime.j.t(i3);
                    this.f77055a.c(str, v0Var, pVar, qVar, b0Var3, z4, num3, imageBucket2, z8, z7, (androidx.compose.runtime.m) obj, iT, iT2, i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    public final void d(v0 v0Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.n nVar;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1321579369);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(v0Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.f3607c, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, 2);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3588d, androidx.compose.ui.b.f6890m, i0Var, 54);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            String str = v0Var.G;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (str == null) {
                i0Var.j0(26698470);
                i0Var.s(false);
                nVar = nVar2;
                z = false;
            } else {
                i0Var.j0(26698471);
                nVar = nVar2;
                z = false;
                com.facebook.internal.x.g(str, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_HEADING, in.swiggy.android.widget.compose.kit.e.j(nVar2, "overlay_subtext1"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var.s(false);
            }
            String str2 = v0Var.H;
            if (str2 == null || StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                i0Var.j0(27166787);
            } else {
                i0Var.j0(27166788);
                com.facebook.internal.x.g(str2, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_OVERLAY_HEADING, in.swiggy.android.widget.compose.kit.e.j(nVar, "overlay_subtext2"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(this, v0Var, i2, 10);
        }
    }

    public final void e(v0 v0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(570356167);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(v0Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            List list = v0Var.B;
            kotlinx.coroutines.flow.p0 p0Var = v0Var.C;
            kotlinx.coroutines.flow.p0 p0Var2 = v0Var.D;
            RestaurantExtraActionsMenuStyle restaurantExtraActionsMenuStyle = RestaurantExtraActionsMenuStyle.ImageCard;
            String str = v0Var.E;
            IconColor iconColor = IconColor.COLOR_BACKGROUND_PRIMARY;
            int i4 = i3 & 112;
            int i5 = i3 & 14;
            boolean z = (i4 == 32) | (i5 == 4);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new f0(yVar, v0Var, 1);
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            boolean z2 = (i4 == 32) | (i5 == 4);
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new f0(yVar, v0Var, 2);
                i0Var.t0(objU2);
            }
            Function0 function1 = (Function0) objU2;
            boolean z3 = (i4 == 32) | (i5 == 4);
            Object objU3 = i0Var.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(26, yVar, v0Var);
                i0Var.t0(objU3);
            }
            y0.e(list, p0Var, p0Var2, restaurantExtraActionsMenuStyle, str, iconColor, function0, function1, (Function1) objU3, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.n.b, "extra_actions_layout"), i0Var, 199680);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(this, v0Var, yVar, i2, 19);
        }
    }

    public final void f(v0 v0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var;
        Object restaurantCardRenderer$FavouriteIcon$2$1;
        int i4;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(242372324);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(v0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.g(qVar) ? 256 : 128;
        }
        int i5 = i3;
        if (i0Var2.Z(i5 & 1, (i5 & 147) != 146)) {
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.dls.o.imagecard_like_animation), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.l lVarG2 = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.q(in.swiggy.android.dls.o.imagecard_unlike_animation), null, i0Var2, 0, 62);
            com.airbnb.lottie.compose.f fVarB = com.airbnb.lottie.compose.b.b(i0Var2);
            View view = (View) i0Var2.k(AndroidCompositionLocals_androidKt.f7936f);
            com.airbnb.lottie.j value = v0Var.y ? lVarG.getValue() : lVarG2.getValue();
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var2.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            boolean zI = i0Var2.i(value) | i0Var2.g(fVarB);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new RestaurantCardRenderer$FavouriteIcon$1$1(value, h1Var, fVarB, null);
                i0Var2.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var2, value, (Function2) objU2);
            Boolean boolValueOf = Boolean.valueOf(v0Var.y);
            int i6 = i5 & 14;
            boolean zG = (i6 == 4) | i0Var2.g(lVarG) | i0Var2.g(lVarG2) | i0Var2.g(fVarB);
            Object objU3 = i0Var2.U();
            if (zG || objU3 == w0Var) {
                i4 = i6;
                restaurantCardRenderer$FavouriteIcon$2$1 = new RestaurantCardRenderer$FavouriteIcon$2$1(h1Var, v0Var, fVarB, lVarG, lVarG2, null);
                i0Var2.t0(restaurantCardRenderer$FavouriteIcon$2$1);
            } else {
                i4 = i6;
                restaurantCardRenderer$FavouriteIcon$2$1 = objU3;
            }
            androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) restaurantCardRenderer$FavouriteIcon$2$1);
            com.airbnb.lottie.j jVarF = fVarB.f();
            boolean zG2 = i0Var2.g(fVarB);
            Object objU4 = i0Var2.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new in.swiggy.android.compose.search.cart.b(fVarB, 8);
                i0Var2.t0(objU4);
            }
            Function0 function0 = (Function0) objU4;
            androidx.compose.ui.q qVarO = n2.o(qVar, 36.0f);
            boolean zI2 = i0Var2.i(view) | ((i5 & 112) == 32) | (i4 == 4);
            Object objU5 = i0Var2.U();
            if (zI2 || objU5 == w0Var) {
                objU5 = new in.swiggy.android.referral.y(29, view, yVar, v0Var);
                i0Var2.t0(objU5);
            }
            i0Var = i0Var2;
            com.airbnb.lottie.compose.c.c(jVarF, function0, in.swiggy.android.widget.compose.kit.e.c(qVarO, (Function0) objU5), false, false, false, false, null, false, null, null, null, false, false, null, null, false, i0Var, 0, 0, 131064);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n0(this, v0Var, yVar, qVar, i2, 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [in.swiggy.android.widget.restaurant.card.compose.u0] */
    /* JADX WARN: Type inference failed for: r33v0, types: [in.swiggy.android.widget.restaurant.card.compose.u0, java.lang.Object] */
    public final void g(final v0 v0Var, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        final ?? r1;
        androidx.compose.ui.graphics.c0 c0Var;
        androidx.compose.foundation.pager.c cVar;
        ?? r11 = (androidx.compose.runtime.i0) mVar;
        r11.l0(242822140);
        if ((i2 & 6) == 0) {
            i3 = (r11.g(v0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= r11.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            ?? r2 = this;
            i3 |= r11.g(r2) ? 256 : 128;
            r1 = r2;
        } else {
            r1 = this;
        }
        if (r11.Z(i3 & 1, (i3 & 147) != 146)) {
            if (z) {
                float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                in.swiggy.android.accounts.utils.b.C(fArrG);
                c0Var = new androidx.compose.ui.graphics.c0(fArrG);
            } else {
                c0Var = null;
            }
            final androidx.compose.ui.graphics.c0 c0Var2 = c0Var;
            List list = v0Var.f77123e;
            if (list.size() > 1) {
                r11.j0(1189863135);
                final int size = list.size();
                boolean zE = r11.e(size);
                Object objU = r11.U();
                Object obj = androidx.compose.runtime.l.f6605a;
                if (zE || objU == obj) {
                    int i4 = 1073741823 % size;
                    objU = Integer.valueOf(1073741823 - (i4 + ((((i4 ^ size) & ((-i4) | i4)) >> 31) & size)));
                    r11.t0(objU);
                }
                int iIntValue = ((Number) objU).intValue();
                Object objU2 = r11.U();
                if (objU2 == obj) {
                    objU2 = new in.swiggy.android.widget.instamart.item.component.l0(26);
                    r11.t0(objU2);
                }
                androidx.compose.foundation.pager.c cVarB = androidx.compose.foundation.pager.k0.b(iIntValue, (Function0) objU2, r11, 384, 2);
                androidx.compose.runtime.h1 h1VarA = androidx.compose.foundation.interaction.e.a(cVarB.p, r11);
                Object objU3 = r11.U();
                if (objU3 == obj) {
                    objU3 = androidx.compose.runtime.t.p(Boolean.FALSE);
                    r11.t0(objU3);
                }
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU3;
                AccessibilityManager accessibilityManager = (AccessibilityManager) ((Context) r11.k(AndroidCompositionLocals_androidKt.b)).getSystemService(AccessibilityManager.class);
                Integer numValueOf = Integer.valueOf(size);
                Boolean bool = (Boolean) h1Var.getValue();
                bool.getClass();
                Boolean bool2 = (Boolean) h1VarA.getValue();
                bool2.getClass();
                Object[] objArr = {cVarB, numValueOf, bool, bool2};
                boolean zG = r11.g(h1VarA) | r11.i(accessibilityManager) | r11.g(cVarB);
                Object objU4 = r11.U();
                if (zG || objU4 == obj) {
                    objU4 = new RestaurantCardRenderer$ImageCarousel$1$1(accessibilityManager, cVarB, h1Var, h1VarA, null);
                    cVar = cVarB;
                    r11.t0(objU4);
                } else {
                    cVar = cVarB;
                }
                androidx.compose.runtime.j.j(objArr, (Function2) objU4, r11);
                androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(n2.f3607c);
                Object objU5 = r11.U();
                if (objU5 == obj) {
                    objU5 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(5, h1Var);
                    r11.t0(objU5);
                }
                final androidx.compose.foundation.pager.c cVar2 = cVar;
                androidx.compose.foundation.pager.g.a(cVar, androidx.compose.ui.layout.i0.h(qVarB, 0L, 0.7f, (Function1) objU5, 4), null, null, 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, false, null, null, null, null, androidx.compose.runtime.internal.g.d(-1733259680, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.widget.restaurant.card.compose.k0
                    @Override // kotlin.jvm.functions.d
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        int iIntValue2 = ((Integer) obj3).intValue();
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj4;
                        ((Integer) obj5).getClass();
                        ((androidx.compose.foundation.pager.a0) obj2).getClass();
                        v0 v0Var2 = v0Var;
                        List list2 = v0Var2.f77123e;
                        int i5 = size;
                        int i6 = iIntValue2 % i5;
                        String str = (String) list2.get(i6 + (i5 & (((i6 ^ i5) & ((-i6) | i6)) >> 31)));
                        androidx.compose.ui.q qVarB2 = androidx.compose.ui.draw.n.b(n2.f3607c);
                        if (v0Var2.f77125g) {
                            qVarB2 = androidx.compose.ui.graphics.i0.h(qVarB2, new androidx.compose.foundation.lazy.b0(cVar2, iIntValue2, 16));
                        }
                        androidx.compose.ui.q qVar = qVarB2;
                        this.f76976a.c(str, v0Var2, androidx.compose.ui.layout.o.f7679a, qVar, c0Var2, false, Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing), null, false, false, mVar2, 905970048, 0, 160);
                        return Unit.f87273a;
                    }
                }, r11), r11, 221232, 16332);
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6887j, r11, 6);
                int iHashCode = Long.hashCode(r11.T);
                androidx.compose.runtime.internal.k kVarM = r11.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(r11, qVarE);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                r11.n0();
                if (r11.S) {
                    r11.l(function0);
                } else {
                    r11.w0();
                }
                androidx.compose.runtime.j.r(r11, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(r11, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(r11, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(r11, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(r11, qVarD, androidx.compose.ui.node.f.f7794d);
                r11.j0(1614116304);
                int i5 = 0;
                while (i5 < size) {
                    androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(n2.o(androidx.compose.foundation.layout.k.m(1.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 6.0f), androidx.compose.foundation.shape.g.f4514a);
                    int iD = cVar2.f4370d.d() % size;
                    androidx.compose.foundation.layout.n1.a(r11, androidx.compose.foundation.p.d(qVarA, i5 == iD + ((((iD ^ size) & ((-iD) | iD)) >> 31) & size) ? f77102a : b, androidx.compose.ui.graphics.i0.b));
                    i5++;
                }
                androidx.appcompat.widget.a1.x(r11, false, true, false);
            } else {
                r11.j0(1194007494);
                c((String) list.get(0), v0Var, androidx.compose.ui.layout.o.f7679a, n2.f3607c, c0Var2, false, Integer.valueOf(in.swiggy.dls.componentkit.f.dls_ck_placeholder_vertical_listing), null, false, false, r11, ((i3 << 3) & 112) | 3456, (i3 >> 6) & 14, 928);
                r11.s(false);
            }
        } else {
            r11.c0();
        }
        y1 y1VarW = r11.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.selection.q0((Object) this, v0Var, z, i2, 8);
        }
    }

    public final void h(final p pVar, final v0 v0Var, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        p pVar2;
        v0 v0Var2;
        y1 y1VarW;
        Function2 function2;
        int iIntValue;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1996742429);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(pVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(v0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.d(14.0f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(this) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            String str = pVar.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.layout.p pVar3 = androidx.compose.ui.layout.o.b;
            if (str == null || StringsKt.T(str)) {
                pVar2 = pVar;
                v0Var2 = v0Var;
                i0Var.j0(312160767);
                i0Var.s(false);
                Integer num = pVar2.f77054c;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    int i4 = v0Var2.t;
                    Integer numValueOf = Integer.valueOf(i4);
                    if (i4 == 0) {
                        numValueOf = null;
                    }
                    iIntValue = numValueOf != null ? numValueOf.intValue() : in.swiggy.dls.componentkit.f.dls_ck_offers_icon;
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(iIntValue, i0Var, 0), null, n2.g(nVar, 14.0f), null, pVar3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            } else {
                i0Var.j0(343519964);
                c(str, v0Var, pVar3, n2.g(nVar, 14.0f), null, true, null, ImageBucket.PASSIVE, false, false, i0Var, (i3 & 112) | 12779904, (i3 >> 9) & 14, 848);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i5 = 0;
                function2 = new Function2(this) { // from class: in.swiggy.android.widget.restaurant.card.compose.q0
                    public final /* synthetic */ u0 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i6 = i5;
                        int i7 = i2;
                        v0 v0Var3 = v0Var;
                        p pVar4 = pVar;
                        u0 u0Var = this.b;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i6) {
                            case 0:
                                u0Var.h(pVar4, v0Var3, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                break;
                            default:
                                u0Var.h(pVar4, v0Var3, mVar2, androidx.compose.runtime.j.t(i7 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            }
            y1VarW.f6839d = function2;
        }
        pVar2 = pVar;
        v0Var2 = v0Var;
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i6 = 1;
            final p pVar4 = pVar2;
            final v0 v0Var3 = v0Var2;
            function2 = new Function2(this) { // from class: in.swiggy.android.widget.restaurant.card.compose.q0
                public final /* synthetic */ u0 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i7 = i6;
                    int i8 = i2;
                    v0 v0Var4 = v0Var3;
                    p pVar5 = pVar4;
                    u0 u0Var = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i7) {
                        case 0:
                            u0Var.h(pVar5, v0Var4, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                            break;
                        default:
                            u0Var.h(pVar5, v0Var4, mVar2, androidx.compose.runtime.j.t(i8 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public final void i(v0 v0Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1600534051);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(v0Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(this) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            List<p> listW0 = CollectionsKt.w0(v0Var.s, 3);
            androidx.compose.ui.q qVarZ = n2.z(qVar, eVar, 2);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(new androidx.compose.foundation.layout.h(6.0f, true, new androidx.appcompat.app.c0(false)), eVar, i0Var, 6);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarZ);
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
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            int i4 = i3;
            androidx.compose.ui.n nVar2 = nVar;
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.dls.componentkit.l.dls_ck_top_offers), TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_HEADING, in.swiggy.android.widget.compose.kit.e.j(nVar, "top_offers_text"), 1, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
            i0Var = i0Var;
            float f2 = 2.0f;
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.p.d(n2.g(n2.s(androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(nVar2, "seperator_view"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 12.0f), 3.0f), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.foundation.shape.g.b(1.0f)));
            i0Var.j0(-1181038290);
            for (p pVar : listW0) {
                androidx.compose.ui.q qVarZ2 = n2.z(nVar2, eVar, 2);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarZ2);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                int i5 = i4 << 3;
                h(pVar, v0Var, i0Var, (i5 & 7168) | (i5 & 112) | 384);
                androidx.compose.ui.n nVar3 = nVar2;
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                com.facebook.internal.x.g(pVar.f77053a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_OVERLAY_HEADING, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 200.0f, 1, androidx.compose.foundation.layout.k.o(nVar3, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14)), 1, null, 2, false, null, false, null, null, null, i0Var2, 1600944, 0, 8096);
                i0Var = i0Var2;
                i0Var.s(true);
                nVar2 = nVar3;
                f2 = f2;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.instamart.tooltip.compose.a(this, v0Var, qVar, i2, 18);
        }
    }

    public final void j(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-253573986);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.p.c(qVar, com.moengage.pushbase.a.W(r, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(this, qVar, i2);
        }
    }

    public final void k(v0 v0Var, in.swiggy.android.widget.compose.kit.y yVar, int i2, androidx.compose.ui.q qVar, Function0 function0, androidx.compose.runtime.m mVar, int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var;
        boolean z;
        androidx.compose.runtime.i0 i0Var2;
        boolean z2;
        u0 u0Var = this;
        v0 v0Var2 = v0Var;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-1550694666);
        if ((i3 & 6) == 0) {
            i4 = (i0Var3.g(v0Var2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var3.e(i2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= i0Var3.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= i0Var3.i(function0) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= i0Var3.g(u0Var) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var3.Z(i4 & 1, (74883 & i4) != 74882)) {
            List listW0 = CollectionsKt.w0(v0Var2.s, 2);
            androidx.compose.ui.q qVarZ = n2.z(qVar, androidx.compose.ui.b.f6890m, 2);
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var3, 48);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarZ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function1);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var3.j0(-1685083653);
            Iterator it = listW0.iterator();
            int i5 = 0;
            u0 u0Var2 = u0Var;
            androidx.compose.runtime.i0 i0Var4 = i0Var3;
            while (true) {
                boolean zHasNext = it.hasNext();
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                if (!zHasNext) {
                    androidx.compose.foundation.layout.f fVar3 = fVar2;
                    i0Var4.s(false);
                    if (i2 > 0) {
                        com.swiggy.assure.v1.x0.t(i0Var4, -696957915, nVar, 4.0f, i0Var4);
                        function0.getClass();
                        androidx.compose.ui.q qVarD2 = in.swiggy.android.widget.compose.kit.e.d(in.swiggy.android.widget.compose.kit.e.j(nVar, "see_more_text_v2"), function0, true);
                        i2 i2VarA2 = g2.a(fVar3, fVar, i0Var4, 48);
                        int iHashCode2 = Long.hashCode(i0Var4.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var4, qVarD2);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function2 = androidx.compose.ui.node.f.b;
                        i0Var4.n0();
                        if (i0Var4.S) {
                            i0Var4.l(function2);
                        } else {
                            i0Var4.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var4, i2VarA2, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var4, kVarM2, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var4, qVarD3, androidx.compose.ui.node.f.f7794d);
                        androidx.compose.runtime.i0 i0Var5 = i0Var4;
                        com.facebook.internal.x.g("+" + i2 + " more", TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_OVERLAY_HEADING, null, 1, null, 0, false, null, false, null, null, null, i0Var5, 25008, 0, 8168);
                        androidx.compose.runtime.i0 i0Var6 = i0Var5;
                        androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_chevron_right_secondary, i0Var6, 0), null, androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var6, 440, 120);
                        z = true;
                        i0Var6.s(true);
                        i0Var2 = i0Var6;
                    } else {
                        z = true;
                        i0Var4.j0(-725108240);
                        i0Var2 = i0Var4;
                    }
                    i0Var2.s(false);
                    i0Var2.s(z);
                    i0Var = i0Var2;
                    break;
                }
                Object next = it.next();
                int i6 = i5 + 1;
                if (i5 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                p pVar = (p) next;
                if (i5 > 0) {
                    com.swiggy.assure.v1.x0.t(i0Var4, -432377572, nVar, 10.0f, i0Var4);
                    z2 = false;
                } else {
                    z2 = false;
                    i0Var4.j0(-545959090);
                }
                i0Var4.s(z2);
                u0Var2.h(pVar, v0Var2, i0Var4, ((i4 << 3) & 112) | 384 | ((i4 >> 6) & 7168));
                androidx.compose.runtime.i0 i0Var7 = i0Var4;
                com.facebook.internal.x.g(pVar.f77053a, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_OVERLAY_HEADING, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, listW0.size() > 1 ? 120.0f : 200.0f, 1, androidx.appcompat.widget.a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), false)), 1, null, 2, false, null, false, null, null, null, i0Var7, 1597872, 0, 8096);
                v0Var2 = v0Var;
                fVar2 = fVar2;
                i0Var4 = i0Var7;
                i5 = i6;
                u0Var2 = this;
            }
        } else {
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r3(this, v0Var, yVar, i2, qVar, function0, i3);
        }
    }

    public final void l(v0 v0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2104402350);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(v0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(this) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            kotlinx.coroutines.flow.p0 p0Var = v0Var.u;
            List list = v0Var.s;
            androidx.compose.runtime.h1 h1VarD = androidx.compose.runtime.t.d(p0Var, i0Var, 0);
            boolean zG = i0Var.g(v0Var.f77121c) | i0Var.e(list.size());
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            boolean z = ((Boolean) h1VarD.getValue()).booleanValue() || ((Boolean) h1Var.getValue()).booleanValue();
            int size = list.size() - 2;
            if (size < 0) {
                size = 0;
            }
            if (z) {
                i0Var.j0(-1386789911);
                int i4 = i3 & 14;
                int i5 = i3 >> 3;
                i(v0Var, qVar, i0Var, (i5 & 896) | i4 | (i5 & 112));
                i0Var.s(false);
            } else {
                i0Var.j0(-1386703917);
                boolean zG2 = i0Var.g(h1Var) | ((i3 & 112) == 32) | ((i3 & 14) == 4);
                Object objU2 = i0Var.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = new in.swiggy.android.referral.y(28, yVar, v0Var, h1Var);
                    i0Var.t0(objU2);
                }
                k(v0Var, yVar, size, qVar, (Function0) objU2, i0Var, (i3 & 126) | ((i3 << 3) & 7168) | ((i3 << 6) & 458752));
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new n0(this, v0Var, yVar, qVar, i2, 0);
        }
    }

    public final void m(final androidx.compose.ui.q qVar, final float f2, boolean z, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2133789418);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.d(f2) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.h(z) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                z = false;
            }
            i0Var.j0(468356887);
            long jF = com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), f2, 14);
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.p.c(qVar, com.moengage.pushbase.a.W(z ? kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j), new androidx.compose.ui.graphics.a0(jF)) : kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(jF), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
        } else {
            i0Var.c0();
        }
        final boolean z2 = z;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.widget.restaurant.card.compose.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.f76986a.m(qVar, f2, z2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public final void n(v0 v0Var, float f2, androidx.compose.runtime.m mVar, int i2) {
        y1 y1VarW;
        i0 i0Var;
        int i3;
        boolean z;
        boolean z2;
        u0 u0Var = this;
        androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(1202015624);
        int i4 = i2 | (i0Var2.g(v0Var) ? 4 : 2) | (i0Var2.d(f2) ? 32 : 16) | (i0Var2.g(u0Var) ? 256 : 128);
        boolean z3 = true;
        boolean z4 = false;
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            if (v0Var.r.isEmpty()) {
                y1VarW = i0Var2.w();
                if (y1VarW == null) {
                    return;
                } else {
                    i0Var = new i0(u0Var, v0Var, f2, i2, 1);
                }
            } else {
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "badges_layout"), f77103c, 8.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(6.0f, true, new androidx.appcompat.app.c0(false)), fVar, i0Var2, 54);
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
                i0Var2.j0(-1838758870);
                u0 u0Var2 = u0Var;
                for (a aVar : CollectionsKt.w0(v0Var.r, 2)) {
                    i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var2, 48);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function1);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                    String str = aVar.f76815a;
                    String str2 = null;
                    if (str == null || StringsKt.T(str)) {
                        str = null;
                    }
                    if (str == null) {
                        i0Var2.j0(2118056014);
                    } else {
                        i0Var2.j0(2118056015);
                        u0Var2.b(str, i0Var2, (i4 >> 3) & 112);
                    }
                    i0Var2.s(z4);
                    String str3 = aVar.b;
                    if (str3 != null && !StringsKt.T(str3)) {
                        str2 = str3;
                    }
                    if (str2 == null) {
                        i0Var2.j0(2118220469);
                        i0Var2.s(z4);
                        i3 = i4;
                        z2 = z3;
                        z = z4;
                    } else {
                        i0Var2.j0(2118220470);
                        String str4 = aVar.f76815a;
                        if (str4 == null || StringsKt.T(str4)) {
                            i0Var2.j0(-1460756910);
                        } else {
                            com.swiggy.assure.v1.x0.t(i0Var2, -1431221545, nVar, 4.0f, i0Var2);
                        }
                        i0Var2.s(z4);
                        i3 = i4;
                        z = z4;
                        com.facebook.internal.x.g(str2, TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var2, 1597872, 0, 8104);
                        i0Var2.s(z);
                        z2 = true;
                    }
                    i0Var2.s(z2);
                    z4 = z;
                    z3 = z2;
                    fVar = fVar;
                    nVar = nVar;
                    i4 = i3;
                    u0Var2 = this;
                }
                i0Var2.s(z4);
                i0Var2.s(z3);
            }
            y1VarW.f6839d = i0Var;
        }
        i0Var2.c0();
        y1VarW = i0Var2.w();
        if (y1VarW != null) {
            i0Var = new i0(this, v0Var, f2, i2, 2);
            y1VarW.f6839d = i0Var;
        }
    }

    public final void o(final v0 v0Var, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final in.swiggy.android.widget.compose.kit.y yVar, final float f2, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.foundation.layout.w wVar;
        androidx.compose.runtime.i0 i0Var2;
        u0 u0Var;
        int i3;
        boolean z6;
        boolean z7;
        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6884g;
        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
        i0Var3.l0(-2121075543);
        int i4 = i2 | (i0Var3.g(v0Var) ? 4 : 2) | (i0Var3.h(z) ? 32 : 16) | (i0Var3.h(z2) ? 256 : 128) | (i0Var3.h(z3) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var3.h(z4) ? 16384 : 8192) | (i0Var3.h(z5) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var3.g(yVar) ? 1048576 : 524288) | (i0Var3.d(f2) ? 8388608 : 4194304) | (i0Var3.g(qVar) ? 67108864 : 33554432) | (i0Var3.g(this) ? 536870912 : 268435456);
        if (!i0Var3.Z(i4 & 1, (i4 & 306783379) != 306783378)) {
            i0Var = i0Var3;
            i0Var.c0();
        } else {
            if (v0Var.f77123e.isEmpty()) {
                y1 y1VarW = i0Var3.w();
                if (y1VarW != null) {
                    final int i5 = 0;
                    y1VarW.f6839d = new Function2(this, v0Var, z, z2, z3, z4, z5, yVar, f2, qVar, i2, i5) { // from class: in.swiggy.android.widget.restaurant.card.compose.h0

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f76944a;
                        public final /* synthetic */ u0 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ v0 f76945c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ boolean f76946d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ boolean f76947e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ boolean f76948f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ boolean f76949g;

                        /* JADX INFO: renamed from: h, reason: collision with root package name */
                        public final /* synthetic */ boolean f76950h;

                        /* JADX INFO: renamed from: i, reason: collision with root package name */
                        public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f76951i;

                        /* JADX INFO: renamed from: j, reason: collision with root package name */
                        public final /* synthetic */ float f76952j;

                        /* JADX INFO: renamed from: k, reason: collision with root package name */
                        public final /* synthetic */ androidx.compose.ui.q f76953k;

                        {
                            this.f76944a = i5;
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            switch (this.f76944a) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iT = androidx.compose.runtime.j.t(1);
                                    this.b.o(this.f76945c, this.f76946d, this.f76947e, this.f76948f, this.f76949g, this.f76950h, this.f76951i, this.f76952j, this.f76953k, (androidx.compose.runtime.m) obj, iT);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iT2 = androidx.compose.runtime.j.t(1);
                                    this.b.o(this.f76945c, this.f76946d, this.f76947e, this.f76948f, this.f76949g, this.f76950h, this.f76951i, this.f76952j, this.f76953k, (androidx.compose.runtime.m) obj, iT2);
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            boolean z8 = (v0Var.s.isEmpty() || z2 || v0Var.L) ? false : true;
            androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.c.a(1.0f / (v0Var.f77124f ? 0.5131195f : 0.4664723f), n2.e(in.swiggy.android.widget.compose.kit.e.j(qVar, "image_recycler_view"), 1.0f), false);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function0);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
            int i6 = i4 & 14;
            g(v0Var, z, i0Var3, (i4 & 126) | ((i4 >> 21) & 896));
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            if (z5) {
                i0Var3.j0(558157463);
                i0Var2 = i0Var3;
                wVar = wVar2;
                m(wVar2.a(n2.g(n2.e(nVar, 1.0f), 55.0f), gVar2), 0.2f, false, i0Var2, ((i4 >> 18) & 7168) | 48, 4);
            } else {
                wVar = wVar2;
                i0Var2 = i0Var3;
                i0Var2.j0(544875699);
            }
            i0Var2.s(false);
            int i7 = i4 >> 6;
            androidx.compose.runtime.i0 i0Var4 = i0Var2;
            t(v0Var, z3, z4, z5, yVar, wVar.a(nVar, androidx.compose.ui.b.f6880c), i0Var4, (i7 & 57344) | i6 | (i7 & 112) | (i7 & 896) | (i7 & 7168) | ((i4 >> 9) & 3670016));
            i0Var = i0Var4;
            if (!z5 || z2) {
                u0Var = this;
                i3 = 544875699;
                i0Var.j0(544875699);
                i0Var.s(false);
            } else {
                i0Var.j0(558801829);
                u0Var = this;
                u0Var.m(wVar.a(n2.g(n2.e(nVar, 1.0f), f77105e), gVar), 0.1f, true, i0Var, ((i4 >> 18) & 7168) | 432, 0);
                i0Var.s(false);
                i3 = 544875699;
            }
            if (z8) {
                i0Var.j0(559196304);
                u0Var.j(wVar.a(n2.g(n2.e(nVar, 1.0f), f77106f), gVar), i0Var, (i4 >> 24) & 112);
            } else {
                i0Var.j0(i3);
            }
            i0Var.s(false);
            if (z2) {
                i0Var.j0(559489626);
                u0Var.m(wVar.a(n2.g(n2.e(nVar, 1.0f), 80.0f), gVar), 0.8f, true, i0Var, ((i4 >> 18) & 7168) | 432, 0);
                u0Var.d(v0Var, i0Var, i6 | ((i4 >> 24) & 112));
            } else {
                i0Var.j0(i3);
            }
            i0Var.s(false);
            if (z8) {
                i0Var.j0(559907444);
                androidx.compose.ui.q qVarA2 = wVar.a(in.swiggy.android.widget.compose.kit.e.j(nVar, "dls_ck_restaurant_offers_layout_v2"), gVar);
                z6 = false;
                z7 = true;
                u0Var.l(v0Var, yVar, androidx.compose.foundation.layout.k.o(qVarA2, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 8.0f, 2), i0Var, i6 | ((i4 >> 15) & 112) | ((i4 >> 18) & 7168));
            } else {
                z6 = false;
                z7 = true;
                i0Var.j0(i3);
            }
            i0Var.s(z6);
            i0Var.s(z7);
        }
        y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            final int i8 = 1;
            y1VarW2.f6839d = new Function2(this, v0Var, z, z2, z3, z4, z5, yVar, f2, qVar, i2, i8) { // from class: in.swiggy.android.widget.restaurant.card.compose.h0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f76944a;
                public final /* synthetic */ u0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ v0 f76945c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f76946d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f76947e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f76948f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ boolean f76949g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f76950h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.widget.compose.kit.y f76951i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ float f76952j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f76953k;

                {
                    this.f76944a = i8;
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.f76944a) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iT = androidx.compose.runtime.j.t(1);
                            this.b.o(this.f76945c, this.f76946d, this.f76947e, this.f76948f, this.f76949g, this.f76950h, this.f76951i, this.f76952j, this.f76953k, (androidx.compose.runtime.m) obj, iT);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iT2 = androidx.compose.runtime.j.t(1);
                            this.b.o(this.f76945c, this.f76946d, this.f76947e, this.f76948f, this.f76949g, this.f76950h, this.f76951i, this.f76952j, this.f76953k, (androidx.compose.runtime.m) obj, iT2);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }

    public final void p(v0 v0Var, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1076122061);
        int i3 = i2 | (i0Var.g(v0Var) ? 4 : 2) | (i0Var.g(this) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = v0Var.I;
            String str2 = null;
            String str3 = (str == null || StringsKt.T(str)) ? null : str;
            if (str3 == null) {
                i0Var.j0(1116592904);
                i0Var.s(false);
            } else {
                i0Var.j0(1116592905);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                long jX1 = wVar.X1();
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                float f2 = f77103c;
                androidx.compose.material.l.d(androidx.compose.foundation.layout.k.l(nVar, f2, 8.0f), jX1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 6, 12);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                androidx.compose.ui.n nVar2 = nVar;
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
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
                String str4 = v0Var.J;
                if (str4 != null && !StringsKt.T(str4)) {
                    str2 = str4;
                }
                if (str2 == null) {
                    i0Var.j0(-275581026);
                    i0Var.s(false);
                    z = false;
                } else {
                    i0Var.j0(-275581025);
                    z = false;
                    c(str2, v0Var, androidx.compose.ui.layout.o.b, n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar2, "personalisation_icon"), 14.0f), null, true, null, ImageBucket.PASSIVE, false, false, i0Var, ((i3 << 3) & 112) | 12779904, (i3 >> 3) & 14, 848);
                    i0Var = i0Var;
                    nVar2 = nVar2;
                    com.swiggy.gandalf.widgets.v2.h.v(nVar2, 4.0f, i0Var, false);
                }
                com.facebook.internal.x.g(str3, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, in.swiggy.android.widget.compose.kit.e.j(nVar2, "in_session_personalisation_text"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var.s(true);
                i0Var.s(z);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.e0(this, v0Var, i2, 29);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v10, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v11, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r10v13, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v14, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v7, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r10v9, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r16v10, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r16v3, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r16v6, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r16v8, types: [androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r7v3, types: [androidx.compose.runtime.m] */
    public final void q(v0 v0Var, float f2, androidx.compose.runtime.m mVar, int i2) {
        ?? r10;
        ?? r1;
        androidx.compose.ui.n nVar;
        ?? r11;
        Unit unit;
        ?? r12;
        ?? r13;
        Float fG;
        ?? r14;
        ?? r15;
        ?? r16;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1598647438);
        int i3 = i2 | (i0Var.g(v0Var) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.g(this) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            String str = v0Var.M;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            float f3 = !v0Var.r.isEmpty() ? 0.0f : 12.0f;
            String str2 = v0Var.f77122d;
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            if (str2 == null) {
                i0Var.j0(-1586226005);
                i0Var.s(false);
                r1 = 0;
                r11 = i0Var;
                nVar = nVar2;
            } else {
                i0Var.j0(-1586226004);
                r1 = 0;
                nVar = nVar2;
                com.facebook.internal.x.g(str2, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(nVar2, "name"), f77103c, f3, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                i0Var2.s(false);
                r11 = i0Var2;
            }
            if (str == 0) {
                r11.j0(-1585611833);
                r11.s(r1);
                unit = null;
                r12 = r11;
            } else {
                r11.j0(-1585611832);
                r11.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) r11.k(in.swiggy.android.dls.compose.theme.i0.b);
                r11.s(r1);
                long jX1 = wVar.X1();
                float f4 = f77103c;
                androidx.compose.material.l.d(androidx.compose.foundation.layout.k.l(nVar, f4, 8.0f), jX1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, r11, 6, 12);
                ?? r17 = r11;
                com.facebook.internal.x.g(str, TextStyleV2.CAPTION_NEUTRAL_BOLD, TextColor.COLOR_NEGATIVE, androidx.compose.foundation.layout.k.o(nVar, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1, null, 2, false, null, false, null, null, null, r17, 1600944, 0, 8096);
                ?? r18 = r17;
                r18.s(r1);
                unit = Unit.f87273a;
                r12 = r18;
            }
            if (unit == null) {
                r12.j0(-1584728115);
                String str3 = v0Var.w;
                if (str3 == null || StringsKt.T(str3)) {
                    str3 = null;
                }
                if (str3 == null) {
                    r12.j0(-1584728116);
                    r16 = r12;
                } else {
                    r12.j0(-1584728115);
                    String str4 = str3;
                    TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                    TextColor textColor = TextColor.COLOR_POSITIVE;
                    androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "comms_1");
                    float f5 = f77103c;
                    ?? r19 = r12;
                    com.facebook.internal.x.g(str4, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(qVarJ, f5, 2.0f, f5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1, null, 2, false, null, false, null, null, null, r19, 1597872, 0, 8096);
                    r16 = r19;
                }
                r16.s(r1);
                r16.s(r1);
                r13 = r16;
            } else {
                r12.j0(-1298074740);
                r12.s(r1);
                r13 = r12;
            }
            String str5 = v0Var.f77126h;
            String str6 = (str5 == null || StringsKt.T(str5)) ? null : str5;
            if (str6 == null) {
                r13.j0(-1584174239);
                r14 = r13;
            } else {
                r13.j0(-1584174238);
                float f6 = f77103c;
                androidx.compose.ui.n nVar3 = nVar;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar3, f6, 6.0f, f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, r13, 48);
                int iHashCode = Long.hashCode(r13.T);
                androidx.compose.runtime.internal.k kVarM = r13.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(r13, qVarO);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function0 = androidx.compose.ui.node.f.b;
                r13.n0();
                if (r13.S) {
                    r13.l(function0);
                } else {
                    r13.w0();
                }
                androidx.compose.runtime.j.r(r13, i2VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(r13, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(r13, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(r13, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(r13, qVarD, androidx.compose.ui.node.f.f7794d);
                String str7 = v0Var.f77127i;
                ?? r5 = (!v0Var.F || v0Var.L) ? r1 : 1;
                long j2 = v;
                if (r5 != 0 && str7 != null && !StringsKt.T(str7) && (fG = kotlin.text.w.g(str7)) != null) {
                    float fFloatValue = fG.floatValue();
                    if (fFloatValue >= 4.0f) {
                        j2 = s;
                    } else if (fFloatValue >= 3.5f) {
                        j2 = t;
                    } else if (fFloatValue >= 3.0f) {
                        j2 = u;
                    }
                }
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_rating_star_v2_white, r13, r1), null, androidx.compose.foundation.layout.k.k(n2.o(androidx.compose.foundation.p.d(nVar3, j2, androidx.compose.foundation.shape.g.f4514a), 12.0f), 2.0f), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, r13, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                nVar = nVar3;
                ?? r110 = r13;
                com.facebook.internal.x.g(str6, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar3, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, r110, 1600944, 0, 8096);
                ?? r111 = r110;
                r111.s(true);
                r14 = r111;
            }
            r14.s(r1);
            String str8 = v0Var.q;
            if (str8 == null || StringsKt.T(str8)) {
                str8 = null;
            }
            if (str8 == null) {
                r14.j0(-1583005539);
                r15 = r14;
            } else {
                r14.j0(-1583005538);
                TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
                androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(nVar, "description_1");
                float f7 = f77103c;
                ?? r112 = r14;
                com.facebook.internal.x.g(str8, textStyleV3, textColor2, androidx.compose.foundation.layout.k.o(qVarJ2, f7, 6.0f, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 1, null, 2, false, null, false, null, null, null, r112, 1597872, 0, 8096);
                r15 = r112;
            }
            r15.s(r1);
            r10 = r15;
        } else {
            androidx.compose.runtime.i0 i0Var3 = i0Var;
            i0Var3.c0();
            r10 = i0Var3;
        }
        y1 y1VarW = r10.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i0(this, v0Var, f2, i2, 0);
        }
    }

    public final void r(int i2, int i3, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1631478326);
        int i4 = (i0Var.e(i2) ? 4 : 2) | i3 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.q qVarO = n2.o(in.swiggy.android.widget.compose.kit.e.j(qVar, "swiggy_one_layout"), f77109i);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarO, wVar.Q1(), androidx.compose.foundation.shape.g.f4514a);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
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
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i2, i0Var, i4 & 14);
            androidx.compose.ui.q qVarH = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO2 = n2.o(in.swiggy.android.widget.compose.kit.e.j(qVarH, "swiggy_one_iv"), f77108h);
            if (i2 == in.swiggy.android.dls.i.dls_ck_one_blck_star) {
                qVarH = androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -f77111k, 1, qVarH);
            }
            androidx.compose.foundation.p.a(cVarA0, null, qVarO2.then(qVarH), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j0(this, i2, qVar, i3);
        }
    }

    public final void s(final v0 v0Var, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        y1 y1VarW;
        Function2 function2;
        long j2;
        long jB1;
        androidx.compose.ui.graphics.painter.c cVarA0;
        androidx.compose.ui.q qVarD;
        int i3;
        float f2;
        boolean z;
        androidx.compose.ui.e eVar;
        boolean z2;
        boolean z3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(830077931);
        int i4 = i2 | (i0Var.g(v0Var) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            String str = v0Var.f77128j;
            int i5 = v0Var.o;
            String str2 = v0Var.f77129k;
            if ((str == null || StringsKt.T(str)) && (str2 == null || StringsKt.T(str2))) {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i6 = 0;
                function2 = new Function2(this, v0Var, qVar, i2, i6) { // from class: in.swiggy.android.widget.restaurant.card.compose.g0

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ int f76939a;
                    public final /* synthetic */ u0 b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ v0 f76940c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ androidx.compose.ui.q f76941d;

                    {
                        this.f76939a = i6;
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i7 = this.f76939a;
                        androidx.compose.ui.q qVar2 = this.f76941d;
                        v0 v0Var2 = this.f76940c;
                        u0 u0Var = this.b;
                        androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                        ((Integer) obj2).getClass();
                        switch (i7) {
                            case 0:
                                u0Var.s(v0Var2, qVar2, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                            default:
                                u0Var.s(v0Var2, qVar2, mVar2, androidx.compose.runtime.j.t(1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                TextColor textColor = v0Var.n;
                int[] iArr = t0.f77099a;
                if (iArr[textColor.ordinal()] == 1) {
                    i0Var.j0(-1159014917);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    j2 = wVar.b1();
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1159013125);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    j2 = wVar2.j();
                    i0Var.s(false);
                }
                TextColor textColor2 = v0Var.f77130l;
                int i7 = iArr[textColor2.ordinal()];
                if (i7 == 1) {
                    i0Var.j0(-1159002405);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jB1 = wVar3.b1();
                    i0Var.s(false);
                } else if (i7 == 2) {
                    i0Var.j0(-1159007207);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jB1 = wVar4.N1();
                    i0Var.s(false);
                } else if (i7 == 3) {
                    i0Var.j0(-1159004878);
                    i0Var.j0(468356887);
                    jB1 = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                } else if (i7 != 4) {
                    i0Var.j0(-1158998437);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jB1 = wVar5.j();
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1158999981);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jB1 = wVar6.k();
                    i0Var.s(false);
                }
                long j3 = jB1;
                i0Var.j0(468356887);
                androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                long jQ1 = wVar7.Q1();
                String str3 = (str2 == null || StringsKt.T(str2)) ? null : str2;
                boolean z4 = str == null || StringsKt.T(str);
                if (i5 != 0) {
                    i0Var.j0(-1568931852);
                    cVarA0 = com.google.android.play.core.appupdate.b.A0(i5, i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1568860645);
                    i0Var.s(false);
                    cVarA0 = null;
                }
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                long j4 = jQ1;
                long jQ2 = wVar8.Q1();
                androidx.compose.ui.q qVarI = androidx.compose.foundation.layout.n1.i(in.swiggy.android.widget.compose.kit.e.j(qVar, "sla_layout"), IntrinsicSize.Max);
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                if (cVarA0 != null) {
                    i0Var.j0(-1568198020);
                    boolean zI = i0Var.i(cVarA0);
                    Object objU = i0Var.U();
                    if (zI || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.widget.menu.header.compose.a0(cVarA0, 6);
                        i0Var.t0(objU);
                    }
                    qVarD = androidx.compose.ui.draw.h.a(nVar, (Function1) objU);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1568031147);
                    i0Var.s(false);
                    qVarD = androidx.compose.foundation.p.d(nVar, jQ2, androidx.compose.foundation.shape.g.d(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, 2));
                }
                androidx.compose.ui.q qVarThen = qVarI.then(qVarD);
                float f3 = f77113m;
                float f4 = n;
                float f5 = f77112l;
                androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarThen, f5, f3, f5, f4);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.o, i0Var, 48);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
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
                androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
                if (str == null || StringsKt.T(str)) {
                    str = null;
                }
                if (str == null) {
                    i0Var.j0(1669608855);
                    i0Var.s(false);
                    j4 = j4;
                    i3 = 6;
                    z = true;
                    f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } else {
                    i0Var.j0(1669608856);
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, o, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
                    long j5 = j2;
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
                    androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
                    boolean z5 = false;
                    in.swiggy.android.dls.compose.theme.j.a(DlsTextV2RenderingMode.Legacy, androidx.compose.runtime.internal.g.d(-2083971992, new in.swiggy.android.widget.grid.dish.first.compose.e0(28, str, textColor), i0Var), i0Var, 54, 0);
                    if (v0Var.f77131m) {
                        i0Var.j0(705431886);
                        androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_bolt_12dp, i0Var, 0);
                        androidx.compose.ui.q qVarO2 = n2.o(androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "sla_icon"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, q, 7), p);
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6883f;
                        androidx.compose.ui.graphics.q qVar2 = new androidx.compose.ui.graphics.q(j5, 5);
                        androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.b;
                        i3 = 6;
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        androidx.compose.foundation.p.a(cVarA1, null, qVarO2, gVar, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, qVar2, i0Var, 27704, 32);
                        z5 = false;
                    } else {
                        i3 = 6;
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        i0Var.j0(669146851);
                    }
                    i0Var.s(z5);
                    z = true;
                    i0Var.s(true);
                    i0Var.s(z5);
                }
                if (z4) {
                    eVar = null;
                    z2 = false;
                    i0Var.j0(1634488801);
                    i0Var.s(false);
                } else {
                    com.swiggy.assure.v1.x0.D(i0Var, 1671638302, nVar, 2.0f, i0Var);
                    eVar = null;
                    androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(n2.g(n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "sla_separator"), 1.0f), 1.0f), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j4), new androidx.compose.ui.graphics.a0(j3)), f2, f2, 14), null, i3);
                    z2 = false;
                    androidx.compose.foundation.layout.r.a(qVarC, i0Var, 0);
                    com.swiggy.gandalf.widgets.v2.h.D(nVar, 2.0f, i0Var, false);
                }
                if (str3 != null) {
                    i0Var.j0(1672200270);
                    z3 = z;
                    com.facebook.internal.x.g(str3, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor2, n2.z(in.swiggy.android.widget.compose.kit.e.j(nVar, "free_del_tv"), eVar, 3), 1, null, 0, false, null, false, null, null, null, i0Var, 24624, 0, 8160);
                    i0Var = i0Var;
                } else {
                    z3 = z;
                    i0Var.j0(1634488801);
                }
                i0Var.s(z2);
                i0Var.s(z3);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i8 = 1;
            function2 = new Function2(this, v0Var, qVar, i2, i8) { // from class: in.swiggy.android.widget.restaurant.card.compose.g0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f76939a;
                public final /* synthetic */ u0 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ v0 f76940c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f76941d;

                {
                    this.f76939a = i8;
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i9 = this.f76939a;
                    androidx.compose.ui.q qVar3 = this.f76941d;
                    v0 v0Var2 = this.f76940c;
                    u0 u0Var = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).getClass();
                    switch (i9) {
                        case 0:
                            u0Var.s(v0Var2, qVar3, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            u0Var.s(v0Var2, qVar3, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public final void t(v0 v0Var, boolean z, boolean z2, boolean z3, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        u0 u0Var;
        y1 y1VarW;
        m0 m0Var;
        int i4;
        u0 u0Var2;
        u0 u0Var3 = this;
        v0 v0Var2 = v0Var;
        in.swiggy.android.widget.compose.kit.y yVar2 = yVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1143728067);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(v0Var2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(yVar2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.g(qVar) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.g(u0Var3) ? 1048576 : 524288;
        }
        int i5 = i3;
        if (i0Var.Z(i5 & 1, (599187 & i5) != 599186)) {
            if (z3) {
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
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
                boolean z4 = v0Var2.x;
                androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                if (z4) {
                    i0Var.j0(1757772593);
                    i4 = 1736579195;
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ad_tag_vertical_listing, i0Var, 0), null, n2.g(androidx.compose.foundation.layout.k.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "ad_iv"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 22.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    if (z || z2) {
                        i0Var.j0(-636019546);
                        i0Var.j0(1043118094);
                        in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                        i0Var.s(false);
                        d0Var.getClass();
                        androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 2.0f));
                    } else {
                        i0Var.j0(1736579195);
                    }
                    i0Var.s(false);
                } else {
                    i4 = 1736579195;
                    i0Var.j0(1736579195);
                }
                i0Var.s(false);
                if (z) {
                    i0Var.j0(1758346434);
                    androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "fav_icon");
                    i0Var.j0(1043118094);
                    in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                    i0Var.s(false);
                    d0Var2.getClass();
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    int i6 = i5 >> 9;
                    f(v0Var2, yVar, qVarO2, i0Var, (i5 & 14) | (i6 & 112) | (i6 & 7168));
                    yVar2 = yVar;
                    v0Var2 = v0Var2;
                    u0Var2 = this;
                } else {
                    u0Var2 = this;
                    yVar2 = yVar;
                    v0Var2 = v0Var2;
                    i0Var.j0(i4);
                }
                i0Var.s(false);
                if (z2) {
                    i0Var.j0(1758677421);
                    u0Var2.e(v0Var2, yVar2, i0Var, (i5 & 14) | ((i5 >> 9) & 112) | ((i5 >> 12) & 896));
                } else {
                    i0Var.j0(i4);
                }
                i0Var.s(false);
                i0Var.s(true);
                u0Var = u0Var2;
            } else {
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                } else {
                    m0Var = new m0(u0Var3, v0Var2, z, z2, z3, yVar2, qVar, i2, 0);
                }
            }
            y1VarW.f6839d = m0Var;
        }
        i0Var.c0();
        u0Var = u0Var3;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            m0Var = new m0(u0Var, v0Var2, z, z2, z3, yVar2, qVar, i2, 1);
            y1VarW.f6839d = m0Var;
        }
    }
}
