package in.swiggy.android.commons.utils.imageutil;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.DisplayMetrics;
import androidx.camera.camera2.internal.f2;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.text.w;
import androidx.work.impl.model.p;
import com.appsflyer.internal.k;
import com.facebook.network.connectionclass.ConnectionQuality;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.juspay.hyperupi.UPIConstants;
import in.swiggy.android.commons.utils.q;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ImageFormat;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.NetworkQuality;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.ScaleType;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.Segment;
import in.swiggy.kmm.asseturlbuilder.v2.transformer.model.VideoFormat;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.x;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static volatile boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f31991c = "f_avif";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static String f31992d = "f_webm";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile boolean f31994f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f31995g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static in.swiggy.android.commons.utils.urltransformer.a f31996h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f31997i = "media-assets.swiggy.com";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static SharedPreferences f31998j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f32001m;
    public static boolean o;
    public static in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a p;
    public static b3 t;
    public static boolean x;
    public static boolean y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f31990a = new g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile kotlin.jvm.functions.c f31993e = new w(3);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Lazy f31999k = LazyKt.lazy(new q(2));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Lazy f32000l = LazyKt.lazy(new q(3));
    public static boolean n = true;
    public static final Lazy q = LazyKt.lazy(new q(4));
    public static final Lazy r = LazyKt.lazy(new q(5));
    public static in.swiggy.android.commons.utils.videoutil.a s = new com.google.gson.internal.c(13);
    public static final Regex u = new Regex("du_\\d+");
    public static final ImageUrlBuilder$parsedAssetUrlCache$1 v = new ImageUrlBuilder$parsedAssetUrlCache$1(256, 0.75f, true);
    public static in.swiggy.android.commons.utils.urltransformer.a w = new com.google.gson.internal.c(14);
    public static volatile String z = "media-assets.swiggy.com";
    public static final Lazy A = LazyKt.lazy(new q(6));
    public static final Lazy B = LazyKt.lazy(new q(7));
    public static final Lazy C = LazyKt.lazy(new q(8));

    public static boolean a(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.equals(str2)) {
            return true;
        }
        d dVarV = v(str);
        d dVarV2 = v(str2);
        if (dVarV == null || dVarV2 == null) {
            return str.equals(str2);
        }
        return dVarV.d().equals(dVarV2.d()) && dVarV.b().equals(dVarV2.b()) && dVarV.a().equals(dVarV2.a()) && dVarV.e().equals(dVarV2.e()) && dVarV.c().equals(dVarV2.c());
    }

    public static boolean b(Context context) {
        context.getClass();
        if (!f32001m) {
            return false;
        }
        in.swiggy.kmm.asseturlbuilder.v2.transformer.platform.a aVar = p;
        if (aVar != null) {
            NetworkQuality networkQualityB = aVar.b();
            if (networkQualityB != NetworkQuality.GOOD && networkQualityB != NetworkQuality.EXCELLENT) {
                return false;
            }
        } else if (!UPIConstants.WIFI.equals(m.z(context)) && !"5G".equals(m.z(context))) {
            return false;
        }
        return t();
    }

    public static Bitmap c(Drawable drawable) {
        drawable.getClass();
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.getClass();
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.h("ImageUrlBuilder", e2.getMessage());
            return null;
        }
    }

    public static String d(BusinessLine businessLine) {
        if (businessLine == BusinessLine.Food) {
            return b ? "toing-media-assets.swiggy.com" : f31997i;
        }
        String str = (String) ((Map) B.getF87262a()).get(businessLine);
        return str == null ? "" : str;
    }

    public static Uri.Builder e(BusinessLine businessLine) {
        String strD;
        businessLine.getClass();
        Uri.Builder builderScheme = new Uri.Builder().scheme("https");
        if (y) {
            int i2 = e.f31988a[businessLine.ordinal()];
            strD = (i2 == 2 || i2 == 8) ? z : d(businessLine);
        } else {
            strD = (businessLine == BusinessLine.Dineout || businessLine == BusinessLine.Events) ? i() : z;
        }
        Uri.Builder builderAppendPath = builderScheme.authority(strD).appendPath("swiggy").appendPath(CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO).appendPath("upload");
        builderAppendPath.getClass();
        return builderAppendPath;
    }

    public static String f(String str, boolean z2, BusinessLine businessLine, int i2) {
        String string;
        if ((i2 & 8) != 0) {
            businessLine = BusinessLine.Food;
        }
        businessLine.getClass();
        String strW = w(str == null ? "" : str, false, false);
        String strD = d(businessLine);
        if (com.google.android.play.core.appupdate.b.v0(strW)) {
            Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority(strD).appendPath("swiggy").appendPath(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE).appendPath("upload");
            ArrayList arrayList = new ArrayList();
            arrayList.add("c_fit");
            if (z2) {
                arrayList.add("e_grayscale");
            }
            string = builderAppendPath.appendEncodedPath(CollectionsKt.b0(arrayList, ",", null, null, null, 62)).appendEncodedPath(strW).appendEncodedPath("cache").build().toString();
        } else {
            string = "";
        }
        string.getClass();
        boolean z3 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e;
        if (z3) {
            if (!z3) {
                defpackage.e.f("AssetTransformerSDK is not initialized. Call initialize() first.");
                return null;
            }
            f2 f2Var = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.b;
            f2Var.getClass();
            if (str == null) {
                str = "";
            }
            String strW2 = f2Var.w(str, y(businessLine), ScaleType.FIT, z2);
            if (a(string, strW2) || x) {
                in.swiggy.android.commons.utils.w.e("ImageUrlBuilder", "getCacheImageUrl: URLs match, returning SDK URL\nUrl: ".concat(strW2));
                return strW2;
            }
            in.swiggy.android.commons.utils.w.h("ImageUrlBuilder", "getCacheImageUrl: URL mismatch detected\nAppUrl: " + string + "\nSdkUrl: " + strW2);
            b3 b3Var = t;
            if (b3Var != null) {
                b3Var.invoke("asset_url_unequal", p0.e(new Pair("asset_sdk_url", strW2), new Pair("app_url", string)));
                return string;
            }
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    public static int g(int i2, ConnectionQuality connectionQuality, Context context) {
        float f2;
        float f3;
        int i3;
        if (connectionQuality == ConnectionQuality.POOR || !b(context)) {
            int i4 = e.b[connectionQuality.ordinal()];
            if (i4 == 1) {
                f2 = i2;
                f3 = 1.66f;
            } else if (i4 == 2 || i4 == 3) {
                f2 = i2;
                f3 = 1.33f;
            } else {
                i3 = i2;
            }
            i3 = (int) (f2 / f3);
        } else {
            i3 = i2;
        }
        return t() ? Math.max(i3, i2) : i3;
    }

    public static DisplayMetrics h() {
        return Resources.getSystem().getDisplayMetrics();
    }

    public static String i() {
        return (String) A.getF87262a();
    }

    public static String j(Context context, String str, int i2, int i3, boolean z2, boolean z3, boolean z4, BusinessLine businessLine, boolean z5, boolean z6, int i4) {
        String str2;
        ImageFormat imageFormat;
        boolean z7 = (i4 & 64) != 0 ? false : z3;
        boolean z8 = (i4 & 128) != 0 ? false : z4;
        BusinessLine businessLine2 = (i4 & 256) != 0 ? BusinessLine.Food : businessLine;
        boolean z9 = (i4 & 512) != 0 ? false : z5;
        boolean z10 = (i4 & 1024) != 0 ? false : z6;
        context.getClass();
        businessLine2.getClass();
        String strW = w(str == null ? "" : str, z9, z10);
        ConnectionQuality connectionQualityC = com.bumptech.glide.manager.q.d().c(context);
        x(context);
        String strD = d(businessLine2);
        if (((Boolean) f31999k.getF87262a()).booleanValue() && connectionQualityC != ConnectionQuality.EXCELLENT && connectionQualityC != ConnectionQuality.GOOD && str != null) {
        }
        boolean z11 = z8 && ((Boolean) r.getF87262a()).booleanValue();
        if (com.google.android.play.core.appupdate.b.v0(strW)) {
            Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority(strD).appendPath("swiggy").appendPath(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE).appendPath("upload");
            connectionQualityC.getClass();
            boolean zO = o();
            ArrayList arrayList = new ArrayList();
            if (!Boolean.valueOf(x.p(strW, ".svg", false)).equals(Boolean.TRUE)) {
                if (z7) {
                    arrayList.add("c_fit");
                } else {
                    arrayList.add("c_fill");
                }
                arrayList.add("fl_lossy");
                if (z11) {
                    arrayList.add("f_webp");
                } else {
                    arrayList.add(f31991c);
                }
                arrayList.add(n(connectionQualityC, zO, context));
                if (i3 > 0) {
                    k.q(g(i3, connectionQualityC, context), "h_", arrayList);
                }
                if (i2 > 0) {
                    k.q(g(i2, connectionQualityC, context), "w_", arrayList);
                }
                if (z2) {
                    arrayList.add("e_grayscale");
                }
            }
            String string = builderAppendPath.appendEncodedPath(CollectionsKt.b0(arrayList, ",", null, null, null, 62)).appendEncodedPath(strW).build().toString();
            string.getClass();
            str2 = string;
        } else {
            str2 = "";
        }
        boolean z12 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e;
        if (z12) {
            if (!z12) {
                defpackage.e.f("AssetTransformerSDK is not initialized. Call initialize() first.");
                return null;
            }
            f2 f2Var = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.b;
            f2Var.getClass();
            String str3 = str == null ? "" : str;
            Segment segmentY = y(businessLine2);
            ScaleType scaleType = z7 ? ScaleType.FIT : ScaleType.FILL;
            if (z11) {
                imageFormat = ImageFormat.WEBP;
            } else {
                String str4 = f31991c;
                if (str4.equals("f_webp")) {
                    imageFormat = ImageFormat.WEBP;
                } else {
                    imageFormat = str4.equals("f_auto") ? ImageFormat.AUTO : ImageFormat.AVIF;
                }
            }
            String strY = f2.y(f2Var, str3, i2, i3, segmentY, scaleType, z2, imageFormat, z9, z10);
            if (a(str2, strY) || x) {
                in.swiggy.android.commons.utils.w.e("ImageUrlBuilder", "getImageUrl: URLs match, returning SDK URL\nUrl: ".concat(strY));
                return strY;
            }
            in.swiggy.android.commons.utils.w.h("ImageUrlBuilder", "getImageUrl: URL mismatch detected (isThumbnail=false)\nAppUrl: " + str2 + "\nSdkUrl: " + strY);
            b3 b3Var = t;
            if (b3Var != null) {
                b3Var.invoke("asset_url_unequal", p0.e(new Pair("asset_sdk_url", strY), new Pair("app_url", str2)));
                return str2;
            }
        }
        return str2;
    }

    public static String k(BusinessLine businessLine, String str) {
        str.getClass();
        businessLine.getClass();
        String string = !StringsKt.T(str) ? new Uri.Builder().scheme("https").authority(d(businessLine)).appendPath("swiggy").appendPath(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE).appendPath("upload").appendEncodedPath(str).build().toString() : "";
        string.getClass();
        boolean z2 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e;
        if (z2) {
            if (!z2) {
                defpackage.e.f("AssetTransformerSDK is not initialized. Call initialize() first.");
                return null;
            }
            f2 f2Var = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.b;
            f2Var.getClass();
            String strX = f2Var.x(y(businessLine), str);
            if (a(string, strX) || x) {
                in.swiggy.android.commons.utils.w.e("ImageUrlBuilder", "getImageUrlFromRelativePath: URLs match, returning SDK URL\nUrl: ".concat(strX));
                return strX;
            }
            in.swiggy.android.commons.utils.w.h("ImageUrlBuilder", "getImageUrlFromRelativePath: URL mismatch detected\nAppUrl: " + string + "\nSdkUrl: " + strX);
            b3 b3Var = t;
            if (b3Var != null) {
                b3Var.invoke("asset_url_unequal", p0.e(new Pair("asset_sdk_url", strX), new Pair("app_url", string)));
                return string;
            }
        }
        return string;
    }

    public static final String l(BusinessLine businessLine, String str) {
        businessLine.getClass();
        String strD = d(businessLine);
        if (com.google.android.play.core.appupdate.b.v0(str)) {
            try {
                String string = new Uri.Builder().scheme("https").authority(strD).appendPath("swiggy").appendPath("raw").appendPath("upload").appendEncodedPath(String.valueOf(str)).build().toString();
                string.getClass();
                String strDecode = URLDecoder.decode(string, StandardCharsets.UTF_8.toString());
                strDecode.getClass();
                return strDecode;
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.h("ImageUrlBuilder", e2.getMessage());
                return "";
            }
        }
        boolean z2 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e;
        if (z2) {
            if (!z2) {
                defpackage.e.f("AssetTransformerSDK is not initialized. Call initialize() first.");
                return null;
            }
            f2 f2Var = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.b;
            f2Var.getClass();
            if (str == null) {
                str = "";
            }
            String strZ = f2Var.z(y(businessLine), str);
            if (a("", strZ) || x) {
                in.swiggy.android.commons.utils.w.e("ImageUrlBuilder", "getLottieUrl: URLs match, returning SDK URL\nUrl: ".concat(strZ));
                return strZ;
            }
            in.swiggy.android.commons.utils.w.h("ImageUrlBuilder", "getLottieUrl: URL mismatch detected\nAppUrl: \nSdkUrl: ".concat(strZ));
            b3 b3Var = t;
            if (b3Var != null) {
                b3Var.invoke("asset_url_unequal", p0.e(new Pair("asset_sdk_url", strZ), new Pair("app_url", "")));
                return "";
            }
        }
        return "";
    }

    public static String m(int i2, int i3, int i4, BusinessLine businessLine, String str, boolean z2, boolean z3, boolean z4, boolean z5) {
        String string;
        BusinessLine businessLine2 = (i4 & 64) != 0 ? BusinessLine.Food : businessLine;
        boolean z6 = (i4 & 128) != 0 ? false : z4;
        boolean z7 = (i4 & 256) != 0 ? false : z5;
        businessLine2.getClass();
        String strW = w(str == null ? "" : str, z6, z7);
        String strD = d(businessLine2);
        if (com.google.android.play.core.appupdate.b.v0(strW)) {
            Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority(strD).appendPath("swiggy").appendPath(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE).appendPath("upload");
            ArrayList arrayList = new ArrayList();
            arrayList.add(z3 ? "c_fit" : "c_fill");
            arrayList.add("fl_lossy");
            arrayList.add(f31991c);
            arrayList.add("q_auto:eco");
            if (i3 > 0) {
                k.q(i3, "h_", arrayList);
            }
            if (i2 > 0) {
                k.q(i2, "w_", arrayList);
            }
            if (z2) {
                arrayList.add("e_grayscale");
            }
            string = builderAppendPath.appendEncodedPath(CollectionsKt.b0(arrayList, ",", null, null, null, 62)).appendEncodedPath(strW).build().toString();
        } else {
            string = "";
        }
        string.getClass();
        boolean z8 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e;
        if (z8) {
            if (!z8) {
                defpackage.e.f("AssetTransformerSDK is not initialized. Call initialize() first.");
                return null;
            }
            f2 f2Var = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.b;
            f2Var.getClass();
            String strA = f2Var.A(str != null ? str : "", i2, i3, y(businessLine2), z3 ? ScaleType.FIT : ScaleType.FILL, z2, z6, z7);
            if (a(string, strA) || x) {
                in.swiggy.android.commons.utils.w.e("ImageUrlBuilder", "getNetworkIndependentImageUrl: URLs match, returning SDK URL\nUrl: ".concat(strA));
                return strA;
            }
            in.swiggy.android.commons.utils.w.h("ImageUrlBuilder", "getNetworkIndependentImageUrl: URL mismatch detected\nAppUrl: " + string + "\nSdkUrl: " + strA);
            b3 b3Var = t;
            if (b3Var != null) {
                b3Var.invoke("asset_url_unequal", p0.e(new Pair("asset_sdk_url", strA), new Pair("app_url", string)));
                return string;
            }
        }
        return string;
    }

    public static String n(ConnectionQuality connectionQuality, boolean z2, Context context) {
        if (connectionQuality != ConnectionQuality.POOR && b(context) && !n) {
            return "q_auto:best";
        }
        if (z2) {
            return "q_auto:eco";
        }
        int i2 = e.b[connectionQuality.ordinal()];
        if (i2 == 1) {
            return "q_auto:low";
        }
        if (i2 == 2 || i2 == 3) {
            return "q_auto:eco";
        }
        if (i2 == 4 || i2 == 5) {
            return "q_auto";
        }
        p.j();
        return null;
    }

    public static boolean o() {
        return ((Boolean) f32000l.getF87262a()).booleanValue();
    }

    public static String p(String str) {
        d dVarV = v(str);
        Object obj = null;
        if (dVarV == null) {
            return null;
        }
        for (Object obj2 : dVarV.e()) {
            if (x.x((String) obj2, "n-vw_", false)) {
                obj = obj2;
                break;
            }
        }
        return (String) obj;
    }

    public static Pair q(int i2, int i3, boolean z2) {
        if (z2) {
            float f2 = h().heightPixels / h().widthPixels;
            i3 = h().widthPixels - 360;
            i2 = (int) (i3 * f2);
        }
        return new Pair(Integer.valueOf(i3), Integer.valueOf(i2));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    public static final String r(String str, Context context, int i2, int i3, boolean z2, BusinessLine businessLine, boolean z3) {
        String strConcat;
        String strA;
        str.getClass();
        context.getClass();
        businessLine.getClass();
        x(context);
        String str2 = "";
        if (((Boolean) q.getF87262a()).booleanValue() && com.google.android.play.core.appupdate.b.v0(str)) {
            if (StringsKt.T((str.length() <= 1 || StringsKt.U(6, str, CLConstants.DOT_SALT_DELIMETER) == -1) ? "" : str.substring(StringsKt.U(6, str, CLConstants.DOT_SALT_DELIMETER) + 1, str.length()))) {
                strConcat = str.concat(".mp4");
            } else {
                strConcat = str;
            }
        } else {
            strConcat = str;
        }
        String str3 = z3 ? "f-mp4" : f31992d;
        if (f31994f) {
            Pair pairQ = q(i2, i3, z2);
            int iIntValue = ((Number) pairQ.f87263a).intValue();
            int iIntValue2 = ((Number) pairQ.b).intValue();
            if (iIntValue <= 0 || iIntValue2 <= 0) {
                str2 = str3;
            } else {
                boolean zBooleanValue = ((Boolean) f31993e.invoke(str3, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2))).booleanValue();
                if (!str3.equals("f_webm") || zBooleanValue) {
                    str2 = str3;
                } else {
                    f31993e.invoke("f-mp4", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                }
            }
        } else {
            str2 = str3;
        }
        Uri.Builder builderE = e(businessLine);
        boolean zO = o();
        Pair pairQ2 = q(i2, i3, z2);
        int iIntValue3 = ((Number) pairQ2.f87263a).intValue();
        int iIntValue4 = ((Number) pairQ2.b).intValue();
        ArrayList arrayList = new ArrayList();
        if (com.google.android.play.core.appupdate.b.v0(str2)) {
            arrayList.add(str2);
        }
        arrayList.add("fl_lossy");
        arrayList.add(zO ? "q_auto:eco" : "q_auto");
        if (iIntValue4 > 0 && iIntValue3 > 0) {
            arrayList.add("h_" + iIntValue4);
            arrayList.add("w_" + iIntValue3);
        }
        String strValueOf = String.valueOf(s.a(w.b(builderE.appendEncodedPath(CollectionsKt.b0(arrayList, ",", null, null, null, 62)).appendEncodedPath(strConcat).build())));
        boolean z4 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e;
        if (z4) {
            in.swiggy.android.analytics.thirdparty.moengage.a aVar = new in.swiggy.android.analytics.thirdparty.moengage.a(29);
            VideoFormat videoFormat = null;
            if (!z4) {
                defpackage.e.f("AssetTransformerSDK is not initialized. Call initialize() first.");
                return null;
            }
            in.swiggy.kmm.asseturlbuilder.v2.transformer.core.f fVar = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84713c;
            if (fVar != null) {
                fVar.e(aVar);
            }
            if (str2.equals("f-mp4")) {
                if (!in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e) {
                    defpackage.e.f("AssetTransformerSDK is not initialized. Call initialize() first.");
                    return null;
                }
                in.swiggy.kmm.asseturlbuilder.v2.transformer.core.f fVar2 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84713c;
                fVar2.getClass();
                strA = fVar2.a(str, i3 > 0 ? i3 : 0, i2 > 0 ? i2 : 0, y(businessLine), z2, o());
            } else {
                if (!in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84715e) {
                    defpackage.e.f("AssetTransformerSDK is not initialized. Call initialize() first.");
                    return null;
                }
                in.swiggy.kmm.asseturlbuilder.v2.transformer.core.f fVar3 = in.swiggy.kmm.asseturlbuilder.v2.transformer.b.f84713c;
                fVar3.getClass();
                int i4 = i3 > 0 ? i3 : 0;
                int i5 = i2 > 0 ? i2 : 0;
                Segment segmentY = y(businessLine);
                if (com.google.android.play.core.appupdate.b.v0(str2)) {
                    if (str2.equals("f_webm")) {
                        videoFormat = VideoFormat.WEBM;
                    } else if (str2.equals("f-mp4")) {
                        videoFormat = VideoFormat.MP4;
                    }
                }
                strA = fVar3.b(str, i4, i5, segmentY, videoFormat, z2, o());
            }
            boolean zA = a(strValueOf, strA);
            if (Intrinsics.e(p(strValueOf), p(strA)) && (zA || x)) {
                in.swiggy.android.commons.utils.w.e("ImageUrlBuilder", "getVideoUrl: URLs match, returning SDK URL\nUrl: ".concat(strA));
                return strA;
            }
            StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("getVideoUrl: URL mismatch detected (useMp4Only=", ")\nAppUrl: ", strValueOf, z3, "\nSdkUrl: ");
            sbH.append(strA);
            in.swiggy.android.commons.utils.w.h("ImageUrlBuilder", sbH.toString());
            b3 b3Var = t;
            if (b3Var != null) {
                b3Var.invoke("asset_url_unequal", p0.e(new Pair("asset_sdk_url", strA), new Pair("app_url", strValueOf)));
                return strValueOf;
            }
        }
        return strValueOf;
    }

    public static /* synthetic */ String s(String str, Context context, int i2, int i3, boolean z2, BusinessLine businessLine, boolean z3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = -1;
        }
        if ((i4 & 8) != 0) {
            i3 = -1;
        }
        if ((i4 & 16) != 0) {
            z2 = false;
        }
        if ((i4 & 32) != 0) {
            businessLine = BusinessLine.Food;
        }
        if ((i4 & 64) != 0) {
            z3 = false;
        }
        return r(str, context, i2, i3, z2, businessLine, z3);
    }

    public static boolean t() {
        return h().densityDpi >= 320 && h().widthPixels >= 1080 && h().heightPixels >= 1920;
    }

    public static String u(ArrayList arrayList, int i2, int i3) {
        if (i2 >= i3) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        while (i2 < i3) {
            if (sb.length() > 0) {
                sb.append(RemoteSettings.FORWARD_SLASH_STRING);
            }
            sb.append((String) arrayList.get(i2));
            i2++;
        }
        return sb.toString();
    }

    public static d v(String str) {
        d dVar;
        ImageUrlBuilder$parsedAssetUrlCache$1 imageUrlBuilder$parsedAssetUrlCache$1 = v;
        synchronized (imageUrlBuilder$parsedAssetUrlCache$1) {
            d dVar2 = (d) imageUrlBuilder$parsedAssetUrlCache$1.get(str);
            if (dVar2 != null) {
                return dVar2;
            }
            try {
                int iR = StringsKt.R(str, "://", 0, false, 6);
                if (iR <= 0) {
                    dVar = null;
                } else {
                    String strSubstring = str.substring(0, iR);
                    int i2 = iR + 3;
                    int iR2 = StringsKt.R(str, RemoteSettings.FORWARD_SLASH_STRING, i2, false, 4);
                    if (iR2 != -1) {
                        String strSubstring2 = str.substring(i2, iR2);
                        if (strSubstring2.length() != 0) {
                            int iQ = StringsKt.Q(str, '?', iR2, 4);
                            int iQ2 = StringsKt.Q(str, '#', iR2, 4);
                            if (iQ == -1) {
                                iQ = iQ2 == -1 ? str.length() : iQ2;
                            } else if (iQ2 != -1) {
                                iQ = Math.min(iQ, iQ2);
                            }
                            String strSubstring3 = str.substring(iR2 + 1, iQ);
                            if (strSubstring3.length() != 0) {
                                List listSplit$default = StringsKt__StringsKt.split$default(strSubstring3, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null);
                                ArrayList arrayList = new ArrayList();
                                for (Object obj : listSplit$default) {
                                    if (com.google.android.play.core.appupdate.b.v0((String) obj)) {
                                        arrayList.add(obj);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    Iterator it = arrayList.iterator();
                                    int i3 = 0;
                                    while (true) {
                                        if (!it.hasNext()) {
                                            i3 = -1;
                                            break;
                                        }
                                        String str2 = (String) it.next();
                                        if (Intrinsics.e(str2, "upload") || Intrinsics.e(str2, "raw")) {
                                            break;
                                            break;
                                        }
                                        i3++;
                                    }
                                    if (i3 != -1) {
                                        int i4 = i3 + 1;
                                        String strU = u(arrayList, 0, i4);
                                        int i5 = i4;
                                        while (i5 < arrayList.size()) {
                                            String str3 = (String) arrayList.get(i5);
                                            if (!x.x(str3, "tr:", false)) {
                                                Character chValueOf = str3.length() == 0 ? null : Character.valueOf(str3.charAt(0));
                                                if ((chValueOf == null || !Character.isDigit(chValueOf.charValue())) && (str3.length() < 2 || !Character.isLowerCase(str3.charAt(0)) || (str3.charAt(1) != '_' && str3.charAt(1) != '-'))) {
                                                    break;
                                                }
                                            }
                                            i5++;
                                        }
                                        String strU2 = u(arrayList, i5, arrayList.size());
                                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                                        while (i4 < i5) {
                                            Iterator it2 = StringsKt__StringsKt.split$default((String) arrayList.get(i4), new String[]{","}, false, 0, 6, null).iterator();
                                            while (it2.hasNext()) {
                                                String strX = StringsKt.X(StringsKt.u0((String) it2.next()).toString(), "tr:");
                                                if (com.google.android.play.core.appupdate.b.v0(strX)) {
                                                    linkedHashSet.add(strX);
                                                }
                                            }
                                            i4++;
                                        }
                                        dVar = new d(strSubstring, strSubstring2, strU, linkedHashSet, strU2);
                                    }
                                }
                            }
                        }
                    }
                    dVar = null;
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.h("ImageUrlBuilder", "Failed to parse asset URL: " + e2.getMessage());
            }
            if (dVar == null) {
                return null;
            }
            ImageUrlBuilder$parsedAssetUrlCache$1 imageUrlBuilder$parsedAssetUrlCache$2 = v;
            synchronized (imageUrlBuilder$parsedAssetUrlCache$2) {
                imageUrlBuilder$parsedAssetUrlCache$2.put(str, dVar);
            }
            return dVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0041  */
    public static String w(String str, boolean z2, boolean z3) {
        String strEncode;
        String strN0 = StringsKt.n0(str, '?');
        if (z2) {
            Iterator it = StringsKt.d0(StringsKt.i0('?', str, ""), new char[]{'&'}).iterator();
            do {
                if (!it.hasNext()) {
                    strEncode = null;
                    break;
                }
                String str2 = (String) it.next();
                if (Intrinsics.e(Uri.decode(StringsKt.n0(str2, '=')), "dark")) {
                    String strDecode = Uri.decode(StringsKt.i0('=', str2, ""));
                    strDecode.getClass();
                    if (StringsKt.T(strDecode)) {
                        strDecode = null;
                    }
                    if (strDecode != null) {
                        strEncode = Uri.encode(strDecode, "/%+");
                    } else {
                        strEncode = null;
                    }
                } else {
                    strEncode = null;
                }
            } while (strEncode == null);
            if (strEncode != null) {
                return strEncode;
            }
            if (z3 && strN0.length() != 0) {
                int iV = StringsKt.V(strN0, IOUtils.DIR_SEPARATOR_UNIX, 0, 6) + 1;
                int iV2 = StringsKt.V(strN0, FilenameUtils.EXTENSION_SEPARATOR, 0, 6);
                Integer numValueOf = iV2 > iV ? Integer.valueOf(iV2) : null;
                int iIntValue = numValueOf != null ? numValueOf.intValue() : strN0.length();
                String strSubstring = strN0.substring(0, iIntValue);
                if (!x.p(strSubstring, "_dark", false)) {
                    return defpackage.w.m(strSubstring, "_dark", strN0.substring(iIntValue));
                }
            }
        }
        return strN0;
    }

    public static void x(Context context) {
        if (f31998j == null) {
            f31998j = in.swiggy.android.feature.logout.a.F(context.getApplicationContext());
        }
        f31998j.getClass();
    }

    public static Segment y(BusinessLine businessLine) {
        switch (e.f31988a[businessLine.ordinal()]) {
            case 1:
                return Segment.HOME;
            case 2:
                return Segment.FOOD;
            case 3:
                return Segment.DINEOUT;
            case 4:
                return Segment.EVENTS;
            case 5:
                return Segment.INSTAMART;
            case 6:
                return Segment.GIFTING;
            case 7:
                return Segment.DIGITAL_MENU;
            case 8:
                return Segment.FOOD;
            default:
                p.j();
                return null;
        }
    }
}
