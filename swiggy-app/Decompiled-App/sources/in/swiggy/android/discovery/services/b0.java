package in.swiggy.android.discovery.services;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.e3;
import androidx.appcompat.widget.g3;
import androidx.compose.animation.core.h0;
import androidx.compose.animation.core.u1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.text.selection.q0;
import androidx.compose.material.q1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.v1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.f0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.newrelic.agent.android.util.Streams;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.wibmo.threeds2.sdk.cfg.ConfigParameters;
import com.wibmo.threeds2.sdk.error.InvalidInputException;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.dagger.t8;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.swiggylocation.location.GeoDistanceUnit;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.CustomIntentBottomSheetFragment;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieRepeatMode;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieStyle;
import in.swiggy.android.widget.compose.kit.ImageBucket;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.k2;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Headers;
import org.json.JSONObject;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static androidx.camera.camera2.interop.c f42382a;
    public static com.wibmo.threeds2.sdk.impl.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Activity f42383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f42384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f42385e;

    public static final LatLngBounds A(LatLng... latLngArr) {
        com.google.android.gms.maps.model.d dVar = new com.google.android.gms.maps.model.d();
        for (LatLng latLng : latLngArr) {
            dVar.b(latLng);
        }
        LatLng latLngA = dVar.a().a();
        LatLng latLngR = R(latLngA, 60.0d, 60.0d);
        dVar.b(R(latLngA, -60.0d, -60.0d));
        dVar.b(latLngR);
        return dVar.a();
    }

    public static String B(int i2, int i3, String str) {
        if (i2 < 0) {
            return k.a.q("%s (%s) must not be negative", str, Integer.valueOf(i2));
        }
        if (i3 >= 0) {
            return k.a.q("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i2), Integer.valueOf(i3));
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i3, "negative size: "));
        return null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final androidx.compose.foundation.shape.f C(boolean z, androidx.compose.runtime.m mVar) {
        float fJ;
        i0 i0Var = (i0) mVar;
        i0Var.j0(-933978978);
        j0 j0Var = (j0) i0Var.k(k0.f44780a);
        in.swiggy.android.dls.compose.minorActionButton.b bVar = in.swiggy.android.dls.compose.minorActionButton.b.f44446a;
        if (bVar.equals(bVar)) {
            i0Var.j0(94375235);
            fJ = kotlin.jvm.internal.m.j(i0Var, j0Var.f44774d);
            i0Var.s(false);
        } else if (bVar.equals(in.swiggy.android.dls.compose.minorActionButton.c.f44447a)) {
            i0Var.j0(94377572);
            fJ = kotlin.jvm.internal.m.j(i0Var, j0Var.f44773c);
            i0Var.s(false);
        } else {
            if (!bVar.equals(in.swiggy.android.dls.compose.minorActionButton.d.f44448a)) {
                throw defpackage.w.y(94373652, i0Var, false);
            }
            i0Var.j0(94379972);
            fJ = kotlin.jvm.internal.m.j(i0Var, j0Var.f44773c);
            i0Var.s(false);
        }
        if (z) {
            fJ -= 0.8f;
        }
        androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(fJ);
        i0Var.s(false);
        return fVarB;
    }

    public static final float D(LatLng latLng, LatLng latLng2) {
        latLng.getClass();
        return latLng2 == null ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f0(latLng).distanceTo(f0(latLng2));
    }

    public static String E(String str) {
        str.getClass();
        Uri uri = Uri.parse(str);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        for (String str2 : queryParameterNames) {
            builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
        }
        String string = builderClearQuery.toString();
        string.getClass();
        return string;
    }

    public static String F(Exception exc) {
        return defpackage.w.k("throwable: msg=", exc.getMessage());
    }

    public static final Object G(Object obj) {
        kotlin.k kVar = Result.b;
        boolean z = obj instanceof Result.Failure;
        if (!z) {
            kotlin.l.b(obj);
            return ((Result) obj).f87264a;
        }
        if (!z) {
            androidx.work.impl.model.p.j();
            return null;
        }
        Throwable thA = Result.a(obj);
        thA.getClass();
        return new Result.Failure(thA);
    }

    public static String H(DynamicWidgetConfig dynamicWidgetConfig) {
        dynamicWidgetConfig.getClass();
        m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerId");
        a1 a1Var = m1Var instanceof a1 ? (a1) m1Var : null;
        String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var != null ? a1Var.f25993d : null);
        return strM == null ? "" : strM;
    }

    public static final LatLng I(LatLng latLng, LatLng latLng2, double d2) {
        latLng.getClass();
        latLng2.getClass();
        com.google.android.gms.maps.model.d dVar = new com.google.android.gms.maps.model.d();
        dVar.b(latLng);
        dVar.b(latLng2);
        LatLng latLngA = dVar.a().a();
        float fTan = (float) ((Math.tan(d2 * 0.017453292519943295d) * ((double) D(latLng, latLng2))) / 2.0d);
        in.swiggy.android.swiggylocation.location.c cVar = new in.swiggy.android.swiggylocation.location.c(latLngA.f21233a, latLngA.b, false);
        float fT = t(latLng, latLng2);
        float fT2 = t(latLng2, latLng);
        double d3 = fTan;
        GeoDistanceUnit geoDistanceUnit = GeoDistanceUnit.METERS;
        in.swiggy.android.swiggylocation.location.c cVarA = cVar.a(d3, fT + 90.0f, geoDistanceUnit);
        LatLng latLng3 = new LatLng(cVarA.f64769c, cVarA.f64770d);
        in.swiggy.android.swiggylocation.location.c cVarA2 = cVar.a(d3, fT2 + 90.0f, geoDistanceUnit);
        return fT <= 180.0f ? new LatLng(cVarA2.f64769c, cVarA2.f64770d) : latLng3;
    }

    public static List J(SharedPreferences sharedPreferences, Uri uri, FragmentActivity fragmentActivity, String str, String str2) {
        uri.getClass();
        sharedPreferences.getClass();
        AppCompatActivity appCompatActivity = fragmentActivity instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivity : null;
        if (appCompatActivity == null) {
            return null;
        }
        Application application = appCompatActivity.getApplication();
        return kotlin.collections.a0.j(new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.j(appCompatActivity, uri), new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.g(appCompatActivity, uri, (application instanceof CommonAppApplication ? (CommonAppApplication) application : null) != null ? "1487664751476151" : ""), new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.p(appCompatActivity, uri, str), new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.n(appCompatActivity, sharedPreferences, uri, str), new in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.l(appCompatActivity, uri, str, str2));
    }

    public static LottieStyle K(Uri uri) {
        LottieRepeatMode lottieRepeatMode;
        String queryParameter = uri.getQueryParameter("lottie_style");
        if (queryParameter == null || queryParameter.length() == 0) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(queryParameter);
        int i2 = jSONObject.has("repeat_mode") ? jSONObject.getInt("repeat_mode") : 1;
        if (i2 == 1) {
            lottieRepeatMode = LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID;
        } else if (i2 != 2) {
            lottieRepeatMode = i2 != 3 ? LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : LottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
        } else {
            lottieRepeatMode = LottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
        }
        return new LottieStyle(Integer.valueOf(jSONObject.has("repeat_count") ? jSONObject.getInt("repeat_count") : -1), lottieRepeatMode);
    }

    public static boolean L(String str) {
        return str != null && kotlin.text.x.x(str, "https://www.swiggy.com/restaurants", false) && StringsKt.K(str, "/dineout", false);
    }

    public static boolean M(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static final boolean N(LatLng latLng, LatLng latLng2) {
        latLng.getClass();
        if (latLng2 != null) {
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(latLng.f21233a);
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            double dDoubleValue = bigDecimalValueOf.setScale(8, roundingMode).doubleValue();
            double dDoubleValue2 = BigDecimal.valueOf(latLng2.f21233a).setScale(8, roundingMode).doubleValue();
            double dDoubleValue3 = BigDecimal.valueOf(latLng.b).setScale(8, roundingMode).doubleValue();
            double dDoubleValue4 = BigDecimal.valueOf(latLng2.b).setScale(8, roundingMode).doubleValue();
            if (Double.compare(dDoubleValue, dDoubleValue2) == 0 && Double.compare(dDoubleValue3, dDoubleValue4) == 0) {
                return true;
            }
        }
        return false;
    }

    public static final boolean O(androidx.collection.a0 a0Var) {
        return a0Var.b != 0;
    }

    public static final boolean P(Location location) {
        return (location.getLatitude() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || location.getLongitude() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? false : true;
    }

    public static void Q(Uri uri, FragmentActivity fragmentActivity, String str, String str2) {
        uri.getClass();
        AppCompatActivity appCompatActivity = fragmentActivity instanceof AppCompatActivity ? (AppCompatActivity) fragmentActivity : null;
        if (appCompatActivity == null) {
            return;
        }
        Application application = appCompatActivity.getApplication();
        String str3 = (application instanceof CommonAppApplication ? (CommonAppApplication) application : null) != null ? "1487664751476151" : "";
        Fragment fragmentFindFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag("CustomIntentBottomSheetFragment");
        CustomIntentBottomSheetFragment customIntentBottomSheetFragment = fragmentFindFragmentByTag instanceof CustomIntentBottomSheetFragment ? (CustomIntentBottomSheetFragment) fragmentFindFragmentByTag : null;
        if (customIntentBottomSheetFragment != null) {
            customIntentBottomSheetFragment.dismissAllowingStateLoss();
        }
        CustomIntentBottomSheetFragment.Companion.getClass();
        CustomIntentBottomSheetFragment customIntentBottomSheetFragmentA = in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.b.a(uri, str, str2, str3);
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        in.swiggy.android.dodineoutwidgets.di.a.M(customIntentBottomSheetFragmentA, supportFragmentManager, "CustomIntentBottomSheetFragment", true);
    }

    public static final LatLng R(LatLng latLng, double d2, double d3) {
        double d4 = latLng.f21233a;
        return new LatLng(d4 + Math.toDegrees(d2 / 6366198.0d), latLng.b + Math.toDegrees(d3 / (Math.cos(Math.toRadians(d4)) * 6366198.0d)));
    }

    public static final int S(androidx.collection.a0 a0Var) {
        if (a0Var.b != 0) {
            return a0Var.f2098a[0];
        }
        com.google.gson.internal.c.u("IntList is empty.");
        return 0;
    }

    public static void T(HashMap map, FragmentActivity fragmentActivity, SharedPreferences sharedPreferences) {
        String name;
        Object obj;
        sharedPreferences.getClass();
        if (map != null) {
            try {
                obj = map.get("shareMessage");
            } catch (Exception e2) {
                if (b0.class.isAnonymousClass()) {
                    name = b0.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = b0.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
                return;
            }
        } else {
            obj = null;
        }
        String str = obj instanceof String ? (String) obj : null;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        Object obj2 = map != null ? map.get("shareTitle") : null;
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        if (str3 == null) {
            str3 = "";
        }
        Object obj3 = map != null ? map.get("sharePageType") : null;
        String str4 = obj3 instanceof String ? (String) obj3 : null;
        if (str4 == null) {
            str4 = "";
        }
        if (fragmentActivity != null) {
            Object obj4 = map != null ? map.get("shareImageUrl") : null;
            String str5 = obj4 instanceof String ? (String) obj4 : null;
            if (str5 == null) {
                str5 = "";
            }
            if (in.swiggy.android.commons.utils.p.f(str5) == null) {
                c0(fragmentActivity, str, str3);
                return;
            }
            Object obj5 = map != null ? map.get("shareCacheImagePath") : null;
            String str6 = obj5 instanceof String ? (String) obj5 : null;
            if (str6 != null) {
                str2 = str6;
            }
            String strF = in.swiggy.android.commons.utils.p.f(str2);
            if (strF == null) {
                c0(fragmentActivity, str, str3);
                return;
            }
            File filesDir = fragmentActivity.getFilesDir();
            Regex regex = in.swiggy.android.commons.utils.c0.f31945a;
            filesDir.getClass();
            in.swiggy.android.commons.utils.c0.a(filesDir, strF);
            Uri uriForFile = FileProvider.getUriForFile(fragmentActivity, fragmentActivity.getApplication().getPackageName() + ".dataprovider", in.swiggy.android.commons.utils.c0.d(filesDir));
            uriForFile.getClass();
            if (!str4.equals(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.HANDPICKED_XP_KEY) && !str4.equals(in.swiggy.android.tejas.oldapi.models.c.ITEM_LINK_OFFER)) {
                a0(sharedPreferences, uriForFile, fragmentActivity, str, str3);
                return;
            }
            b0(uriForFile, fragmentActivity, str, str3);
        }
    }

    public static void U(Intent intent, in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        if (intent == null || !intent.hasExtra("addressJson")) {
            return;
        }
        Object objA = kotlin.jvm.internal.m.t().a(intent.getStringExtra("addressJson"), Address.class);
        objA.getClass();
        Address address = (Address) objA;
        String id = address.getId();
        if (id != null) {
            ((in.swiggy.koordinates.compass.impl.c) bVar).g(new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude()), id);
        }
    }

    public static final Integer V(int i2) {
        if (i2 <= 0) {
            return null;
        }
        return Integer.valueOf(kotlin.math.c.b(i2 * 0.6f));
    }

    public static final void W(ViewGroup viewGroup, int i2, int i3, int i4) {
        viewGroup.getClass();
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{i2, i3});
        gradientDrawable.setCornerRadius(viewGroup.getResources().getDimensionPixelSize(i4));
        viewGroup.setBackground(gradientDrawable);
    }

    public static final void X(View view, boolean z, double d2) {
        view.getClass();
        Object tag = view.getTag(in.swiggy.android.commonapp.h.filters_progress_bar_animator_tag);
        Animator animator = tag instanceof Animator ? (Animator) tag : null;
        if (animator != null) {
            animator.removeAllListeners();
            animator.cancel();
        }
        view.setTag(in.swiggy.android.commonapp.h.filters_progress_bar_animator_tag, null);
        int i2 = 7;
        if (!z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", view.getTranslationX(), view.getWidth() + ((int) d2));
            objectAnimatorOfFloat.setDuration(700L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.addListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 25));
            view.setTag(in.swiggy.android.commonapp.h.filters_progress_bar_animator_tag, objectAnimatorOfFloat);
            Object tag2 = view.getTag(in.swiggy.android.commonapp.h.filters_progress_bar_detach_listener_added_tag);
            Object obj = Boolean.TRUE;
            if (!Intrinsics.e(tag2, obj)) {
                view.addOnAttachStateChangeListener(new com.google.android.material.internal.m(i2));
                view.setTag(in.swiggy.android.commonapp.h.filters_progress_bar_detach_listener_added_tag, obj);
            }
            objectAnimatorOfFloat.start();
            return;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((int) d2) - view.getWidth());
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setDuration(700L);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.addListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 24));
        view.setTag(in.swiggy.android.commonapp.h.filters_progress_bar_animator_tag, objectAnimatorOfFloat2);
        Object tag3 = view.getTag(in.swiggy.android.commonapp.h.filters_progress_bar_detach_listener_added_tag);
        Object obj2 = Boolean.TRUE;
        if (!Intrinsics.e(tag3, obj2)) {
            view.addOnAttachStateChangeListener(new com.google.android.material.internal.m(i2));
            view.setTag(in.swiggy.android.commonapp.h.filters_progress_bar_detach_listener_added_tag, obj2);
        }
        objectAnimatorOfFloat2.start();
    }

    public static final void Y(TextView textView, boolean z) {
        textView.getClass();
        textView.setPaintFlags(z ? textView.getPaintFlags() | 16 : textView.getPaintFlags() & (-17));
    }

    public static void Z(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            e3.a(view, charSequence);
            return;
        }
        g3 g3Var = g3.f693k;
        if (g3Var != null && g3Var.f695a == view) {
            g3.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new g3(view, charSequence);
            return;
        }
        g3 g3Var2 = g3.f694l;
        if (g3Var2 != null && g3Var2.f695a == view) {
            g3Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static final void a(in.swiggy.android.track.v4.data.trackactions.d dVar, androidx.compose.runtime.m mVar, int i2) {
        dVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1349462066);
        int i3 = i2 | (i0Var.g(dVar) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 11.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11.0f, 11.0f, 2);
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
            String str = dVar.f66704a;
            TextStyleV2 textStyleV2 = dVar.f66712j;
            if (textStyleV2 == null) {
                textStyleV2 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            }
            TextColor textColor = dVar.b;
            if (textColor == null) {
                textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            }
            boolean z = dVar.f66709g;
            androidx.compose.ui.text.style.k kVar = androidx.compose.ui.text.style.k.b;
            androidx.compose.ui.text.style.k kVar2 = androidx.compose.ui.text.style.k.f8661d;
            com.facebook.internal.x.g(str, textStyleV2, textColor, new r1(1.0f, true), 0, null, 0, false, null, false, null, null, z ? kVar2 : kVar, i0Var, 0, 0, 4080);
            if (dVar.f66707e != null) {
                i0Var.j0(-1196436107);
                String str2 = dVar.f66707e;
                TextStyleV2 textStyleV3 = dVar.f66713k;
                if (textStyleV3 == null) {
                    textStyleV3 = TextStyleV2.BODY3_NEUTRAL_MEDIUM;
                }
                TextColor textColor2 = dVar.f66708f;
                if (textColor2 == null) {
                    textColor2 = TextColor.TEXT_COLOR_MED_EMPHASIS;
                }
                androidx.compose.ui.text.style.k kVar3 = dVar.f66710h ? kVar2 : kVar;
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                com.facebook.internal.x.g(str2, textStyleV3, textColor2, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 0, null, 0, false, null, false, null, null, kVar3, i0Var, 0, 0, 4080);
            } else {
                i0Var.j0(-1199869512);
            }
            i0Var.s(false);
            String str3 = dVar.f66705c;
            TextStyleV2 textStyleV4 = dVar.f66714l;
            if (textStyleV4 == null) {
                textStyleV4 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            }
            TextStyleV2 textStyleV5 = textStyleV4;
            TextColor textColor3 = dVar.f66706d;
            if (textColor3 == null) {
                textColor3 = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            }
            com.facebook.internal.x.g(str3, textStyleV5, textColor3, null, 0, null, 0, false, null, false, null, null, dVar.f66711i ? kVar2 : kVar, i0Var, 0, 0, 4088);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.mvvm.viewmodels.address.e(dVar, i2, 22);
        }
    }

    public static void a0(SharedPreferences sharedPreferences, Uri uri, FragmentActivity fragmentActivity, String str, String str2) {
        String name;
        List listJ;
        uri.getClass();
        sharedPreferences.getClass();
        if (fragmentActivity != null) {
            try {
                String string = sharedPreferences.getString("android_story_flow_enabled", "true");
                if (string == null) {
                    string = "";
                }
                if (string.equals("true") && (listJ = J(sharedPreferences, uri, fragmentActivity, str, str2)) != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listJ.iterator();
                    while (it.hasNext()) {
                        Intent intentB = ((in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h) it.next()).b();
                        if (intentB != null) {
                            arrayList.add(intentB);
                        }
                    }
                    if (arrayList.size() > 1) {
                        Q(uri, fragmentActivity, str2, str);
                        return;
                    }
                }
                Intent intentB2 = in.swiggy.android.commons.utils.c0.b(uri, str, str2);
                if (intentB2.resolveActivity(fragmentActivity.getPackageManager()) != null) {
                    fragmentActivity.startActivity(intentB2);
                }
            } catch (Exception e2) {
                if (b0.class.isAnonymousClass()) {
                    name = b0.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = b0.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0487  */
    /* JADX WARN: Code duplicated, block: B:104:0x048b  */
    /* JADX WARN: Code duplicated, block: B:107:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:109:0x0527  */
    /* JADX WARN: Code duplicated, block: B:112:0x0572  */
    /* JADX WARN: Code duplicated, block: B:113:0x0576  */
    /* JADX WARN: Code duplicated, block: B:120:0x0610  */
    /* JADX WARN: Code duplicated, block: B:123:0x0640  */
    /* JADX WARN: Code duplicated, block: B:124:0x0644  */
    /* JADX WARN: Code duplicated, block: B:130:0x066d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0670  */
    /* JADX WARN: Code duplicated, block: B:133:0x067e  */
    /* JADX WARN: Code duplicated, block: B:137:0x06be  */
    /* JADX WARN: Code duplicated, block: B:46:0x0111  */
    /* JADX WARN: Code duplicated, block: B:47:0x0117  */
    /* JADX WARN: Code duplicated, block: B:49:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0122  */
    /* JADX WARN: Code duplicated, block: B:52:0x0126  */
    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0131  */
    /* JADX WARN: Code duplicated, block: B:57:0x0137  */
    /* JADX WARN: Code duplicated, block: B:60:0x0163  */
    /* JADX WARN: Code duplicated, block: B:61:0x0166  */
    /* JADX WARN: Code duplicated, block: B:65:0x016f  */
    /* JADX WARN: Code duplicated, block: B:69:0x018a  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x023a  */
    /* JADX WARN: Code duplicated, block: B:85:0x023e  */
    /* JADX WARN: Code duplicated, block: B:90:0x025b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0336  */
    /* JADX WARN: Code duplicated, block: B:96:0x034a  */
    /* JADX WARN: Code duplicated, block: B:98:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:99:0x03db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v46 */
    public static final void b(in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.d dVar, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.d dVar2;
        androidx.compose.ui.q qVar2;
        i0 i0Var;
        float f2;
        float f3;
        float f4;
        float f5;
        androidx.compose.ui.n nVar;
        boolean z;
        Object objU;
        boolean zG;
        Object objU2;
        boolean z2;
        Object objU3;
        Function0 function0;
        Function2 function2;
        Function2 function3;
        Function2 function4;
        Function1 function1;
        Function2 function5;
        androidx.compose.ui.layout.n nVar2;
        androidx.compose.ui.n nVar3;
        Function0 function6;
        Function1 function7;
        Function2 function8;
        Object obj;
        boolean z3;
        float f6;
        Function2 function9;
        Function2 function10;
        i0 i0Var2;
        in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.c cVar;
        androidx.compose.foundation.layout.w wVar;
        Function2 function11;
        Function2 function12;
        androidx.compose.ui.n nVar4;
        androidx.compose.foundation.layout.w wVar2;
        Function2 function13;
        i0 i0Var3;
        androidx.compose.ui.f fVar;
        androidx.compose.foundation.layout.f fVar2;
        Function2 function14;
        Function1 function15;
        Function2 function16;
        boolean z4;
        u0 u0Var;
        androidx.compose.ui.n nVar5;
        androidx.compose.ui.f fVar3;
        androidx.compose.foundation.layout.f fVar4;
        Function2 function17;
        Function2 function18;
        Function1 function19;
        u0 u0Var2;
        ?? r13;
        i0 i0Var4;
        androidx.compose.ui.n nVar6;
        i0 i0Var5;
        boolean zG2;
        Object objU4;
        h1 h1Var;
        String str;
        String str2;
        i0 i0Var6;
        float f7;
        boolean z5;
        i0 i0Var7;
        String str3 = dVar.f71834i;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = dVar.q;
        in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = dVar.p;
        yVar.getClass();
        i0 i0Var8 = (i0) mVar;
        i0Var8.l0(-1336064030);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var8.g(dVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var8.g(yVar) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (i0Var8.Z(i4 & 1, (i4 & 147) != 146)) {
            Context context = (Context) i0Var8.k(AndroidCompositionLocals_androidKt.b);
            v1 v1Var = i1.f8066h;
            androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) i0Var8.k(v1Var);
            Object objU5 = i0Var8.U();
            Object obj2 = androidx.compose.runtime.l.f6605a;
            if (objU5 == obj2) {
                objU5 = androidx.compose.runtime.t.p(new androidx.compose.ui.unit.g(12.0f));
                i0Var8.t0(objU5);
            }
            h1 h1Var2 = (h1) objU5;
            Object objU6 = i0Var8.U();
            if (objU6 == obj2) {
                objU6 = androidx.camera.camera2.internal.l.e(i0Var8);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU6;
            y2 y2VarB = androidx.compose.animation.core.e.b(((Boolean) androidx.compose.foundation.interaction.e.b(lVar, i0Var8).getValue()).booleanValue() ? 0.95f : 1.0f, androidx.compose.animation.core.c.i(50, 0, null, 6), "dinersone-restaurant-press", null, i0Var8, 3120, 20);
            in.swiggy.android.widget.grid.dinersone.restaurant.compose.kit.b bVar = dVar.f71838m;
            androidx.compose.foundation.shape.f fVarC = androidx.compose.foundation.shape.g.c(bVar.f71823a, bVar.b, bVar.f71824c, bVar.f71825d);
            String str4 = dVar.f71829d;
            float f8 = ((Configuration) i0Var8.k(AndroidCompositionLocals_androidKt.f7932a)).screenWidthDp;
            float fL0 = ((androidx.compose.ui.unit.d) i0Var8.k(v1Var)).l0();
            if (aVar2 instanceof k2) {
                f3 = ((k2) aVar2).b;
            } else {
                if (aVar2 instanceof f2) {
                    f3 = ((f2) aVar2).b;
                } else {
                    f2 = aVar2 instanceof e2 ? ((e2) aVar2).b : f8;
                }
                if (aVar instanceof e2) {
                    f4 = ((e2) aVar).b;
                } else if (aVar instanceof in.swiggy.android.widget.compose.kit.i2) {
                    f4 = ((in.swiggy.android.widget.compose.kit.i2) aVar).b * f2;
                } else {
                    if (aVar instanceof k2) {
                        f5 = ((k2) aVar).b;
                    } else if (aVar instanceof f2) {
                        f5 = ((f2) aVar).b;
                    } else {
                        f4 = f2;
                    }
                    f4 = f8 * f5;
                }
                Integer numValueOf = Integer.valueOf(kotlin.math.c.b(f2 * fL0));
                Integer numValueOf2 = Integer.valueOf(kotlin.math.c.b(f4 * fL0));
                int iIntValue = numValueOf.intValue();
                int iIntValue2 = numValueOf2.intValue();
                nVar = androidx.compose.ui.n.b;
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                if ((i4 & 14) == 4) {
                    z = true;
                } else {
                    z = false;
                }
                objU = i0Var8.U();
                if (z || objU == obj2) {
                    objU = new in.swiggy.android.widget.faq.compose.a(dVar, 3);
                    i0Var8.t0(objU);
                }
                androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarE, false, (Function1) objU);
                zG = i0Var8.g(y2VarB);
                objU2 = i0Var8.U();
                if (zG || objU2 == obj2) {
                    objU2 = new defpackage.r(y2VarB, 20);
                    i0Var8.t0(objU2);
                }
                androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarB, (Function1) objU2);
                if ((i4 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objU3 = i0Var8.U();
                if (z2 || objU3 == obj2) {
                    objU3 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 14);
                    i0Var8.t0(objU3);
                }
                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarH, lVar, null, false, null, null, (Function0) objU3, 28);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var8, 0);
                int iHashCode = Long.hashCode(i0Var8.T);
                androidx.compose.runtime.internal.k kVarM = i0Var8.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var8, qVarI);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var8.n0();
                if (i0Var8.S) {
                    i0Var8.l(function0);
                } else {
                    i0Var8.w0();
                }
                function2 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var8, a0VarA, function2);
                function3 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var8, kVarM, function3);
                Integer numValueOf3 = Integer.valueOf(iHashCode);
                function4 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var8, numValueOf3, function4);
                function1 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var8, function1);
                function5 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var8, qVarD, function5);
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(in.swiggy.android.widget.compose.kit.e.m(aVar2, aVar, i0Var8), fVarC);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var8.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var8.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var8, qVarA);
                i0Var8.n0();
                if (i0Var8.S) {
                    i0Var8.l(function0);
                } else {
                    i0Var8.w0();
                }
                androidx.compose.runtime.j.r(i0Var8, z0VarD, function2);
                androidx.compose.runtime.j.r(i0Var8, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var8, function4, i0Var8, function1);
                androidx.compose.runtime.j.r(i0Var8, qVarD2, function5);
                nVar2 = androidx.compose.ui.layout.o.f7679a;
                if (str4 != null || StringsKt.T(str4)) {
                    nVar3 = nVar;
                    function6 = function0;
                    function7 = function1;
                    function8 = function5;
                    obj = obj2;
                    z3 = false;
                    f6 = 12.0f;
                    function9 = function3;
                    i0Var8.j0(-241151701);
                    i0Var8.j0(1866375751);
                    in.swiggy.android.dls.compose.theme.b0 b0Var = (in.swiggy.android.dls.compose.theme.b0) i0Var8.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
                    i0Var8.s(false);
                    function10 = function4;
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var8, 0), null, n2.f3607c, null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var8, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    i0 i0Var9 = i0Var8;
                    i0Var9.s(false);
                    i0Var2 = i0Var9;
                } else {
                    i0Var8.j0(-240813584);
                    coil.request.i iVar = new coil.request.i(context);
                    iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(iIntValue, iIntValue2, 240, BusinessLine.Dineout, str4, false, false, false, false);
                    in.swiggy.android.utils.toolargetool.d.V(iVar, ImageBucket.MODERATE_HIGH);
                    iVar.c(0);
                    coil.request.k kVarB = iVar.b();
                    androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
                    i0Var8.j0(1866375751);
                    v1 v1Var2 = in.swiggy.android.dls.compose.theme.c0.f44682a;
                    in.swiggy.android.dls.compose.theme.b0 b0Var2 = (in.swiggy.android.dls.compose.theme.b0) i0Var8.k(v1Var2);
                    i0Var8.s(false);
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(b0Var2.f44669a, i0Var8, 0);
                    i0Var8.j0(1866375751);
                    in.swiggy.android.dls.compose.theme.b0 b0Var3 = (in.swiggy.android.dls.compose.theme.b0) i0Var8.k(v1Var2);
                    i0Var8.s(false);
                    androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(b0Var3.f44669a, i0Var8, 0);
                    obj = obj2;
                    function7 = function1;
                    function8 = function5;
                    nVar3 = nVar;
                    f6 = 12.0f;
                    function10 = function4;
                    z3 = false;
                    function6 = function0;
                    coil.compose.l.b(kVarB, null, k0Var, cVarA0, cVarA1, null, null, null, null, nVar2, null, i0Var8, 37296, 6, 15328);
                    i0 i0Var10 = i0Var8;
                    i0Var10.s(false);
                    function9 = function3;
                    i0Var2 = i0Var10;
                }
                cVar = dVar.f71835j;
                wVar = androidx.compose.foundation.layout.w.f3660a;
                if (cVar == null) {
                    i0Var2.j0(-239794956);
                    i0Var2.s(z3);
                    function11 = function10;
                    wVar2 = wVar;
                    function13 = function9;
                    function12 = function8;
                    nVar4 = nVar3;
                    i0Var3 = i0Var2;
                } else {
                    i0Var2.j0(-239794955);
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6884g;
                    androidx.compose.ui.n nVar7 = nVar3;
                    androidx.compose.ui.q qVarG = n2.g(n2.e(wVar.a(nVar7, gVar), 1.0f), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_overlay_small_height));
                    i0Var2.j0(468356887);
                    v1 v1Var3 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(v1Var3);
                    i0Var2.s(z3);
                    androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar3.x(), i0Var2, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(v1Var3);
                    i0Var2.s(z3);
                    Function2 function20 = function10;
                    androidx.compose.ui.graphics.a0 a0VarM2 = com.swiggy.gandalf.widgets.v2.h.m(wVar4.K0(), i0Var2, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(v1Var3);
                    i0Var2.s(false);
                    androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(qVarG, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM, a0VarM2, new androidx.compose.ui.graphics.a0(wVar5.L0())), Float.POSITIVE_INFINITY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), null, 6);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarC);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function6);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, z0VarD2, function2);
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, function9);
                    androidx.activity.a.u(iHashCode3, i0Var2, function20, i0Var2, function7);
                    Function2 function21 = function8;
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function21);
                    i0 i0Var11 = i0Var2;
                    function11 = function20;
                    function12 = function21;
                    nVar4 = nVar7;
                    wVar2 = wVar;
                    function13 = function9;
                    com.facebook.internal.x.g(cVar.f71826a, cVar.f71827c, cVar.b, androidx.compose.foundation.layout.k.o(n2.e(nVar7, 1.0f), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_spacing_6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_spacing_6), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_spacing_6), 2), 1, null, 2, false, null, false, null, null, null, i0Var11, 1597440, 0, 8096);
                    i0 i0Var12 = i0Var11;
                    i0Var12.s(true);
                    i0Var12.s(false);
                    i0Var3 = i0Var12;
                }
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(wVar2.a(nVar4, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                fVar = androidx.compose.ui.b.f6888k;
                fVar2 = androidx.compose.foundation.layout.k.f3586a;
                i2 i2VarA = g2.a(fVar2, fVar, i0Var3, 48);
                int iHashCode4 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var3.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var3, qVarO);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function6);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var3, kVarM4, function13);
                function14 = function11;
                function15 = function7;
                androidx.activity.a.u(iHashCode4, i0Var3, function14, i0Var3, function15);
                function16 = function12;
                androidx.compose.runtime.j.r(i0Var3, qVarD4, function16);
                z4 = dVar.f71836k;
                u0Var = androidx.compose.ui.graphics.i0.b;
                if (z4) {
                    i0Var3.j0(-1963231139);
                    androidx.compose.ui.n nVar8 = nVar4;
                    nVar5 = nVar8;
                    i0 i0Var13 = i0Var3;
                    fVar3 = fVar;
                    u0Var2 = u0Var;
                    fVar4 = fVar2;
                    function19 = function15;
                    function18 = function16;
                    function17 = function14;
                    com.facebook.internal.x.g("AD", TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(nVar8, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), androidx.compose.foundation.shape.g.b(4.0f)), androidx.compose.ui.graphics.i0.c(2567046668L), u0Var), 4.0f, 1.0f), 1, null, 0, false, null, false, null, null, null, i0Var13, 25014, 0, 8160);
                    i0Var4 = i0Var13;
                    r13 = 0;
                } else {
                    nVar5 = nVar4;
                    fVar3 = fVar;
                    fVar4 = fVar2;
                    function17 = function14;
                    function18 = function16;
                    function19 = function15;
                    u0Var2 = u0Var;
                    r13 = 0;
                    i0Var3.j0(-1971325952);
                    i0Var4 = i0Var3;
                }
                i0Var4.s(r13);
                nVar6 = nVar5;
                androidx.compose.ui.q qVarC2 = androidx.compose.ui.draw.n.c(n2.o(nVar6, 36.0f), com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_fav_overlay, i0Var4, r13), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                z0 z0VarD3 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, r13);
                int iHashCode5 = Long.hashCode(i0Var4.T);
                androidx.compose.runtime.internal.k kVarM5 = i0Var4.m();
                androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var4, qVarC2);
                i0Var4.n0();
                if (i0Var4.S) {
                    i0Var4.l(function6);
                } else {
                    i0Var4.w0();
                }
                androidx.compose.runtime.j.r(i0Var4, z0VarD3, function2);
                androidx.compose.runtime.j.r(i0Var4, kVarM5, function13);
                androidx.activity.a.u(iHashCode5, i0Var4, function17, i0Var4, function19);
                Function2 function22 = function18;
                androidx.compose.runtime.j.r(i0Var4, qVarD5, function22);
                in.swiggy.android.widget.grid.dinersone.restaurant.compose.a.a(dVar.f71837l, n1.g(n2.o(nVar6, 36.0f), 2.0f, -3.0f), i0Var4, 48);
                androidx.appcompat.widget.a1.x(i0Var4, true, true, true);
                i0 i0Var14 = i0Var4;
                Function2 function23 = function17;
                com.facebook.internal.x.g(dVar.f71830e, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar6, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var14, 1600944, 0, 8096);
                i0Var5 = i0Var14;
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar6, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                zG2 = i0Var5.g(dVar3);
                objU4 = i0Var5.U();
                if (!zG2 || objU4 == obj) {
                    h1Var = h1Var2;
                    objU4 = new in.swiggy.address.v5.ui.map.i(dVar3, h1Var, 2);
                    i0Var5.t0(objU4);
                } else {
                    h1Var = h1Var2;
                }
                androidx.compose.ui.q qVarH2 = f0.h(qVarO2, (Function1) objU4);
                i2 i2VarA2 = g2.a(fVar4, fVar3, i0Var5, 48);
                int iHashCode6 = Long.hashCode(i0Var5.T);
                androidx.compose.runtime.internal.k kVarM6 = i0Var5.m();
                androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var5, qVarH2);
                i0Var5.n0();
                if (i0Var5.S) {
                    i0Var5.l(function6);
                } else {
                    i0Var5.w0();
                }
                androidx.compose.runtime.j.r(i0Var5, i2VarA2, function2);
                androidx.compose.runtime.j.r(i0Var5, kVarM6, function13);
                androidx.activity.a.u(iHashCode6, i0Var5, function23, i0Var5, function19);
                androidx.compose.runtime.j.r(i0Var5, qVarD6, function22);
                dVar2 = dVar;
                in.swiggy.android.widget.grid.dinersone.restaurant.compose.a.b(dVar2.f71832g, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var5, 0);
                str = dVar2.f71831f;
                if (str != null || StringsKt.T(str)) {
                    str2 = null;
                } else {
                    str2 = str;
                }
                if (str2 == null) {
                    i0Var5.j0(1522918801);
                    i0Var5.s(false);
                    qVar2 = nVar6;
                    i0Var6 = i0Var5;
                } else {
                    i0Var5.j0(1522918802);
                    qVar2 = nVar6;
                    com.facebook.internal.x.g(str2, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(qVar2, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 0, false, null, false, null, null, null, i0Var5, 28080, 0, 8160);
                    i0 i0Var15 = i0Var5;
                    i0Var15.s(false);
                    i0Var6 = i0Var15;
                }
                if (str3 != null || StringsKt.T(str3)) {
                    f7 = 2.0f;
                    z5 = false;
                    i0Var6.j0(1512850374);
                    i0Var7 = i0Var6;
                } else {
                    i0Var6.j0(1523315447);
                    androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(n2.o(androidx.compose.foundation.layout.k.o(qVar2, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 2.0f), androidx.compose.foundation.shape.g.f4514a);
                    i0Var6.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var6.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var6.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarA2, wVar6.f(), u0Var2), i0Var6, 0);
                    f7 = 2.0f;
                    i0 i0Var16 = i0Var6;
                    com.facebook.internal.x.g(str3 == null ? "" : str3, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(qVar2, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 0, false, null, false, null, null, null, i0Var16, 28080, 0, 8160);
                    i0Var7 = i0Var16;
                    z5 = false;
                }
                i0Var7.s(z5);
                i0Var7.s(true);
                i0 i0Var17 = i0Var7;
                com.facebook.internal.x.g(dVar2.f71833h, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -(((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(((androidx.compose.ui.unit.g) h1Var.getValue()).f8729a - f6))).f8729a / f7), 1, androidx.compose.foundation.layout.k.o(n2.e(qVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)), 1, null, 2, false, null, false, null, null, null, i0Var17, 1597872, 0, 8096);
                i0 i0Var18 = i0Var17;
                i0Var18.s(true);
                i0Var = i0Var18;
            }
            f2 = f3 * f8;
            if (aVar instanceof e2) {
                f4 = ((e2) aVar).b;
            } else if (aVar instanceof in.swiggy.android.widget.compose.kit.i2) {
                f4 = ((in.swiggy.android.widget.compose.kit.i2) aVar).b * f2;
            } else {
                if (aVar instanceof k2) {
                    f5 = ((k2) aVar).b;
                } else if (aVar instanceof f2) {
                    f5 = ((f2) aVar).b;
                } else {
                    f4 = f2;
                }
                f4 = f8 * f5;
            }
            Integer numValueOf4 = Integer.valueOf(kotlin.math.c.b(f2 * fL0));
            Integer numValueOf5 = Integer.valueOf(kotlin.math.c.b(f4 * fL0));
            int iIntValue3 = numValueOf4.intValue();
            int iIntValue4 = numValueOf5.intValue();
            nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            if ((i4 & 14) == 4) {
                z = true;
            } else {
                z = false;
            }
            objU = i0Var8.U();
            if (z) {
                objU = new in.swiggy.android.widget.faq.compose.a(dVar, 3);
                i0Var8.t0(objU);
            } else {
                objU = new in.swiggy.android.widget.faq.compose.a(dVar, 3);
                i0Var8.t0(objU);
            }
            androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarE2, false, (Function1) objU);
            zG = i0Var8.g(y2VarB);
            objU2 = i0Var8.U();
            if (zG) {
                objU2 = new defpackage.r(y2VarB, 20);
                i0Var8.t0(objU2);
            } else {
                objU2 = new defpackage.r(y2VarB, 20);
                i0Var8.t0(objU2);
            }
            androidx.compose.ui.q qVarH3 = androidx.compose.ui.graphics.i0.h(qVarB2, (Function1) objU2);
            if ((i4 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objU3 = i0Var8.U();
            if (z2) {
                objU3 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 14);
                i0Var8.t0(objU3);
            } else {
                objU3 = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.a(yVar, 14);
                i0Var8.t0(objU3);
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarH3, lVar, null, false, null, null, (Function0) objU3, 28);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var8, 0);
            int iHashCode7 = Long.hashCode(i0Var8.T);
            androidx.compose.runtime.internal.k kVarM7 = i0Var8.m();
            androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var8, qVarI2);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var8.n0();
            if (i0Var8.S) {
                i0Var8.l(function0);
            } else {
                i0Var8.w0();
            }
            function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var8, a0VarA2, function2);
            function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var8, kVarM7, function3);
            Integer numValueOf6 = Integer.valueOf(iHashCode7);
            function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var8, numValueOf6, function4);
            function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var8, function1);
            function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var8, qVarD7, function5);
            androidx.compose.ui.q qVarA3 = androidx.compose.ui.draw.n.a(in.swiggy.android.widget.compose.kit.e.m(aVar2, aVar, i0Var8), fVarC);
            z0 z0VarD4 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode8 = Long.hashCode(i0Var8.T);
            androidx.compose.runtime.internal.k kVarM8 = i0Var8.m();
            androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var8, qVarA3);
            i0Var8.n0();
            if (i0Var8.S) {
                i0Var8.l(function0);
            } else {
                i0Var8.w0();
            }
            androidx.compose.runtime.j.r(i0Var8, z0VarD4, function2);
            androidx.compose.runtime.j.r(i0Var8, kVarM8, function3);
            androidx.activity.a.u(iHashCode8, i0Var8, function4, i0Var8, function1);
            androidx.compose.runtime.j.r(i0Var8, qVarD8, function5);
            nVar2 = androidx.compose.ui.layout.o.f7679a;
            if (str4 != null) {
                nVar3 = nVar;
                function6 = function0;
                function7 = function1;
                function8 = function5;
                obj = obj2;
                z3 = false;
                f6 = 12.0f;
                function9 = function3;
                i0Var8.j0(-241151701);
                i0Var8.j0(1866375751);
                in.swiggy.android.dls.compose.theme.b0 b0Var4 = (in.swiggy.android.dls.compose.theme.b0) i0Var8.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
                i0Var8.s(false);
                function10 = function4;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(b0Var4.f44669a, i0Var8, 0), null, n2.f3607c, null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var8, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0 i0Var19 = i0Var8;
                i0Var19.s(false);
                i0Var2 = i0Var19;
            } else {
                nVar3 = nVar;
                function6 = function0;
                function7 = function1;
                function8 = function5;
                obj = obj2;
                z3 = false;
                f6 = 12.0f;
                function9 = function3;
                i0Var8.j0(-241151701);
                i0Var8.j0(1866375751);
                in.swiggy.android.dls.compose.theme.b0 b0Var5 = (in.swiggy.android.dls.compose.theme.b0) i0Var8.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
                i0Var8.s(false);
                function10 = function4;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(b0Var5.f44669a, i0Var8, 0), null, n2.f3607c, null, nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var8, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                i0 i0Var110 = i0Var8;
                i0Var110.s(false);
                i0Var2 = i0Var110;
            }
            cVar = dVar.f71835j;
            wVar = androidx.compose.foundation.layout.w.f3660a;
            if (cVar == null) {
                i0Var2.j0(-239794956);
                i0Var2.s(z3);
                function11 = function10;
                wVar2 = wVar;
                function13 = function9;
                function12 = function8;
                nVar4 = nVar3;
                i0Var3 = i0Var2;
            } else {
                i0Var2.j0(-239794955);
                androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6884g;
                androidx.compose.ui.n nVar9 = nVar3;
                androidx.compose.ui.q qVarG2 = n2.g(n2.e(wVar.a(nVar9, gVar2), 1.0f), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_overlay_small_height));
                i0Var2.j0(468356887);
                v1 v1Var4 = in.swiggy.android.dls.compose.theme.i0.b;
                in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(v1Var4);
                i0Var2.s(z3);
                androidx.compose.ui.graphics.a0 a0VarM3 = com.swiggy.gandalf.widgets.v2.h.m(wVar7.x(), i0Var2, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(v1Var4);
                i0Var2.s(z3);
                Function2 function24 = function10;
                androidx.compose.ui.graphics.a0 a0VarM4 = com.swiggy.gandalf.widgets.v2.h.m(wVar8.K0(), i0Var2, 468356887);
                in.swiggy.android.dls.compose.theme.w wVar9 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(v1Var4);
                i0Var2.s(false);
                androidx.compose.ui.q qVarC3 = androidx.compose.foundation.p.c(qVarG2, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM3, a0VarM4, new androidx.compose.ui.graphics.a0(wVar9.L0())), Float.POSITIVE_INFINITY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), null, 6);
                z0 z0VarD5 = androidx.compose.foundation.layout.r.d(gVar2, false);
                int iHashCode9 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM9 = i0Var2.m();
                androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var2, qVarC3);
                i0Var2.n0();
                if (i0Var2.S) {
                    i0Var2.l(function6);
                } else {
                    i0Var2.w0();
                }
                androidx.compose.runtime.j.r(i0Var2, z0VarD5, function2);
                androidx.compose.runtime.j.r(i0Var2, kVarM9, function9);
                androidx.activity.a.u(iHashCode9, i0Var2, function24, i0Var2, function7);
                Function2 function25 = function8;
                androidx.compose.runtime.j.r(i0Var2, qVarD9, function25);
                i0 i0Var111 = i0Var2;
                function11 = function24;
                function12 = function25;
                nVar4 = nVar9;
                wVar2 = wVar;
                function13 = function9;
                com.facebook.internal.x.g(cVar.f71826a, cVar.f71827c, cVar.b, androidx.compose.foundation.layout.k.o(n2.e(nVar9, 1.0f), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_spacing_6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_spacing_6), kotlin.jvm.internal.m.j(i0Var2, in.swiggy.dls.componentkit.e.dls_ck_spacing_6), 2), 1, null, 2, false, null, false, null, null, null, i0Var111, 1597440, 0, 8096);
                i0 i0Var112 = i0Var111;
                i0Var112.s(true);
                i0Var112.s(false);
                i0Var3 = i0Var112;
            }
            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(wVar2.a(nVar4, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
            fVar = androidx.compose.ui.b.f6888k;
            fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA3 = g2.a(fVar2, fVar, i0Var3, 48);
            int iHashCode10 = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM10 = i0Var3.m();
            androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var3, qVarO3);
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function6);
            } else {
                i0Var3.w0();
            }
            androidx.compose.runtime.j.r(i0Var3, i2VarA3, function2);
            androidx.compose.runtime.j.r(i0Var3, kVarM10, function13);
            function14 = function11;
            function15 = function7;
            androidx.activity.a.u(iHashCode10, i0Var3, function14, i0Var3, function15);
            function16 = function12;
            androidx.compose.runtime.j.r(i0Var3, qVarD10, function16);
            z4 = dVar.f71836k;
            u0Var = androidx.compose.ui.graphics.i0.b;
            if (z4) {
                i0Var3.j0(-1963231139);
                androidx.compose.ui.n nVar10 = nVar4;
                nVar5 = nVar10;
                i0 i0Var113 = i0Var3;
                fVar3 = fVar;
                u0Var2 = u0Var;
                fVar4 = fVar2;
                function19 = function15;
                function18 = function16;
                function17 = function14;
                com.facebook.internal.x.g("AD", TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(nVar10, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), androidx.compose.foundation.shape.g.b(4.0f)), androidx.compose.ui.graphics.i0.c(2567046668L), u0Var), 4.0f, 1.0f), 1, null, 0, false, null, false, null, null, null, i0Var113, 25014, 0, 8160);
                i0Var4 = i0Var113;
                r13 = 0;
            } else {
                nVar5 = nVar4;
                fVar3 = fVar;
                fVar4 = fVar2;
                function17 = function14;
                function18 = function16;
                function19 = function15;
                u0Var2 = u0Var;
                r13 = 0;
                i0Var3.j0(-1971325952);
                i0Var4 = i0Var3;
            }
            i0Var4.s(r13);
            nVar6 = nVar5;
            androidx.compose.ui.q qVarC4 = androidx.compose.ui.draw.n.c(n2.o(nVar6, 36.0f), com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_fav_overlay, i0Var4, r13), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
            z0 z0VarD6 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, r13);
            int iHashCode11 = Long.hashCode(i0Var4.T);
            androidx.compose.runtime.internal.k kVarM11 = i0Var4.m();
            androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var4, qVarC4);
            i0Var4.n0();
            if (i0Var4.S) {
                i0Var4.l(function6);
            } else {
                i0Var4.w0();
            }
            androidx.compose.runtime.j.r(i0Var4, z0VarD6, function2);
            androidx.compose.runtime.j.r(i0Var4, kVarM11, function13);
            androidx.activity.a.u(iHashCode11, i0Var4, function17, i0Var4, function19);
            Function2 function26 = function18;
            androidx.compose.runtime.j.r(i0Var4, qVarD11, function26);
            in.swiggy.android.widget.grid.dinersone.restaurant.compose.a.a(dVar.f71837l, n1.g(n2.o(nVar6, 36.0f), 2.0f, -3.0f), i0Var4, 48);
            androidx.appcompat.widget.a1.x(i0Var4, true, true, true);
            i0 i0Var114 = i0Var4;
            Function2 function27 = function17;
            com.facebook.internal.x.g(dVar.f71830e, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar6, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1, null, 2, false, null, false, null, null, null, i0Var114, 1600944, 0, 8096);
            i0Var5 = i0Var114;
            androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(n2.e(nVar6, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            zG2 = i0Var5.g(dVar3);
            objU4 = i0Var5.U();
            if (zG2) {
                h1Var = h1Var2;
                objU4 = new in.swiggy.address.v5.ui.map.i(dVar3, h1Var, 2);
                i0Var5.t0(objU4);
            } else {
                h1Var = h1Var2;
                objU4 = new in.swiggy.address.v5.ui.map.i(dVar3, h1Var, 2);
                i0Var5.t0(objU4);
            }
            androidx.compose.ui.q qVarH4 = f0.h(qVarO4, (Function1) objU4);
            i2 i2VarA4 = g2.a(fVar4, fVar3, i0Var5, 48);
            int iHashCode12 = Long.hashCode(i0Var5.T);
            androidx.compose.runtime.internal.k kVarM12 = i0Var5.m();
            androidx.compose.ui.q qVarD12 = androidx.compose.ui.j.d(i0Var5, qVarH4);
            i0Var5.n0();
            if (i0Var5.S) {
                i0Var5.l(function6);
            } else {
                i0Var5.w0();
            }
            androidx.compose.runtime.j.r(i0Var5, i2VarA4, function2);
            androidx.compose.runtime.j.r(i0Var5, kVarM12, function13);
            androidx.activity.a.u(iHashCode12, i0Var5, function27, i0Var5, function19);
            androidx.compose.runtime.j.r(i0Var5, qVarD12, function26);
            dVar2 = dVar;
            in.swiggy.android.widget.grid.dinersone.restaurant.compose.a.b(dVar2.f71832g, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var5, 0);
            str = dVar2.f71831f;
            if (str != null) {
                str2 = null;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                i0Var5.j0(1522918801);
                i0Var5.s(false);
                qVar2 = nVar6;
                i0Var6 = i0Var5;
            } else {
                i0Var5.j0(1522918802);
                qVar2 = nVar6;
                com.facebook.internal.x.g(str2, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(qVar2, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 0, false, null, false, null, null, null, i0Var5, 28080, 0, 8160);
                i0 i0Var115 = i0Var5;
                i0Var115.s(false);
                i0Var6 = i0Var115;
            }
            if (str3 != null) {
                f7 = 2.0f;
                z5 = false;
                i0Var6.j0(1512850374);
                i0Var7 = i0Var6;
            } else {
                f7 = 2.0f;
                z5 = false;
                i0Var6.j0(1512850374);
                i0Var7 = i0Var6;
            }
            i0Var7.s(z5);
            i0Var7.s(true);
            i0 i0Var116 = i0Var7;
            com.facebook.internal.x.g(dVar2.f71833h, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -(((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(((androidx.compose.ui.unit.g) h1Var.getValue()).f8729a - f6))).f8729a / f7), 1, androidx.compose.foundation.layout.k.o(n2.e(qVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f7, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13)), 1, null, 2, false, null, false, null, null, null, i0Var116, 1597872, 0, 8096);
            i0 i0Var117 = i0Var116;
            i0Var117.s(true);
            i0Var = i0Var117;
        } else {
            dVar2 = dVar;
            i0 i0Var20 = i0Var8;
            i0Var20.c0();
            qVar2 = qVar;
            i0Var = i0Var20;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(dVar2, yVar, qVar2, i2, 24);
        }
    }

    public static void b0(Uri uri, FragmentActivity fragmentActivity, String str, String str2) {
        String name;
        uri.getClass();
        if (fragmentActivity != null) {
            try {
                Intent intentB = in.swiggy.android.commons.utils.c0.b(uri, str, str2);
                if (intentB.resolveActivity(fragmentActivity.getPackageManager()) != null) {
                    fragmentActivity.startActivity(intentB);
                }
            } catch (Exception e2) {
                if (b0.class.isAnonymousClass()) {
                    name = b0.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = b0.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
            }
        }
    }

    public static final void c(String str, String str2, String str3, String str4, String str5, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        str.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-577577940);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(str3) ? 256 : 128) | (i0Var.g(str4) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(str5) ? 16384 : 8192) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-1229169129, new in.swiggy.android.composer.feature.landing.floatingbottom.b(function0, str, str2, str3, str5, str4, 0), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.landing.floatingbottom.b(str, str2, str3, str4, str5, function0, i2);
        }
    }

    public static void c0(FragmentActivity fragmentActivity, String str, String str2) {
        String name;
        Activity activity;
        if (fragmentActivity != null) {
            try {
                Intent action = new Intent().setAction("android.intent.action.SEND");
                action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", fragmentActivity.getPackageName());
                action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", fragmentActivity.getPackageName());
                action.addFlags(524288);
                Context baseContext = fragmentActivity;
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    } else {
                        if (baseContext instanceof Activity) {
                            activity = (Activity) baseContext;
                            break;
                        }
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                if (activity != null) {
                    ComponentName componentName = activity.getComponentName();
                    action.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
                    action.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
                }
                action.setType("text/plain");
                action.putExtra("android.intent.extra.TEXT", (CharSequence) str);
                action.setAction("android.intent.action.SEND");
                action.removeExtra("android.intent.extra.STREAM");
                action.setClipData(null);
                action.setFlags(action.getFlags() & (-2));
                Intent intentCreateChooser = Intent.createChooser(action, str2);
                intentCreateChooser.getClass();
                if (intentCreateChooser.resolveActivity(fragmentActivity.getPackageManager()) != null) {
                    fragmentActivity.startActivity(intentCreateChooser);
                }
            } catch (Exception e2) {
                if (b0.class.isAnonymousClass()) {
                    name = b0.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = b0.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
            }
        }
    }

    public static final void d(in.swiggy.android.floatingcta.g gVar, boolean z, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        gVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1034127880);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(gVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            qVar2 = qVar;
            i3 |= i0Var.g(qVar2) ? 256 : 128;
        } else {
            qVar2 = qVar;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            h1 h1VarD = androidx.compose.runtime.t.d(gVar.w, i0Var, 0);
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                androidx.compose.ui.graphics.a0 a0VarM = in.swiggy.android.discovery.b.M(context, "color_background_primary_inverse");
                objU = com.google.android.gms.internal.ads.a.c(a0VarM != null ? a0VarM.f7017a : androidx.compose.ui.graphics.a0.b, i0Var);
            }
            long j2 = ((androidx.compose.ui.graphics.a0) objU).f7017a;
            int i5 = i3 >> 3;
            androidx.compose.animation.o.d(z, qVar2, androidx.compose.animation.c0.h(androidx.compose.animation.core.c.i(140, 0, null, 6), com.facebook.appevents.cloudbridge.c.e(1.0f, 1.0f), 2).a(androidx.compose.animation.c0.e(androidx.compose.animation.core.c.i(140, 0, null, 6), 2)), androidx.compose.animation.c0.j(androidx.compose.animation.core.c.i(220, 0, null, 6), com.facebook.appevents.cloudbridge.c.e(1.0f, 1.0f), 2).a(androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(220, 0, null, 6), 2)), null, androidx.compose.runtime.internal.g.d(-159754528, new defpackage.t(j2, h1VarD, i4), i0Var), i0Var, (i5 & 14) | 196608 | (i5 & 112), 16);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q0(gVar, z, qVar, i2, 3);
        }
    }

    public static boolean d0(in.swiggy.koordinates.compass.core.b bVar, Address address, int i2) {
        bVar.getClass();
        address.getClass();
        in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) bVar).f85012h.getValue();
        float fDistanceTo = 1000.0f;
        if (aVar != null) {
            in.swiggy.koordinates.core.e eVar = aVar.f84847a;
            double d2 = eVar.b;
            double d3 = eVar.f85061a;
            if (d3 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                double latitude = address.getLatitude();
                double longitude = address.getLongitude();
                if (latitude != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && longitude != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    Location location = new Location("");
                    location.setLatitude(latitude);
                    location.setLongitude(longitude);
                    Location location2 = new Location("");
                    location2.setLatitude(d3);
                    location2.setLongitude(d2);
                    fDistanceTo = location.distanceTo(location2);
                }
            }
        }
        return fDistanceTo > ((float) i2);
    }

    public static final void e(in.swiggy.android.floatingcta.a aVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2041552548);
        int i3 = i2 | (i0Var.i(aVar) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            h1 h1VarD = androidx.compose.runtime.t.d(aVar.f50710f, i0Var, 0);
            TextStyleV2 textStyleV2 = ((Boolean) h1VarD.getValue()).booleanValue() ? TextStyleV2.SUBHEADING1_NEUTRAL_BOLD : TextStyleV2.BODY1_NEUTRAL_REGULAR;
            TextColor textColor = ((Boolean) h1VarD.getValue()).booleanValue() ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.k(n2.e(nVar, 1.0f), false, null, null, null, aVar.f50712h, 15), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_32dp), kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_12dp));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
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
            com.facebook.internal.x.g(aVar.f50706a, textStyleV2, textColor, com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD, androidx.compose.ui.node.f.f7794d, 1.0f, true), 1, null, 2, false, null, false, null, null, null, i0Var, 1597440, 0, 8096);
            if (aVar.f50709e.length() > 0) {
                i0Var.j0(45219824);
                n1.a(i0Var, n2.s(nVar, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.commonsui.ui.g.dimen_16dp)));
                com.facebook.internal.x.g(aVar.f50709e, textStyleV2, textColor, null, 1, null, 0, false, null, false, null, null, null, i0Var, 24576, 0, 8168);
                z = false;
            } else {
                z = false;
                i0Var.j0(39105818);
            }
            i0Var.s(z);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dls.compose.filterchip.c(aVar, i2, 18);
        }
    }

    public static final int e0(androidx.collection.a0 a0Var) {
        int iC;
        int i2 = a0Var.b;
        int iC2 = a0Var.c(0);
        while (a0Var.b != 0 && a0Var.c(0) == iC2) {
            a0Var.g(0, a0Var.d());
            a0Var.f(a0Var.b - 1);
            int i3 = a0Var.b;
            int i4 = i3 >>> 1;
            int i5 = 0;
            while (i5 < i4) {
                int iC3 = a0Var.c(i5);
                int i6 = (i5 + 1) * 2;
                int i7 = i6 - 1;
                int iC4 = a0Var.c(i7);
                if (i6 < i3 && (iC = a0Var.c(i6)) > iC4) {
                    if (iC <= iC3) {
                        break;
                    }
                    a0Var.g(i5, iC);
                    a0Var.g(i6, iC3);
                    i5 = i6;
                } else {
                    if (iC4 <= iC3) {
                        break;
                    }
                    a0Var.g(i5, iC4);
                    a0Var.g(i7, iC3);
                    i5 = i7;
                }
            }
        }
        return iC2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void f(androidx.compose.ui.q qVar, in.swiggy.android.dls.compose.minorActionButton.a aVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVarB;
        androidx.compose.foundation.c0 c0VarA;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1639491703);
        if ((((i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(aVar) ? 32 : 16)) & 19) == 18 && i0Var.I()) {
            i0Var.c0();
        } else {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            i0Var.j0(1849434622);
            Object objU = i0Var.U();
            int i3 = 1;
            if (objU == androidx.compose.runtime.l.f6605a) {
                int color = context.getColor(in.swiggy.android.dls.g.slateAlpha15);
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(in.swiggy.android.dls.f.specialButtonText, typedValue, true);
                int i4 = typedValue.data;
                objU = kotlin.collections.a0.j(Integer.valueOf(color), Integer.valueOf(color), Integer.valueOf(color), Integer.valueOf(color), Integer.valueOf(i4), Integer.valueOf(i4), Integer.valueOf(i4), Integer.valueOf(color), Integer.valueOf(color), Integer.valueOf(color));
                i0Var.t0(objU);
            }
            List list = (List) objU;
            i0Var.s(false);
            i0Var.j0(701493833);
            boolean z = aVar.f44444e;
            in.swiggy.android.dls.compose.minorActionButton.e eVar = aVar.f44441a;
            androidx.compose.ui.q qVarK = androidx.compose.ui.n.b;
            if (z) {
                androidx.compose.foundation.shape.f fVarC = C(false, i0Var);
                androidx.compose.animation.core.z zVar = androidx.compose.animation.core.a0.f2464d;
                list.getClass();
                zVar.getClass();
                qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.ui.j.a(qVarK, t1.a(), new in.swiggy.android.dls.compose.animatedBorder.a(list, zVar, fVarC)), 0.8f);
            }
            i0Var.s(false);
            androidx.compose.ui.q qVarThen = qVar.then(qVarK);
            qVarThen.getClass();
            in.swiggy.android.dls.compose.minorActionButton.b bVar = in.swiggy.android.dls.compose.minorActionButton.b.f44446a;
            boolean zEquals = bVar.equals(bVar);
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (zEquals) {
                qVarB = n2.b(124.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarThen);
            } else {
                if (!bVar.equals(in.swiggy.android.dls.compose.minorActionButton.c.f44447a) && !bVar.equals(in.swiggy.android.dls.compose.minorActionButton.d.f44448a)) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                qVarB = n2.b(91.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarThen);
            }
            androidx.compose.ui.q qVarThen2 = qVarThen.then(qVarB);
            i0Var.j0(701507299);
            if (!z) {
                i0Var.j0(-929906086);
                if (!eVar.equals(in.swiggy.android.dls.compose.minorActionButton.f.f44450c) && !eVar.equals(in.swiggy.android.dls.compose.minorActionButton.g.f44451c) && eVar.equals(in.swiggy.android.dls.compose.minorActionButton.h.f44452c)) {
                    i0Var.j0(281608028);
                    in.swiggy.android.dls.compose.theme.z zVar2 = (in.swiggy.android.dls.compose.theme.z) i0Var.k(in.swiggy.android.dls.compose.theme.a0.f44656a);
                    i0Var.s(false);
                    zVar2.getClass();
                    f2 = 4.0f;
                }
                i0Var.s(false);
            }
            float f3 = f2;
            i0Var.s(false);
            i0Var.j0(-768163248);
            long j2 = eVar.f44449c;
            i0Var.s(false);
            androidx.compose.foundation.shape.f fVarC2 = C(z, i0Var);
            i0Var.j0(701516160);
            if (z) {
                c0VarA = null;
            } else {
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                c0VarA = com.facebook.appevents.j.a(wVar.w1(), 1.0f);
            }
            i0Var.s(false);
            kotlin.jvm.internal.u.b(qVarThen2, fVarC2, j2, 0L, c0VarA, f3, androidx.compose.runtime.internal.g.d(-40290867, new t8(aVar, i3), i0Var), i0Var, 1572864, 8);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.customisationsheets.sheets.viewmodels.h(qVar, aVar, i2, 3);
        }
    }

    public static final Location f0(LatLng latLng) {
        latLng.getClass();
        Location location = new Location("Darth");
        location.setLatitude(latLng.f21233a);
        location.setLongitude(latLng.b);
        return location;
    }

    public static final void g(androidx.compose.ui.q qVar, in.swiggy.android.dls.compose.minorActionButton.i iVar, in.swiggy.android.dls.compose.minorActionButton.e eVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-342176211);
        int i3 = (i0Var.g(qVar) ? 4 : 2) | i2 | (i0Var.g(iVar) ? 32 : 16) | (i0Var.g(eVar) ? 256 : 128);
        if ((i3 & 147) == 146 && i0Var.I()) {
            i0Var.c0();
        } else {
            iVar.getClass();
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(iVar.f44453a, iVar.b, qVar, null, false, i0Var, (i3 << 6) & 896, 0);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(qVar, iVar, eVar, i2, 18);
        }
    }

    public static final androidx.compose.ui.text.f g0(androidx.compose.ui.text.f fVar) {
        Object obj = fVar.f8400a;
        obj.getClass();
        String str = ((androidx.compose.ui.text.u0) obj).f8679a;
        return new androidx.compose.ui.text.f(fVar.f8402d, fVar.b, fVar.f8401c, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static final void h(in.swiggy.android.track.v4.data.trackactions.c cVar, androidx.compose.runtime.m mVar, int i2) {
        ?? r0;
        boolean z;
        cVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(148990944);
        int i3 = i2 | (i0Var.i(cVar) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 8.0f, 2);
            com.google.android.gms.dynamite.f.c0(i0Var).getClass();
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVarO, androidx.compose.foundation.shape.g.b(12.0f)), com.google.android.gms.dynamite.f.b0(i0Var).l1(), androidx.compose.ui.graphics.i0.b);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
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
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            n1.a(i0Var, n2.g(nVar, 14.0f));
            i0Var.j0(-1442019407);
            Iterator it = cVar.f66701a.iterator();
            while (it.hasNext()) {
                a((in.swiggy.android.track.v4.data.trackactions.d) it.next(), i0Var, 0);
            }
            i0Var.s(false);
            String str = cVar.b;
            if (str == null) {
                i0Var.j0(-1752807849);
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(-1752807848);
                androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 17.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), cVar.f66703d, null, 6);
                z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6881d, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarC);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                z = true;
                com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_BOLD, cVar.f66702c, androidx.compose.foundation.layout.k.n(nVar, 15.0f, 10.0f, 15.0f, 12.0f), 0, null, 0, false, null, false, null, null, null, i0Var, 48, 0, 8176);
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.s(z);
            r0 = z;
        } else {
            r0 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.track.v4.ui.orderinfo.widgets.d(cVar, i2, r0);
        }
    }

    public static final void i(final long j2, long j3, androidx.compose.runtime.m mVar, final int i2) {
        long j4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-403738571);
        int i3 = i2 | (i0Var.f(j2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            int i4 = 2;
            h0 h0VarB = u1.b(u1.h("loader", i0Var, 0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1080.0f, androidx.compose.animation.core.c.d(6, 0L, androidx.compose.animation.core.c.i(1332, 0, androidx.compose.animation.core.a0.f2464d, 2), null), "rotation", i0Var, 29112, 0);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            j4 = j3;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(n2.e(nVar, 1.0f), j4, androidx.compose.ui.graphics.i0.b), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 28.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 100.0f, 5);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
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
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarO2 = n2.o(nVar, 36.0f);
            boolean zG = i0Var.g(h0VarB);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = new in.swiggy.android.widget.menu.header.compose.s(h0VarB, i4);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarO2, (Function1) objU);
            boolean z = (i3 & 112) == 32;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new in.swiggy.android.widget.grid.open.item.v4.compose.o(j2, 8);
                i0Var.t0(objU2);
            }
            androidx.compose.foundation.f2.c(qVarH, (Function1) objU2, i0Var, 0);
            i0Var.s(true);
        } else {
            j4 = j3;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            final long j5 = j4;
            y1VarW.f6839d = new Function2(i2, j2, j5) { // from class: in.swiggy.android.widget.pagination.compose.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ long f76081a;
                public final /* synthetic */ long b;

                {
                    this.f76081a = j2;
                    this.b = j5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(391);
                    b0.i(this.f76081a, this.b, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x0097  */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:68:0x016f  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void j(in.swiggy.android.compose.search.suggestion.r rVar, in.swiggy.android.widget.compose.factory.a aVar, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        boolean z;
        y1 y1VarW;
        androidx.compose.ui.q qVar3;
        androidx.compose.ui.q qVarL;
        rVar.getClass();
        aVar.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1910767396);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? i0Var.g(rVar) : i0Var.i(rVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function0) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i5 != 0) {
                    qVar3 = androidx.compose.ui.n.b;
                } else {
                    qVar3 = qVar2;
                }
                qVarL = in.swiggy.android.widget.compose.kit.e.l(qVar3);
                if (!rVar.equals(in.swiggy.android.compose.search.suggestion.n.f37594a) || (rVar instanceof in.swiggy.android.compose.search.suggestion.l)) {
                    i0Var.j0(-1998523759);
                    androidx.compose.foundation.layout.r.a(in.swiggy.android.compose.search.screen.a.j(qVarL.then(n2.f3607c), function0), i0Var, 0);
                    i0Var.s(false);
                } else if (rVar instanceof in.swiggy.android.compose.search.suggestion.p) {
                    i0Var.j0(-1998517725);
                    in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.suggestion.p) rVar).b, aVar, in.swiggy.android.compose.search.screen.a.j(qVarL.then(n2.f3607c), function0), null, i0Var, i4 & 112, 8);
                    i0Var.s(false);
                } else if (rVar instanceof in.swiggy.android.compose.search.suggestion.o) {
                    i0Var.j0(-1998503396);
                    in.swiggy.android.widget.slot.list.compose.b.a(((in.swiggy.android.compose.search.suggestion.o) rVar).b, aVar, in.swiggy.android.compose.search.screen.a.j(androidx.compose.foundation.layout.k.o(qVarL.then(n2.f3607c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, x(rVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), function0), null, i0Var, i4 & 112, 8);
                    i0Var.s(false);
                } else {
                    if (!(rVar instanceof in.swiggy.android.compose.search.suggestion.m)) {
                        throw defpackage.w.y(-1998525872, i0Var, false);
                    }
                    i0Var.j0(-1826232386);
                    in.swiggy.android.compose.search.suggestion.m mVar2 = (in.swiggy.android.compose.search.suggestion.m) rVar;
                    i0Var.g0(-1998493018, Long.valueOf(mVar2.f37592a));
                    com.google.android.gms.ads.y.f(mVar2.b, aVar, in.swiggy.android.compose.search.screen.a.j(androidx.compose.foundation.layout.k.o(qVarL.then(n2.f3607c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, x(rVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), function0), g0.a(0, 0, i0Var, 3), null, null, null, i0Var, i4 & 112, 112);
                    i0Var = i0Var;
                    i0Var.s(false);
                    i0Var.s(false);
                }
                qVar2 = qVar3;
            } else {
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new q1(rVar, aVar, function0, qVar2, i2, i3, 4);
            }
        }
        i4 |= 3072;
        qVar2 = qVar;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i5 != 0) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                qVar3 = qVar2;
            }
            qVarL = in.swiggy.android.widget.compose.kit.e.l(qVar3);
            if (rVar.equals(in.swiggy.android.compose.search.suggestion.n.f37594a)) {
                i0Var.j0(-1998523759);
                androidx.compose.foundation.layout.r.a(in.swiggy.android.compose.search.screen.a.j(qVarL.then(n2.f3607c), function0), i0Var, 0);
                i0Var.s(false);
            } else {
                i0Var.j0(-1998523759);
                androidx.compose.foundation.layout.r.a(in.swiggy.android.compose.search.screen.a.j(qVarL.then(n2.f3607c), function0), i0Var, 0);
                i0Var.s(false);
            }
            qVar2 = qVar3;
        } else {
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(rVar, aVar, function0, qVar2, i2, i3, 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    public static final void k(String str, String str2, String str3, String str4, String str5, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        List listJ;
        long jN;
        str.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1354894342);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.g(str2) ? 32 : 16) | (i0Var2.g(str3) ? 256 : 128) | (i0Var2.g(str4) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.g(str5) ? 16384 : 8192);
        if (i0Var2.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.graphics.a0 a0VarI = in.swiggy.android.instamart_widgets.di.b.I(str4);
            if (a0VarI != null) {
                long j2 = a0VarI.f7017a;
                listJ = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(j2), new androidx.compose.ui.graphics.a0(j2));
                if (listJ == null) {
                    listJ = EmptyList.f87280a;
                }
            } else {
                listJ = EmptyList.f87280a;
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            List listJ2 = listJ;
            if (listJ2.isEmpty()) {
                listJ2 = kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(in.swiggy.android.composer.utils.c.f39027a), new androidx.compose.ui.graphics.a0(in.swiggy.android.composer.utils.c.b), new androidx.compose.ui.graphics.a0(in.swiggy.android.composer.utils.c.f39028c));
            }
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.c(qVarE, new m0(0, 0L, 9187343241974906880L, null, listJ2), androidx.compose.foundation.shape.g.b(12.0f), 4));
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            Spanned spannedFromHtml = Html.fromHtml(kotlin.text.x.t(kotlin.text.x.t(str, "<del>", "<strike>", false), "</del>", "</strike>", false), 63);
            spannedFromHtml.getClass();
            androidx.compose.ui.text.h hVarE = in.swiggy.android.composer.utils.a.e(true, spannedFromHtml);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str2 != null ? 8.0f : 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str2 != null ? 2.0f : 20.0f, 5);
            i0Var2.j0(1076531830);
            z2 z2Var = l0.f44793a;
            in.swiggy.android.dls.compose.theme.g0 g0Var = (in.swiggy.android.dls.compose.theme.g0) i0Var2.k(z2Var);
            i0Var2.s(false);
            b1 b1Var = g0Var.w;
            androidx.compose.ui.graphics.a0 a0VarI2 = in.swiggy.android.instamart_widgets.di.b.I(str3);
            in.swiggy.android.commons.utils.c.q(hVarE, qVarO, 0L, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 2, false, 1, 0, null, null, b1.b(b1Var, a0VarI2 != null ? a0VarI2.f7017a : androidx.compose.ui.graphics.a0.f7009e, 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var2, 0, 3120, 382460);
            i0Var = i0Var2;
            if (str2 == null) {
                i0Var.j0(-1353949493);
            } else {
                i0Var.j0(-1353949492);
                androidx.compose.ui.graphics.a0 a0VarI3 = in.swiggy.android.instamart_widgets.di.b.I(str5);
                if (a0VarI3 == null) {
                    i0Var.j0(-917417028);
                    jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-917420221);
                    i0Var.s(false);
                    jN = a0VarI3.f7017a;
                }
                androidx.compose.ui.text.h hVarA = androidx.compose.ui.text.i.a(str2, new s0(jN, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534), null);
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7);
                i0Var.j0(1076531830);
                in.swiggy.android.dls.compose.theme.g0 g0Var2 = (in.swiggy.android.dls.compose.theme.g0) i0Var.k(z2Var);
                i0Var.s(false);
                in.swiggy.android.commons.utils.c.q(hVarA, qVarO2, 0L, 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 2, false, 1, 0, null, null, g0Var2.r, false, i0Var, 48, 3120, 382460);
                i0Var = i0Var;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.landing.floatingbottom.a(i2, str, str2, str3, str4, str5);
        }
    }

    public static ConfigParameters l(com.payu.threeDS2.config.a aVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        ConfigParameters configParameters = new ConfigParameters();
        configParameters.f27186a = new HashMap();
        configParameters.b = "eyJ4NWMiOlsiTUlJRGVqQ0NBbUtnQXdJQkFnSUVYUURURkRBTkJna3Foa2lHOXcwQkFRc0ZBREJcL01Rc3dDUVlEVlFRR0V3SkpUakVTTUJBR0ExVUVDQXdKUzJGeWJtRjBZV3RoTVJJd0VBWURWUVFIREFsQ1pXNW5ZV3gxY25VeERqQU1CZ05WQkFvTUJYZHBZbTF2TVJRd0VnWURWUVFMREF0RmJtZHBibVZsY21sdVp6RWlNQ0FHQTFVRUF3d1pkMmxpYlc4dGMzUmhaMmx1WnkxelpHc3RiR2xqWlc1elpUQWVGdzB4T1RBMk1USXhNREkxTWpSYUZ3MHlOREEyTVRJeE1ESTFNalJhTUg4eEN6QUpCZ05WQkFZVEFrbE9NUkl3RUFZRFZRUUlEQWxMWVhKdVlYUmhhMkV4RWpBUUJnTlZCQWNNQ1VKbGJtZGhiSFZ5ZFRFT01Bd0dBMVVFQ2d3RmQybGliVzh4RkRBU0JnTlZCQXNNQzBWdVoybHVaV1Z5YVc1bk1TSXdJQVlEVlFRRERCbDNhV0p0YnkxemRHRm5hVzVuTFhOa2F5MXNhV05sYm5ObE1JSUJJakFOQmdrcWhraUc5dzBCQVFFRkFBT0NBUThBTUlJQkNnS0NBUUVBMW9KTDcxWlVGbUxkaFwvcTNiZnpheXBVUGcxRlpQQ1NkSHZ2cGJJNXJcL2JZXC84UFo5WE9DN00xV2FhcWxxQXM2a2FiMjdpTFZvZXhHSkt5alhVNmNlWjZTbzlqWkhCb2xGenptK3FDRm11U0h4UEVLUERPXC9pcWQxNWVpdEswQ1wvUlFNWmJya1ZwdkpWSzhpM2hVY2YrYkljbFZTdmdVVVp4bkhKVUxsUDNPQitQS2lcL3ZuMWtIWXpPRjBDTFJTZmZtXC8yWFZRaWhvbDF1M2tRRzl4UkFVd3dvMzVWQUtOSnJQZmprMjdSVTVPSUxVQ1hPSTA5SlNWZkIxRWh2VUw1VTFFeHF1aFRhbm1ITEdkMG5cLzNyZ04rTGo1RFNtYUhpNHd3dFFBRnJEZlhMNFZRTG1SalV3a01KTGtDa2dqbWgrU2l6cDFIYUFEMDFjcXNkTzc5Wm5FcndJREFRQUJNQTBHQ1NxR1NJYjNEUUVCQ3dVQUE0SUJBUUFRN1pVTTY5aW82NUlrbTRmT0U0blVxYWJ6SWQ5WG1qY1NsWDdReFl4aFl6RkpkdFJ2NFN3RUo2Z3pvR3lkYTZcL1lsN0lmQXVsTUxadTU0d0dZWG5Sd0oxcGVpK2Q3VWdDM250b3RQMHZXV21hTHhpMzFUVzg4ZEhBWTNYeHB3MDRhVjA3YXYyc0laOFptZFBDMDhoKzBBbzI4WkxFeXZLZ2RnUFVCbHNoRms0TU13ZUJhTEtTNHBxSWppdnFJZldjVlI2UkV1dUpsY2QxM2w1SHRyWnlwXC9XUGM2Q2pXa1RGQjBja01jWVB6UUQzZ2ZubFlDSnVvcjVOWlpCMDV3d2hIampSK0U2RzZZUmJVSU1ZZFZoTWFZNkc2RzBlZ2tZR3lld1RmcVwvWjdnczg2QnZ4Qk1xdHB6Q0VjYXJZeTVVZGkwYU1uRjQrV3FVallkZFJxXC9VSHEiXSwiYWxnIjoiUFMyNTYifQ.eyJpc3N1ZXIiOiAid3d3LndpYm1vLmNvbSIsImlzc3VlZFRvIjogIlBheSBVIiwiZGF0ZU9mSXNzdWUiOiAiMjAxOS0wNy0wOVQxMDoyMjoyMCswMDowMCIsImV4cGlyeURhdGUiOiAiMjAyMS0wOS0wN1QwMDowMDowMCswMDowMCJ9.tl9_8gktZR1o4TPAIM5MKtMIr11wJneLHL19e2gaoZ409pVaW9K0GfAgW9NLRRmZcDq29tQ3ZgSG4s1qAOCIfWfOw5kqO9Co2YCOx5o3nfetgcpGuj7IqS7UpE9ivfroEoTvxIRCfzuwkuAjQssgy8DW7e9AcSxEIqHCZCrQbFYhme-DKvUfGMQxFTTkam3zoOWweOWvHWTSVbdykEhCV9Hp8YVWik7AHmstU3vT11dG7jy1WNJE-nNdJThwVk5P-QgfIZAiLPkEZh3BbCgJjEarcr_yHKA6exJ4zElfLbUSJEu1lY4iYsq27pi-bhnpmDVqQvDgccG-b_Xb-fIZ8A";
        configParameters.a("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAkgASyOWgJ3/AsqZ/7ChExPlN3t2K7mM1JKjaRDB9LDzKQgFtVd98YpJZuUdEt2RThM85Zi9trUco12gev1iVGuumo0c9g4mPPu8eQnDCTVZcKkujhk5Zr1xjsT1yFc+ocQrAG+5iku3J6RqZI1Q/znuLvGZnlK3D1inXh/nuQX3lqdiHpYfPaVOLaSfOD5T05S42d0y2tjrrRS7DARMXK+IqVpxHG6ZM7wDwUQAQVWW5FkwPYlTPb+TFyCRs1w7EFSRDoMZv5MkF3jtybTcrWDmkOrEIvs/YBd9qZT94bK1ENoydxwp2Zjsqx5fLUFsYQCDGf1h6IKbxBrn4teHsgQIDAQAB.RSA", "A000000003");
        configParameters.a("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEApotEmif0j2SO+1jkga0shPNCO1QnRhuWIZ+qlAPlGyR+cjT446cnQk/8fPtty2i5Hr2jsVXj8dYOc/M16Npe53xcMywiRKzdVkinrFq2kvrs8I6a8EMOVPbJZezMmHDzd4X0sRYQ9yEMA9/DsMrjY+lmKCOvhKuvvhpP20DS3v23I0oeJtR+bsYMBnx9okVXBOnNziF/yOoT9V21eG6W14zje/p2wS+q43OK5+by00gz38GiacP5dsfxzepmfXlhuVDy193Cv0UR/TLRW/E1P/AYNZTmBgjmO5zNO8Xx6RWyJKt56W1a01LB/nf36BVyGWnfHiPreCPeee17rB/9UwIDAQAB.RSA", "m0001");
        configParameters.f27187c = in.swiggy.android.commons.utils.c.b;
        configParameters.f27189e = aVar.f25239c;
        configParameters.f27188d = aVar.f25240d;
        boolean z = aVar.f25242f;
        String str7 = aVar.f25241e;
        configParameters.f27190f = z;
        configParameters.f27191g = str7;
        if (aVar.f25246j) {
            String str8 = aVar.f25244h;
            String str9 = aVar.f25243g;
            if (str8 == null || kotlin.text.w.f(str8) == null || Double.parseDouble(str8) < 1.0d) {
                throw new InvalidInputException(PayU3DS2ErrorConstants.INVALID_AMOUNT);
            }
            String string = str9 != null ? StringsKt.u0(str9).toString() : null;
            if (string == null || string.length() == 0) {
                throw new InvalidInputException(PayU3DS2ErrorConstants.INVALID_MERCHANT_NAME);
            }
            configParameters.f27192h = aVar.f25246j;
            configParameters.n = aVar.f25247k;
            configParameters.f27193i = aVar.f25243g;
            String str10 = aVar.f25244h;
            List listSplit$default = str10 != null ? StringsKt__StringsKt.split$default(str10, new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null) : null;
            listSplit$default.getClass();
            String str11 = (String) listSplit$default.get(0);
            if (listSplit$default.size() > 1 && !Intrinsics.e(listSplit$default.get(1), "")) {
                String str12 = aVar.f25244h;
                str11 = String.format(ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Arrays.copyOf(new Object[]{str12 != null ? Double.valueOf(Double.parseDouble(str12)) : null}, 1));
            }
            configParameters.f27194j = aVar.f25245i.getValue() + str11;
            androidx.camera.core.imagecapture.k kVar = aVar.f25248l;
            String string2 = (kVar == null || (str6 = (String) kVar.f1367e) == null) ? null : StringsKt.u0(str6).toString();
            if (string2 == null || string2.length() == 0) {
                str = PayU3DS2Constants.OTP_SENT_DEFAULT_MESSAGE;
            } else {
                androidx.camera.core.imagecapture.k kVar2 = aVar.f25248l;
                str = kVar2 != null ? (String) kVar2.f1367e : null;
            }
            configParameters.f27195k = str;
            androidx.camera.core.imagecapture.k kVar3 = aVar.f25248l;
            String string3 = (kVar3 == null || (str5 = (String) kVar3.f1365c) == null) ? null : StringsKt.u0(str5).toString();
            if (string3 != null && string3.length() != 0) {
                androidx.camera.core.imagecapture.k kVar4 = aVar.f25248l;
                configParameters.o = kVar4 != null ? (String) kVar4.f1365c : null;
            }
            androidx.camera.core.imagecapture.k kVar5 = aVar.f25248l;
            String string4 = (kVar5 == null || (str4 = (String) kVar5.f1366d) == null) ? null : StringsKt.u0(str4).toString();
            if (string4 != null && string4.length() != 0) {
                androidx.camera.core.imagecapture.k kVar6 = aVar.f25248l;
                configParameters.p = kVar6 != null ? (String) kVar6.f1366d : null;
            }
            androidx.camera.core.imagecapture.k kVar7 = aVar.f25248l;
            String string5 = (kVar7 == null || (str3 = (String) kVar7.b) == null) ? null : StringsKt.u0(str3).toString();
            if (string5 != null && string5.length() != 0) {
                androidx.camera.core.imagecapture.k kVar8 = aVar.f25248l;
                configParameters.f27196l = kVar8 != null ? (String) kVar8.b : null;
            }
            androidx.camera.core.imagecapture.k kVar9 = aVar.f25248l;
            String string6 = (kVar9 == null || (str2 = (String) kVar9.f1368f) == null) ? null : StringsKt.u0(str2).toString();
            if (string6 != null && string6.length() != 0) {
                androidx.camera.core.imagecapture.k kVar10 = aVar.f25248l;
                configParameters.f27197m = kVar10 != null ? (String) kVar10.f1368f : null;
                return configParameters;
            }
        }
        return configParameters;
    }

    public static void m(int i2, int i3) {
        String strQ;
        if (i2 < 0 || i2 >= i3) {
            if (i2 < 0) {
                strQ = k.a.q("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2));
            } else {
                if (i3 < 0) {
                    com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i3, "negative size: "));
                    return;
                }
                strQ = k.a.q("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i2), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strQ);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final float n(androidx.compose.runtime.m mVar) {
        d0 d0Var;
        float f2;
        i0 i0Var = (i0) mVar;
        i0Var.j0(1937405972);
        in.swiggy.android.dls.compose.minorActionButton.b bVar = in.swiggy.android.dls.compose.minorActionButton.b.f44446a;
        if (bVar.equals(bVar)) {
            i0Var.j0(2126305370);
            i0Var.j0(1043118094);
            com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (d0) i0Var.k(e0.f44707a), false);
            f2 = 8.0f;
        } else {
            if (bVar.equals(in.swiggy.android.dls.compose.minorActionButton.c.f44447a)) {
                i0Var.j0(2126307355);
                i0Var.j0(1043118094);
                d0Var = (d0) i0Var.k(e0.f44707a);
            } else {
                if (!bVar.equals(in.swiggy.android.dls.compose.minorActionButton.d.f44448a)) {
                    throw defpackage.w.y(2126303145, i0Var, false);
                }
                i0Var.j0(2126309403);
                i0Var.j0(1043118094);
                d0Var = (d0) i0Var.k(e0.f44707a);
            }
            com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, d0Var, false);
            f2 = 4.0f;
        }
        i0Var.s(false);
        return f2;
    }

    public static final void o(androidx.collection.a0 a0Var, int i2) {
        if (a0Var.b == 0 || !(a0Var.c(0) == i2 || a0Var.c(a0Var.b - 1) == i2)) {
            int i3 = a0Var.b;
            a0Var.a(i2);
            while (i3 > 0) {
                int i4 = ((i3 + 1) >>> 1) - 1;
                int iC = a0Var.c(i4);
                if (i2 <= iC) {
                    break;
                }
                a0Var.g(i3, iC);
                i3 = i4;
            }
            a0Var.g(i3, i2);
        }
    }

    public static void p(com.google.android.gms.maps.model.e eVar, LatLng latLng, int i2) {
        long j2 = (i2 & 2) != 0 ? 600L : 300L;
        eVar.getClass();
        if (latLng != null) {
            LatLng latLngA = eVar.a();
            latLngA.getClass();
            float fT = t(latLngA, latLng);
            try {
                float fZze = eVar.f21305a.zze();
                ValueAnimator valueAnimator = new ValueAnimator();
                valueAnimator.addUpdateListener(new in.swiggy.android.swiggylocation.c(eVar, fZze, fT, 1));
                valueAnimator.setFloatValues(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                valueAnimator.setDuration(j2);
                valueAnimator.start();
            } catch (RemoteException e2) {
                com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            }
        }
    }

    public static final void q(com.google.android.gms.maps.model.e eVar, LatLng latLng, long j2, Function0 function0) {
        com.google.android.gms.maps.model.e eVar2;
        LatLng latLng2;
        eVar.getClass();
        if (latLng == null || Intrinsics.e(eVar.a(), latLng)) {
            return;
        }
        try {
            LatLng latLngA = eVar.a();
            latLngA.getClass();
            in.swiggy.android.mxn_common.helpers.b bVar = new in.swiggy.android.mxn_common.helpers.b(5);
            ValueAnimator valueAnimator = new ValueAnimator();
            eVar2 = eVar;
            latLng2 = latLng;
            try {
                valueAnimator.addUpdateListener(new in.swiggy.android.swiggylocation.b(eVar2, bVar, latLngA, latLng2, 0));
                valueAnimator.addListener(new in.swiggy.android.menu.adapter.d(3, function0));
                valueAnimator.setFloatValues(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                valueAnimator.setDuration(j2);
                valueAnimator.start();
                try {
                    float fZze = eVar2.f21305a.zze();
                    float fT = t(latLngA, latLng2);
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    valueAnimator2.addUpdateListener(new in.swiggy.android.swiggylocation.c(eVar2, fZze, fT, 0));
                    valueAnimator2.setFloatValues(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    valueAnimator2.setDuration(j2);
                    valueAnimator2.start();
                } catch (RemoteException e2) {
                    throw new RuntimeRemoteException(e2);
                }
            } catch (Throwable th) {
                th = th;
                in.swiggy.android.commons.utils.w.l("LocationExtensions", th);
                LatLng latLngA2 = eVar2.a();
                latLngA2.getClass();
                eVar2.f(t(latLngA2, latLng2));
                eVar2.e(latLng2);
            }
        } catch (Throwable th2) {
            th = th2;
            eVar2 = eVar;
            latLng2 = latLng;
        }
    }

    public static final void r(DlsTextView dlsTextView, CharSequence charSequence) {
        String string;
        dlsTextView.getClass();
        if (dlsTextView != null) {
            dlsTextView.setText(charSequence);
            if (charSequence == null || (string = charSequence.toString()) == null) {
                string = "";
            }
            int length = new Regex("[^0-9]").replace(string, "").length();
            float f2 = dlsTextView.getContext().getResources().getDisplayMetrics().density;
            if (length <= 3) {
                int i2 = (int) (35.0f * f2);
                int i3 = (int) (19.0f * f2);
                dlsTextView.setPadding(0, 0, 0, 0);
                dlsTextView.setMinWidth(i2);
                ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    return;
                }
                layoutParams.width = i2;
                layoutParams.height = i3;
                dlsTextView.setLayoutParams(layoutParams);
                return;
            }
            int i4 = (int) (19.0f * f2);
            int dimensionPixelSize = dlsTextView.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_4_5dp);
            dlsTextView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            dlsTextView.setMinWidth(0);
            dlsTextView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
            ViewGroup.LayoutParams layoutParams2 = dlsTextView.getLayoutParams();
            if (layoutParams2 == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams2.width = dlsTextView.getMeasuredWidth();
            layoutParams2.height = i4;
            dlsTextView.setLayoutParams(layoutParams2);
        }
    }

    public static String s(String str, boolean z) {
        String queryParameter;
        Boolean boolQ0;
        str.getClass();
        Uri uri = Uri.parse(str);
        boolean z2 = true;
        if (!kotlin.text.x.q(uri.getQueryParameter(CollectionLinkProcessor.THEME), "dineout", true) || (queryParameter = uri.getQueryParameter("darkTheme")) == null || (boolQ0 = StringsKt.q0(queryParameter)) == null) {
            return str;
        }
        boolean zBooleanValue = boolQ0.booleanValue();
        if (!z && zBooleanValue) {
            z2 = false;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : queryParameterNames) {
            if (!Intrinsics.e((String) obj, "darkTheme")) {
                arrayList.add(obj);
            }
        }
        for (String str2 : arrayList) {
            List<String> queryParameters = uri.getQueryParameters(str2);
            queryParameters.getClass();
            Iterator<T> it = queryParameters.iterator();
            while (it.hasNext()) {
                builderClearQuery.appendQueryParameter(str2, (String) it.next());
            }
        }
        if (z2) {
            builderClearQuery.appendQueryParameter("darkTheme", String.valueOf(z));
        }
        String string = builderClearQuery.build().toString();
        string.getClass();
        return string;
    }

    public static final float t(LatLng latLng, LatLng latLng2) {
        float fBearingTo;
        latLng.getClass();
        Location locationF0 = f0(latLng);
        Location locationF1 = latLng2 != null ? f0(latLng2) : null;
        if (locationF1 == null) {
            fBearingTo = 0.0f;
        } else {
            fBearingTo = locationF0.bearingTo(locationF1);
            if (fBearingTo < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fBearingTo += 360.0f;
            }
        }
        return fBearingTo < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? fBearingTo + 360.0f : fBearingTo;
    }

    public static void u(int i2, int i3, int i4) {
        String strB;
        if (i2 < 0 || i3 < i2 || i3 > i4) {
            if (i2 < 0 || i2 > i4) {
                strB = B(i2, i4, "start index");
            } else {
                strB = (i3 < 0 || i3 > i4) ? B(i3, i4, "end index") : k.a.q("end index (%s) must not be less than start index (%s)", Integer.valueOf(i3), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strB);
        }
    }

    public static final void v(AnimatorSet animatorSet) {
        animatorSet.getClass();
        animatorSet.removeAllListeners();
        animatorSet.end();
        animatorSet.cancel();
    }

    public static Headers w(Headers headers, Headers headers2) {
        Headers.Builder builder = new Headers.Builder();
        int size = headers.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3 + 1;
            String strName = headers.name(i3);
            String strValue = headers.value(i3);
            if ((!"Warning".equalsIgnoreCase(strName) || !kotlin.text.x.x(strValue, "1", false)) && (Constants.Network.CONTENT_LENGTH_HEADER.equalsIgnoreCase(strName) || "Content-Encoding".equalsIgnoreCase(strName) || Constants.Network.CONTENT_TYPE_HEADER.equalsIgnoreCase(strName) || !M(strName) || headers2.get(strName) == null)) {
                builder.add(strName, strValue);
            }
            i3 = i4;
        }
        int size2 = headers2.size();
        while (i2 < size2) {
            int i5 = i2 + 1;
            String strName2 = headers2.name(i2);
            if (!Constants.Network.CONTENT_LENGTH_HEADER.equalsIgnoreCase(strName2) && !"Content-Encoding".equalsIgnoreCase(strName2) && !Constants.Network.CONTENT_TYPE_HEADER.equalsIgnoreCase(strName2) && M(strName2)) {
                builder.add(strName2, headers2.value(i2));
            }
            i2 = i5;
        }
        return builder.build();
    }

    public static final float x(in.swiggy.android.compose.search.suggestion.r rVar) {
        rVar.getClass();
        int i2 = 12;
        if (!(rVar instanceof in.swiggy.android.compose.search.suggestion.m)) {
            if (rVar instanceof in.swiggy.android.compose.search.suggestion.o) {
                if (!((in.swiggy.android.compose.search.suggestion.o) rVar).f37596c) {
                }
            } else if (!Intrinsics.e(rVar, in.swiggy.android.compose.search.suggestion.n.f37594a) && !(rVar instanceof in.swiggy.android.compose.search.suggestion.l) && !(rVar instanceof in.swiggy.android.compose.search.suggestion.p)) {
                androidx.work.impl.model.p.j();
                return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            i2 = 0;
        } else if (!((in.swiggy.android.compose.search.suggestion.m) rVar).f37593c) {
            i2 = 0;
        }
        return i2;
    }

    public static androidx.collection.a0 y() {
        return new androidx.collection.a0();
    }

    public static androidx.emoji2.text.s z(Context context) {
        ProviderInfo providerInfo;
        androidx.core.provider.d dVar;
        ApplicationInfo applicationInfo;
        int i2 = 10;
        in.swiggy.android.discovery.sheets.a cVar = Build.VERSION.SDK_INT >= 28 ? new androidx.emoji2.text.c(i2) : new in.swiggy.android.discovery.sheets.a(i2);
        PackageManager packageManager = context.getPackageManager();
        in.swiggy.android.feature.logout.a.n(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            dVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrE = cVar.E(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrE) {
                    arrayList.add(signature.toByteArray());
                }
                dVar = new androidx.core.provider.d(str, str2, "emojicompat-emoji-font", null, null, Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e2) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e2);
                dVar = null;
            }
        }
        if (dVar == null) {
            return null;
        }
        return new androidx.emoji2.text.s(new androidx.emoji2.text.r(context, dVar));
    }
}
