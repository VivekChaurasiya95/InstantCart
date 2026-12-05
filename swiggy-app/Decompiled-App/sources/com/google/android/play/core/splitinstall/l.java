package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.widget.ImageView;
import androidx.appcompat.widget.a1;
import androidx.camera.core.impl.h0;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.q;
import androidx.compose.ui.text.s0;
import androidx.lifecycle.MutableLiveData;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.z;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.play.core.splitinstall.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.harvest.type.HarvestErrorCodes;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.bindingadapters.r;
import in.swiggy.android.compose.screen.host.qa;
import in.swiggy.android.compose.screen.host.r3;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.services.devicedetails.DeviceDetailsPeriodicWorker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.HalfCardPopUpInfoData;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.swiggylytics.core.jobs.PeriodicWorkManagerUtil;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlin.time.Instant;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.t1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f22821a;
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.android.dls.icon.compose.b f22822c;

    public static final boolean A(IFeatureFlags iFeatureFlags) {
        String value = iFeatureFlags.getValue("enable_ai_search_on_browsable_query");
        return value != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
    }

    public static boolean B(String str) {
        str.getClass();
        int length = str.length();
        boolean z = false;
        for (int i2 = 0; i2 < length; i2++) {
            Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(str.charAt(i2));
            if (Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.EMOTICONS) || Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.HIGH_SURROGATES)) {
                z = true;
                break;
            }
        }
        return !z;
    }

    public static final boolean C(IFeatureFlags iFeatureFlags) {
        String value = iFeatureFlags.getValue("im_widget_pagination_state_enabled");
        return value != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O("true", false));
    }

    public static void D(ImageView imageView, int i2) {
        try {
            com.bumptech.glide.l lVarT = ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext())).t("");
            in.swiggy.android.commonsui.glide.b bVar = new in.swiggy.android.commonsui.glide.b();
            Context context = imageView.getContext();
            Drawable drawable = null;
            if (i2 != 0) {
                try {
                    drawable = context.getDrawable(i2);
                } catch (Resources.NotFoundException unused) {
                }
            }
            lVarT.a(bVar.w(drawable)).P(imageView);
        } catch (Throwable th) {
            w.l("l", th);
        }
    }

    public static void E(ImageView imageView, String str, float f2, float f3, Drawable drawable, Drawable drawable2, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        try {
            in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
            if (TextUtils.isEmpty(str)) {
                eVar.q(drawable2).a(((com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().g(com.bumptech.glide.load.engine.o.f15274c)).w(drawable)).u((int) f2, (int) f3)).c()).P(imageView);
            } else {
                ((com.bumptech.glide.l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new r(imageView.getContext(), 0, str)).a(new in.swiggy.android.commonsui.glide.b().w(drawable)).P(imageView);
            }
        } catch (Throwable th) {
            w.l("l", th);
        }
    }

    public static void F(ImageView imageView, String str, float f2, float f3, Drawable drawable, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        try {
            in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
            if (TextUtils.isEmpty(str)) {
                eVar.q(drawable).a(((com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().g(com.bumptech.glide.load.engine.o.f15274c)).u((int) f2, (int) f3)).c()).P(imageView);
            } else {
                ((com.bumptech.glide.l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new r(imageView.getContext(), 0, str)).a(new in.swiggy.android.commonsui.glide.b().w(drawable)).P(imageView);
            }
        } catch (Throwable th) {
            w.l("l", th);
        }
    }

    public static void G(ImageView imageView, String str, float f2, float f3, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        try {
            in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
            if (TextUtils.isEmpty(str)) {
                eVar.s(Integer.valueOf(in.swiggy.android.commonsui.ui.h.image_placeholder)).a(((com.bumptech.glide.request.g) ((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().g(com.bumptech.glide.load.engine.o.f15274c)).u((int) f2, (int) f3)).c()).P(imageView);
            } else {
                ((com.bumptech.glide.l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new r(imageView.getContext(), 0, str)).P(imageView);
            }
        } catch (Throwable th) {
            w.l("l", th);
        }
    }

    public static void H(ImageView imageView, String str, int i2, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        try {
            in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
            Drawable drawable = null;
            if (TextUtils.isEmpty(str)) {
                com.bumptech.glide.l lVarT = eVar.t("");
                com.bumptech.glide.request.g gVar = (com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().c();
                Context context = imageView.getContext();
                if (i2 != 0) {
                    try {
                        drawable = context.getDrawable(i2);
                    } catch (Resources.NotFoundException unused) {
                    }
                }
                lVarT.a(gVar.w(drawable)).P(imageView);
                return;
            }
            com.bumptech.glide.l lVarR = ((com.bumptech.glide.l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new r(imageView.getContext(), 0, str));
            in.swiggy.android.commonsui.glide.b bVar = new in.swiggy.android.commonsui.glide.b();
            Context context2 = imageView.getContext();
            if (i2 != 0) {
                try {
                    drawable = context2.getDrawable(i2);
                } catch (Resources.NotFoundException unused2) {
                }
            }
            lVarR.a(bVar.w(drawable)).P(imageView);
        } catch (Throwable th) {
            w.l("l", th);
        }
    }

    public static void I(ImageView imageView, String str, int i2, Boolean bool, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        try {
            Context context = imageView.getContext();
            in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context);
            in.swiggy.android.commonsui.glide.b bVar = new in.swiggy.android.commonsui.glide.b();
            Drawable drawable = null;
            if (i2 != 0) {
                try {
                    drawable = context.getDrawable(i2);
                } catch (Resources.NotFoundException unused) {
                }
            }
            com.bumptech.glide.request.g gVar = (com.bumptech.glide.request.g) bVar.w(drawable);
            boolean z = true;
            boolean z2 = str == null || TextUtils.isEmpty(str);
            if (z2) {
                gVar = (com.bumptech.glide.request.g) gVar.c();
            }
            com.bumptech.glide.l lVarL = ((com.bumptech.glide.l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new r(context, 0, str)).a(gVar);
            Context context2 = imageView.getContext();
            if (!bool.booleanValue() && !z2) {
                z = false;
            }
            lVarL.a(new in.swiggy.android.commonsui.glide.g(context2, z)).P(imageView);
        } catch (Throwable th) {
            w.l("l", th);
        }
    }

    public static void J(ImageView imageView, String str, Drawable drawable, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        try {
            in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
            if (!TextUtils.isEmpty(str)) {
                ((com.bumptech.glide.l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new r(imageView.getContext(), 0, str)).a(new in.swiggy.android.commonsui.glide.b().w(drawable)).P(imageView);
            } else if (drawable != null) {
                eVar.t("").a(((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().w(drawable)).c()).P(imageView);
            }
        } catch (Throwable th) {
            w.l("l", th);
        }
    }

    public static void K(ImageView imageView, String str, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ((com.bumptech.glide.l) ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext())).t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new r(imageView.getContext(), 0, str)).a(new in.swiggy.android.commonsui.glide.b()).P(imageView);
        } catch (Throwable th) {
            w.l("l", th);
        }
    }

    public static void L(ImageView imageView, String str, e0 e0Var, e0 e0Var2, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ((com.bumptech.glide.l) ((in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext())).t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new in.swiggy.android.commonsui.bindingadapters.v(imageView.getContext(), str, e0Var, e0Var2)).a(new in.swiggy.android.commonsui.glide.b()).P(imageView);
        } catch (Exception e2) {
            w.l("l", e2);
        }
    }

    public static void M(ImageView imageView, String str, Integer num, Integer num2, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        try {
            in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
            if (TextUtils.isEmpty(str)) {
                eVar.t("").a(new in.swiggy.android.commonsui.glide.b().v(num2.intValue())).P(imageView);
            } else {
                ((com.bumptech.glide.l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new r(imageView.getContext(), 0, str)).a(((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().v(num.intValue())).j(num2.intValue())).P(imageView);
            }
        } catch (Throwable th) {
            w.l("l", th);
        }
    }

    public static void N(ImageView imageView, String str, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        H(imageView, str, imageView.getContext().getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder}).getResourceId(0, 0), bucketKey$BucketKeyValue);
    }

    public static void O(ImageView imageView, String str, Boolean bool, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        if (str.isEmpty()) {
            return;
        }
        I(imageView, str, imageView.getContext().getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder}).getResourceId(0, 0), bool, bucketKey$BucketKeyValue);
    }

    public static void P(ImageView imageView, String str, String str2, Boolean bool, Boolean bool2, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        if (str.isEmpty()) {
            return;
        }
        int resourceId = imageView.getContext().getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.imageCardDefaultPlaceholder}).getResourceId(0, 0);
        if (str == null || TextUtils.isEmpty(str)) {
            I(imageView, str, resourceId, bool, bucketKey$BucketKeyValue);
        } else {
            in.swiggy.android.utils.toolargetool.d.u(imageView, str, str2, bool2.booleanValue(), Integer.valueOf(resourceId), new r(imageView.getContext(), 0, str), new in.swiggy.android.commonsui.glide.g(imageView.getContext(), bool.booleanValue()), bucketKey$BucketKeyValue, false);
        }
    }

    public static void Q(ImageView imageView, String str, Drawable drawable, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        try {
            in.swiggy.android.commonsui.glide.e eVar = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(imageView.getContext());
            if (TextUtils.isEmpty(str)) {
                eVar.t("").a(((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().w(drawable)).c()).P(imageView);
            } else {
                ((com.bumptech.glide.l) eVar.t(str).C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue))).R(new r(imageView.getContext(), 0, str)).a(new in.swiggy.android.commonsui.glide.b().k(drawable)).P(imageView);
            }
        } catch (Throwable th) {
            w.l("l", th);
        }
    }

    public static void R(String str, int i2, in.swiggy.android.analytics.interfaces.a aVar) {
        str.getClass();
        aVar.getClass();
        aVar.a(aVar.f(i2, "nps", "impression-nps-notification-dismissed", str, "-"));
    }

    public static void S(in.swiggy.android.analytics.interfaces.a aVar, String str) {
        aVar.getClass();
        if (str == null) {
            str = "-";
        }
        aVar.a(aVar.q("store-track", "impression-ni-notification-dismissed", str, "-", "-"));
    }

    public static void T(in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, String str3) {
        str.getClass();
        aVar.getClass();
        if (str.equals("NI")) {
            aVar.d(aVar.q("store-track", "click-ni-notification-clicked", str2, str3, "-"));
        }
    }

    public static final int[] U(int i2, List list) {
        int i3;
        int i4 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            while (i4 < size) {
                iArr[i4] = i0.o(((a0) list.get(i4)).f7017a);
                i4++;
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i2];
        int size2 = list.size() - 1;
        int size3 = list.size();
        int i5 = 0;
        while (i4 < size3) {
            long j2 = ((a0) list.get(i4)).f7017a;
            if (a0.e(j2) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                if (i4 == 0) {
                    i3 = i5 + 1;
                    iArr2[i5] = i0.o(a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((a0) list.get(1)).f7017a, 14));
                } else if (i4 == size2) {
                    i3 = i5 + 1;
                    iArr2[i5] = i0.o(a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((a0) list.get(i4 - 1)).f7017a, 14));
                } else {
                    int i6 = i5 + 1;
                    iArr2[i5] = i0.o(a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((a0) list.get(i4 - 1)).f7017a, 14));
                    i5 += 2;
                    iArr2[i6] = i0.o(a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((a0) list.get(i4 + 1)).f7017a, 14));
                }
                i5 = i3;
            } else {
                iArr2[i5] = i0.o(j2);
                i5++;
            }
            i4++;
        }
        return iArr2;
    }

    public static final float[] V(int i2, List list, List list2) {
        if (i2 == 0) {
            if (list != null) {
                return CollectionsKt.B0(list);
            }
            return null;
        }
        float[] fArr = new float[list2.size() + i2];
        fArr[0] = list != null ? ((Number) list.get(0)).floatValue() : 0.0f;
        int size = list2.size() - 1;
        int i3 = 1;
        for (int i4 = 1; i4 < size; i4++) {
            long j2 = ((a0) list2.get(i4)).f7017a;
            float fFloatValue = list != null ? ((Number) list.get(i4)).floatValue() : i4 / (list2.size() - 1);
            int i5 = i3 + 1;
            fArr[i3] = fFloatValue;
            if (a0.e(j2) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i3 += 2;
                fArr[i5] = fFloatValue;
            } else {
                i3 = i5;
            }
        }
        fArr[i3] = list != null ? ((Number) list.get(list2.size() - 1)).floatValue() : 1.0f;
        return fArr;
    }

    public static void W(in.swiggy.android.analytics.newrelic.b bVar) {
        bVar.getClass();
        bVar.a("im_custom_rating_popup_shown", p0.e(new Pair("im_custom_rating_popup_shown", Boolean.TRUE)));
    }

    public static void X(SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar) {
        sharedPreferences.getClass();
        bVar.a("im_custom_rating_sure_tapped", p0.e(new Pair("im_custom_rating_sure_tapped", Boolean.TRUE)));
        int i2 = sharedPreferences.getInt("im_custom_rating_sure_count", 0) + 1;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("im_custom_rating_sure_count", i2);
        editorEdit.putLong("im_custom_rating_sure_ts", System.currentTimeMillis());
        editorEdit.putInt("im_inapp_review_trigger_count", 0);
        editorEdit.apply();
        if (i2 >= 2) {
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.putBoolean("im_custom_rating_permanently_done", true);
            editorEdit2.apply();
        }
    }

    public static IMRatingManager$IMRatingAction Y(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        if (sharedPreferences.getBoolean("im_custom_rating_permanently_done", false)) {
            return IMRatingManager$IMRatingAction.SUPPRESS;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = sharedPreferences.getLong("im_custom_rating_skip_ts", 0L);
        long j3 = sharedPreferences.getLong("im_custom_rating_sure_ts", 0L);
        if ((j2 > 0 && jCurrentTimeMillis - j2 < 15552000000L) || (j3 > 0 && jCurrentTimeMillis - j3 < 15552000000L)) {
            return IMRatingManager$IMRatingAction.SUPPRESS;
        }
        int i2 = sharedPreferences.getInt("im_inapp_review_trigger_count", 0) + 1;
        if (i2 == 1) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("im_inapp_review_trigger_count", 1);
            editorEdit.putLong("im_inapp_review_first_trigger_ts", jCurrentTimeMillis);
            editorEdit.commit();
            return IMRatingManager$IMRatingAction.IN_APP_REVIEW;
        }
        if (i2 < 4) {
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            editorEdit2.putInt("im_inapp_review_trigger_count", i2);
            editorEdit2.commit();
            return IMRatingManager$IMRatingAction.IN_APP_REVIEW;
        }
        if (jCurrentTimeMillis - sharedPreferences.getLong("im_inapp_review_first_trigger_ts", jCurrentTimeMillis) < 15552000000L) {
            SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
            editorEdit3.putInt("im_inapp_review_trigger_count", i2);
            editorEdit3.commit();
            return IMRatingManager$IMRatingAction.SHOW_CUSTOM_POPUP;
        }
        SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
        editorEdit4.putInt("im_inapp_review_trigger_count", 1);
        editorEdit4.putLong("im_inapp_review_first_trigger_ts", jCurrentTimeMillis);
        editorEdit4.commit();
        return IMRatingManager$IMRatingAction.IN_APP_REVIEW;
    }

    public static final long Z(String str) {
        str.getClass();
        try {
            if (!x.x(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
                str = ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(str);
            }
            return i0.b(Color.parseColor(str));
        } catch (Exception unused) {
            return a0.f7014j;
        }
    }

    public static final void a(HalfCardPopUpInfoData halfCardPopUpInfoData, Function0 function0, Function1 function1, Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        function1.getClass();
        function2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-691412391);
        int i3 = i2 | (i0Var.i(halfCardPopUpInfoData) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            ThemeType themeType = (ThemeType) i0Var.k(s.f37745a);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            u.b(androidx.compose.ui.draw.n.a(n2.w(n2.e(androidx.compose.ui.n.b, 1.0f), null, 3), androidx.compose.foundation.shape.g.d(16.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), null, wVar.Q1(), 0L, null, 2.0f, androidx.compose.runtime.internal.g.d(-472097131, new com.swiggy.android.dw.renderer.compose.view.k(function1, halfCardPopUpInfoData, function0, themeType, function2, 8), i0Var), i0Var, 1769472, 26);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.provider.d(i2, 13, halfCardPopUpInfoData, function0, function1, function2);
        }
    }

    public static X509Certificate a0(byte[] bArr) throws CertificateException {
        if (bArr.length == 0) {
            return null;
        }
        Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr));
        if (certificateGenerateCertificate instanceof X509Certificate) {
            return (X509Certificate) certificateGenerateCertificate;
        }
        throw new CertificateException("Not a X.509 certificate: " + certificateGenerateCertificate.getType());
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x010b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0116  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void b(androidx.compose.ui.text.h hVar, TextStyleV2 textStyleV2, TextColor textColor, q qVar, int i2, int i3, androidx.compose.ui.text.style.j jVar, androidx.compose.runtime.m mVar, int i4, int i5) {
        int i6;
        q qVar2;
        int i7;
        androidx.compose.ui.text.style.j jVar2;
        int i8;
        boolean z;
        q qVar3;
        androidx.compose.ui.text.style.j jVar3;
        y1 y1VarW;
        q qVar4;
        androidx.compose.ui.text.style.j jVar4;
        Context context;
        boolean zG;
        Object objU;
        int i9;
        int i10;
        hVar.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(359038532);
        if ((i4 & 6) == 0) {
            i6 = (i0Var.g(hVar) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= i0Var.e(textColor.ordinal()) ? 256 : 128;
        }
        int i11 = i5 & 8;
        if (i11 == 0) {
            if ((i4 & 3072) == 0) {
                qVar2 = qVar;
                i6 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i4 & 24576) == 0) {
                if (i0Var.e(i2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i6 |= i10;
            }
            if ((196608 & i4) == 0) {
                if (i0Var.e(i3)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i6 |= i9;
            }
            i7 = i5 & 64;
            if (i7 != 0) {
                if ((1572864 & i4) == 0) {
                    jVar2 = jVar;
                    if (i0Var.g(jVar2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i6 |= i8;
                }
                if ((599187 & i6) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i6 & 1, z)) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i7 != 0) {
                        jVar4 = null;
                    } else {
                        jVar4 = jVar2;
                    }
                    z2 z2Var = AndroidCompositionLocals_androidKt.b;
                    context = (Context) i0Var.k(z2Var);
                    zG = i0Var.g(context);
                    objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.a(z2Var.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(598782724, new r3(qVar4, hVar, textStyleV2, textColor, i2, jVar4, i3), i0Var), i0Var, 56);
                    qVar3 = qVar4;
                    jVar3 = jVar4;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    jVar3 = jVar2;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new r0(hVar, textStyleV2, textColor, qVar3, i2, i3, jVar3, i4, i5, 1);
                }
            }
            i6 |= 1572864;
            jVar2 = jVar;
            if ((599187 & i6) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i6 & 1, z)) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i7 != 0) {
                    jVar4 = null;
                } else {
                    jVar4 = jVar2;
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
                androidx.compose.runtime.j.a(z2Var2.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(598782724, new r3(qVar4, hVar, textStyleV2, textColor, i2, jVar4, i3), i0Var), i0Var, 56);
                qVar3 = qVar4;
                jVar3 = jVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                jVar3 = jVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new r0(hVar, textStyleV2, textColor, qVar3, i2, i3, jVar3, i4, i5, 1);
            }
        }
        i6 |= 3072;
        qVar2 = qVar;
        if ((i4 & 24576) == 0) {
            if (i0Var.e(i2)) {
                i10 = 16384;
            } else {
                i10 = 8192;
            }
            i6 |= i10;
        }
        if ((196608 & i4) == 0) {
            if (i0Var.e(i3)) {
                i9 = 131072;
            } else {
                i9 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i6 |= i9;
        }
        i7 = i5 & 64;
        if (i7 != 0) {
            if ((1572864 & i4) == 0) {
                jVar2 = jVar;
                if (i0Var.g(jVar2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i6 |= i8;
            }
            if ((599187 & i6) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i6 & 1, z)) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i7 != 0) {
                    jVar4 = null;
                } else {
                    jVar4 = jVar2;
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
                androidx.compose.runtime.j.a(z2Var3.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(598782724, new r3(qVar4, hVar, textStyleV2, textColor, i2, jVar4, i3), i0Var), i0Var, 56);
                qVar3 = qVar4;
                jVar3 = jVar4;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                jVar3 = jVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new r0(hVar, textStyleV2, textColor, qVar3, i2, i3, jVar3, i4, i5, 1);
            }
        }
        i6 |= 1572864;
        jVar2 = jVar;
        if ((599187 & i6) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i6 & 1, z)) {
            if (i11 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            if (i7 != 0) {
                jVar4 = null;
            } else {
                jVar4 = jVar2;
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
            androidx.compose.runtime.j.a(z2Var4.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(598782724, new r3(qVar4, hVar, textStyleV2, textColor, i2, jVar4, i3), i0Var), i0Var, 56);
            qVar3 = qVar4;
            jVar3 = jVar4;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            jVar3 = jVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r0(hVar, textStyleV2, textColor, qVar3, i2, i3, jVar3, i4, i5, 1);
        }
    }

    public static UUID b0(Context context, IFeatureFlags iFeatureFlags) {
        context.getClass();
        iFeatureFlags.getClass();
        NetworkType networkType = NetworkType.NOT_REQUIRED;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        NetworkType networkType2 = NetworkType.CONNECTED;
        androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, true, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        Object objY = kotlin.jvm.internal.m.y(applicationContext, kotlin.jvm.internal.m.o0(iFeatureFlags));
        long jU = com.facebook.appevents.j.U(Long.parseLong("5000"), iFeatureFlags.getValue("event_sync_start_delay"));
        long jU2 = com.facebook.appevents.j.U(Long.parseLong("720"), iFeatureFlags.getValue("event_sync_period"));
        TimeUnit timeUnit = TimeUnit.MINUTES;
        z zVar = new z(PeriodicWorkManagerUtil.class, jU2, timeUnit);
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        z zVar2 = (z) zVar.f(jU, timeUnit2);
        zVar2.f12388c.f12662j = eVar;
        androidx.work.a0 a0Var = (androidx.work.a0) zVar2.b();
        z zVar3 = (z) new z(DeviceDetailsPeriodicWorker.class, jU2, timeUnit).f(jU, timeUnit2);
        zVar3.f12388c.f12662j = eVar;
        androidx.work.a0 a0Var2 = (androidx.work.a0) zVar3.b();
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_event_sync_periodic"), false)) {
            kotlin.jvm.internal.m.l(objY, "period_event_sync_worker", ExistingPeriodicWorkPolicy.UPDATE, a0Var);
        } else if (kotlin.jvm.internal.m.o0(iFeatureFlags)) {
            androidx.work.multiprocess.p pVar = objY instanceof androidx.work.multiprocess.p ? (androidx.work.multiprocess.p) objY : null;
            if (pVar != null) {
                pVar.a("period_event_sync_worker");
            }
        } else {
            androidx.work.e0 e0Var = objY instanceof androidx.work.e0 ? (androidx.work.e0) objY : null;
            if (e0Var != null) {
                androidx.work.impl.utils.d.d((androidx.work.impl.q) e0Var, "period_event_sync_worker");
            }
        }
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_event_sync_periodic"), false)) {
            kotlin.jvm.internal.m.l(objY, "DeviceDetailsPeriodicWorker", ExistingPeriodicWorkPolicy.UPDATE, a0Var2);
        } else if (kotlin.jvm.internal.m.o0(iFeatureFlags)) {
            androidx.work.multiprocess.p pVar2 = objY instanceof androidx.work.multiprocess.p ? (androidx.work.multiprocess.p) objY : null;
            if (pVar2 != null) {
                pVar2.a("DeviceDetailsPeriodicWorker");
            }
        } else {
            androidx.work.e0 e0Var2 = objY instanceof androidx.work.e0 ? (androidx.work.e0) objY : null;
            if (e0Var2 != null) {
                androidx.work.impl.utils.d.d((androidx.work.impl.q) e0Var2, "DeviceDetailsPeriodicWorker");
            }
        }
        return a0Var.f12391a;
    }

    public static final void c(String str, TextStyleV2 textStyleV2, TextColor textColor, q qVar, int i2, int i3, androidx.compose.ui.text.style.k kVar, androidx.compose.runtime.m mVar, int i4) {
        int i5;
        q qVar2;
        int i6;
        androidx.compose.ui.text.style.k kVar2;
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1913029510);
        if ((i4 & 6) == 0) {
            i5 = i4 | (i0Var.g(str) ? 4 : 2);
        } else {
            i5 = i4;
        }
        int i7 = i5 | 14380032;
        int i8 = 1;
        if (i0Var.Z(i7 & 1, (4793491 & i7) != 4793490)) {
            z2 z2Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) i0Var.k(z2Var);
            boolean zG = i0Var.g(context);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = new ContextThemeWrapper(context, in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.a(z2Var.a((ContextThemeWrapper) objU), androidx.compose.runtime.internal.g.d(1815750342, new in.swiggy.android.widget.cart.crouton.compose.c(textColor, textStyleV2, str), i0Var), i0Var, 56);
            qVar2 = androidx.compose.ui.n.b;
            kVar2 = androidx.compose.ui.text.style.k.b;
            i6 = 1;
        } else {
            i0Var.c0();
            qVar2 = qVar;
            i8 = i2;
            i6 = i3;
            kVar2 = kVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.search.navigation.tabs.compose.k(str, textStyleV2, textColor, qVar2, i8, i6, kVar2, i4);
        }
    }

    public static final void c0(PostableMenuRequest postableMenuRequest, String str, Boolean bool, String str2, String str3) {
        postableMenuRequest.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "";
            }
            jSONObject.put("cart_rest_id", str);
            String strValueOf = String.valueOf(bool.booleanValue());
            if (strValueOf == null) {
                strValueOf = "";
            }
            jSONObject.put("promoted", strValueOf);
            jSONObject.put("subSource", str2);
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("prev_rest_id", str3);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            byte[] bytes = string.getBytes(Charsets.UTF_8);
            bytes.getClass();
            postableMenuRequest.G(Base64.encodeToString(bytes, 2));
        } catch (Exception e2) {
            w.l("PostableMenuRequest", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0159  */
    /* JADX WARN: Code duplicated, block: B:103:0x017b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x017f  */
    /* JADX WARN: Code duplicated, block: B:108:0x01be  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:113:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:115:0x0224  */
    /* JADX WARN: Code duplicated, block: B:118:0x0230  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:96:0x0132  */
    /* JADX WARN: Code duplicated, block: B:99:0x0155  */
    public static final void d(final String str, final String str2, String str3, final boolean z, q qVar, boolean z2, final boolean z3, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        int i4;
        final String str4;
        q qVar2;
        int i5;
        boolean z4;
        int i6;
        boolean z5;
        androidx.compose.runtime.i0 i0Var;
        final q qVar3;
        final boolean z6;
        y1 y1VarW;
        androidx.compose.ui.n nVar;
        boolean z7;
        int i7;
        long jN;
        int i8;
        long jN2;
        TextColor textColor;
        q qVarC;
        Object objU;
        Function0 function0;
        boolean z8;
        long jK;
        String str5;
        int i9;
        androidx.compose.ui.unit.a.u(str, str2, str3);
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-42449870);
        if ((i2 & 6) == 0) {
            i4 = (i0Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            str4 = str3;
            i4 |= i0Var2.g(str4) ? 256 : 128;
        } else {
            str4 = str3;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var2.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i10 = i3 & 16;
        if (i10 == 0) {
            if ((i2 & 24576) == 0) {
                qVar2 = qVar;
                i4 |= i0Var2.g(qVar2) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 != 0) {
                if ((196608 & i2) == 0) {
                    z4 = z2;
                    if (i0Var2.h(z4)) {
                        i6 = 131072;
                    } else {
                        i6 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i4 |= i6;
                }
                if ((1572864 & i2) == 0) {
                    if (i0Var2.h(z3)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i4 |= i9;
                }
                if ((599187 & i4) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (i0Var2.Z(i4 & 1, z5)) {
                    nVar = androidx.compose.ui.n.b;
                    if (i10 != 0) {
                        qVar2 = nVar;
                    }
                    if (i5 != 0) {
                        z7 = false;
                    } else {
                        z7 = z4;
                    }
                    androidx.compose.foundation.shape.f fVarA = androidx.compose.foundation.shape.g.a(50);
                    if (z3) {
                        i7 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color_blck;
                    } else {
                        i7 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color;
                    }
                    jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i7);
                    if (z3) {
                        i8 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color_blck;
                    } else {
                        i8 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color;
                    }
                    jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i8);
                    if (!z7 && z3) {
                        textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
                    } else if (z3) {
                        textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
                    } else {
                        textColor = TextColor.COLOR_PRIMARY;
                    }
                    q qVarA = androidx.compose.ui.draw.n.a(qVar2, fVarA);
                    if (z7) {
                        qVarC = nVar;
                    } else {
                        qVarC = androidx.compose.foundation.p.c(nVar, com.moengage.pushbase.a.z(kotlin.collections.a0.j(new a0(jN), new a0(jN2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
                    }
                    q qVarN = androidx.compose.foundation.layout.k.n(qVarA.then(qVarC), 4.0f, 5.0f, 4.0f, 4.0f);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = in.swiggy.android.menu.common.components.compose.f.f55752a;
                        i0Var2.t0(objU);
                    }
                    z0 z0Var = (z0) objU;
                    int iHashCode = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var2, qVarN);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function0);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0Var, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                    if (z7 || !z3) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                    g(z, z3, z8, i0Var2, ((i4 >> 9) & 14) | ((i4 >> 15) & 112));
                    com.facebook.internal.x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var2, (i4 & 14) | 806903856, 0, 7592);
                    q qVarA2 = androidx.compose.ui.draw.n.a(nVar, androidx.compose.foundation.shape.g.a(50));
                    if (z7) {
                        i0Var2.j0(-1411623557);
                        jK = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.dls.g.chalkAlpha15);
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(-1411524233);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(false);
                        jK = wVar.K();
                        i0Var2.s(false);
                    }
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA2, jK, i0.b), i0Var2, 0);
                    if (z) {
                        str5 = str4;
                    } else {
                        str5 = str2;
                    }
                    com.facebook.internal.x.g(str5, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var2, 806903856, 0, 7592);
                    i0Var = i0Var2;
                    i0Var.s(true);
                    q qVar4 = qVar2;
                    z6 = z7;
                    qVar3 = qVar4;
                } else {
                    i0Var = i0Var2;
                    i0Var.c0();
                    qVar3 = qVar2;
                    z6 = z4;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.menu.common.components.compose.c
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            l.d(str, str2, str4, z, qVar3, z6, z3, (m) obj, j.t(i2 | 1), i3);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i4 |= 196608;
            z4 = z2;
            if ((1572864 & i2) == 0) {
                if (i0Var2.h(z3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            }
            if ((599187 & i4) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (i0Var2.Z(i4 & 1, z5)) {
                nVar = androidx.compose.ui.n.b;
                if (i10 != 0) {
                    qVar2 = nVar;
                }
                if (i5 != 0) {
                    z7 = false;
                } else {
                    z7 = z4;
                }
                androidx.compose.foundation.shape.f fVarA2 = androidx.compose.foundation.shape.g.a(50);
                if (z3) {
                    i7 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color_blck;
                } else {
                    i7 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color;
                }
                jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i7);
                if (z3) {
                    i8 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color_blck;
                } else {
                    i8 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color;
                }
                jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i8);
                if (!z7) {
                    if (z3) {
                        textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
                    } else {
                        textColor = TextColor.COLOR_PRIMARY;
                    }
                } else if (z3) {
                    textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
                } else {
                    textColor = TextColor.COLOR_PRIMARY;
                }
                q qVarA3 = androidx.compose.ui.draw.n.a(qVar2, fVarA2);
                if (z7) {
                    qVarC = nVar;
                } else {
                    qVarC = androidx.compose.foundation.p.c(nVar, com.moengage.pushbase.a.z(kotlin.collections.a0.j(new a0(jN), new a0(jN2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
                }
                q qVarN2 = androidx.compose.foundation.layout.k.n(qVarA3.then(qVarC), 4.0f, 5.0f, 4.0f, 4.0f);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = in.swiggy.android.menu.common.components.compose.f.f55752a;
                    i0Var2.t0(objU);
                }
                z0 z0Var2 = (z0) objU;
                int iHashCode2 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarN2);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0Var2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
                if (z7) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                g(z, z3, z8, i0Var2, ((i4 >> 9) & 14) | ((i4 >> 15) & 112));
                com.facebook.internal.x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var2, (i4 & 14) | 806903856, 0, 7592);
                q qVarA4 = androidx.compose.ui.draw.n.a(nVar, androidx.compose.foundation.shape.g.a(50));
                if (z7) {
                    i0Var2.j0(-1411623557);
                    jK = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.dls.g.chalkAlpha15);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(-1411524233);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    jK = wVar2.K();
                    i0Var2.s(false);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA4, jK, i0.b), i0Var2, 0);
                if (z) {
                    str5 = str4;
                } else {
                    str5 = str2;
                }
                com.facebook.internal.x.g(str5, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var2, 806903856, 0, 7592);
                i0Var = i0Var2;
                i0Var.s(true);
                q qVar5 = qVar2;
                z6 = z7;
                qVar3 = qVar5;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar3 = qVar2;
                z6 = z4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.menu.common.components.compose.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        l.d(str, str2, str4, z, qVar3, z6, z3, (m) obj, j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 24576;
        qVar2 = qVar;
        i5 = i3 & 32;
        if (i5 != 0) {
            if ((196608 & i2) == 0) {
                z4 = z2;
                if (i0Var2.h(z4)) {
                    i6 = 131072;
                } else {
                    i6 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i4 |= i6;
            }
            if ((1572864 & i2) == 0) {
                if (i0Var2.h(z3)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            }
            if ((599187 & i4) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (i0Var2.Z(i4 & 1, z5)) {
                nVar = androidx.compose.ui.n.b;
                if (i10 != 0) {
                    qVar2 = nVar;
                }
                if (i5 != 0) {
                    z7 = false;
                } else {
                    z7 = z4;
                }
                androidx.compose.foundation.shape.f fVarA3 = androidx.compose.foundation.shape.g.a(50);
                if (z3) {
                    i7 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color_blck;
                } else {
                    i7 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color;
                }
                jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i7);
                if (z3) {
                    i8 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color_blck;
                } else {
                    i8 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color;
                }
                jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i8);
                if (!z7) {
                    if (z3) {
                        textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
                    } else {
                        textColor = TextColor.COLOR_PRIMARY;
                    }
                } else if (z3) {
                    textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
                } else {
                    textColor = TextColor.COLOR_PRIMARY;
                }
                q qVarA5 = androidx.compose.ui.draw.n.a(qVar2, fVarA3);
                if (z7) {
                    qVarC = nVar;
                } else {
                    qVarC = androidx.compose.foundation.p.c(nVar, com.moengage.pushbase.a.z(kotlin.collections.a0.j(new a0(jN), new a0(jN2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
                }
                q qVarN3 = androidx.compose.foundation.layout.k.n(qVarA5.then(qVarC), 4.0f, 5.0f, 4.0f, 4.0f);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = in.swiggy.android.menu.common.components.compose.f.f55752a;
                    i0Var2.t0(objU);
                }
                z0 z0Var3 = (z0) objU;
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarN3);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function0);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0Var3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var2, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var2, qVarD3, androidx.compose.ui.node.f.f7794d);
                if (z7) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                g(z, z3, z8, i0Var2, ((i4 >> 9) & 14) | ((i4 >> 15) & 112));
                com.facebook.internal.x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var2, (i4 & 14) | 806903856, 0, 7592);
                q qVarA6 = androidx.compose.ui.draw.n.a(nVar, androidx.compose.foundation.shape.g.a(50));
                if (z7) {
                    i0Var2.j0(-1411623557);
                    jK = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.dls.g.chalkAlpha15);
                    i0Var2.s(false);
                } else {
                    i0Var2.j0(-1411524233);
                    i0Var2.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var2.s(false);
                    jK = wVar3.K();
                    i0Var2.s(false);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA6, jK, i0.b), i0Var2, 0);
                if (z) {
                    str5 = str4;
                } else {
                    str5 = str2;
                }
                com.facebook.internal.x.g(str5, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var2, 806903856, 0, 7592);
                i0Var = i0Var2;
                i0Var.s(true);
                q qVar6 = qVar2;
                z6 = z7;
                qVar3 = qVar6;
            } else {
                i0Var = i0Var2;
                i0Var.c0();
                qVar3 = qVar2;
                z6 = z4;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.menu.common.components.compose.c
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        l.d(str, str2, str4, z, qVar3, z6, z3, (m) obj, j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 196608;
        z4 = z2;
        if ((1572864 & i2) == 0) {
            if (i0Var2.h(z3)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i4 |= i9;
        }
        if ((599187 & i4) != 599186) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (i0Var2.Z(i4 & 1, z5)) {
            nVar = androidx.compose.ui.n.b;
            if (i10 != 0) {
                qVar2 = nVar;
            }
            if (i5 != 0) {
                z7 = false;
            } else {
                z7 = z4;
            }
            androidx.compose.foundation.shape.f fVarA4 = androidx.compose.foundation.shape.g.a(50);
            if (z3) {
                i7 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color_blck;
            } else {
                i7 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_start_color;
            }
            jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i7);
            if (z3) {
                i8 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color_blck;
            } else {
                i8 = in.swiggy.dls.componentkit.d.dls_ck_offer_value_bg_gradient_end_color;
            }
            jN2 = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, i8);
            if (!z7) {
                if (z3) {
                    textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
                } else {
                    textColor = TextColor.COLOR_PRIMARY;
                }
            } else if (z3) {
                textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
            } else {
                textColor = TextColor.COLOR_PRIMARY;
            }
            q qVarA7 = androidx.compose.ui.draw.n.a(qVar2, fVarA4);
            if (z7) {
                qVarC = nVar;
            } else {
                qVarC = androidx.compose.foundation.p.c(nVar, com.moengage.pushbase.a.z(kotlin.collections.a0.j(new a0(jN), new a0(jN2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6);
            }
            q qVarN4 = androidx.compose.foundation.layout.k.n(qVarA7.then(qVarC), 4.0f, 5.0f, 4.0f, 4.0f);
            objU = i0Var2.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = in.swiggy.android.menu.common.components.compose.f.f55752a;
                i0Var2.t0(objU);
            }
            z0 z0Var4 = (z0) objU;
            int iHashCode4 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarN4);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0Var4, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD4, androidx.compose.ui.node.f.f7794d);
            if (z7) {
                z8 = false;
            } else {
                z8 = false;
            }
            g(z, z3, z8, i0Var2, ((i4 >> 9) & 14) | ((i4 >> 15) & 112));
            com.facebook.internal.x.g(str, TextStyleV2.OVERLINE_NEUTRAL_BOLD, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var2, (i4 & 14) | 806903856, 0, 7592);
            q qVarA8 = androidx.compose.ui.draw.n.a(nVar, androidx.compose.foundation.shape.g.a(50));
            if (z7) {
                i0Var2.j0(-1411623557);
                jK = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var2, in.swiggy.android.dls.g.chalkAlpha15);
                i0Var2.s(false);
            } else {
                i0Var2.j0(-1411524233);
                i0Var2.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var2.s(false);
                jK = wVar4.K();
                i0Var2.s(false);
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA8, jK, i0.b), i0Var2, 0);
            if (z) {
                str5 = str4;
            } else {
                str5 = str2;
            }
            com.facebook.internal.x.g(str5, TextStyleV2.CAPTION_NEUTRAL_BOLD, textColor, null, 1, null, 1, false, null, false, null, null, null, i0Var2, 806903856, 0, 7592);
            i0Var = i0Var2;
            i0Var.s(true);
            q qVar7 = qVar2;
            z6 = z7;
            qVar3 = qVar7;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar3 = qVar2;
            z6 = z4;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.menu.common.components.compose.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    l.d(str, str2, str4, z, qVar3, z6, z3, (m) obj, j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void d0(PostableMenuRequest postableMenuRequest, HashMap map) {
        postableMenuRequest.getClass();
        if (map == null || !(!map.isEmpty())) {
            map = null;
        }
        postableMenuRequest.R(map);
    }

    public static final void e(q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1148188154);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            q qVarG = n2.g(androidx.compose.foundation.p.d(n2.e(qVar, 1.0f), in.swiggy.dls.componentkit.orderitemcard.ui.a.f81408j, i0.b), 8.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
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
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.e0(qVar, i2, 23);
        }
    }

    public static final void e0(PostableMenuRequest postableMenuRequest, HashMap map) {
        postableMenuRequest.getClass();
        if (map == null || !(!map.isEmpty())) {
            map = null;
        }
        postableMenuRequest.Y(map);
    }

    public static final void f(in.swiggy.android.widget.p003super.savings.compose.b bVar, q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        boolean z2;
        bVar.getClass();
        String str = bVar.f78770f;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-203784161);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(bVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(qVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str2 = bVar.f78768d;
            String str3 = bVar.f78772h;
            String str4 = bVar.f78773i;
            String str5 = bVar.f78774j;
            String str6 = bVar.f78771g;
            boolean zG = i0Var.g(str);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = com.google.android.gms.internal.ads.a.c(Z(str), i0Var);
            }
            long j2 = ((a0) objU).f7017a;
            boolean zG2 = i0Var.g(str6);
            Object objU2 = i0Var.U();
            long j3 = ((a0) ((zG2 || objU2 == w0Var) ? com.google.android.gms.internal.ads.a.c(Z(str6), i0Var) : objU2)).f7017a;
            boolean zG3 = i0Var.g(str5);
            Object objU3 = i0Var.U();
            if (zG3 || objU3 == w0Var) {
                objU3 = com.google.android.gms.internal.ads.a.c(Z(str5), i0Var);
            }
            long j4 = ((a0) objU3).f7017a;
            boolean zG4 = i0Var.g(str4);
            Object objU4 = i0Var.U();
            long j5 = ((a0) ((zG4 || objU4 == w0Var) ? com.google.android.gms.internal.ads.a.c(Z(str4), i0Var) : objU4)).f7017a;
            q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.e(n2.e(androidx.compose.foundation.layout.k.n(qVar, 16.0f, 24.0f, 16.0f, 16.0f), 1.0f), 10.0f, androidx.compose.foundation.shape.g.b(8.0f), false, 0L, 0L, 28), j2, androidx.compose.foundation.shape.g.b(8.0f));
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n1.e(n2.e(nVar, 1.0f), IntrinsicSize.Min);
            i2 i2VarA = g2.a((StringsKt.K(str3, "LEFT", false) || StringsKt.K(str3, "START", false)) ? androidx.compose.foundation.layout.k.f3586a : androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            int i4 = dVar.i(new s0(j3, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
            try {
                int i5 = androidx.compose.ui.text.h.f8468e;
                dVar.b(androidx.compose.ui.text.s.b(bVar.f78769e, null, null));
                dVar.f(i4);
                androidx.compose.ui.text.h hVarJ = dVar.j();
                TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                com.facebook.internal.x.d(a1.h(1.0f, androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 1, androidx.compose.foundation.layout.k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10)), true), hVarJ, textStyleV2, textColor, 1, null, 2, false, null, null, false, i0Var, 1600896, 1952);
                if (str2.length() > 0) {
                    i0Var.j0(465529670);
                    q qVarM = androidx.compose.foundation.layout.k.m(10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.d(n2.c(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, 3.0f, 3.0f, 1), 1.0f), j4, androidx.compose.foundation.shape.g.b(4.0f)));
                    z = false;
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode3 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                    q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarM);
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
                    androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
                    androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
                    androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
                    androidx.compose.ui.text.d dVar2 = new androidx.compose.ui.text.d();
                    int i6 = dVar2.i(new s0(j5, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                    try {
                        dVar2.c(str2);
                        dVar2.f(i6);
                        com.facebook.internal.x.d(null, dVar2.j(), TextStyleV2.BODY3_NEUTRAL_BOLD, textColor, 1, null, 0, false, null, null, false, i0Var, 28032, 2017);
                        z2 = true;
                        i0Var.s(true);
                    } catch (Throwable th) {
                        dVar2.f(i6);
                        throw th;
                    }
                } else {
                    z = false;
                    z2 = true;
                    i0Var.j0(461697977);
                }
                i0Var.s(z);
                i0Var.s(z2);
                i0Var.s(z2);
            } catch (Throwable th2) {
                dVar.f(i4);
                throw th2;
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(bVar, qVar, i2, 19);
        }
    }

    public static androidx.concurrent.futures.m f0(ArrayList arrayList, androidx.camera.core.impl.utils.executor.k kVar, androidx.camera.core.impl.utils.executor.d dVar) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(androidx.camera.core.impl.utils.futures.k.d(((h0) it.next()).c()));
        }
        return in.swiggy.android.network.interceptors.v.p(new androidx.camera.core.impl.i0(0, in.swiggy.android.network.interceptors.v.p(new androidx.camera.core.impl.utils.futures.h(5000L, new androidx.camera.core.impl.utils.futures.n(new ArrayList(arrayList2), false, in.swiggy.android.dodineoutwidgets.di.a.m()), dVar, 1)), kVar, arrayList));
    }

    public static final void g(final boolean z, final boolean z2, final boolean z3, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        y1 y1VarW;
        Function2 function2;
        long jD;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1468602565);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.h(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.h(z3) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (z) {
                x0.t(i0Var, -1692697321, nVar, 2.0f, i0Var);
                i0Var.s(false);
                y1VarW = i0Var.w();
                if (y1VarW == null) {
                    return;
                }
                final int i4 = 0;
                function2 = new Function2() { // from class: in.swiggy.android.menu.common.components.compose.d
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        int i5 = i4;
                        m mVar2 = (m) obj;
                        ((Integer) obj2).intValue();
                        switch (i5) {
                            case 0:
                                l.g(z, z2, z3, mVar2, j.t(i2 | 1));
                                break;
                            default:
                                l.g(z, z2, z3, mVar2, j.t(i2 | 1));
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                i0Var.j0(-1698910403);
                i0Var.s(false);
                q qVarG = n2.g(n2.s(nVar, 12.0f), 14.0f);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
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
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_ic_lock_primary, i0Var, 0);
                if (z3) {
                    i0Var.j0(1595857285);
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jD = wVar.g0();
                    i0Var.s(false);
                } else if (z2) {
                    i0Var.j0(1595860372);
                    jD = androidx.compose.ui.text.android.k.e(TextColor.COLOR_SECONDARY_ONE_BLCK, i0Var);
                    i0Var.s(false);
                } else {
                    i0Var.j0(1595862194);
                    i0Var.j0(468356887);
                    jD = com.airbnb.lottie.compose.a.D(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), false);
                }
                androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.foundation.layout.k.o(n2.g(n2.s(androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6883f), 11.0f), 14.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 7), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(jD, 5), i0Var, 56, 56);
                i0Var.s(true);
            }
            y1VarW.f6839d = function2;
        }
        i0Var.c0();
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final int i5 = 1;
            function2 = new Function2() { // from class: in.swiggy.android.menu.common.components.compose.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = i5;
                    m mVar2 = (m) obj;
                    ((Integer) obj2).intValue();
                    switch (i6) {
                        case 0:
                            l.g(z, z2, z3, mVar2, j.t(i2 | 1));
                            break;
                        default:
                            l.g(z, z2, z3, mVar2, j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            y1VarW.f6839d = function2;
        }
    }

    public static final void g0(List list, List list2) {
        if (list2 == null) {
            if (list.size() >= 2) {
                return;
            }
            com.google.gson.internal.c.t("colors must have length of at least 2 if colorStops is omitted.");
        } else {
            if (list.size() == list2.size()) {
                return;
            }
            com.google.gson.internal.c.t("colors and colorStops arguments must have equal length.");
        }
    }

    public static final void h(LinkedHashMap linkedHashMap, InstamartProduct instamartProduct) {
        Variation variation;
        if (!n0.A(instamartProduct)) {
            Iterator<T> it = instamartProduct.getVariations().iterator();
            do {
                if (!it.hasNext()) {
                    variation = instamartProduct.getVariations().get(0);
                    break;
                }
                variation = (Variation) it.next();
            } while (!variation.isListingVariant());
        } else {
            variation = null;
        }
        if (variation == null) {
            return;
        }
        InstamartProductRating instamartProductRating = variation.getInstamartProductRating();
        linkedHashMap.put("itemRating", String.valueOf(instamartProductRating != null ? instamartProductRating.getItemRating() : null));
        InstamartProductRating instamartProductRating2 = variation.getInstamartProductRating();
        linkedHashMap.put("itemRatingCount", String.valueOf(instamartProductRating2 != null ? instamartProductRating2.getItemRatingCount() : null));
    }

    public static final PostableMenuRequest i(PostableMenuRequest postableMenuRequest) {
        postableMenuRequest.getClass();
        return new PostableMenuRequest(postableMenuRequest.getSlug(), postableMenuRequest.getPassCode(), postableMenuRequest.getTakeaway(), postableMenuRequest.getSld(), postableMenuRequest.getSource(), postableMenuRequest.getSourceRequestId(), postableMenuRequest.getSourceSessionId(), postableMenuRequest.getQuery(), postableMenuRequest.getMetaData(), postableMenuRequest.getSubmitAction(), postableMenuRequest.getSuggestType(), postableMenuRequest.getAppContext(), postableMenuRequest.getSubSource(), postableMenuRequest.getSuggestionTitle(), postableMenuRequest.getOfferIds(), postableMenuRequest.getCollectionId(), postableMenuRequest.getItemId(), postableMenuRequest.getRequestContexts(), postableMenuRequest.getQrEnabled(), postableMenuRequest.getFlowContext(), postableMenuRequest.getSecondaryFacets(), postableMenuRequest.getSearchMetaMap(), postableMenuRequest.getDisableNearestOutletSelector(), postableMenuRequest.getPreSelectedTabs(), postableMenuRequest.getSearchGuidedFilters());
    }

    public static final int j(List list) {
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int i3 = kotlin.collections.a0.i(list);
        for (int i4 = 1; i4 < i3; i4++) {
            if (a0.e(((a0) list.get(i4)).f7017a) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                i2++;
            }
        }
        return i2;
    }

    public static final kotlin.reflect.c m(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (serialDescriptor instanceof kotlinx.serialization.descriptors.b) {
            return ((kotlinx.serialization.descriptors.b) serialDescriptor).b;
        }
        if (serialDescriptor instanceof t1) {
            return m(((t1) serialDescriptor).f88574a);
        }
        return null;
    }

    public static final SerialDescriptor n(com.google.android.gms.common.api.internal.e0 e0Var, SerialDescriptor serialDescriptor) {
        KSerializer kSerializerB;
        e0Var.getClass();
        serialDescriptor.getClass();
        kotlin.reflect.c cVarM = m(serialDescriptor);
        if (cVarM == null || (kSerializerB = e0Var.b(cVarM, EmptyList.f87280a)) == null) {
            return null;
        }
        return kSerializerB.getDescriptor();
    }

    public static long o() {
        Instant instantA = kotlin.time.l.f87583a.a();
        int i2 = instantA.b;
        long j2 = instantA.f87571a;
        long j3 = 1000;
        if (j2 >= 0) {
            if (j2 != 1) {
                if (j2 != 0) {
                    long j4 = j2 * 1000;
                    if (j4 / 1000 != j2) {
                        return Long.MAX_VALUE;
                    }
                    j3 = j4;
                } else {
                    j3 = 0;
                }
            }
            long j5 = i2 / 1000000;
            long j6 = j3 + j5;
            if ((j3 ^ j6) >= 0 || (j5 ^ j3) < 0) {
                return j6;
            }
            return Long.MAX_VALUE;
        }
        long j7 = j2 + 1;
        if (j7 != 1) {
            if (j7 != 0) {
                long j8 = j7 * 1000;
                if (j8 / 1000 != j7) {
                    return Long.MIN_VALUE;
                }
                j3 = j8;
            } else {
                j3 = 0;
            }
        }
        long j9 = (i2 / 1000000) + HarvestErrorCodes.NSURLErrorBadURL;
        long j10 = j3 + j9;
        if ((j3 ^ j10) >= 0 || (j9 ^ j3) < 0) {
            return j10;
        }
        return Long.MIN_VALUE;
    }

    public static r p(Context context, String str) {
        return new r(context, 0, str);
    }

    public static boolean q() {
        return f22821a;
    }

    public static File r(Context context) {
        context.getClass();
        File noBackupFilesDir = context.getNoBackupFilesDir();
        noBackupFilesDir.getClass();
        return noBackupFilesDir;
    }

    public static final in.swiggy.dls.im.componentkit.items.productRating.b s(Variation variation, boolean z) {
        InstamartProductRating instamartProductRating;
        Float fG;
        String strD = null;
        if (variation == null || (instamartProductRating = variation.getInstamartProductRating()) == null) {
            return null;
        }
        String itemRating = instamartProductRating.getItemRating();
        float fFloatValue = (itemRating == null || (fG = kotlin.text.w.g(itemRating)) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : fG.floatValue();
        String itemRatingCount = instamartProductRating.getItemRatingCount();
        if (itemRatingCount != null && itemRatingCount.length() > 0) {
            strD = defpackage.w.D("(", instamartProductRating.getItemRatingCount(), ")");
        }
        return new in.swiggy.dls.im.componentkit.items.productRating.b(fFloatValue, strD, in.swiggy.android.dlsutils.e.c(instamartProductRating.getBackgroundColor(), "color_positive"), in.swiggy.android.dlsutils.e.c(instamartProductRating.getItemRatingColor(), "text_color_high_emphasis"), TextColor.TEXT_COLOR_LOW_EMPHASIS, new in.swiggy.dls.im.componentkit.items.productRating.a(kotlin.collections.a0.j(String.valueOf(instamartProductRating.getBackgroundColor()), "-1"), GradientDrawable.Orientation.LEFT_RIGHT), Integer.valueOf(in.swiggy.dls.im.componentkit.c.im_ck_stars), z ? TextStyleV2.OVERLINE_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BOLD, z ? TextStyleV2.OVERLINE_NEUTRAL_MEDIUM : TextStyleV2.CAPTION_NEUTRAL_MEDIUM, Integer.valueOf(z ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp), Integer.valueOf(z ? in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp : in.swiggy.dls.im.componentkit.b.im_ck_dimen_10dp), 12290);
    }

    public static int t(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return androidx.compose.foundation.text.contextmenu.internal.z.t(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon resource", e2);
            return 0;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon resource", e3);
            return 0;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        }
    }

    public static String u(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return androidx.compose.foundation.text.contextmenu.internal.z.u(obj);
        }
        try {
            return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon package", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon package", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon package", e4);
            return null;
        }
    }

    public static int v(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return androidx.compose.foundation.text.contextmenu.internal.z.w(obj);
        }
        try {
            return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e2);
            return -1;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e3);
            return -1;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon type " + obj, e4);
            return -1;
        }
    }

    public static Uri w(Object obj) {
        if (Build.VERSION.SDK_INT >= 28) {
            return androidx.compose.foundation.text.contextmenu.internal.z.x(obj);
        }
        try {
            return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
        } catch (IllegalAccessException e2) {
            Log.e("IconCompat", "Unable to get icon uri", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Log.e("IconCompat", "Unable to get icon uri", e3);
            return null;
        } catch (InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon uri", e4);
            return null;
        }
    }

    public static final HashMap x() {
        return p0.e(new Pair(in.swiggy.android.imCart.customisation.viewModel.e.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imCart.n0.instamart_variant_selection_item)), new Pair(in.swiggy.android.imCart.customisation.viewModel.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imCart.n0.instamart_variant_selection_item_v2)), new Pair(in.swiggy.android.imCart.customisation.viewModel.h.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.imCart.n0.instamart_variant_prebook_info_item)));
    }

    public static final void y(in.swiggy.android.feature.home.c cVar, in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar, int i2, int i3, BusinessLine businessLine, boolean z) {
        String strW;
        cVar.getClass();
        businessLine.getClass();
        in.swiggy.android.overlay.handler.b bVar = cVar.f49032h;
        if (!bVar.e()) {
            MutableLiveData mutableLiveData = cVar.f49030f;
            if (mutableLiveData != null) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.d(fVar, businessLine, z)));
                return;
            }
            return;
        }
        OverlayType overlayType = OverlayType.DYNAMIC_WIDGET_OVERLAY;
        List listC = kotlin.collections.z.c(Integer.valueOf(i2));
        if (fVar == null || (strW = fVar.getUrl()) == null) {
            strW = "";
        }
        bVar.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(i3, listC, overlayType, (Function0) new qa(cVar, fVar, businessLine, z, 1), (Function0) new in.swiggy.android.discovery.pageviewmodels.s(cVar, 0), false, strW, 160)), false);
    }

    public static final boolean z(IFeatureFlags iFeatureFlags) {
        String value;
        iFeatureFlags.getClass();
        String value2 = iFeatureFlags.getValue("instamart_ai_search_enabled");
        return (value2 != null && com.facebook.appevents.j.O(value2, false)) || ((value = iFeatureFlags.getValue("android_instamart_ai_search_enabled_wp")) != null && com.facebook.appevents.j.O(value, com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)));
    }

    public Metadata k(com.google.android.exoplayer2.metadata.c cVar) {
        ByteBuffer byteBuffer = cVar.f17156d;
        byteBuffer.getClass();
        com.google.android.exoplayer2.util.c.e(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        if (cVar.c(Integer.MIN_VALUE)) {
            return null;
        }
        return l(cVar, byteBuffer);
    }

    public abstract Metadata l(com.google.android.exoplayer2.metadata.c cVar, ByteBuffer byteBuffer);
}
