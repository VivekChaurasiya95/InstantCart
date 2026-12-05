package com.facebook.appevents.cloudbridge;

import android.app.Application;
import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.camera2.internal.d2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.f1;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.r0;
import androidx.fragment.app.Fragment;
import androidx.navigation.c0;
import com.facebook.FacebookSdkNotInitializedException;
import com.facebook.LoggingBehavior;
import com.facebook.r;
import com.google.android.gms.common.api.internal.e0;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.moengage.core.internal.model.cryptography.CryptographyAlgorithm;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.q;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.SizeMultiplier;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.nux.utils.FraudDetectionUtils$ClonedAppStrings;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.LottieStyle;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.u;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.g1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.v1;
import okhttp3.HttpUrl;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f15952a;
    public static final /* synthetic */ int b = 0;

    public static void A(AppCompatActivity appCompatActivity) {
        ComponentCallbacks2 application = appCompatActivity.getApplication();
        if (!(application instanceof dagger.android.d)) {
            kotlinx.io.a.s(w.m(application.getClass().getCanonicalName(), " does not implement ", dagger.android.d.class.getCanonicalName()));
            return;
        }
        dagger.android.d dVar = (dagger.android.d) application;
        dagger.android.b bVarT = dVar.t();
        com.facebook.appevents.internal.e.g(bVarT, "%s.androidInjector() returned null", dVar.getClass());
        bVarT.inject(appCompatActivity);
    }

    public static boolean C(String str) {
        String strT;
        List<String> listPathSegments;
        String strHost;
        String strSubstring = "";
        if (str == null) {
            str = "";
        }
        if (x.x(str, "swiggy://", false)) {
            strT = x.t(str, "swiggy://", "https://www.swiggy.com/", false);
        } else if (x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (x.x(str, "toing://", false)) {
            strT = x.t(str, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = x.x(str, "instamart://", false) ? x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (x.x(str, "swiggy://", false) || x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || x.x(str, "instamart://", false) || x.x(str, "swiggydiners://", false) || x.x(str, "toing://", false)) {
            try {
                int length = str.length();
                int iQ = StringsKt.Q(str, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = str.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        }
                        i4++;
                    }
                    strSubstring = str.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null && (strHost = httpUrlV.getHost()) != null) {
            strSubstring = strHost;
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
            a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        return strSubstring.equals("restaurantList");
    }

    public static boolean D(String str) {
        if (str == null) {
            str = "";
        }
        return StringsKt.K(str, "swiggy://home", false);
    }

    public static final boolean E(String str) {
        Object obj = q.f24490a;
        t tVarB = str != null ? q.b(str) : q.f24491c;
        return tVarB != null && com.moengage.core.internal.h.a(tVarB).f24509c.f24338a;
    }

    public static final void F(TextView textView) {
        textView.getClass();
        textView.setPaintFlags(textView.getPaintFlags() | 8);
    }

    public static boolean G(Function1 function1, in.swiggy.android.nux.feature.fraudDetection.d dVar) {
        String str = Build.MODEL;
        str.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        String upperCase = str.toUpperCase(locale);
        upperCase.getClass();
        int i2 = 0;
        if (dVar == null || !dVar.f60587a) {
            return upperCase.equals(FraudDetectionUtils$ClonedAppStrings.VMOS.getValue()) || upperCase.equals(FraudDetectionUtils$ClonedAppStrings.VMOSDash.getValue());
        }
        if (!upperCase.equals(FraudDetectionUtils$ClonedAppStrings.VMOS.getValue()) && !upperCase.equals(FraudDetectionUtils$ClonedAppStrings.VMOSDash.getValue())) {
            List list = dVar.b;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.u0((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                try {
                    Regex regex = new Regex(CollectionsKt.b0(arrayList2, CLConstants.SALT_DELIMETER, null, null, new in.swiggy.android.mvvm.home.viewmodel.t(4), 30), RegexOption.IGNORE_CASE);
                    ArrayList arrayList3 = new ArrayList();
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/self/maps")));
                    try {
                        for (String str2 : new kotlin.sequences.a(new o(bufferedReader, i2))) {
                            if (regex.a(str2)) {
                                arrayList3.add(kotlin.text.b0.I(50, StringsKt.l0(str2, RemoteSettings.FORWARD_SLASH_STRING, str2)));
                            }
                        }
                        bufferedReader.close();
                        if (!arrayList3.isEmpty()) {
                            function1.invoke(arrayList3);
                            return true;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            com.facebook.appevents.c.j(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void H(Context context) {
        if (in.swiggy.android.feature.chatbubble.v2.manager.b.f47912j) {
            return;
        }
        LynxActivity.Companion.getClass();
        if (in.swiggy.android.swiggylynx.ui.h.c()) {
            return;
        }
        context.stopService(new Intent(context, (Class<?>) ChatBubbleService.class));
        try {
            context.startService(new Intent(context, (Class<?>) ChatBubbleService.class));
        } catch (IllegalStateException e2) {
            in.swiggy.android.commons.utils.w.e("ChatBubbleService", e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    public static void I(Intent intent, in.swiggy.android.mvvm.home.services.o oVar) {
        CardType cardType;
        BannerType bannerType;
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition;
        String queryParameter;
        String queryParameter2;
        Object next;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        Object next2;
        String queryParameter6;
        Object next3;
        AppCompatActivity appCompatActivity = oVar.f57674a;
        Uri data = intent.getData();
        if (data == null || (queryParameter6 = data.getQueryParameter(APIConstants.BIN_INFO_CARD_TYPE)) == null) {
            cardType = null;
        } else {
            Iterator<E> it = CardType.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it.next();
            } while (!Intrinsics.e(((CardType) next3).name(), queryParameter6));
            CardType cardType2 = (CardType) next3;
            if (cardType2 == null) {
                cardType2 = CardType.HALF_CARD;
            }
            cardType = cardType2;
        }
        if (data == null || (queryParameter5 = data.getQueryParameter("banner_type")) == null) {
            bannerType = null;
        } else {
            Iterator<E> it2 = BannerType.getEntries().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.e(((BannerType) next2).name(), queryParameter5));
            bannerType = (BannerType) next2;
        }
        String queryParameter7 = data != null ? data.getQueryParameter(PaymentConstants.URL) : null;
        boolean booleanQueryParameter = data != null ? data.getBooleanQueryParameter("dismissable", true) : true;
        float fR = 1.0f;
        if (data != null && (queryParameter4 = data.getQueryParameter("ratio")) != null) {
            fR = com.facebook.appevents.j.R(1.0f, queryParameter4);
        }
        float f2 = fR;
        float fR2 = 16.0f;
        if (data != null && (queryParameter3 = data.getQueryParameter("horizontal_margin")) != null) {
            fR2 = com.facebook.appevents.j.R(16.0f, queryParameter3);
        }
        float f3 = fR2;
        if (data == null || (queryParameter2 = data.getQueryParameter("cross_button_position")) == null) {
            popUpWidgetCrossButtonPosition = PopUpWidgetCrossButtonPosition.NONE;
        } else {
            Iterator<E> it3 = PopUpWidgetCrossButtonPosition.getEntries().iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!Intrinsics.e(((PopUpWidgetCrossButtonPosition) next).name(), queryParameter2));
            popUpWidgetCrossButtonPosition = (PopUpWidgetCrossButtonPosition) next;
            if (popUpWidgetCrossButtonPosition == null) {
                popUpWidgetCrossButtonPosition = PopUpWidgetCrossButtonPosition.NONE;
            }
        }
        PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition2 = popUpWidgetCrossButtonPosition;
        String queryParameter8 = data != null ? data.getQueryParameter("cta_link") : null;
        CTA cta = queryParameter8 != null ? new CTA(queryParameter8, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "deeplink", null, null, null, null, null, null, null, null, null, 4088, null) : null;
        int iS = (data == null || (queryParameter = data.getQueryParameter("auto_close_time")) == null) ? 0 : com.facebook.appevents.j.S(0, queryParameter);
        boolean booleanQueryParameter2 = data != null ? data.getBooleanQueryParameter("auto_dismiss", false) : false;
        boolean booleanQueryParameter3 = data != null ? data.getBooleanQueryParameter("background_transparency", false) : false;
        boolean booleanQueryParameter4 = data != null ? data.getBooleanQueryParameter("darkTheme", false) : false;
        boolean booleanQueryParameter5 = data != null ? data.getBooleanQueryParameter("widget_background_transparency", false) : false;
        LottieStyle lottieStyleK = data != null ? in.swiggy.android.discovery.services.b0.K(data) : null;
        boolean booleanQueryParameter6 = data != null ? data.getBooleanQueryParameter("is_dynamic_widget", false) : false;
        boolean booleanQueryParameter7 = data != null ? data.getBooleanQueryParameter("sendGenericDynamicWidgetEvents", true) : true;
        String queryParameter9 = data != null ? data.getQueryParameter("item_id") : null;
        String queryParameter10 = data != null ? data.getQueryParameter("store_id") : null;
        String queryParameter11 = data != null ? data.getQueryParameter(DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE) : null;
        String queryParameter12 = data != null ? data.getQueryParameter("ordId") : null;
        if (cardType == null || bannerType == null || queryParameter7 == null) {
            return;
        }
        in.swiggy.android.fragments.p004dynamicwidget.i iVar = new in.swiggy.android.fragments.p004dynamicwidget.i(cardType, bannerType, queryParameter7, booleanQueryParameter, popUpWidgetCrossButtonPosition2, f2, f3, "", cta, Integer.valueOf(iS), booleanQueryParameter2, booleanQueryParameter3, "", "", "popup-screen", null, null, null, booleanQueryParameter5, lottieStyleK, null, null, null, booleanQueryParameter6, booleanQueryParameter7, null, null, null, queryParameter10, queryParameter9, queryParameter11, queryParameter12, Boolean.valueOf(booleanQueryParameter4), 242450432, 0);
        oVar.n();
        appCompatActivity.getClass();
        Fragment fragmentFindFragmentByTag = appCompatActivity.getSupportFragmentManager().findFragmentByTag("DynamicWidgetFragment");
        if (fragmentFindFragmentByTag instanceof DynamicWidgetFragment) {
            DynamicWidgetFragment dynamicWidgetFragment = (DynamicWidgetFragment) fragmentFindFragmentByTag;
            dynamicWidgetFragment.w2 = false;
            dynamicWidgetFragment.dismiss();
        }
        oVar.n();
        c1.a0(appCompatActivity, iVar, false);
    }

    public static androidx.concurrent.futures.m J(final CoroutineContext coroutineContext, final Function2 function2) {
        final CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        coroutineContext.getClass();
        coroutineStart.getClass();
        return v.p(new androidx.concurrent.futures.k() { // from class: androidx.work.l
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(androidx.concurrent.futures.j jVar) {
                kotlinx.coroutines.a0 a0Var = kotlinx.coroutines.a0.b;
                CoroutineContext coroutineContext2 = coroutineContext;
                jVar.a(new defpackage.i((g1) coroutineContext2.get(a0Var), 5), DirectExecutor.INSTANCE);
                return kotlinx.coroutines.n.w(kotlinx.coroutines.n.a(coroutineContext2), null, coroutineStart, new ListenableFutureKt$launchFuture$1$2(function2, jVar, null), 1);
            }
        });
    }

    public static void K(in.swiggy.android.mvvm.home.services.o oVar, Bundle bundle) {
        oVar.b0(bundle.getString("conversationType"), bundle.getString("conversationId"));
    }

    public static byte[] L(Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static List M(androidx.compose.runtime.composer.gapbuffer.k kVar, int i2, androidx.compose.runtime.composer.gapbuffer.k kVar2, boolean z, boolean z2, boolean z3) {
        List list;
        boolean z4;
        int iU = kVar.u(i2);
        int i3 = i2 + iU;
        int iF = kVar.f(i2);
        int iF2 = kVar.f(i3);
        int i4 = iF2 - iF;
        boolean z5 = i2 >= 0 && (kVar.b[(kVar.r(i2) * 5) + 1] & 201326592) != 0;
        kVar2.w(iU);
        kVar2.x(i4, kVar2.t);
        if (kVar.f6414g < i3) {
            kVar.B(i3);
        }
        if (kVar.f6418k < iF2) {
            kVar.C(iF2, i3);
        }
        int[] iArr = kVar2.b;
        int i5 = kVar2.t;
        int i6 = i5 * 5;
        u.e(i6, kVar.b, i2 * 5, iArr, i3 * 5);
        Object[] objArr = kVar2.f6410c;
        int i7 = kVar2.f6416i;
        System.arraycopy(kVar.f6410c, iF, objArr, i7, i4);
        int i8 = kVar2.v;
        iArr[i6 + 2] = i8;
        int i9 = i5 - i2;
        int i10 = i5 + iU;
        int iG = i7 - kVar2.g(i5, iArr);
        int i11 = kVar2.f6420m;
        int i12 = kVar2.f6419l;
        int length = objArr.length;
        boolean z6 = z5;
        int i13 = i11;
        int i14 = i5;
        while (i14 < i10) {
            if (i14 != i5) {
                int i15 = (i14 * 5) + 2;
                iArr[i15] = iArr[i15] + i9;
            }
            int[] iArr2 = iArr;
            iArr2[(i14 * 5) + 4] = androidx.compose.runtime.composer.gapbuffer.k.i(kVar2.g(i14, iArr) + iG, i13 < i14 ? 0 : kVar2.f6418k, i12, length);
            if (i14 == i13) {
                i13++;
            }
            i14++;
            i5 = i5;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        kVar2.f6420m = i13;
        int iA = androidx.compose.runtime.composer.gapbuffer.j.a(kVar.f6411d, i2, kVar.p());
        int iA2 = androidx.compose.runtime.composer.gapbuffer.j.a(kVar.f6411d, i3, kVar.p());
        if (iA < iA2) {
            ArrayList arrayList = kVar.f6411d;
            ArrayList arrayList2 = new ArrayList(iA2 - iA);
            for (int i16 = iA; i16 < iA2; i16++) {
                androidx.compose.runtime.composer.gapbuffer.b bVar = (androidx.compose.runtime.composer.gapbuffer.b) arrayList.get(i16);
                bVar.f6316a += i9;
                arrayList2.add(bVar);
            }
            kVar2.f6411d.addAll(androidx.compose.runtime.composer.gapbuffer.j.a(kVar2.f6411d, kVar2.t, kVar2.p()), arrayList2);
            arrayList.subList(iA, iA2).clear();
            list = arrayList2;
        } else {
            list = EmptyList.f87280a;
        }
        List list2 = list;
        if (!list2.isEmpty()) {
            HashMap map = kVar.f6412e;
            HashMap map2 = kVar2.f6412e;
            if (map != null && map2 != null) {
                int size = list2.size();
                for (int i17 = 0; i17 < size; i17++) {
                }
            }
        }
        int i18 = kVar2.v;
        kVar2.Q(i8);
        int iG2 = kVar.G(i2, kVar.b);
        if (!z3) {
            z4 = false;
        } else if (z) {
            boolean z7 = iG2 >= 0;
            if (z7) {
                kVar.R();
                kVar.a(iG2 - kVar.t);
                kVar.R();
            }
            kVar.a(i2 - kVar.t);
            boolean zJ = kVar.J();
            if (z7) {
                kVar.O();
                kVar.j();
                kVar.O();
                kVar.j();
            }
            z4 = zJ;
        } else {
            boolean zK = kVar.K(i2, iU);
            kVar.L(iF, i4, i2 - 1);
            z4 = zK;
        }
        if (z4) {
            androidx.compose.runtime.o.a("Unexpectedly removed anchors");
        }
        int i19 = kVar2.o;
        int i20 = iArr3[i6 + 1];
        kVar2.o = i19 + ((1073741824 & i20) != 0 ? 1 : i20 & 67108863);
        if (z2) {
            kVar2.t = i10;
            kVar2.f6416i = i7 + i4;
        }
        if (z6) {
            kVar2.W(i8);
        }
        return list;
    }

    public static final void N(String str, String str2) {
        str.getClass();
        if (str.length() > 0) {
            return;
        }
        kotlinx.io.a.q(w.D("Argument '", str2, "' cannot be empty"));
    }

    public static final void O(r rVar) {
        rVar.getClass();
        Iterator it = rVar.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                com.google.gson.internal.c.s("Container 'requests' cannot contain null values");
                return;
            }
        }
        if (rVar.isEmpty()) {
            kotlinx.io.a.q("Container 'requests' cannot be empty");
        }
    }

    public static final void P(String str, String str2) {
        if (str == null || str.length() <= 0) {
            kotlinx.io.a.q(w.D("Argument '", str2, "' cannot be null or empty"));
        }
    }

    public static final androidx.compose.foundation.text.contextmenu.internal.h Q(Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
        boolean zG = i0Var.g(view);
        Object objU = i0Var.U();
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (zG || objU == w0Var) {
            objU = new androidx.compose.foundation.text.contextmenu.internal.h(view, null, function0);
            i0Var.t0(objU);
        }
        androidx.compose.foundation.text.contextmenu.internal.h hVar = (androidx.compose.foundation.text.contextmenu.internal.h) objU;
        boolean zI = i0Var.i(hVar);
        Object objU2 = i0Var.U();
        if (zI || objU2 == w0Var) {
            objU2 = new androidx.compose.foundation.text.contextmenu.internal.a(hVar, 3);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.e(hVar, (Function1) objU2, i0Var);
        return hVar;
    }

    public static final ArrayList R(BufferedReader bufferedReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        o(bufferedReader, new androidx.compose.foundation.pager.x(7, arrayList));
        return arrayList;
    }

    public static final String S(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[8192];
        int i2 = reader.read(cArr);
        while (i2 >= 0) {
            stringWriter.write(cArr, 0, i2);
            i2 = reader.read(cArr);
        }
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    public static TypedValue T(Context context, int i2) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i2, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static int U(Context context, int i2, String str) {
        TypedValue typedValueT = T(context, i2);
        if (typedValueT != null) {
            return typedValueT.data;
        }
        kotlinx.io.a.m("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{str, context.getResources().getResourceName(i2)});
        return 0;
    }

    public static final long V(long j2) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j2 >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }

    public static final void W() {
        if (!com.facebook.k.f16357l.get()) {
            throw new FacebookSdkNotInitializedException("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e6 A[RETURN] */
    public static final KSerializer X(e0 e0Var, kotlin.reflect.l lVar, boolean z) {
        KSerializer kSerializerE;
        KSerializer kSerializerB;
        KSerializer dVar;
        kotlin.reflect.c cVarE = j1.e(lVar);
        boolean zB = lVar.b();
        List<KTypeProjection> listA = lVar.a();
        ArrayList arrayList = new ArrayList(b0.q(listA, 10));
        for (KTypeProjection kTypeProjection : listA) {
            kTypeProjection.getClass();
            kotlin.reflect.l lVar2 = kTypeProjection.b;
            if (lVar2 == null) {
                kotlinx.io.a.x(lVar2, "Star projections in type arguments are not allowed, but had ");
                return null;
            }
            arrayList.add(lVar2);
        }
        if (arrayList.isEmpty()) {
            if (!com.facebook.appevents.internal.e.u(cVarE).isInterface() || e0Var.b(cVarE, EmptyList.f87280a) == null) {
                v1 v1Var = kotlinx.serialization.j.f88598a;
                if (zB) {
                    kSerializerE = kotlinx.serialization.j.b.e(cVarE);
                } else {
                    kSerializerE = kotlinx.serialization.j.f88598a.e(cVarE);
                    if (kSerializerE == null) {
                        kSerializerE = null;
                    }
                }
            } else {
                kSerializerE = null;
            }
        } else if (e0Var.f20619a) {
            kSerializerE = null;
        } else {
            v1 v1Var2 = kotlinx.serialization.j.f88598a;
            Object objA = !zB ? kotlinx.serialization.j.f88599c.a(cVarE, arrayList) : kotlinx.serialization.j.f88600d.a(cVarE, arrayList);
            kotlin.k kVar = Result.b;
            if (objA instanceof Result.Failure) {
                objA = null;
            }
            kSerializerE = (KSerializer) objA;
        }
        if (kSerializerE != null) {
            return kSerializerE;
        }
        if (arrayList.isEmpty()) {
            kSerializerB = okio.b0.h(cVarE);
            if (kSerializerB == null && (kSerializerB = e0Var.b(cVarE, EmptyList.f87280a)) == null) {
                if (com.facebook.appevents.internal.e.u(cVarE).isInterface()) {
                    dVar = new kotlinx.serialization.d(cVarE);
                    kSerializerB = dVar;
                } else {
                    kSerializerB = null;
                }
            }
            if (kSerializerB != null) {
                if (zB) {
                    return com.facebook.appevents.j.x(kSerializerB);
                }
                return kSerializerB;
            }
        } else {
            ArrayList arrayListI = okio.b0.i(e0Var, arrayList, z);
            if (arrayListI != null) {
                KSerializer kSerializerE2 = okio.b0.e(cVarE, arrayListI, new in.swiggy.android.swiggylytics.eventHandlers.a(arrayList, 8));
                if (kSerializerE2 == null) {
                    kSerializerB = e0Var.b(cVarE, arrayListI);
                    if (kSerializerB == null) {
                        if (com.facebook.appevents.internal.e.u(cVarE).isInterface()) {
                            dVar = new kotlinx.serialization.d(cVarE);
                            kSerializerB = dVar;
                        } else {
                            kSerializerB = null;
                        }
                    }
                } else {
                    kSerializerB = kSerializerE2;
                }
                if (kSerializerB != null) {
                    if (zB) {
                        return com.facebook.appevents.j.x(kSerializerB);
                    }
                    return kSerializerB;
                }
            }
        }
        return null;
    }

    public static final androidx.compose.ui.text.font.m a(androidx.compose.ui.text.font.b0... b0VarArr) {
        List listAsList = Arrays.asList(b0VarArr);
        listAsList.getClass();
        return new androidx.compose.ui.text.font.m(listAsList);
    }

    public static final void a0(androidx.compose.ui.semantics.t tVar, androidx.core.view.accessibility.e eVar) {
        if (androidx.compose.ui.semantics.o.e(tVar.k(), androidx.compose.ui.semantics.w.f8260g) != null) {
            defpackage.e.c();
            return;
        }
        androidx.compose.ui.semantics.t tVarL = tVar.l();
        if (tVarL == null || androidx.compose.ui.semantics.o.e(tVarL.k(), androidx.compose.ui.semantics.w.f8258e) == null) {
            return;
        }
        androidx.compose.ui.semantics.d dVar = (androidx.compose.ui.semantics.d) androidx.compose.ui.semantics.o.e(tVarL.k(), androidx.compose.ui.semantics.w.f8259f);
        if (dVar == null || (dVar.f8219a >= 0 && dVar.b >= 0)) {
            if (tVar.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                ArrayList arrayList = new ArrayList();
                List listJ = androidx.compose.ui.semantics.t.j(4, tVarL);
                int size = listJ.size();
                int i2 = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    androidx.compose.ui.semantics.t tVar2 = (androidx.compose.ui.semantics.t) listJ.get(i3);
                    if (tVar2.k().f8241a.c(androidx.compose.ui.semantics.w.J)) {
                        arrayList.add(tVar2);
                        if (tVar2.f8247c.w() < tVar.f8247c.w()) {
                            i2++;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                boolean zH = h(arrayList);
                int i4 = zH ? 0 : i2;
                int i5 = zH ? i2 : 0;
                Object objG = tVar.k().f8241a.g(androidx.compose.ui.semantics.w.J);
                if (objG == null) {
                    objG = Boolean.FALSE;
                }
                eVar.q(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.e.a(((Boolean) objG).booleanValue(), i4, 1, i5, 1));
            }
        }
    }

    public static final long b(int i2, int i3) {
        return (((long) i3) & 4294967295L) | (((long) i2) << 32);
    }

    public static final void b0(DlsTextView dlsTextView, ThemeType themeType) {
        dlsTextView.getClass();
        themeType.getClass();
        dlsTextView.C(themeType);
    }

    public static final void c(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2064964257);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            d(qVar, fVar, i0Var, ((i3 << 3) & 896) | (i3 & 14) | 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.internal.i(qVar, fVar, i2, 0, (byte) 0);
        }
    }

    public static boolean c0(AtomicReference atomicReference, org.reactivestreams.c cVar, Class cls) {
        io.reactivex.internal.functions.d.b(cVar, "next is null");
        while (!atomicReference.compareAndSet(null, cVar)) {
            if (atomicReference.get() != null) {
                cVar.cancel();
                if (atomicReference.get() == SubscriptionHelper.CANCELLED) {
                    return false;
                }
                String name = cls.getName();
                com.facebook.appevents.j.G(new ProtocolViolationException(androidx.camera.camera2.internal.l.q("It is not allowed to subscribe with a(n) ", name, " multiple times. Please create a fresh instance of ", name, " and subscribe that to the target source instead.")));
                return false;
            }
        }
        return true;
    }

    public static final void d(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(771959668);
        int i4 = 4;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(fVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.o(null, w0.f6820c);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.lazy.o(i4, h1Var);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.a(androidx.compose.foundation.text.contextmenu.provider.g.b.a(Q((Function0) objU2, i0Var, 0)), androidx.compose.runtime.internal.g.d(-291176396, new androidx.compose.foundation.j(3, qVar, h1Var, fVar), i0Var), i0Var, 56);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.internal.i(qVar, fVar, i2, 1, (byte) 0);
        }
    }

    public static void d0(HashMap map) {
        SharedPreferences sharedPreferences = com.facebook.k.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences == null) {
            return;
        }
        SettingsAPIFields settingsAPIFields = SettingsAPIFields.DATASETID;
        Object obj = map.get(settingsAPIFields.getRawValue());
        SettingsAPIFields settingsAPIFields2 = SettingsAPIFields.URL;
        Object obj2 = map.get(settingsAPIFields2.getRawValue());
        SettingsAPIFields settingsAPIFields3 = SettingsAPIFields.ACCESSKEY;
        Object obj3 = map.get(settingsAPIFields3.getRawValue());
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(settingsAPIFields.getRawValue(), obj.toString());
        editorEdit.putString(settingsAPIFields2.getRawValue(), obj2.toString());
        editorEdit.putString(settingsAPIFields3.getRawValue(), obj3.toString());
        editorEdit.apply();
        com.moengage.pushbase.a aVar = com.facebook.internal.r.f16328d;
        com.moengage.pushbase.a.J(LoggingBehavior.APP_EVENTS, "com.facebook.appevents.cloudbridge.c".toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
    }

    public static final long e(float f2, float f3) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        int i2 = f1.f7099c;
        return jFloatToRawIntBits;
    }

    public static final void f(SharedPreferences sharedPreferences, String str, String str2, Map map) {
        List listS0;
        sharedPreferences.getClass();
        map.getClass();
        try {
            String str3 = str2 + " - Time : " + new SimpleDateFormat("dd-MM-yyyy hh:mm:ss").format(new Date(System.currentTimeMillis())) + " ,\n\n";
            for (Map.Entry entry : map.entrySet()) {
                str3 = ((Object) str3) + " " + entry.getKey() + " : " + entry.getValue() + " \n\n ";
            }
            d2 d2Var = new d2(25);
            Set<String> stringSet = sharedPreferences.getStringSet(str, new LinkedHashSet());
            ArrayList arrayList = (stringSet == null || (listS0 = CollectionsKt.s0(d2Var, stringSet)) == null) ? null : new ArrayList(listS0);
            ArrayList arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
            if (arrayList2 != null) {
                arrayList2.add(str3);
                if (arrayList2.size() > 10) {
                    arrayList2.remove(0);
                }
                sharedPreferences.edit().putStringSet(str, CollectionsKt.I0(arrayList2)).apply();
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("", e2);
        }
    }

    public static final Bundle g(Pair... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair pair : pairArr) {
            String str = (String) pair.f87263a;
            Object obj = pair.b;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        androidx.compose.ui.graphics.a.f(34, "Illegal value array type ", componentType.getCanonicalName(), " for key \"", str);
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                androidx.core.os.c.a(bundle, str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    androidx.compose.ui.graphics.a.f(34, "Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str);
                    return null;
                }
                androidx.core.os.c.b(bundle, str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final long g0(long j2) {
        return (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32);
    }

    public static final boolean h(ArrayList arrayList) {
        List list;
        long j2;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = EmptyList.f87280a;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i2 = 0;
                while (i2 < size) {
                    i2++;
                    Object obj2 = arrayList.get(i2);
                    androidx.compose.ui.semantics.t tVar = (androidx.compose.ui.semantics.t) obj2;
                    androidx.compose.ui.semantics.t tVar2 = (androidx.compose.ui.semantics.t) obj;
                    arrayList2.add(new androidx.compose.ui.geometry.b((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (tVar2.g().b() >> 32)) - Float.intBitsToFloat((int) (tVar.g().b() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (tVar2.g().b() & 4294967295L)) - Float.intBitsToFloat((int) (tVar.g().b() & 4294967295L))))) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j2 = ((androidx.compose.ui.geometry.b) CollectionsKt.U(list)).f6991a;
            } else {
                if (list.isEmpty()) {
                    androidx.compose.ui.util.a.d("Empty collection can't be reduced.");
                }
                Object objU = CollectionsKt.U(list);
                int size2 = list.size() - 1;
                if (1 <= size2) {
                    int i3 = 1;
                    while (true) {
                        objU = new androidx.compose.ui.geometry.b(androidx.compose.ui.geometry.b.g(((androidx.compose.ui.geometry.b) objU).f6991a, ((androidx.compose.ui.geometry.b) list.get(i3)).f6991a));
                        if (i3 == size2) {
                            break;
                        }
                        i3++;
                    }
                }
                j2 = ((androidx.compose.ui.geometry.b) objU).f6991a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j2)) >= Float.intBitsToFloat((int) (j2 >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static String h0(int i2) {
        if (i2 == 0) {
            return "Clear";
        }
        if (i2 == 1) {
            return "Src";
        }
        if (i2 == 2) {
            return "Dst";
        }
        if (i2 == 3) {
            return "SrcOver";
        }
        if (i2 == 4) {
            return "DstOver";
        }
        if (i2 == 5) {
            return "SrcIn";
        }
        if (i2 == 6) {
            return "DstIn";
        }
        if (i2 == 7) {
            return "SrcOut";
        }
        if (i2 == 8) {
            return "DstOut";
        }
        if (i2 == 9) {
            return "SrcAtop";
        }
        if (i2 == 10) {
            return "DstAtop";
        }
        if (i2 == 11) {
            return "Xor";
        }
        if (i2 == 12) {
            return "Plus";
        }
        if (i2 == 13) {
            return "Modulate";
        }
        if (i2 == 14) {
            return "Screen";
        }
        if (i2 == 15) {
            return "Overlay";
        }
        if (i2 == 16) {
            return "Darken";
        }
        if (i2 == 17) {
            return "Lighten";
        }
        if (i2 == 18) {
            return "ColorDodge";
        }
        if (i2 == 19) {
            return "ColorBurn";
        }
        if (i2 == 20) {
            return "HardLight";
        }
        if (i2 == 21) {
            return "Softlight";
        }
        if (i2 == 22) {
            return "Difference";
        }
        if (i2 == 23) {
            return "Exclusion";
        }
        if (i2 == 24) {
            return "Multiply";
        }
        if (i2 == 25) {
            return "Hue";
        }
        if (i2 == 26) {
            return "Saturation";
        }
        if (i2 == 27) {
            return "Color";
        }
        return i2 == 28 ? "Luminosity" : "Unknown";
    }

    public static boolean i(Context context, AppType appType) {
        context.getClass();
        appType.getClass();
        String path = context.getFilesDir().getPath();
        path.getClass();
        if (!StringsKt.K(path, "999", false)) {
            int length = path.length();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                char cCharAt = path.charAt(i2);
                if (i3 > (in.swiggy.android.nux.utils.a.f61015a[appType.ordinal()] == 1 ? 3 : 4)) {
                    break;
                }
                if (cCharAt == '.') {
                    i3++;
                }
                i2++;
            }
            if (i3 <= (in.swiggy.android.nux.utils.a.f61015a[appType.ordinal()] == 1 ? 3 : 4)) {
                return false;
            }
        }
        return true;
    }

    public static Object i0(byte[] bArr, Parcelable.Creator creator) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static final void j(Context context, t tVar) {
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.d(26), 7);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.utils.a("pref_moe_encrypted", 13), 7);
            context.getClass();
            context.deleteSharedPreferences("pref_moe_encrypted");
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.d(27), 4);
        }
    }

    public static final void k(Context context, t tVar, String str) {
        context.getClass();
        tVar.getClass();
        str.getClass();
        if (tVar.b.g().f23932a.f23923a) {
            Lazy lazy = com.moengage.core.internal.security.a.f24563a;
            CryptographyAlgorithm cryptographyAlgorithm = CryptographyAlgorithm.AES_256_GCM;
            byte[] bytes = com.moengage.core.internal.storage.f.a(context, tVar).getBytes(Charsets.UTF_8);
            bytes.getClass();
            com.moengage.core.internal.security.a.a(cryptographyAlgorithm, bytes, str);
            throw null;
        }
    }

    public static final void l(Context context, t tVar, String str) {
        context.getClass();
        tVar.getClass();
        str.getClass();
        if (tVar.b.g().f23932a.f23923a) {
            Lazy lazy = com.moengage.core.internal.security.a.f24563a;
            CryptographyAlgorithm cryptographyAlgorithm = CryptographyAlgorithm.AES_256_GCM;
            byte[] bytes = com.moengage.core.internal.storage.f.a(context, tVar).getBytes(Charsets.UTF_8);
            bytes.getClass();
            com.moengage.core.internal.security.a.b(cryptographyAlgorithm, bytes, str);
            throw null;
        }
    }

    public static final androidx.concurrent.futures.m m(androidx.appcompat.app.r rVar, String str, Function0 function0) {
        rVar.getClass();
        return v.p(new androidx.camera.core.impl.i0(3, rVar, str, function0));
    }

    public static androidx.navigation.a0 n(c0 c0Var) {
        Sequence sequenceC = kotlin.sequences.q.c(new r0(9), c0Var);
        sequenceC.getClass();
        Iterator it = sequenceC.iterator();
        if (!it.hasNext()) {
            com.google.gson.internal.c.u("Sequence is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return (androidx.navigation.a0) next;
    }

    public static final void o(BufferedReader bufferedReader, Function1 function1) throws IOException {
        try {
            Iterator it = new kotlin.sequences.a(new o(bufferedReader, 0)).iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
            bufferedReader.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static final int p(Context context) {
        context.getClass();
        Resources.Theme theme = context.getTheme();
        theme.getClass();
        return q(context, theme);
    }

    public static final int q(Context context, Resources.Theme theme) {
        int i2;
        context.getClass();
        theme.getClass();
        try {
            TypedValue typedValue = new TypedValue();
            if (theme.resolveAttribute(in.swiggy.android.dls.f.dlsTypographyBaseSize, typedValue, true) && typedValue.type == 16 && (i2 = typedValue.data) > 0) {
                return i2;
            }
            Resources resources = context.getResources();
            resources.getClass();
            return r(resources);
        } catch (Exception unused) {
            Resources resources2 = context.getResources();
            resources2.getClass();
            return r(resources2);
        }
    }

    public static final int r(Resources resources) {
        resources.getClass();
        try {
            if (resources.getConfiguration().smallestScreenWidthDp > resources.getInteger(in.swiggy.android.dls.l.device_medium_width)) {
                return SizeMultiplier.LARGE_MOBILE_MULTIPLIER.getBaseSize();
            }
            return resources.getConfiguration().smallestScreenWidthDp > resources.getInteger(in.swiggy.android.dls.l.device_small_width) ? SizeMultiplier.MEDIUM_MOBILE_MULTIPLIER.getBaseSize() : SizeMultiplier.SMALL_MOBILE_MULTIPLIER.getBaseSize();
        } catch (Resources.NotFoundException unused) {
            return SizeMultiplier.SMALL_MOBILE_MULTIPLIER.getBaseSize();
        }
    }

    public static final int s(Cursor cursor, String str) {
        cursor.getClass();
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex("`" + str + '`');
        if (columnIndex2 >= 0) {
            return columnIndex2;
        }
        if (Build.VERSION.SDK_INT > 25 || str.length() == 0) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        columnNames.getClass();
        String strConcat = CLConstants.DOT_SALT_DELIMETER.concat(str);
        String strE = w.e('`', CLConstants.DOT_SALT_DELIMETER, str);
        int length = columnNames.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            String str2 = columnNames[i2];
            int i4 = i3 + 1;
            if (str2.length() >= str.length() + 2 && (x.p(str2, strConcat, false) || (str2.charAt(0) == '`' && x.p(str2, strE, false)))) {
                return i3;
            }
            i2++;
            i3 = i4;
        }
        return -1;
    }

    public static final int t(Cursor cursor, String str) {
        String strF;
        cursor.getClass();
        int iS = s(cursor, str);
        if (iS >= 0) {
            return iS;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            columnNames.getClass();
            strF = kotlin.collections.x.F(columnNames, null, 63);
        } catch (Exception e2) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e2);
            strF = "unknown";
        }
        com.google.gson.internal.c.t(w.n("column '", str, "' does not exist. Available columns: ", strF));
        return 0;
    }

    public static final SharedPreferences u(Context context) {
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("prefs_geek_stats", 0);
        sharedPreferences.getClass();
        return sharedPreferences;
    }

    public static final float v(TextStyleV2 textStyleV2, Resources resources) {
        textStyleV2.getClass();
        resources.getClass();
        return 1.0f / textStyleV2.getCharacterSpacing();
    }

    public static final SharedPreferences w(Context context, String str) {
        context.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        sharedPreferences.getClass();
        return sharedPreferences;
    }

    public static HashMap x(Context context) {
        context.getClass();
        HashMap map = new HashMap();
        Object systemService = context.getSystemService("device_policy");
        systemService.getClass();
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) systemService;
        List<ComponentName> activeAdmins = devicePolicyManager.getActiveAdmins();
        String strM = "";
        if (activeAdmins != null) {
            Iterator<ComponentName> it = activeAdmins.iterator();
            while (it.hasNext()) {
                strM = w.m(strM, it.next().getPackageName(), ",");
            }
        }
        boolean zIsProfileOwnerApp = false;
        if (activeAdmins != null) {
            Iterator<ComponentName> it2 = activeAdmins.iterator();
            while (it2.hasNext()) {
                String packageName = it2.next().getPackageName();
                packageName.getClass();
                if (!packageName.equals(FraudDetectionUtils$ClonedAppStrings.GOOGLE_PLAY_SERVICES.getValue())) {
                    zIsProfileOwnerApp |= devicePolicyManager.isProfileOwnerApp(packageName);
                }
            }
        }
        map.put(FraudDetectionUtils$ClonedAppStrings.DATA.getValue(), kotlin.text.b0.E(1, strM));
        map.put(FraudDetectionUtils$ClonedAppStrings.IS_CORRECT.getValue(), String.valueOf(zIsProfileOwnerApp));
        return map;
    }

    public static void z(BroadcastReceiver broadcastReceiver, Context context) {
        com.facebook.appevents.internal.e.h(context, LogCategory.CONTEXT);
        ComponentCallbacks2 componentCallbacks2 = (Application) context.getApplicationContext();
        if (!(componentCallbacks2 instanceof dagger.android.d)) {
            kotlinx.io.a.s(w.m(componentCallbacks2.getClass().getCanonicalName(), " does not implement ", dagger.android.d.class.getCanonicalName()));
            return;
        }
        dagger.android.d dVar = (dagger.android.d) componentCallbacks2;
        dagger.android.b bVarT = dVar.t();
        com.facebook.appevents.internal.e.g(bVarT, "%s.androidInjector() returned null", dVar.getClass());
        bVarT.inject(broadcastReceiver);
    }

    public abstract boolean B();

    public abstract void Z(boolean z);

    public abstract void e0();

    public abstract void f0();

    public abstract void y();

    public void Y(boolean z) {
    }
}
