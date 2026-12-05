package in.swiggy.android.nux.loginlimit;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.layout.p;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.n;
import com.facebook.internal.x;
import com.google.android.exoplayer2.upstream.c0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.android.dw.schema.properties.l4;
import com.swiggy.android.dw.schema.properties.p4;
import com.swiggy.android.dw.schema.properties.q4;
import com.swiggy.android.dw.schema.properties.r4;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.g0;
import in.swiggy.android.composer.feature.referral.ui.e0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.discovery.reorder.l;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.compose.filterchip.dropdown.k;
import in.swiggy.android.dls.o;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dochatbot.model.AIBotParams;
import in.swiggy.android.feature.fraudDetection.ClonedAppDetectFragment;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.r;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.componentkit.menuitem.PriceComparisonStripView;
import in.swiggy.dls.componentkit.menuitem.v;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.Charsets;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f60625a = 0;

    public static AIBotParams A(g0 g0Var) {
        String strDecode;
        String str;
        HttpUrl httpUrl = g0Var.b;
        String strQueryParameter = httpUrl != null ? httpUrl.queryParameter("source") : null;
        if (strQueryParameter == null) {
            strQueryParameter = httpUrl != null ? httpUrl.queryParameter("referrer") : null;
        }
        String str2 = strQueryParameter;
        String strQueryParameter2 = httpUrl != null ? httpUrl.queryParameter("referrer_id") : null;
        if (strQueryParameter2 == null) {
            strQueryParameter2 = httpUrl != null ? httpUrl.queryParameter("id") : null;
        }
        String str3 = strQueryParameter2;
        String strQueryParameter3 = httpUrl != null ? httpUrl.queryParameter("prompt") : null;
        if (strQueryParameter3 != null) {
            try {
                strDecode = URLDecoder.decode(strQueryParameter3, "UTF-8");
            } catch (Exception unused) {
                strDecode = null;
            }
            str = strDecode;
        } else {
            str = null;
        }
        String strQueryParameter4 = httpUrl != null ? httpUrl.queryParameter("is_review") : null;
        return new AIBotParams(str2, str3, str, httpUrl != null ? httpUrl.queryParameter("sub_page") : null, strQueryParameter4 != null ? Boolean.parseBoolean(strQueryParameter4) : false, httpUrl != null ? httpUrl.queryParameter("model_name") : null);
    }

    public static int B(int[] iArr) {
        return iArr[0] & 1;
    }

    public static ClonedAppDetectFragment C(int i2, double d2, double d3) {
        Bundle bundle = new Bundle();
        bundle.putInt("cloned_app_status_code", i2);
        bundle.putDouble(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, d2);
        bundle.putDouble(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, d3);
        ClonedAppDetectFragment clonedAppDetectFragment = new ClonedAppDetectFragment();
        clonedAppDetectFragment.setArguments(bundle);
        return clonedAppDetectFragment;
    }

    public static int D(long j2, long j3) {
        if (j2 == j3) {
            return 0;
        }
        long j4 = j2 < j3 ? j2 : j3;
        if (j2 <= j3) {
            j2 = j3;
        }
        int i2 = (int) ((j2 - j4) / 86400000);
        return j2 < j3 ? i2 : -i2;
    }

    public static final l E(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            String value = iFeatureFlags.getValue("reorder_on_search_config");
            if (value == null) {
                value = "\n        {\"searchBarText\": \"Search by restaurant or dish\", \"isSearchBarEnabled\": true}\n    ";
            }
            aVar.getClass();
            return (l) aVar.b(value, l.Companion.serializer());
        } catch (Exception unused) {
            return new l();
        }
    }

    public static final double F(View view) {
        view.getClass();
        Rect rect = new Rect();
        return view.getLocalVisibleRect(rect) ? (((double) rect.height()) / ((double) view.getMeasuredHeight())) * 100.0d : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static boolean G(int[] iArr, int[] iArr2) {
        for (int i2 = 7; i2 >= 0; i2--) {
            int i3 = iArr[i2] ^ Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE ^ iArr2[i2];
            if (i3 < i4) {
                return false;
            }
            if (i3 > i4) {
                return true;
            }
        }
        return true;
    }

    public static void H(String str) {
        Log.i("NavController", str);
    }

    public static final boolean I(String str) {
        if (str == null) {
            str = "";
        }
        return Intrinsics.e(Uri.parse(str).getQueryParameter(CollectionLinkProcessor.THEME), "gourmet_dark");
    }

    public static boolean J(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i2 = 1; i2 < 8; i2++) {
            if (iArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean K(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i2 = 1; i2 < 4; i2++) {
            if (jArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean L(int[] iArr) {
        for (int i2 = 0; i2 < 8; i2++) {
            if (iArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean M(long[] jArr) {
        for (int i2 = 0; i2 < 4; i2++) {
            if (jArr[i2] != 0) {
                return false;
            }
        }
        return true;
    }

    public static final h1 N(m mVar) {
        i0 i0Var = (i0) mVar;
        View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = t.p(Boolean.FALSE);
            i0Var.t0(objU);
        }
        h1 h1Var = (h1) objU;
        Object objK = i0Var.k(i1.u);
        boolean zI = i0Var.i(view);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new in.swiggy.address.utils.d(view, h1Var, 0);
            i0Var.t0(objU2);
        }
        j.e(objK, (Function1) objU2, i0Var);
        Boolean bool = (Boolean) h1Var.getValue();
        bool.getClass();
        return t.w(bool, i0Var);
    }

    public static void O(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = ((long) iArr2[0]) & 4294967295L;
        long j3 = ((long) iArr2[1]) & 4294967295L;
        long j4 = ((long) iArr2[2]) & 4294967295L;
        long j5 = ((long) iArr2[3]) & 4294967295L;
        long j6 = ((long) iArr2[4]) & 4294967295L;
        long j7 = ((long) iArr2[5]) & 4294967295L;
        long j8 = ((long) iArr2[6]) & 4294967295L;
        long j9 = ((long) iArr2[7]) & 4294967295L;
        long j10 = ((long) iArr[0]) & 4294967295L;
        long j11 = j10 * j2;
        iArr3[0] = (int) j11;
        long j12 = (j10 * j3) + (j11 >>> 32);
        iArr3[1] = (int) j12;
        long j13 = (j10 * j4) + (j12 >>> 32);
        iArr3[2] = (int) j13;
        long j14 = (j10 * j5) + (j13 >>> 32);
        iArr3[3] = (int) j14;
        long j15 = (j10 * j6) + (j14 >>> 32);
        iArr3[4] = (int) j15;
        long j16 = (j10 * j7) + (j15 >>> 32);
        iArr3[5] = (int) j16;
        long j17 = (j10 * j8) + (j16 >>> 32);
        iArr3[6] = (int) j17;
        long j18 = (j10 * j9) + (j17 >>> 32);
        iArr3[7] = (int) j18;
        int i2 = (int) (j18 >>> 32);
        iArr3[8] = i2;
        int i3 = 1;
        for (int i4 = 8; i3 < i4; i4 = 8) {
            long j19 = ((long) iArr[i3]) & 4294967295L;
            long j20 = j6;
            long j21 = (j19 * j2) + (((long) iArr3[i3]) & 4294967295L);
            iArr3[i3] = (int) j21;
            int i5 = i3 + 1;
            long j22 = (j19 * j3) + (((long) iArr3[i5]) & 4294967295L) + (j21 >>> 32);
            iArr3[i5] = (int) j22;
            int i6 = i3 + 2;
            long j23 = (j19 * j4) + (((long) iArr3[i6]) & 4294967295L) + (j22 >>> 32);
            iArr3[i6] = (int) j23;
            int i7 = i3 + 3;
            long j24 = (j19 * j5) + (((long) iArr3[i7]) & 4294967295L) + (j23 >>> 32);
            iArr3[i7] = (int) j24;
            int i8 = i3 + 4;
            long j25 = (j19 * j20) + (((long) iArr3[i8]) & 4294967295L) + (j24 >>> 32);
            iArr3[i8] = (int) j25;
            int i9 = i3 + 5;
            long j26 = (j19 * j7) + (((long) iArr3[i9]) & 4294967295L) + (j25 >>> 32);
            iArr3[i9] = (int) j26;
            int i10 = i3 + 6;
            long j27 = (j19 * j8) + (((long) iArr3[i10]) & 4294967295L) + (j26 >>> 32);
            iArr3[i10] = (int) j27;
            long j28 = j27 >>> 32;
            int i11 = i3 + 7;
            long j29 = (j19 * j9) + (((long) iArr3[i11]) & 4294967295L) + j28;
            iArr3[i11] = (int) j29;
            iArr3[i3 + 8] = (int) (j29 >>> 32);
            i3 = i5;
            j6 = j20;
        }
    }

    public static int P(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = ((long) iArr2[0]) & 4294967295L;
        long j3 = ((long) iArr2[1]) & 4294967295L;
        long j4 = ((long) iArr2[2]) & 4294967295L;
        long j5 = ((long) iArr2[3]) & 4294967295L;
        long j6 = ((long) iArr2[4]) & 4294967295L;
        long j7 = ((long) iArr2[5]) & 4294967295L;
        long j8 = ((long) iArr2[6]) & 4294967295L;
        long j9 = ((long) iArr2[7]) & 4294967295L;
        long j10 = 0;
        int i2 = 0;
        while (i2 < 8) {
            long j11 = ((long) iArr[i2]) & 4294967295L;
            long j12 = (j11 * j2) + (((long) iArr3[i2]) & 4294967295L);
            int i3 = i2;
            iArr3[i3] = (int) j12;
            int i4 = i3 + 1;
            long j13 = (j11 * j3) + (((long) iArr3[i4]) & 4294967295L) + (j12 >>> 32);
            iArr3[i4] = (int) j13;
            int i5 = i3 + 2;
            long j14 = (j11 * j4) + (((long) iArr3[i5]) & 4294967295L) + (j13 >>> 32);
            iArr3[i5] = (int) j14;
            int i6 = i3 + 3;
            long j15 = (j11 * j5) + (((long) iArr3[i6]) & 4294967295L) + (j14 >>> 32);
            iArr3[i6] = (int) j15;
            int i7 = i3 + 4;
            long j16 = (j11 * j6) + (((long) iArr3[i7]) & 4294967295L) + (j15 >>> 32);
            iArr3[i7] = (int) j16;
            int i8 = i3 + 5;
            long j17 = (j11 * j7) + (((long) iArr3[i8]) & 4294967295L) + (j16 >>> 32);
            iArr3[i8] = (int) j17;
            int i9 = i3 + 6;
            long j18 = (j11 * j8) + (((long) iArr3[i9]) & 4294967295L) + (j17 >>> 32);
            iArr3[i9] = (int) j18;
            int i10 = i3 + 7;
            long j19 = (j11 * j9) + (((long) iArr3[i10]) & 4294967295L) + (j18 >>> 32);
            iArr3[i10] = (int) j19;
            int i11 = i3 + 8;
            long j20 = (j19 >>> 32) + (((long) iArr3[i11]) & 4294967295L) + j10;
            iArr3[i11] = (int) j20;
            j10 = j20 >>> 32;
            i2 = i4;
        }
        return (int) j10;
    }

    public static final h0 Q(h0 h0Var, Function0 function0) {
        function0.getClass();
        return new h0(h0Var.f69889a, new q0(2, function0, h0Var), new in.swiggy.android.widget.menu.filter.badge.compose.b(11, function0, h0Var), null, h0Var.f69890c, h0Var.f69891d, h0Var.f69892e, null, null, h0Var.f69895h, null, null, h0Var.v, null, null, null, 60808);
    }

    public static void R(int i2, SwiggyLynxWebView swiggyLynxWebView, String str) {
        str.getClass();
        if (swiggyLynxWebView != null) {
            String strD = w.D("globalJSBridgeHandler('", str, "')");
            swiggyLynxWebView.evaluateJavascript("javascript:try{" + strD + "}catch(error){}", new r(i2, swiggyLynxWebView, str));
        }
    }

    public static void S(in.swiggy.android.widget.compact.item.compose.factory.j jVar, float f2) {
        androidx.cardview.widget.a aVar = (androidx.cardview.widget.a) jVar.b;
        CardView cardView = (CardView) jVar.f69688c;
        boolean useCompatPadding = cardView.getUseCompatPadding();
        boolean preventCornerOverlap = cardView.getPreventCornerOverlap();
        if (f2 != aVar.f2044e || aVar.f2045f != useCompatPadding || aVar.f2046g != preventCornerOverlap) {
            aVar.f2044e = f2;
            aVar.f2045f = useCompatPadding;
            aVar.f2046g = preventCornerOverlap;
            aVar.b(null);
            aVar.invalidateSelf();
        }
        c0(jVar);
    }

    public static void T(int[] iArr, int[] iArr2) {
        long j2 = ((long) iArr[0]) & 4294967295L;
        int i2 = 16;
        int i3 = 0;
        int i4 = 7;
        while (true) {
            int i5 = i4 - 1;
            long j3 = ((long) iArr[i4]) & 4294967295L;
            long j4 = j3 * j3;
            iArr2[i2 - 1] = (i3 << 31) | ((int) (j4 >>> 33));
            i2 -= 2;
            iArr2[i2] = (int) (j4 >>> 1);
            i3 = (int) j4;
            if (i5 <= 0) {
                long j5 = j2 * j2;
                long j6 = (j5 >>> 33) | (((long) (i3 << 31)) & 4294967295L);
                iArr2[0] = (int) j5;
                int i6 = ((int) (j5 >>> 32)) & 1;
                long j7 = ((long) iArr[1]) & 4294967295L;
                long j8 = ((long) iArr2[2]) & 4294967295L;
                long j9 = (j7 * j2) + j6;
                int i7 = (int) j9;
                iArr2[1] = i6 | (i7 << 1);
                long j10 = ((long) iArr[2]) & 4294967295L;
                long j11 = ((long) iArr2[3]) & 4294967295L;
                long j12 = ((long) iArr2[4]) & 4294967295L;
                long j13 = (j10 * j2) + j8 + (j9 >>> 32);
                int i8 = (int) j13;
                iArr2[2] = (i8 << 1) | (i7 >>> 31);
                long jB = j4.b(j10, j7, j13 >>> 32, j11);
                long j14 = j12 + (jB >>> 32);
                long j15 = ((long) iArr[3]) & 4294967295L;
                long j16 = (((long) iArr2[5]) & 4294967295L) + (j14 >>> 32);
                long j17 = j14 & 4294967295L;
                long j18 = (((long) iArr2[6]) & 4294967295L) + (j16 >>> 32);
                long j19 = j16 & 4294967295L;
                long j20 = (j15 * j2) + (jB & 4294967295L);
                int i9 = (int) j20;
                iArr2[3] = (i8 >>> 31) | (i9 << 1);
                int i10 = i9 >>> 31;
                long jB2 = j4.b(j15, j7, j20 >>> 32, j17);
                long jB3 = j4.b(j15, j10, jB2 >>> 32, j19);
                long j21 = j18 + (jB3 >>> 32);
                long j22 = jB3 & 4294967295L;
                long j23 = ((long) iArr[4]) & 4294967295L;
                long j24 = (((long) iArr2[7]) & 4294967295L) + (j21 >>> 32);
                long j25 = (((long) iArr2[8]) & 4294967295L) + (j24 >>> 32);
                long j26 = j24 & 4294967295L;
                long j27 = (j23 * j2) + (jB2 & 4294967295L);
                int i11 = (int) j27;
                iArr2[4] = i10 | (i11 << 1);
                long jB4 = j4.b(j23, j7, j27 >>> 32, j22);
                long jB5 = j4.b(j23, j10, jB4 >>> 32, j21 & 4294967295L);
                long jB6 = j4.b(j23, j15, jB5 >>> 32, j26);
                long j28 = jB5 & 4294967295L;
                long j29 = j25 + (jB6 >>> 32);
                long j30 = jB6 & 4294967295L;
                long j31 = ((long) iArr[5]) & 4294967295L;
                long j32 = (((long) iArr2[9]) & 4294967295L) + (j29 >>> 32);
                long j33 = (((long) iArr2[10]) & 4294967295L) + (j32 >>> 32);
                long j34 = (j31 * j2) + (jB4 & 4294967295L);
                int i12 = (int) j34;
                iArr2[5] = (i11 >>> 31) | (i12 << 1);
                int i13 = i12 >>> 31;
                long jB7 = j4.b(j31, j7, j34 >>> 32, j28);
                long jB8 = j4.b(j31, j10, jB7 >>> 32, j30);
                long jB9 = j4.b(j31, j15, jB8 >>> 32, j29 & 4294967295L);
                long j35 = jB8 & 4294967295L;
                long jB10 = j4.b(j31, j23, jB9 >>> 32, j32 & 4294967295L);
                long j36 = jB9 & 4294967295L;
                long j37 = j33 + (jB10 >>> 32);
                long j38 = ((long) iArr[6]) & 4294967295L;
                long j39 = (((long) iArr2[11]) & 4294967295L) + (j37 >>> 32);
                long j40 = (((long) iArr2[12]) & 4294967295L) + (j39 >>> 32);
                long j41 = (j38 * j2) + (jB7 & 4294967295L);
                int i14 = (int) j41;
                iArr2[6] = i13 | (i14 << 1);
                int i15 = i14 >>> 31;
                long jB11 = j4.b(j38, j7, j41 >>> 32, j35);
                long jB12 = j4.b(j38, j10, jB11 >>> 32, j36);
                long jB13 = j4.b(j38, j15, jB12 >>> 32, jB10 & 4294967295L);
                long j42 = jB12 & 4294967295L;
                long jB14 = j4.b(j38, j23, jB13 >>> 32, j37 & 4294967295L);
                long j43 = jB13 & 4294967295L;
                long jB15 = j4.b(j38, j31, jB14 >>> 32, j39 & 4294967295L);
                long j44 = j40 + (jB15 >>> 32);
                long j45 = ((long) iArr[7]) & 4294967295L;
                long j46 = (((long) iArr2[13]) & 4294967295L) + (j44 >>> 32);
                long j47 = (((long) iArr2[14]) & 4294967295L) + (j46 >>> 32);
                long j48 = j46 & 4294967295L;
                long j49 = (j45 * j2) + (jB11 & 4294967295L);
                int i16 = (int) j49;
                iArr2[7] = (i16 << 1) | i15;
                int i17 = i16 >>> 31;
                long jB16 = j4.b(j45, j7, j49 >>> 32, j42);
                long jB17 = j4.b(j45, j10, jB16 >>> 32, j43);
                long jB18 = j4.b(j45, j15, jB17 >>> 32, jB14 & 4294967295L);
                long jB19 = j4.b(j45, j23, jB18 >>> 32, jB15 & 4294967295L);
                long jB20 = j4.b(j45, j31, jB19 >>> 32, j44 & 4294967295L);
                long jB21 = j4.b(j45, j38, jB20 >>> 32, j48);
                long j50 = j47 + (jB21 >>> 32);
                int i18 = (int) jB16;
                iArr2[8] = (i18 << 1) | i17;
                int i19 = (int) jB17;
                iArr2[9] = (i18 >>> 31) | (i19 << 1);
                int i20 = i19 >>> 31;
                int i21 = (int) jB18;
                iArr2[10] = i20 | (i21 << 1);
                int i22 = i21 >>> 31;
                int i23 = (int) jB19;
                iArr2[11] = i22 | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) jB20;
                iArr2[12] = i24 | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) jB21;
                iArr2[13] = i26 | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) j50;
                iArr2[14] = i28 | (i29 << 1);
                iArr2[15] = ((iArr2[15] + ((int) (j50 >>> 32))) << 1) | (i29 >>> 31);
                return;
            }
            i4 = i5;
        }
    }

    public static int U(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L)) + (j2 >> 32);
        iArr3[1] = (int) j3;
        long j4 = ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L)) + (j3 >> 32);
        iArr3[2] = (int) j4;
        long j5 = ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L)) + (j4 >> 32);
        iArr3[3] = (int) j5;
        long j6 = ((((long) iArr[4]) & 4294967295L) - (((long) iArr2[4]) & 4294967295L)) + (j5 >> 32);
        iArr3[4] = (int) j6;
        long j7 = ((((long) iArr[5]) & 4294967295L) - (((long) iArr2[5]) & 4294967295L)) + (j6 >> 32);
        iArr3[5] = (int) j7;
        long j8 = ((((long) iArr[6]) & 4294967295L) - (((long) iArr2[6]) & 4294967295L)) + (j7 >> 32);
        iArr3[6] = (int) j8;
        long j9 = ((((long) iArr[7]) & 4294967295L) - (((long) iArr2[7]) & 4294967295L)) + (j8 >> 32);
        iArr3[7] = (int) j9;
        return (int) (j9 >> 32);
    }

    public static void V(int i2, int i3, int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[i2]) & 4294967295L) - (((long) iArr2[i3]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = ((((long) iArr[i2 + 1]) & 4294967295L) - (((long) iArr2[i3 + 1]) & 4294967295L)) + (j2 >> 32);
        iArr3[1] = (int) j3;
        long j4 = ((((long) iArr[i2 + 2]) & 4294967295L) - (((long) iArr2[i3 + 2]) & 4294967295L)) + (j3 >> 32);
        iArr3[2] = (int) j4;
        long j5 = ((((long) iArr[i2 + 3]) & 4294967295L) - (((long) iArr2[i3 + 3]) & 4294967295L)) + (j4 >> 32);
        iArr3[3] = (int) j5;
        long j6 = ((((long) iArr[i2 + 4]) & 4294967295L) - (((long) iArr2[i3 + 4]) & 4294967295L)) + (j5 >> 32);
        iArr3[4] = (int) j6;
        long j7 = ((((long) iArr[i2 + 5]) & 4294967295L) - (((long) iArr2[i3 + 5]) & 4294967295L)) + (j6 >> 32);
        iArr3[5] = (int) j7;
        long j8 = ((((long) iArr[i2 + 6]) & 4294967295L) - (((long) iArr2[i3 + 6]) & 4294967295L)) + (j7 >> 32);
        iArr3[6] = (int) j8;
        iArr3[7] = (int) (((((long) iArr[i2 + 7]) & 4294967295L) - (((long) iArr2[i3 + 7]) & 4294967295L)) + (j8 >> 32));
    }

    public static void W(int[] iArr, int[] iArr2) {
        long j2 = (((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L);
        iArr2[0] = (int) j2;
        long j3 = ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L)) + (j2 >> 32);
        iArr2[1] = (int) j3;
        long j4 = ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L)) + (j3 >> 32);
        iArr2[2] = (int) j4;
        long j5 = ((((long) iArr2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L)) + (j4 >> 32);
        iArr2[3] = (int) j5;
        long j6 = ((((long) iArr2[4]) & 4294967295L) - (((long) iArr[4]) & 4294967295L)) + (j5 >> 32);
        iArr2[4] = (int) j6;
        long j7 = ((((long) iArr2[5]) & 4294967295L) - (((long) iArr[5]) & 4294967295L)) + (j6 >> 32);
        iArr2[5] = (int) j7;
        long j8 = ((((long) iArr2[6]) & 4294967295L) - (((long) iArr[6]) & 4294967295L)) + (j7 >> 32);
        iArr2[6] = (int) j8;
        iArr2[7] = (int) (((((long) iArr2[7]) & 4294967295L) - (4294967295L & ((long) iArr[7]))) + (j8 >> 32));
    }

    public static final Shader.TileMode X(int i2) {
        if (i2 == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i2 == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i2 == 2) {
            return Shader.TileMode.MIRROR;
        }
        if (i2 == 3) {
            return Build.VERSION.SDK_INT >= 31 ? androidx.compose.ui.contentcapture.b.e() : Shader.TileMode.CLAMP;
        }
        return Shader.TileMode.CLAMP;
    }

    public static BigInteger Y(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i2 = 0; i2 < 8; i2++) {
            int i3 = iArr[i2];
            if (i3 != 0) {
                u.B(i3, bArr, (7 - i2) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger Z(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i2 = 0; i2 < 4; i2++) {
            long j2 = jArr[i2];
            if (j2 != 0) {
                u.T(j2, bArr, (3 - i2) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static final void a(int i2) {
        if (i2 > 0) {
            return;
        }
        com.google.gson.internal.c.t("px must be > 0.");
    }

    public static String a0(String str) {
        return w.e(')', "UniversalLinkParams(campaignInfo=", str);
    }

    public static final void b(com.airbnb.lottie.j jVar, Map map, Function0 function0, q qVar, m mVar, int i2) {
        map.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1019133803);
        int i3 = (i0Var.i(jVar) ? 4 : 2) | i2 | (i0Var.i(map) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            h1 h1VarW = t.w(function0, i0Var);
            boolean zG = i0Var.g(h1VarW);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new k(5, h1VarW);
                i0Var.t0(objU);
            }
            Function1 function1 = (Function1) objU;
            boolean zI = i0Var.i(map) | i0Var.i(jVar);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new in.swiggy.android.dls.span.d(18, jVar, map);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.viewinterop.g.a(function1, qVar, (Function1) objU2, i0Var, 48, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(jVar, map, function0, qVar, i2, 17);
        }
    }

    public static final void b0(LottieAnimationView lottieAnimationView, boolean z, boolean z2) {
        lottieAnimationView.getClass();
        int i2 = z ? o.imagecard_unlike_animation : o.imagecard_like_animation;
        if (lottieAnimationView.f13953e.l()) {
            return;
        }
        int i3 = 0;
        if (!z2) {
            n.h(lottieAnimationView.getContext(), i2).b(new in.swiggy.android.itemcollection.a(lottieAnimationView, i3));
            return;
        }
        lottieAnimationView.setClickable(false);
        lottieAnimationView.c(new in.swiggy.android.clusterwidget.c(lottieAnimationView, i2, 2));
        lottieAnimationView.j();
    }

    public static final void c(com.swiggy.android.dw.renderer.compose.h hVar, s4 s4Var, p pVar, int i2, int i3, m mVar, int i4) {
        int i5;
        int i6;
        int i7;
        hVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1857223124);
        if ((i4 & 6) == 0) {
            i5 = (i0Var.i(hVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.i(s4Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var.g(pVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 = i2;
            i5 |= i0Var.e(i6) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            i6 = i2;
        }
        if ((i4 & 24576) == 0) {
            i7 = i3;
            i5 |= i0Var.e(i7) ? 16384 : 8192;
        } else {
            i7 = i3;
        }
        int i8 = i5;
        if (i0Var.Z(i8 & 1, (i8 & 9363) != 9362)) {
            boolean zE = Intrinsics.e(s4Var, q4.INSTANCE);
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zE) {
                i0Var.j0(-765141124);
                Function0 function0 = (Function0) i0Var.k(com.swiggy.android.dw.renderer.compose.view.lottie.c.f25640a);
                boolean zG = i0Var.g(function0);
                Object objU = i0Var.U();
                if (zG || objU == w0Var) {
                    objU = com.google.android.gms.internal.ads.a.c(((a0) function0.invoke()).f7017a, i0Var);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.f3607c, ((a0) objU).f7017a, u0Var), i0Var, 0);
                i0Var.s(false);
            } else if (Intrinsics.e(s4Var, r4.INSTANCE)) {
                i0Var.j0(-764752942);
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.imagecard_placeholder_light, i0Var, 0), null, n2.f3607c, null, pVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440 | ((i8 << 6) & 57344), PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0Var.s(false);
            } else if (s4Var instanceof p4) {
                i0Var.j0(-764385127);
                com.swiggy.android.dw.renderer.compose.utils.res.d.a(hVar.f25505c, hVar.b(((p4) s4Var).b, i6, i7, i0Var, ((i8 >> 6) & 1008) | ((i8 << 9) & 7168)), null, n2.f3607c, pVar, null, null, false, i0Var, ((i8 << 6) & 57344) | 1772928, 128);
                i0Var = i0Var;
                i0Var.s(false);
            } else if (s4Var instanceof l4) {
                i0Var.j0(-763873565);
                com.swiggy.android.dw.renderer.compose.utils.res.d.a(hVar.f25505c, "", null, n2.f3607c, pVar, new com.swiggy.android.dw.renderer.compose.utils.res.e(((l4) s4Var).b), null, false, i0Var, ((i8 << 6) & 57344) | 1576368, 128);
                i0Var = i0Var;
                i0Var.s(false);
            } else {
                if (s4Var != null) {
                    throw w.y(1914980462, i0Var, false);
                }
                i0Var.j0(-763425894);
                Function0 function1 = (Function0) i0Var.k(com.swiggy.android.dw.renderer.compose.view.lottie.c.f25640a);
                boolean zG2 = i0Var.g(function1);
                Object objU2 = i0Var.U();
                if (zG2 || objU2 == w0Var) {
                    objU2 = com.google.android.gms.internal.ads.a.c(((a0) function1.invoke()).f7017a, i0Var);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(n2.f3607c, ((a0) objU2).f7017a, u0Var), i0Var, 0);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.lottie.a(hVar, s4Var, pVar, i2, i3, i4, 0);
        }
    }

    public static void c0(in.swiggy.android.widget.compact.item.compose.factory.j jVar) {
        float f2;
        float f3;
        CardView cardView = (CardView) jVar.f69688c;
        if (!cardView.getUseCompatPadding()) {
            jVar.q(0, 0, 0, 0);
            return;
        }
        androidx.cardview.widget.a aVar = (androidx.cardview.widget.a) jVar.b;
        float f4 = aVar.f2044e;
        float f5 = aVar.f2041a;
        if (cardView.getPreventCornerOverlap()) {
            f2 = (float) (((1.0d - androidx.cardview.widget.b.f2051a) * ((double) f5)) + ((double) f4));
        } else {
            int i2 = androidx.cardview.widget.b.b;
            f2 = f4;
        }
        int iCeil = (int) Math.ceil(f2);
        if (cardView.getPreventCornerOverlap()) {
            f3 = (float) (((1.0d - androidx.cardview.widget.b.f2051a) * ((double) f5)) + ((double) (f4 * 1.5f)));
        } else {
            f3 = f4 * 1.5f;
        }
        int iCeil2 = (int) Math.ceil(f3);
        jVar.q(iCeil, iCeil2, iCeil, iCeil2);
    }

    public static final void d(in.swiggy.android.widget.grid.text.box.v2.compose.kit.b bVar, q qVar, m mVar, int i2) {
        int i3;
        bVar.getClass();
        String str = bVar.f73050f;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1417579905);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            qVar = androidx.compose.ui.n.b;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(qVar, 1.0f), "text_box_container");
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            e(bVar.f73048d, bVar.f73049e, i0Var, 0);
            if (str.length() > 0) {
                i0Var.j0(-1552012437);
                h(str, bVar.f73051g, in.swiggy.android.widget.compose.kit.e.j(n2.e(qVar, 1.0f), "subtitle_text"), i0Var, 0);
            } else {
                i0Var.j0(-1553598645);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(bVar, qVar, i2, 23);
        }
    }

    public static in.swiggy.android.commonsui.glide.e d0(Context context) {
        return (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context);
    }

    public static final void e(String str, in.swiggy.android.widget.grid.text.box.v2.compose.kit.a aVar, m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(2048189069);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.g(aVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(n2.e(nVar, 1.0f), "headerContainer");
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new b0(7);
                i0Var.t0(objU);
            }
            h(str, aVar, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.b(nVar, false, (Function1) objU), "title_text"), i0Var, i3 & 126);
            if (aVar.f73046e) {
                x0.t(i0Var, -1636711164, nVar, 8.0f, i0Var);
                long jE = androidx.compose.ui.text.android.k.e(aVar.b, i0Var);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(n2.g(new r1(1.0f, true), 1.0f), com.moengage.pushbase.a.z(kotlin.collections.a0.j(new a0(a0.c(0.28f, jE, 14)), new a0(a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, jE, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
            } else {
                i0Var.j0(-1638994159);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.grid.dish.first.compose.e0(str, aVar, i2, 12);
        }
    }

    public static final void f(final float f2, final long j2, final long j3, float f3, q qVar, m mVar, int i2) {
        float f4;
        qVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-657529472);
        int i3 = (i0Var.d(f2) ? 4 : 2) | i2 | (i0Var.f(j2) ? 32 : 16) | (i0Var.f(j3) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            f4 = f3;
            i3 |= i0Var.d(f4) ? 2048 : 1024;
        } else {
            f4 = f3;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            q qVarE = androidx.compose.foundation.t.e(qVar, f2);
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((i3 & 896) == 256);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                final float f5 = f4;
                Function1 function1 = new Function1() { // from class: in.swiggy.android.composer.common.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                        dVar.getClass();
                        long j4 = j2;
                        float f6 = f5;
                        in.swiggy.android.nux.loginlimit.h.u(dVar, 1.0f, j4, f6);
                        in.swiggy.android.nux.loginlimit.h.u(dVar, f2, j3, f6);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(function1);
                objU = function1;
            }
            f2.c(qVarE, (Function1) objU, i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material3.h(f2, j2, j3, f3, qVar, i2);
        }
    }

    public static final void g(String str, String str2, String str3, String str4, Function0 function0, m mVar, int i2) {
        String str5;
        Function0 function1;
        boolean z;
        boolean z2;
        int i3;
        float f2;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1108239097);
        int i4 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(str3) ? 256 : 128) | (i0Var.g(str4) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 16384 : 8192);
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarA = androidx.compose.ui.draw.n.a(n2.e(nVar, 1.0f), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12));
            long j2 = a0.f7009e;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            q qVarD = androidx.compose.foundation.p.d(qVarA, j2, u0Var);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var, z0VarD, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var, qVarD2, function7);
            q qVarD3 = androidx.compose.foundation.p.d(n2.w(n2.e(androidx.compose.foundation.layout.k.n(nVar, 16.0f, 8.0f, 16.0f, 24.0f), 1.0f), null, 3), j2, u0Var);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3588d, eVar, i0Var, 6);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarD3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, a0VarA, function3);
            j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            j.r(i0Var, qVarD4, function7);
            q qVarThen = androidx.compose.foundation.p.d(n2.g(n2.s(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7), androidx.compose.foundation.shape.g.b(16.0f)), 40.0f), 4.0f), u.i0(CardThemeColor.COLOR_BORDER_SECONDARY, i0Var), u0Var).then(new b1(androidx.compose.ui.b.n));
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarThen);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, a0VarA2, function3);
            j.r(i0Var, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var, function5, i0Var, function6);
            j.r(i0Var, qVarD5, function7);
            i0Var.s(true);
            if (str3.length() > 0) {
                i0Var.j0(-387200561);
                i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                q qVarD6 = androidx.compose.ui.j.d(i0Var, nVar);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, i2VarA, function3);
                j.r(i0Var, kVarM4, function4);
                androidx.activity.a.u(iHashCode4, i0Var, function5, i0Var, function6);
                j.r(i0Var, qVarD6, function7);
                coil.request.i iVar = new coil.request.i((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
                iVar.f13340c = str3;
                z = true;
                z2 = false;
                i3 = 16384;
                f2 = 24.0f;
                coil.compose.l.a(iVar.b(), "", n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 1.0f), 158.0f), null, null, null, null, i0Var, 432, 1016);
                i0Var.s(true);
            } else {
                z = true;
                z2 = false;
                i3 = 16384;
                f2 = 24.0f;
                i0Var.j0(-389986035);
            }
            i0Var.s(z2);
            x.g(str, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, null, 0, false, null, false, null, null, null, i0Var, (i4 & 14) | 432, 0, 8184);
            x.g(str2, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(r14, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, ((i4 >> 3) & 14) | 3504, 0, 8176);
            i0Var = i0Var;
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            boolean z3 = (i4 & 57344) == i3 ? z : z2;
            Object objU = i0Var.U();
            if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                function1 = function0;
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(17, function1);
                i0Var.t0(objU);
            } else {
                function1 = function0;
            }
            q qVarK = androidx.compose.foundation.p.k(qVarO, false, null, null, null, (Function0) objU, 15);
            str5 = str4;
            in.swiggy.android.instamart_widgets.di.a.b((i4 >> 9) & 14, i0Var, qVarK, str5);
            i0Var.s(z);
            i0Var.s(z);
        } else {
            str5 = str4;
            function1 = function0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(str, str2, str3, str5, function1, i2, 14);
        }
    }

    public static final void h(String str, in.swiggy.android.widget.grid.text.box.v2.compose.kit.a aVar, q qVar, m mVar, int i2) {
        i0 i0Var;
        int i3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(72707673);
        int i4 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.g(aVar) ? 32 : 16) | (i0Var2.g(qVar) ? 256 : 128);
        if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
            TextStyleV2 textStyleV2 = aVar.f73043a;
            TextColor textColor = aVar.b;
            int i5 = in.swiggy.android.widget.grid.text.box.v2.compose.a.f73034a[aVar.f73045d.ordinal()];
            if (i5 == 1) {
                i3 = 5;
            } else {
                if (i5 != 2) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                i3 = 3;
            }
            i0Var = i0Var2;
            x.g(str, textStyleV2, textColor, qVar, aVar.f73044c, new androidx.compose.ui.text.style.j(i3), 2, false, null, false, null, null, null, i0Var, (i4 & 14) | 1572864 | ((i4 << 3) & 7168), 0, 8064);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.landing.service.b(str, aVar, qVar, i2, 20);
        }
    }

    public static int i(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (j2 >>> 32);
        iArr3[1] = (int) j3;
        long j4 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (j3 >>> 32);
        iArr3[2] = (int) j4;
        long j5 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (j4 >>> 32);
        iArr3[3] = (int) j5;
        long j6 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (j5 >>> 32);
        iArr3[4] = (int) j6;
        long j7 = (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L) + (j6 >>> 32);
        iArr3[5] = (int) j7;
        long j8 = (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L) + (j7 >>> 32);
        iArr3[6] = (int) j8;
        long j9 = (((long) iArr[7]) & 4294967295L) + (((long) iArr2[7]) & 4294967295L) + (j8 >>> 32);
        iArr3[7] = (int) j9;
        return (int) (j9 >>> 32);
    }

    public static int j(int[] iArr, int[] iArr2, int[] iArr3) {
        long j2 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L);
        iArr3[0] = (int) j2;
        long j3 = (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L) + (j2 >>> 32);
        iArr3[1] = (int) j3;
        long j4 = (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L) + (j3 >>> 32);
        iArr3[2] = (int) j4;
        long j5 = (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L) + (j4 >>> 32);
        iArr3[3] = (int) j5;
        long j6 = (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (((long) iArr3[4]) & 4294967295L) + (j5 >>> 32);
        iArr3[4] = (int) j6;
        long j7 = (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L) + (((long) iArr3[5]) & 4294967295L) + (j6 >>> 32);
        iArr3[5] = (int) j7;
        long j8 = (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L) + (((long) iArr3[6]) & 4294967295L) + (j7 >>> 32);
        iArr3[6] = (int) j8;
        long j9 = (((long) iArr[7]) & 4294967295L) + (((long) iArr2[7]) & 4294967295L) + (((long) iArr3[7]) & 4294967295L) + (j8 >>> 32);
        iArr3[7] = (int) j9;
        return (int) (j9 >>> 32);
    }

    public static int k(int i2, int[] iArr, int i3, int[] iArr2, int i4) {
        long j2 = (((long) iArr[i2]) & 4294967295L) + (((long) iArr2[i3]) & 4294967295L) + (((long) i4) & 4294967295L);
        iArr2[i3] = (int) j2;
        int i5 = i3 + 1;
        long j3 = (((long) iArr[i2 + 1]) & 4294967295L) + (((long) iArr2[i5]) & 4294967295L) + (j2 >>> 32);
        iArr2[i5] = (int) j3;
        int i6 = i3 + 2;
        long j4 = (((long) iArr[i2 + 2]) & 4294967295L) + (((long) iArr2[i6]) & 4294967295L) + (j3 >>> 32);
        iArr2[i6] = (int) j4;
        int i7 = i3 + 3;
        long j5 = (((long) iArr[i2 + 3]) & 4294967295L) + (((long) iArr2[i7]) & 4294967295L) + (j4 >>> 32);
        iArr2[i7] = (int) j5;
        int i8 = i3 + 4;
        long j6 = (((long) iArr[i2 + 4]) & 4294967295L) + (((long) iArr2[i8]) & 4294967295L) + (j5 >>> 32);
        iArr2[i8] = (int) j6;
        int i9 = i3 + 5;
        long j7 = (((long) iArr[i2 + 5]) & 4294967295L) + (((long) iArr2[i9]) & 4294967295L) + (j6 >>> 32);
        iArr2[i9] = (int) j7;
        int i10 = i3 + 6;
        long j8 = (((long) iArr[i2 + 6]) & 4294967295L) + (((long) iArr2[i10]) & 4294967295L) + (j7 >>> 32);
        iArr2[i10] = (int) j8;
        int i11 = i3 + 7;
        long j9 = (((long) iArr[i2 + 7]) & 4294967295L) + (4294967295L & ((long) iArr2[i11])) + (j8 >>> 32);
        iArr2[i11] = (int) j9;
        return (int) (j9 >>> 32);
    }

    public static int l(int[] iArr, int[] iArr2) {
        long j2 = (((long) iArr[8]) & 4294967295L) + (((long) iArr2[16]) & 4294967295L);
        int i2 = (int) j2;
        iArr[8] = i2;
        iArr2[16] = i2;
        long j3 = (((long) iArr[9]) & 4294967295L) + (((long) iArr2[17]) & 4294967295L) + (j2 >>> 32);
        int i3 = (int) j3;
        iArr[9] = i3;
        iArr2[17] = i3;
        long j4 = (((long) iArr[10]) & 4294967295L) + (((long) iArr2[18]) & 4294967295L) + (j3 >>> 32);
        int i4 = (int) j4;
        iArr[10] = i4;
        iArr2[18] = i4;
        long j5 = (((long) iArr[11]) & 4294967295L) + (((long) iArr2[19]) & 4294967295L) + (j4 >>> 32);
        int i5 = (int) j5;
        iArr[11] = i5;
        iArr2[19] = i5;
        long j6 = (((long) iArr[12]) & 4294967295L) + (((long) iArr2[20]) & 4294967295L) + (j5 >>> 32);
        int i6 = (int) j6;
        iArr[12] = i6;
        iArr2[20] = i6;
        long j7 = (((long) iArr[13]) & 4294967295L) + (((long) iArr2[21]) & 4294967295L) + (j6 >>> 32);
        int i7 = (int) j7;
        iArr[13] = i7;
        iArr2[21] = i7;
        long j8 = (((long) iArr[14]) & 4294967295L) + (((long) iArr2[22]) & 4294967295L) + (j7 >>> 32);
        int i8 = (int) j8;
        iArr[14] = i8;
        iArr2[22] = i8;
        long j9 = (((long) iArr[15]) & 4294967295L) + (4294967295L & ((long) iArr2[23])) + (j8 >>> 32);
        int i9 = (int) j9;
        iArr[15] = i9;
        iArr2[23] = i9;
        return (int) (j9 >>> 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.view.View, android.widget.TextView, in.swiggy.android.dls.textview.DlsTextView] */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r10v6, types: [android.view.View, android.widget.ImageView, androidx.appcompat.widget.AppCompatImageView] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r14v5, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12, types: [com.bumptech.glide.l] */
    public static final void m(LinearLayout linearLayout, List list, Context context) {
        final int i2;
        ?? dlsTextView;
        linearLayout.getClass();
        list.getClass();
        context.getClass();
        linearLayout.removeAllViews();
        if (list.isEmpty()) {
            linearLayout.setVisibility(8);
            return;
        }
        int i3 = 0;
        linearLayout.setVisibility(0);
        int dimensionPixelSize = linearLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        int dimensionPixelSize2 = linearLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        float dimension = linearLayout.getContext().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_48dp);
        int dimensionPixelSize3 = linearLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        int dimensionPixelSize4 = linearLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        int dimensionPixelSize5 = linearLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.view.o oVar = (in.swiggy.android.view.o) obj;
            if (i4 > 0) {
                View view = new View(linearLayout.getContext());
                view.setLayoutParams(new LinearLayout.LayoutParams(dimensionPixelSize2, -1));
                linearLayout.addView(view);
            }
            if (oVar instanceof in.swiggy.android.view.m) {
                final in.swiggy.android.view.m mVar = (in.swiggy.android.view.m) oVar;
                dlsTextView = new AppCompatImageView(context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                layoutParams.gravity = 17;
                dlsTextView.setLayoutParams(layoutParams);
                dlsTextView.setScaleType(ImageView.ScaleType.CENTER);
                com.bumptech.glide.o oVarE = com.bumptech.glide.c.e(dlsTextView);
                String str = mVar.f68271a;
                String str2 = mVar.f68272c;
                oVarE.t(str).P(dlsTextView);
                Integer num = mVar.b;
                if (num != null) {
                    int iIntValue = num.intValue();
                    ?? frameLayout = new FrameLayout(context);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    frameLayout.setLayoutParams(layoutParams2);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(iIntValue);
                    gradientDrawable.setCornerRadius(dimension);
                    frameLayout.setBackground(gradientDrawable);
                    frameLayout.setPadding(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
                    frameLayout.addView(dlsTextView);
                    frameLayout.setContentDescription(str2);
                    final int i6 = 1;
                    frameLayout.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.view.p
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            int i7 = i6;
                            m mVar2 = mVar;
                            switch (i7) {
                                case 0:
                                    mVar2.f68273d.run();
                                    break;
                                default:
                                    mVar2.f68273d.run();
                                    break;
                            }
                        }
                    });
                    dlsTextView = frameLayout;
                    i2 = 0;
                } else {
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                    layoutParams3.gravity = 16;
                    dlsTextView.setLayoutParams(layoutParams3);
                    dlsTextView.setContentDescription(str2);
                    i2 = 0;
                    dlsTextView.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.view.p
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            int i7 = i2;
                            m mVar2 = mVar;
                            switch (i7) {
                                case 0:
                                    mVar2.f68273d.run();
                                    break;
                                default:
                                    mVar2.f68273d.run();
                                    break;
                            }
                        }
                    });
                }
            } else {
                i2 = i3;
                if (!(oVar instanceof in.swiggy.android.view.n)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                in.swiggy.android.view.n nVar = (in.swiggy.android.view.n) oVar;
                String str3 = nVar.f68274a;
                dlsTextView = new DlsTextView(context, null, 2, 0 == true ? 1 : 0);
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams4.gravity = 16;
                dlsTextView.setLayoutParams(layoutParams4);
                dlsTextView.setText(str3);
                dlsTextView.setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_BOLD);
                dlsTextView.setPadding(dimensionPixelSize4, dimensionPixelSize5, dimensionPixelSize4, dimensionPixelSize5);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(nVar.b);
                gradientDrawable2.setCornerRadius(dimension);
                dlsTextView.setBackground(gradientDrawable2);
                dlsTextView.setTextColor(nVar.f68275c);
                String str4 = nVar.f68276d;
                if (str4 != null) {
                    str3 = str4;
                }
                dlsTextView.setContentDescription(str3);
                dlsTextView.setOnClickListener(new in.swiggy.android.track.v4.fragment.a(nVar, 1));
            }
            linearLayout.addView(dlsTextView);
            i3 = i2;
            i4 = i5;
            dimensionPixelSize2 = dimensionPixelSize2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    public static final void n(PriceComparisonStripView priceComparisonStripView, v vVar, in.swiggy.android.dls.imageloading.d dVar, Integer num, Boolean bool, Integer num2) {
        priceComparisonStripView.getClass();
        int iIntValue = num.intValue();
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        FrameLayout frameLayout = priceComparisonStripView.f80953a;
        priceComparisonStripView.f80964m = dVar;
        priceComparisonStripView.n = iIntValue2;
        priceComparisonStripView.f();
        if (vVar != null) {
            ArrayList arrayList = vVar.f81167a;
            if (arrayList.isEmpty()) {
                frameLayout.setVisibility(8);
                priceComparisonStripView.f80958g = EmptyList.f87280a;
                priceComparisonStripView.f80959h = false;
                priceComparisonStripView.f80962k = 0;
                priceComparisonStripView.f80963l = 0;
            } else {
                frameLayout.setVisibility(0);
                frameLayout.setClipChildren(true);
                frameLayout.setClipToPadding(true);
                frameLayout.setOutlineProvider(ViewOutlineProvider.BOUNDS);
                frameLayout.setClipToOutline(true);
                priceComparisonStripView.f80958g = arrayList;
                priceComparisonStripView.f80959h = vVar.b;
                priceComparisonStripView.f80960i = 0;
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                priceComparisonStripView.f80962k = iIntValue;
                priceComparisonStripView.f80963l = 0;
                priceComparisonStripView.b.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                if (dVar != null) {
                    priceComparisonStripView.c((in.swiggy.dls.componentkit.menuitem.u) arrayList.get(0), dVar);
                } else {
                    priceComparisonStripView.d((in.swiggy.dls.componentkit.menuitem.u) arrayList.get(0));
                }
                priceComparisonStripView.b();
            }
        } else {
            frameLayout.setVisibility(8);
            priceComparisonStripView.f80958g = EmptyList.f87280a;
            priceComparisonStripView.f80959h = false;
            priceComparisonStripView.f80962k = 0;
            priceComparisonStripView.f80963l = 0;
        }
        priceComparisonStripView.setPlayPriceComparisonStrip(bool.booleanValue());
    }

    public static void o(int i2, int[] iArr, int[] iArr2) {
        iArr2[i2] = iArr[0];
        iArr2[i2 + 1] = iArr[1];
        iArr2[i2 + 2] = iArr[2];
        iArr2[i2 + 3] = iArr[3];
        iArr2[i2 + 4] = iArr[4];
        iArr2[i2 + 5] = iArr[5];
        iArr2[i2 + 6] = iArr[6];
        iArr2[i2 + 7] = iArr[7];
    }

    public static void p(int i2, long[] jArr, long[] jArr2) {
        jArr2[i2] = jArr[0];
        jArr2[i2 + 1] = jArr[1];
        jArr2[i2 + 2] = jArr[2];
        jArr2[i2 + 3] = jArr[3];
    }

    public static void q(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static c0 r(com.google.android.exoplayer2.trackselection.p pVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = pVar.length();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (pVar.c(i4, jElapsedRealtime)) {
                i3++;
            }
        }
        return new c0(1, i2, length, i3, 0);
    }

    public static final String s(CharsetDecoder charsetDecoder, kotlinx.io.k kVar) {
        charsetDecoder.getClass();
        kVar.getClass();
        StringBuilder sb = new StringBuilder((int) Math.min(2147483647L, kVar.c().f88432c));
        Charset charset = charsetDecoder.charset();
        charset.getClass();
        if (charset.equals(Charsets.UTF_8)) {
            sb.append((CharSequence) androidx.transition.o.F(kVar));
        } else {
            long j2 = kVar.c().f88432c;
            byte[] bArrD = kotlinx.io.l.d(kVar, -1);
            Charset charset2 = charsetDecoder.charset();
            charset2.getClass();
            sb.append((CharSequence) new String(bArrD, charset2));
        }
        return sb.toString();
    }

    public static boolean t(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z;
        int i2 = 7;
        while (true) {
            z = true;
            if (i2 < 0) {
                break;
            }
            int i3 = iArr[8 + i2] ^ Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE ^ iArr2[i2];
            if (i3 < i4) {
                z = false;
                break;
            }
            if (i3 > i4) {
                break;
            }
            i2--;
        }
        if (z) {
            V(8, 0, iArr, iArr2, iArr3);
            return z;
        }
        V(0, 8, iArr2, iArr, iArr3);
        return z;
    }

    public static final void u(androidx.compose.ui.graphics.drawscope.d dVar, float f2, long j2, float f3) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.h() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar.h() & 4294967295L));
        androidx.compose.ui.graphics.drawscope.d.T(dVar, j2, 0L, (((long) Float.floatToRawIntBits((fIntBitsToFloat * f2) - (in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * fIntBitsToFloat))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), null, 242);
    }

    public static final void v(androidx.compose.ui.text.x xVar, y yVar, androidx.compose.ui.graphics.w wVar, float f2, y0 y0Var, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.graphics.drawscope.e eVar) {
        yVar.save();
        ArrayList arrayList = xVar.f8699h;
        if (arrayList.size() <= 1 || (wVar instanceof androidx.compose.ui.graphics.b1)) {
            w(xVar, yVar, wVar, f2, y0Var, kVar, eVar);
        } else {
            if (!(wVar instanceof androidx.compose.ui.graphics.x0)) {
                androidx.work.impl.model.p.j();
                return;
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i2 = 0; i2 < size; i2++) {
                androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) arrayList.get(i2);
                fB += zVar.f8709a.b();
                fMax = Math.max(fMax, zVar.f8709a.d());
            }
            Shader shaderB = ((androidx.compose.ui.graphics.x0) wVar).b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                androidx.compose.ui.text.a aVar = ((androidx.compose.ui.text.z) arrayList.get(i3)).f8709a;
                aVar.g(yVar, new androidx.compose.ui.graphics.x(shaderB), f2, y0Var, kVar, eVar);
                yVar.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, aVar.b());
                matrix.setTranslate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -aVar.b());
                shaderB.setLocalMatrix(matrix);
            }
        }
        yVar.a();
    }

    public static final void w(androidx.compose.ui.text.x xVar, y yVar, androidx.compose.ui.graphics.w wVar, float f2, y0 y0Var, androidx.compose.ui.text.style.k kVar, androidx.compose.ui.graphics.drawscope.e eVar) {
        ArrayList arrayList = xVar.f8699h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            androidx.compose.ui.text.z zVar = (androidx.compose.ui.text.z) arrayList.get(i2);
            zVar.f8709a.g(yVar, wVar, f2, y0Var, kVar, eVar);
            yVar.g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, zVar.f8709a.b());
        }
    }

    public static boolean x(int[] iArr, int[] iArr2) {
        for (int i2 = 7; i2 >= 0; i2--) {
            if (iArr[i2] != iArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public static boolean y(long[] jArr, long[] jArr2) {
        for (int i2 = 3; i2 >= 0; i2--) {
            if (jArr[i2] != jArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    public static int[] z(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            kotlinx.io.a.w();
            return null;
        }
        int[] iArr = new int[8];
        for (int i2 = 0; i2 < 8; i2++) {
            iArr[i2] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }
}
