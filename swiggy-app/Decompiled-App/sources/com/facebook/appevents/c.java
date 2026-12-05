package com.facebook.appevents;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.BlurMaskFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.text.v0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.l0;
import androidx.compose.ui.graphics.y;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.platform.d2;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.c1;
import androidx.compose.ui.text.f0;
import androidx.compose.ui.text.font.q;
import androidx.compose.ui.text.font.t;
import androidx.compose.ui.text.g0;
import androidx.compose.ui.text.s0;
import androidx.compose.ui.text.t0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.i1;
import androidx.core.view.x0;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.model.p;
import com.airbnb.lottie.d0;
import com.appsflyer.attribution.RequestError;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.facebook.FacebookException;
import com.facebook.internal.x;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.w;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectOutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f15950a = false;
    public static volatile boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile in.swiggy.android.perfkit.utils.b f15951c;

    public c() {
        new ConcurrentHashMap();
    }

    public static boolean A(TextStyle textStyle) {
        textStyle.getClass();
        int i2 = w.f45226a[textStyle.ordinal()];
        return i2 == 2 || i2 == 3 || i2 == 21 || i2 == 22 || i2 == 26 || i2 == 28 || i2 == 31 || i2 == 33 || i2 == 35 || i2 == 37 || i2 == 40 || i2 == 42;
    }

    public static final void A0(RecyclerView recyclerView, HashMap map) {
        recyclerView.getClass();
        map.getClass();
        if (((Collection) recyclerView.getTag(-201)) == null) {
            recyclerView.setAdapter(new in.swiggy.android.commonsui.ui.binding.a(map, null, 12));
            return;
        }
        Object tag = recyclerView.getTag(-201);
        tag.getClass();
        recyclerView.setAdapter(new in.swiggy.android.commonsui.ui.binding.a(map, (Collection) tag, 12));
    }

    public static boolean B(Context context) {
        Method methodA0 = x.a0("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (methodA0 != null) {
            Object objJ0 = x.j0(null, methodA0, context);
            if ((objJ0 instanceof Integer) && objJ0.equals(0)) {
                return true;
            }
        }
        return false;
    }

    public static final Rect B0(androidx.compose.ui.unit.l lVar) {
        return new Rect(lVar.f8734a, lVar.b, lVar.f8735c, lVar.f8736d);
    }

    public static boolean C(View view) {
        WeakHashMap weakHashMap = x0.f10008a;
        return view.getLayoutDirection() == 1;
    }

    public static final RectF C0(androidx.compose.ui.geometry.c cVar) {
        return new RectF(cVar.f6993a, cVar.b, cVar.f6994c, cVar.f6995d);
    }

    public static final void D(View view, ObservableField observableField) {
        view.getClass();
        observableField.getClass();
        x0.o(view, new in.swiggy.android.commonsui.bindingadapters.m(observableField, 0));
    }

    public static final androidx.compose.ui.geometry.c D0(RectF rectF) {
        return new androidx.compose.ui.geometry.c(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final boolean E(Context context) {
        context.getClass();
        if (f15950a) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            if (displayMetrics.density <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? false : in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) / displayMetrics.density))) {
                return true;
            }
        }
        return false;
    }

    public static final kotlinx.serialization.json.d E0(JSONArray jSONArray) throws JSONException {
        jSONArray.getClass();
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            Object obj = jSONArray.get(i2);
            if (obj instanceof JSONObject) {
                arrayList.add(G0((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                arrayList.add(E0((JSONArray) obj));
            } else if (Intrinsics.e(obj, JSONObject.NULL)) {
                arrayList.add(kotlinx.serialization.json.w.INSTANCE);
            } else {
                obj.getClass();
                arrayList.add(F0(obj));
            }
        }
        return new kotlinx.serialization.json.d(arrayList);
    }

    public static final void F(ImageView imageView, String str, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        imageView.getClass();
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            in.swiggy.android.commonsui.glide.e eVarD0 = in.swiggy.android.nux.loginlimit.h.d0(imageView.getContext().getApplicationContext());
            eVarD0.getClass();
            com.bumptech.glide.l lVarT = eVarD0.t(str);
            bucketKey$BucketKeyValue.getClass();
            ((com.bumptech.glide.l) ((com.bumptech.glide.l) lVarT.C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(com.google.android.play.core.splitinstall.l.p(imageView.getContext().getApplicationContext(), str)).t()).a(new in.swiggy.android.commonsui.glide.b()).P(imageView);
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("l", th);
        }
    }

    public static final kotlinx.serialization.json.l F0(Object obj) {
        obj.getClass();
        if (com.google.android.gms.dynamite.f.u0(obj)) {
            return E0(new JSONArray(obj));
        }
        if (obj instanceof Number) {
            return kotlinx.serialization.json.m.b((Number) obj);
        }
        if (obj instanceof String) {
            return kotlinx.serialization.json.m.c((String) obj);
        }
        if (obj instanceof Boolean) {
            return kotlinx.serialization.json.m.a((Boolean) obj);
        }
        if (obj instanceof Date) {
            return kotlinx.serialization.json.m.b(Long.valueOf(((Date) obj).getTime()));
        }
        if (obj instanceof JSONArray) {
            return E0((JSONArray) obj);
        }
        return obj instanceof JSONObject ? G0((JSONObject) obj) : kotlinx.serialization.json.m.c(obj.toString());
    }

    public static final void G(AppCompatImageView appCompatImageView, String str, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, ShimmerFrameLayout shimmerFrameLayout) {
        appCompatImageView.getClass();
        hVar.getClass();
        gVar.getClass();
        shimmerFrameLayout.getClass();
        if (str == null || StringsKt.T(str)) {
            shimmerFrameLayout.stopShimmer();
            shimmerFrameLayout.setVisibility(8);
        } else {
            if (appCompatImageView.getVisibility() == 0) {
                shimmerFrameLayout.startShimmer();
                shimmerFrameLayout.setVisibility(0);
            }
            gVar.a(hVar.b(appCompatImageView.getLayoutParams().height, appCompatImageView.getLayoutParams().width, str), appCompatImageView, new com.google.android.exoplayer2.text.cea.i(shimmerFrameLayout, 24));
        }
    }

    public static final z G0(JSONObject jSONObject) throws JSONException {
        jSONObject.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                linkedHashMap.put(next, G0((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                linkedHashMap.put(next, E0((JSONArray) obj));
            } else if (Intrinsics.e(obj, JSONObject.NULL)) {
                linkedHashMap.put(next, kotlinx.serialization.json.w.INSTANCE);
            } else {
                obj.getClass();
                linkedHashMap.put(next, F0(obj));
            }
        }
        return new z(linkedHashMap);
    }

    public static final void H(DLSLottieAnimationView dLSLottieAnimationView, ShimmerFrameLayout shimmerFrameLayout, String str, String str2, AppCompatImageView appCompatImageView, int i2, int i3) {
        dLSLottieAnimationView.getClass();
        shimmerFrameLayout.getClass();
        str2.getClass();
        appCompatImageView.getClass();
        int i4 = 0;
        if (str == null || StringsKt.T(str)) {
            shimmerFrameLayout.stopShimmer();
            shimmerFrameLayout.setVisibility(8);
            dLSLottieAnimationView.setVisibility(8);
            appCompatImageView.setVisibility(0);
            return;
        }
        dLSLottieAnimationView.setRepeatCount(i2);
        dLSLottieAnimationView.setRepeatMode(i3);
        if (dLSLottieAnimationView.getComposition() == null || !dLSLottieAnimationView.getTag(in.swiggy.android.commonsui.ui.j.bottom_bar_lottie_url).equals(str)) {
            shimmerFrameLayout.startShimmer();
            shimmerFrameLayout.setVisibility(0);
        } else {
            shimmerFrameLayout.stopShimmer();
            shimmerFrameLayout.setVisibility(8);
            dLSLottieAnimationView.j();
        }
        d0 d0VarK = com.airbnb.lottie.n.k(dLSLottieAnimationView.getContext(), str);
        d0VarK.a(new in.swiggy.android.commonsui.bindingadapters.j(shimmerFrameLayout, dLSLottieAnimationView, appCompatImageView, str2, 0));
        d0VarK.b(new in.swiggy.android.commonsui.bindingadapters.k(i4, dLSLottieAnimationView, str, shimmerFrameLayout));
    }

    public static final String H0(int i2) {
        if (i2 == 0) {
            return "android.widget.Button";
        }
        if (i2 == 1) {
            return "android.widget.CheckBox";
        }
        if (i2 == 3) {
            return "android.widget.RadioButton";
        }
        if (i2 == 5) {
            return "android.widget.ImageView";
        }
        if (i2 == 6) {
            return "android.widget.Spinner";
        }
        if (i2 == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }

    public static final void I(ExoPlayerCustomVideoView exoPlayerCustomVideoView, LifeCycleVideoViewConstants lifeCycleVideoViewConstants) {
        exoPlayerCustomVideoView.getClass();
        if (lifeCycleVideoViewConstants == null || exoPlayerCustomVideoView.getVisibility() != 0) {
            return;
        }
        exoPlayerCustomVideoView.onVideoViewStateChanged(lifeCycleVideoViewConstants);
    }

    public static TextStyleV2 I0(TextStyle textStyle) {
        textStyle.getClass();
        switch (w.f45226a[textStyle.ordinal()]) {
            case 1:
            case 2:
                return TextStyleV2.HERO_NEUTRAL_BOLD;
            case 3:
            case 4:
            case 5:
                return TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            case 6:
            case 7:
            case 8:
                return TextStyleV2.HEADER1_NEUTRAL_BOLD;
            case 9:
                return TextStyleV2.HEADER1_NEUTRAL_BLACK;
            case 10:
                return TextStyleV2.HEADER2_NEUTRAL_BLACK;
            case 11:
                return TextStyleV2.HEADER2_NEUTRAL_BOLD;
            case 12:
            case 13:
                return TextStyleV2.BODY1_NEUTRAL_REGULAR;
            case 14:
                return TextStyleV2.BODY2_NEUTRAL_REGULAR;
            case 15:
                return TextStyleV2.BODY3_NEUTRAL_REGULAR;
            case 16:
                return TextStyleV2.BODY1_NEUTRAL_MEDIUM;
            case 17:
                return TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            case 18:
                return TextStyleV2.BODY3_NEUTRAL_MEDIUM;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
            case 20:
            case 21:
                return TextStyleV2.BODY1_NEUTRAL_BOLD;
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                return TextStyleV2.BODY2_NEUTRAL_BOLD;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
            case 28:
            case 29:
                return TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            case 30:
                return TextStyleV2.SUBHEADING1_NEUTRAL_BLACK;
            case 31:
                return TextStyleV2.BODY1_NEUTRAL_BLACK;
            case 32:
            case 33:
            case 34:
                return TextStyleV2.BODY3_NEUTRAL_BOLD;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
            case 36:
                return TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            case 37:
            case 38:
            case 39:
            case 40:
                return TextStyleV2.CAPTION_NEUTRAL_BOLD;
            case RequestError.NO_DEV_KEY /* 41 */:
                return TextStyleV2.CAPTION_NEUTRAL_BLACK;
            case 42:
                return TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED;
            case 43:
                return TextStyleV2.BODY3_NEUTRAL_BOLD;
            case 44:
            case 45:
            case 46:
                return TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
            case 47:
                return TextStyleV2.BODY3_NEUTRAL_REGULAR_LIGHT;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                return TextStyleV2.CAPTION_TEXT_LIGHT;
            default:
                p.j();
                return null;
        }
    }

    public static final void J(Context context, Bundle bundle) {
        context.getClass();
        int i2 = 15;
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.pushamp.internal.e(i2), 7);
            com.moengage.core.internal.global.b.a().submit(new com.moengage.pushamp.internal.b(context, false, bundle));
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.pushamp.internal.e(i2), 4);
        }
    }

    public static com.moengage.campaigns.core.internal.repository.entity.ulink.a J0(com.moengage.campaigns.core.internal.model.ulink.g gVar) {
        String strD;
        int iE = gVar.e();
        String strB = gVar.b();
        long jC = gVar.c();
        if (gVar.d() != null) {
            com.moengage.campaigns.core.internal.model.ulink.f fVarD = gVar.d();
            r rVar = com.moengage.core.internal.utils.g.f24609a;
            rVar.getClass();
            strD = rVar.d(j.x(com.moengage.campaigns.core.internal.model.ulink.f.Companion.serializer()), fVarD);
        } else {
            strD = null;
        }
        if (strD == null) {
            strD = "";
        }
        String str = strD;
        com.moengage.campaigns.core.internal.model.ulink.j jVarF = gVar.f();
        r rVar2 = com.moengage.core.internal.utils.g.f24609a;
        rVar2.getClass();
        return new com.moengage.campaigns.core.internal.repository.entity.ulink.a(iE, jC, strB, str, rVar2.d(com.moengage.campaigns.core.internal.model.ulink.j.Companion.serializer(), jVarF));
    }

    public static final void K(Context context, Bundle bundle) {
        com.moengage.pushbase.internal.o oVar;
        context.getClass();
        boolean z = true;
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(0, null, null, new com.moengage.pushbase.internal.action.c(20), 7);
            com.moengage.core.internal.global.b.a().submit(new com.moengage.pushamp.internal.b(context, z, bundle));
            com.moengage.pushbase.internal.o oVar2 = com.moengage.pushbase.internal.o.f24705a;
            if (oVar2 == null) {
                synchronized (com.moengage.pushbase.internal.o.class) {
                    try {
                        oVar = com.moengage.pushbase.internal.o.f24705a;
                        if (oVar == null) {
                            oVar = new com.moengage.pushbase.internal.o();
                        }
                        com.moengage.pushbase.internal.o.f24705a = oVar;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                oVar2 = oVar;
            }
            oVar2.a(context);
        } catch (Throwable th2) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new com.moengage.pushbase.internal.action.c(20), 4);
        }
    }

    public static PorterDuff.Mode L(int i2, PorterDuff.Mode mode) {
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i2) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static final long M(long j2, long j3) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) + ((int) (j3 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) + ((int) (j3 & 4294967295L)))) & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0091 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0003, B:8:0x0024, B:9:0x0027, B:45:0x0091, B:14:0x0035, B:32:0x0065, B:33:0x0068, B:37:0x007a, B:36:0x0073, B:26:0x0052, B:27:0x0055, B:43:0x008c, B:38:0x007b, B:39:0x007e), top: B:53:0x0003, inners: #7, #8 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final synchronized PersistedEvents P() {
        PersistedEvents persistedEvents;
        ?? r4;
        Throwable th;
        b bVar;
        String str;
        Object obj;
        Object obj2;
        ?? A = com.facebook.k.a();
        persistedEvents = null;
        try {
            try {
                FileInputStream fileInputStreamOpenFileInput = A.openFileInput("AppEventsLogger.persistedevents");
                fileInputStreamOpenFileInput.getClass();
                bVar = new b(new BufferedInputStream(fileInputStreamOpenFileInput));
                try {
                    Object object = bVar.readObject();
                    object.getClass();
                    PersistedEvents persistedEvents2 = (PersistedEvents) object;
                    x.C(bVar);
                    try {
                        File fileStreamPath = A.getFileStreamPath("AppEventsLogger.persistedevents");
                        fileStreamPath.delete();
                        obj2 = fileStreamPath;
                        obj = bVar;
                    } catch (Exception e2) {
                        LogInstrumentation.w("com.facebook.appevents.c", "Got unexpected exception when removing events file: ", e2);
                        obj2 = e2;
                        obj = "Got unexpected exception when removing events file: ";
                    }
                    persistedEvents = persistedEvents2;
                    A = obj2;
                    r4 = obj;
                } catch (FileNotFoundException unused) {
                    x.C(bVar);
                    try {
                        A.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception e3) {
                        e = e3;
                        str = "com.facebook.appevents.c";
                        LogInstrumentation.w(str, "Got unexpected exception when removing events file: ", e);
                    }
                    if (persistedEvents == null) {
                        persistedEvents = new PersistedEvents();
                    }
                    return persistedEvents;
                } catch (Exception e4) {
                    e = e4;
                    LogInstrumentation.w("com.facebook.appevents.c", "Got unexpected exception while reading events: ", e);
                    x.C(bVar);
                    try {
                        File fileStreamPath2 = A.getFileStreamPath("AppEventsLogger.persistedevents");
                        fileStreamPath2.delete();
                        A = fileStreamPath2;
                        r4 = bVar;
                    } catch (Exception e5) {
                        e = e5;
                        str = "com.facebook.appevents.c";
                        LogInstrumentation.w(str, "Got unexpected exception when removing events file: ", e);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                x.C(r4);
                try {
                    A.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                } catch (Exception e6) {
                    LogInstrumentation.w("com.facebook.appevents.c", "Got unexpected exception when removing events file: ", e6);
                }
                throw th;
            }
        } catch (FileNotFoundException unused2) {
            bVar = null;
        } catch (Exception e7) {
            e = e7;
            bVar = null;
        } catch (Throwable th3) {
            r4 = 0;
            th = th3;
            x.C(r4);
            A.getFileStreamPath("AppEventsLogger.persistedevents").delete();
            throw th;
        }
        if (persistedEvents == null) {
            persistedEvents = new PersistedEvents();
        }
        return persistedEvents;
    }

    public static final void Q(View view, boolean z) {
        view.getClass();
        if (z) {
            x0.o(view, new androidx.core.widget.f(3));
        }
    }

    public static final void R(View view) {
        view.getClass();
        x0.o(view, new androidx.core.widget.f(4));
    }

    public static final b1 S(b1 b1Var, LayoutDirection layoutDirection) {
        s0 s0Var = b1Var.f8379a;
        androidx.compose.ui.text.style.n nVar = t0.f8676d;
        androidx.compose.ui.text.style.n nVar2 = s0Var.f8633a;
        if (nVar2.equals(androidx.compose.ui.text.style.m.f8664a)) {
            nVar2 = t0.f8676d;
        }
        androidx.compose.ui.text.style.n nVar3 = nVar2;
        long j2 = s0Var.b;
        androidx.compose.ui.unit.p[] pVarArr = androidx.compose.ui.unit.o.b;
        if ((j2 & 1095216660480L) == 0) {
            j2 = t0.f8674a;
        }
        long j3 = j2;
        t tVar = s0Var.f8634c;
        if (tVar == null) {
            tVar = t.f8453g;
        }
        t tVar2 = tVar;
        androidx.compose.ui.text.font.p pVar = s0Var.f8635d;
        androidx.compose.ui.text.font.p pVar2 = new androidx.compose.ui.text.font.p(pVar != null ? pVar.f8446a : 0);
        q qVar = s0Var.f8636e;
        q qVar2 = new q(qVar != null ? qVar.f8447a : Blake2xsDigest.UNKNOWN_DIGEST_LENGTH);
        androidx.compose.ui.text.font.i iVar = s0Var.f8637f;
        if (iVar == null) {
            iVar = androidx.compose.ui.text.font.i.f8430a;
        }
        androidx.compose.ui.text.font.i iVar2 = iVar;
        String str = s0Var.f8638g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j4 = s0Var.f8639h;
        if ((j4 & 1095216660480L) == 0) {
            j4 = t0.b;
        }
        long j5 = j4;
        androidx.compose.ui.text.style.a aVar = s0Var.f8640i;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float f3 = aVar != null ? aVar.f8645a : 0.0f;
        if (!Float.isNaN(f3)) {
            f2 = f3;
        }
        androidx.compose.ui.text.style.a aVar2 = new androidx.compose.ui.text.style.a(f2);
        androidx.compose.ui.text.style.o oVar = s0Var.f8641j;
        if (oVar == null) {
            oVar = androidx.compose.ui.text.style.o.f8665c;
        }
        androidx.compose.ui.text.style.o oVar2 = oVar;
        androidx.compose.ui.text.intl.b bVarP = s0Var.f8642k;
        if (bVarP == null) {
            androidx.compose.ui.text.intl.b bVar = androidx.compose.ui.text.intl.b.f8544c;
            bVarP = androidx.compose.ui.text.intl.c.f8546a.p();
        }
        androidx.compose.ui.text.intl.b bVar2 = bVarP;
        long j6 = s0Var.f8643l;
        if (j6 == 16) {
            j6 = t0.f8675c;
        }
        long j7 = j6;
        androidx.compose.ui.text.style.k kVar = s0Var.f8644m;
        if (kVar == null) {
            kVar = androidx.compose.ui.text.style.k.b;
        }
        androidx.compose.ui.text.style.k kVar2 = kVar;
        y0 y0Var = s0Var.n;
        if (y0Var == null) {
            y0Var = y0.f7445d;
        }
        y0 y0Var2 = y0Var;
        g0 g0Var = s0Var.o;
        androidx.compose.ui.graphics.drawscope.e eVar = s0Var.p;
        if (eVar == null) {
            eVar = androidx.compose.ui.graphics.drawscope.g.f7088a;
        }
        s0 s0Var2 = new s0(nVar3, j3, tVar2, pVar2, qVar2, iVar2, str2, j5, aVar2, oVar2, bVar2, j7, kVar2, y0Var2, g0Var, eVar);
        c0 c0Var = b1Var.b;
        int i2 = androidx.compose.ui.text.d0.b;
        int i3 = c0Var.f8384a;
        int i4 = 5;
        if (i3 == 0) {
            i3 = 5;
        }
        int i5 = c0Var.b;
        if (i5 == 3) {
            int i6 = c1.f8392a[layoutDirection.ordinal()];
            if (i6 == 1) {
                i4 = 4;
            } else if (i6 != 2) {
                p.j();
                return null;
            }
            i5 = i4;
        } else if (i5 == 0) {
            int i7 = c1.f8392a[layoutDirection.ordinal()];
            if (i7 == 1) {
                i5 = 1;
            } else {
                if (i7 != 2) {
                    p.j();
                    return null;
                }
                i5 = 2;
            }
        }
        long j8 = c0Var.f8385c;
        if ((j8 & 1095216660480L) == 0) {
            j8 = androidx.compose.ui.text.d0.f8395a;
        }
        androidx.compose.ui.text.style.p pVar3 = c0Var.f8386d;
        if (pVar3 == null) {
            pVar3 = androidx.compose.ui.text.style.p.f8667c;
        }
        f0 f0Var = c0Var.f8387e;
        androidx.compose.ui.text.style.i iVar3 = c0Var.f8388f;
        int i8 = c0Var.f8389g;
        if (i8 == 0) {
            i8 = androidx.compose.ui.text.style.e.b;
        }
        int i9 = c0Var.f8390h;
        if (i9 == 0) {
            i9 = 1;
        }
        androidx.compose.ui.text.style.r rVar = c0Var.f8391i;
        if (rVar == null) {
            rVar = androidx.compose.ui.text.style.r.f8670c;
        }
        return new b1(s0Var2, new c0(i3, i5, j8, pVar3, f0Var, iVar3, i8, i9, rVar), b1Var.f8380c);
    }

    public static final long T(long j2) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j2 >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }

    public static final void U(PersistedEvents persistedEvents) {
        Context contextA = com.facebook.k.a();
        ObjectOutputStream objectOutputStream = null;
        try {
            ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new BufferedOutputStream(contextA.openFileOutput("AppEventsLogger.persistedevents", 0)));
            try {
                objectOutputStream2.writeObject(persistedEvents);
                x.C(objectOutputStream2);
            } catch (Throwable th) {
                th = th;
                objectOutputStream = objectOutputStream2;
                try {
                    LogInstrumentation.w("com.facebook.appevents.c", "Got unexpected exception while persisting events: ", th);
                    try {
                        contextA.getFileStreamPath("AppEventsLogger.persistedevents").delete();
                    } catch (Exception unused) {
                    }
                } finally {
                    x.C(objectOutputStream);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static final androidx.compose.ui.viewinterop.c V(androidx.compose.ui.platform.s0 s0Var, int i2) {
        Object next;
        Iterator<T> it = s0Var.getLayoutNodeToHolder().entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((androidx.compose.ui.node.f0) ((Map.Entry) next).getKey()).b != i2);
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            return (androidx.compose.ui.viewinterop.c) entry.getValue();
        }
        return null;
    }

    public static final void W(View view, String str, String str2, Boolean bool, Boolean bool2, String str3) {
        view.getClass();
        x0.o(view, new in.swiggy.android.commonsui.bindingadapters.o(str3, str, str2, bool, bool2));
    }

    public static final void X(ViewGroup viewGroup, Function0 function0) {
        viewGroup.getClass();
        viewGroup.setLayoutAnimationListener(new androidx.swiperefreshlayout.widget.i(function0, 2));
    }

    public static final void Y(View view, int i2) {
        view.getClass();
        try {
            view.setBackgroundColor(view.getContext().getColor(i2));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("BindingAdapters", e2);
        }
    }

    public static final void Z(View view, int i2) {
        view.getClass();
        view.setBackgroundResource(i2);
    }

    public static final void a(final in.swiggy.android.dls.cardcontainer.a aVar, final androidx.compose.ui.q qVar, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        float fJ;
        float fJ2;
        long jI0;
        aVar.getClass();
        com.bumptech.glide.d dVar = aVar.b;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1605920040);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(fVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && i0Var.I()) {
            i0Var.c0();
        } else {
            in.swiggy.android.dls.cardcontainer.j jVar = aVar.f44042c;
            boolean z = aVar.f44045f;
            in.swiggy.android.dls.cardcontainer.p pVar = aVar.f44041a;
            if (Intrinsics.e(dVar, in.swiggy.android.dls.cardcontainer.f.f44052m)) {
                i0Var.j0(-1395892191);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_0);
                i0Var.s(false);
            } else if (Intrinsics.e(dVar, in.swiggy.android.dls.cardcontainer.f.p)) {
                i0Var.j0(-1395889784);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_x_small);
                i0Var.s(false);
            } else if (Intrinsics.e(dVar, in.swiggy.android.dls.cardcontainer.f.n)) {
                i0Var.j0(-1395887194);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_small);
                i0Var.s(false);
            } else if (Intrinsics.e(dVar, in.swiggy.android.dls.cardcontainer.f.f44051l)) {
                i0Var.j0(-1395884633);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_medium);
                i0Var.s(false);
            } else if (Intrinsics.e(dVar, in.swiggy.android.dls.cardcontainer.f.f44050k)) {
                i0Var.j0(-1395882074);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_large);
                i0Var.s(false);
            } else if (Intrinsics.e(dVar, in.swiggy.android.dls.cardcontainer.f.o)) {
                i0Var.j0(-1395879512);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_x_large);
                i0Var.s(false);
            } else if (dVar instanceof in.swiggy.android.dls.cardcontainer.d) {
                i0Var.j0(-1395876789);
                fJ = kotlin.jvm.internal.m.j(i0Var, ((in.swiggy.android.dls.cardcontainer.d) dVar).f44047k);
                i0Var.s(false);
            } else if (Intrinsics.e(dVar, in.swiggy.android.dls.cardcontainer.e.f44048k)) {
                i0Var.j0(-1395873859);
                fJ = kotlin.jvm.internal.m.j(i0Var, ((j0) i0Var.k(k0.f44780a)).f44778h);
                i0Var.s(false);
            } else {
                i0Var.j0(-322335354);
                fJ = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.corner_radius_fifty_percent);
                i0Var.s(false);
            }
            if (jVar instanceof in.swiggy.android.dls.cardcontainer.h) {
                i0Var.j0(-1395866340);
                fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.spacing_0);
                i0Var.s(false);
            } else if (jVar instanceof in.swiggy.android.dls.cardcontainer.i) {
                i0Var.j0(-1395864127);
                fJ2 = kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.card_elevation);
                i0Var.s(false);
            } else {
                if (!(jVar instanceof in.swiggy.android.dls.cardcontainer.g)) {
                    throw defpackage.w.y(-1395868124, i0Var, false);
                }
                i0Var.j0(-1395861711);
                fJ2 = kotlin.jvm.internal.m.j(i0Var, ((in.swiggy.android.dls.cardcontainer.g) jVar).a());
                i0Var.s(false);
            }
            float f2 = fJ2;
            if (pVar instanceof in.swiggy.android.dls.cardcontainer.m) {
                i0Var.j0(-1395856571);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jI0 = wVar.o1();
                i0Var.s(false);
            } else if (pVar instanceof in.swiggy.android.dls.cardcontainer.n) {
                i0Var.j0(-1395854457);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jI0 = wVar2.X1();
                i0Var.s(false);
            } else if (pVar instanceof in.swiggy.android.dls.cardcontainer.o) {
                i0Var.j0(-1395852314);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jI0 = wVar3.m1();
                i0Var.s(false);
            } else if (pVar instanceof in.swiggy.android.dls.cardcontainer.l) {
                i0Var.j0(-1395850749);
                i0Var.s(false);
                jI0 = a0.f7015k;
            } else {
                if (!(pVar instanceof in.swiggy.android.dls.cardcontainer.k)) {
                    throw defpackage.w.y(-1395858762, i0Var, false);
                }
                i0Var.j0(-1395848567);
                jI0 = u.i0(((in.swiggy.android.dls.cardcontainer.k) pVar).b, i0Var);
                i0Var.s(false);
            }
            float fA = pVar.a();
            long j2 = jI0;
            y2 y2VarB = androidx.compose.animation.core.e.b(z ? 1.0f : 0.0f, null, null, null, i0Var, 0, 30);
            y2 y2VarA = androidx.compose.animation.core.e.a(z ? 3.0f : 0.0f, null, null, i0Var, 0, 14);
            y2 y2VarA2 = androidx.compose.animation.core.e.a(z ? 3.0f : 0.0f, null, null, i0Var, 0, 14);
            final androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(fJ);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            final long jC = a0.c(((Number) y2VarB.getValue()).floatValue(), wVar4.h0(), 14);
            final float f3 = ((androidx.compose.ui.unit.g) y2VarA.getValue()).f8729a;
            final float f4 = ((androidx.compose.ui.unit.g) y2VarA2.getValue()).f8729a;
            u.b(qVar.then(androidx.compose.ui.draw.h.a(androidx.compose.ui.n.b, new Function1() { // from class: in.swiggy.android.dls.compose.cardcontainer.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    d dVar2 = (d) obj;
                    dVar2.getClass();
                    float fV0 = dVar2.v0(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + Float.intBitsToFloat((int) (dVar2.h() >> 32));
                    float fV1 = dVar2.v0(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) + Float.intBitsToFloat((int) (dVar2.h() & 4294967295L));
                    long jFloatToRawIntBits = Float.floatToRawIntBits(fV0);
                    long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fV1)) & 4294967295L;
                    androidx.compose.ui.graphics.i0 i0VarA = fVarB.a(jFloatToRawIntBits2 | (jFloatToRawIntBits << 32), dVar2.getLayoutDirection(), dVar2);
                    j jVarB = com.facebook.appevents.c.b();
                    jVarB.e(jC);
                    if (dVar2.v0(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        jVarB.f7118a.setMaskFilter(new BlurMaskFilter(dVar2.v0(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), BlurMaskFilter.Blur.NORMAL));
                    }
                    y yVarK = dVar2.x0().k();
                    yVarK.save();
                    yVarK.g(dVar2.v0(f3), dVar2.v0(f4));
                    com.bumptech.glide.d.F(yVarK, i0VarA, jVarB);
                    yVarK.a();
                    return Unit.f87273a;
                }
            })), androidx.compose.foundation.shape.g.b(fJ), u.i0(aVar.f44043d, i0Var), 0L, j.a(j2, fA), f2, androidx.compose.runtime.internal.g.d(725137180, new in.swiggy.android.dls.compose.cardcontainer.c(fVar), i0Var), i0Var, 1572864, 8);
            i0Var = i0Var;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.cardcontainer.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(i2 | 1);
                    com.facebook.appevents.c.a(aVar, qVar, fVar, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void a0(View view, TextColor textColor) {
        view.getClass();
        textColor.getClass();
        Resources.Theme theme = view.getContext().getTheme();
        theme.getClass();
        view.getBackground().setColorFilter(view.getContext().getColor(kotlin.jvm.internal.m.O(theme, textColor.getColorAttr())), PorterDuff.Mode.SRC_ATOP);
    }

    public static final androidx.compose.ui.graphics.j b() {
        return new androidx.compose.ui.graphics.j(new Paint(7));
    }

    public static void b0(Window window, boolean z) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            androidx.compose.ui.platform.coreshims.c.a(window, z);
        } else if (i2 >= 30) {
            i1.b(window, z);
        } else {
            androidx.core.view.c1.e(window, z);
        }
    }

    public static int c(int i2, in.swiggy.android.commons.utils.contextservice.c cVar) {
        boolean z;
        cVar.getClass();
        boolean z2 = false;
        if (f15950a) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
            float fT = bVar.t();
            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z = false;
            } else {
                in.swiggy.android.commons.utils.j jVar = bVar.b;
                z = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
            }
            if (z) {
                z2 = true;
            }
        }
        return (f15950a && z2) ? i2 / 2 : i2;
    }

    public static final void c0(View view, int i2) {
        ColorStateList colorStateListValueOf;
        view.getClass();
        if (i2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = view.getContext().getTheme().obtainStyledAttributes(new int[]{i2});
            typedArrayObtainStyledAttributes.getClass();
            colorStateListValueOf = ColorStateList.valueOf(typedArrayObtainStyledAttributes.getColor(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        } else {
            colorStateListValueOf = null;
        }
        view.setBackgroundTintList(colorStateListValueOf);
    }

    public static final void d(ImageView imageView, float f2, boolean z) {
        imageView.getClass();
        if (z) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, f2), ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, f2));
            animatorSet.start();
            animatorSet.playTogether(ObjectAnimator.ofFloat(imageView, "scaleX", f2, 1.0f), ObjectAnimator.ofFloat(imageView, "scaleY", f2, 1.0f));
            animatorSet.start();
        }
    }

    public static final void d0(DlsIcon dlsIcon, IconColor iconColor) {
        dlsIcon.getClass();
        if (iconColor != null) {
            dlsIcon.setIconTint(iconColor);
        }
    }

    public static final androidx.compose.runtime.composer.gapbuffer.b e(androidx.compose.runtime.composer.gapbuffer.b bVar) {
        if (bVar == null) {
            bVar = null;
        }
        if (bVar != null) {
            return bVar;
        }
        androidx.compose.runtime.o.b("Inconsistent composition");
        p.e();
        return null;
    }

    public static final void e0(DlsTextView dlsTextView, TextColor textColor) {
        dlsTextView.getClass();
        if (textColor != null) {
            dlsTextView.setTextColor(textColor);
        }
    }

    public static boolean f(Context context, LocationManager locationManager) {
        context.getClass();
        locationManager.getClass();
        if (androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
        }
        return false;
    }

    public static final void f0(AppCompatImageView appCompatImageView, int i2) {
        Drawable drawable;
        appCompatImageView.getClass();
        if (i2 == 0 || (drawable = appCompatImageView.getContext().getDrawable(i2)) == null) {
            return;
        }
        appCompatImageView.setImageDrawable(drawable);
    }

    public static final void g0(View view, int i2) {
        view.getClass();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), i2, view.getPaddingBottom());
    }

    public static final void h0(TextView textView, int i2, Font font) {
        textView.getClass();
        font.getClass();
        textView.setTextAppearance(textView.getContext(), i2);
        Context context = textView.getContext();
        context.getClass();
        textView.setTypeface(in.swiggy.android.commonsui.view.fonts.d.b.e(context, font));
    }

    public static final void i0(ImageView imageView, int i2) {
        imageView.getClass();
        imageView.setImageResource(i2);
    }

    public static final void j(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                kotlin.e.a(th, th2);
            }
        }
    }

    public static final void j0(View view, int i2) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = i2;
        } else if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).gravity = i2;
        }
        view.setLayoutParams(layoutParams);
    }

    public static final void k0(View view, int i2) {
        view.getClass();
        view.getLayoutParams().height = i2;
        view.requestLayout();
    }

    public static final void l0(View view, int i2) {
        view.getClass();
        view.getLayoutParams().width = i2;
        view.requestLayout();
    }

    public static final void m0(View view, int i2) {
        view.getClass();
        view.setMinimumHeight(i2);
    }

    public static final void n0(RecyclerView recyclerView, boolean z) {
        recyclerView.getClass();
        if (z) {
            recyclerView.setItemAnimator(null);
        }
    }

    public static final void o0(View view, Function0 function0) {
        view.getClass();
        view.setOnClickListener(new in.swiggy.android.commonsui.bindingadapters.i(function0, 0));
    }

    public static float p(Context context, int i2) {
        return TypedValue.applyDimension(1, i2, context.getResources().getDisplayMetrics());
    }

    public static final void p0(androidx.swiperefreshlayout.widget.m mVar, int i2, int i3) {
        mVar.getClass();
        mVar.v = i2;
        mVar.w = i3;
        mVar.F = true;
        mVar.f();
        mVar.f12056c = false;
    }

    public static final void q0(RecyclerView recyclerView, org.slf4j.helpers.g gVar) {
        recyclerView.getClass();
        if (gVar != null) {
            recyclerView.l(new androidx.recyclerview.widget.u(gVar, 3));
        }
    }

    public static final Object r(androidx.room.n nVar, String str, ContinuationImpl continuationImpl) {
        Object objB = nVar.b(str, new v0(19), continuationImpl);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
    }

    public static final void r0(View view, Boolean bool, Integer num, Integer num2) {
        view.getClass();
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        if (bool.equals(Boolean.TRUE) && iIntValue2 > 0) {
            view.setLayerType(1, null);
            float f2 = iIntValue2;
            view.setBackground(new in.swiggy.android.commonsui.drawables.a(f2, 4.0f * f2, 2.0f * f2, iIntValue));
        } else {
            try {
                view.setBackgroundColor(iIntValue);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("BindingAdapters", e2);
            }
        }
    }

    public static androidx.core.provider.h s(androidx.core.provider.h[] hVarArr, int i2) {
        int i3 = (i2 & 1) == 0 ? in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST : 700;
        boolean z = (i2 & 2) != 0;
        androidx.core.provider.h hVar = null;
        int i4 = Integer.MAX_VALUE;
        for (androidx.core.provider.h hVar2 : hVarArr) {
            int iAbs = (Math.abs(androidx.camera.core.impl.utils.executor.i.E(hVar2) - i3) * 2) + (androidx.camera.core.impl.utils.executor.i.G(hVar2) == z ? 0 : 1);
            if (hVar == null || i4 > iAbs) {
                hVar = hVar2;
                i4 = iAbs;
            }
        }
        return hVar;
    }

    public static final void s0(ShimmerFrameLayout shimmerFrameLayout, boolean z) {
        if (z) {
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.startShimmer();
            }
        } else if (shimmerFrameLayout != null) {
            shimmerFrameLayout.stopShimmer();
        }
    }

    public static final d2 t(int i2, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((d2) arrayList.get(i3)).a() == i2) {
                return (d2) arrayList.get(i3);
            }
        }
        return null;
    }

    public static final void t0(EditText editText, boolean z) {
        editText.getClass();
        if (z) {
            x.L(new androidx.work.impl.utils.g(editText, 6), 50L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
        } else {
            com.facebook.appevents.internal.e.E(editText.getContext(), editText);
        }
    }

    public static View u(View view, int i2) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewFindViewById = viewGroup.getChildAt(i3).findViewById(i2);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public static final void u0(View view, boolean z) {
        view.getClass();
        if (!z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_16dp) + view.getContext().getResources().getDisplayMetrics().widthPixels);
            objectAnimatorOfFloat.setDuration(700L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.addListener(new in.swiggy.android.nux.bindingadapter.b(view, 2));
            objectAnimatorOfFloat.setAutoCancel(true);
            objectAnimatorOfFloat.start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, view.getContext().getResources().getDisplayMetrics().widthPixels - view.getContext().getResources().getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setDuration(800L);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.addListener(new in.swiggy.android.nux.bindingadapter.b(view, 1));
        view.addOnAttachStateChangeListener(new androidx.appcompat.view.menu.e(objectAnimatorOfFloat2, 9));
        objectAnimatorOfFloat2.setAutoCancel(true);
        objectAnimatorOfFloat2.start();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:115:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0079  */
    /* JADX WARN: Code duplicated, block: B:57:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x011e A[Catch: all -> 0x00e6, Exception -> 0x00ea, TryCatch #8 {Exception -> 0x00ea, all -> 0x00e6, blocks: (B:40:0x00c5, B:42:0x00d3, B:44:0x00d7, B:51:0x00ef, B:53:0x0109, B:55:0x0114, B:62:0x0131, B:64:0x0137, B:67:0x0143, B:69:0x0147, B:70:0x0150, B:58:0x011e, B:60:0x0129, B:92:0x01b3, B:93:0x01ba), top: B:114:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:5:0x0011  */
    /* JADX WARN: Code duplicated, block: B:60:0x0129 A[Catch: all -> 0x00e6, Exception -> 0x00ea, TryCatch #8 {Exception -> 0x00ea, all -> 0x00e6, blocks: (B:40:0x00c5, B:42:0x00d3, B:44:0x00d7, B:51:0x00ef, B:53:0x0109, B:55:0x0114, B:62:0x0131, B:64:0x0137, B:67:0x0143, B:69:0x0147, B:70:0x0150, B:58:0x011e, B:60:0x0129, B:92:0x01b3, B:93:0x01ba), top: B:114:0x00c5 }] */
    public static com.facebook.internal.c v(Context context) throws Throwable {
        com.facebook.internal.c cVar;
        Exception exc;
        Cursor cursor;
        Throwable th;
        Uri uri;
        String str;
        Uri uri2;
        Method methodA0;
        Object objJ0;
        context.getClass();
        Cursor cursor2 = null;
        try {
            if (!B(context) || (methodA0 = x.a0("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) == null || (objJ0 = x.j0(null, methodA0, context)) == null) {
                cVar = null;
            } else {
                Method methodZ = x.Z(objJ0.getClass(), "getId", new Class[0]);
                Method methodZ2 = x.Z(objJ0.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                if (methodZ == null || methodZ2 == null) {
                    cVar = null;
                } else {
                    cVar = new com.facebook.internal.c();
                    cVar.f16268a = (String) x.j0(objJ0, methodZ, new Object[0]);
                    Boolean bool = (Boolean) x.j0(objJ0, methodZ2, new Object[0]);
                    cVar.f16271e = bool != null ? bool.booleanValue() : false;
                }
            }
        } catch (Exception unused) {
            com.facebook.k kVar = com.facebook.k.f16347a;
        }
        if (cVar == null) {
            if (B(context)) {
                com.facebook.internal.b bVar = new com.facebook.internal.b();
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                try {
                    try {
                        if (context.bindService(intent, bVar, 1)) {
                            try {
                                com.facebook.internal.a aVar = new com.facebook.internal.a(bVar.a());
                                com.facebook.internal.c cVar2 = new com.facebook.internal.c();
                                cVar2.f16268a = aVar.d();
                                cVar2.f16271e = aVar.k();
                                context.unbindService(bVar);
                                cVar = cVar2;
                            } catch (Exception unused2) {
                                com.facebook.k kVar2 = com.facebook.k.f16347a;
                                context.unbindService(bVar);
                                cVar = null;
                            }
                        } else {
                            cVar = null;
                        }
                    } catch (Throwable th2) {
                        context.unbindService(bVar);
                        throw th2;
                    }
                } catch (SecurityException unused3) {
                }
            } else {
                cVar = null;
            }
            if (cVar == null) {
                cVar = new com.facebook.internal.c();
            }
        }
        try {
            if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                throw new FacebookException("getAttributionIdentifiers cannot be called on the main thread.");
            }
            com.facebook.internal.c cVar3 = com.facebook.internal.c.f16267f;
            if (cVar3 != null && System.currentTimeMillis() - cVar3.b < 3600000) {
                return cVar3;
            }
            String[] strArr = {"aid", "androidid", "limit_tracking"};
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
            ProviderInfo providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
            if (providerInfoResolveContentProvider != null) {
                String str2 = providerInfoResolveContentProvider.packageName;
                str2.getClass();
                if (com.facebook.internal.f.a(context, str2)) {
                    uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                } else {
                    if (providerInfoResolveContentProvider2 != null) {
                        str = providerInfoResolveContentProvider2.packageName;
                        str.getClass();
                        if (com.facebook.internal.f.a(context, str)) {
                            uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                        }
                    }
                    uri = null;
                }
                uri = uri2;
            } else {
                if (providerInfoResolveContentProvider2 != null) {
                    str = providerInfoResolveContentProvider2.packageName;
                    str.getClass();
                    if (com.facebook.internal.f.a(context, str)) {
                        uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                        uri = uri2;
                    }
                }
                uri = null;
            }
            PackageManager packageManager = context.getPackageManager();
            String installerPackageName = packageManager != null ? packageManager.getInstallerPackageName(context.getPackageName()) : null;
            if (installerPackageName != null) {
                cVar.f16270d = installerPackageName;
            }
            if (uri == null) {
                cVar.b = System.currentTimeMillis();
                com.facebook.internal.c.f16267f = cVar;
            } else {
                Cursor cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex("aid");
                            int columnIndex2 = cursorQuery.getColumnIndex("androidid");
                            int columnIndex3 = cursorQuery.getColumnIndex("limit_tracking");
                            cVar.f16269c = cursorQuery.getString(columnIndex);
                            if (columnIndex2 > 0 && columnIndex3 > 0 && cVar.a() == null) {
                                cVar.f16268a = cursorQuery.getString(columnIndex2);
                                cVar.f16271e = Boolean.parseBoolean(cursorQuery.getString(columnIndex3));
                            }
                            cursorQuery.close();
                            cVar.b = System.currentTimeMillis();
                            com.facebook.internal.c.f16267f = cVar;
                            return cVar;
                        }
                    } catch (Exception e2) {
                        cursor = cursorQuery;
                        exc = e2;
                        try {
                            exc.toString();
                            com.facebook.k kVar3 = com.facebook.k.f16347a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            return null;
                        } catch (Throwable th3) {
                            th = th3;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                throw th;
                            }
                            cursor2.close();
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cursor2 = cursorQuery;
                        th = th;
                        if (cursor2 != null) {
                            throw th;
                        }
                        cursor2.close();
                        throw th;
                    }
                }
                cVar.b = System.currentTimeMillis();
                com.facebook.internal.c.f16267f = cVar;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
            return cVar;
        } catch (Exception e3) {
            exc = e3;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static final void v0(AppCompatImageView appCompatImageView, Drawable drawable) {
        appCompatImageView.getClass();
        drawable.getClass();
        appCompatImageView.setImageDrawable(drawable);
    }

    public static ViewGroup w(View view) {
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    public static final void w0(AppCompatImageView appCompatImageView, int i2) {
        appCompatImageView.getClass();
        appCompatImageView.setImageResource(i2);
    }

    public static in.swiggy.koordinates.core.e x(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("last_known_location_context_location", null);
        if (string == null) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
        if (listSplit$default.size() != 2) {
            return null;
        }
        try {
            return new in.swiggy.koordinates.core.e(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)));
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void x0(View view, int i2) {
        view.getClass();
        view.setPadding(i2, view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
    }

    public static final Paint y(androidx.compose.ui.graphics.j jVar) {
        if (jVar == null) {
            l0.a("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + kotlin.jvm.internal.q.a(jVar.getClass()).e());
        }
        return jVar.f7118a;
    }

    public static final void y0(TextView textView, int i2) {
        textView.getClass();
        textView.setTextAppearance(textView.getContext(), i2);
    }

    public static final androidx.compose.ui.text.x0 z(androidx.compose.ui.semantics.n nVar) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.o.e(nVar, androidx.compose.ui.semantics.m.f8229a);
        if (aVar == null || (function1 = (Function1) aVar.b) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (androidx.compose.ui.text.x0) arrayList.get(0);
    }

    public static final void z0(View view, boolean z) {
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    public abstract void N(androidx.work.impl.utils.futures.f fVar, androidx.work.impl.utils.futures.f fVar2);

    public abstract void O(androidx.work.impl.utils.futures.f fVar, Thread thread);

    public abstract boolean g(androidx.work.impl.utils.futures.g gVar, androidx.work.impl.utils.futures.c cVar, androidx.work.impl.utils.futures.c cVar2);

    public abstract boolean h(androidx.work.impl.utils.futures.g gVar, Object obj, Object obj2);

    public abstract boolean i(androidx.work.impl.utils.futures.g gVar, androidx.work.impl.utils.futures.f fVar, androidx.work.impl.utils.futures.f fVar2);

    public abstract Typeface k(Context context, androidx.core.content.res.e eVar, Resources resources, int i2);

    public abstract Typeface l(Context context, androidx.core.provider.h[] hVarArr, int i2);

    public Typeface m(Context context, List list, int i2) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface n(Context context, Resources resources, int i2, String str, int i3) {
        File fileB = kotlin.jvm.internal.m.B(context);
        if (fileB == null) {
            return null;
        }
        try {
            if (kotlin.jvm.internal.m.g(fileB, resources, i2)) {
                return Typeface.createFromFile(fileB.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileB.delete();
        }
    }

    public abstract String o(int i2, byte[] bArr, int i3);

    public abstract int q(String str, byte[] bArr, int i2, int i3);
}
