package in.swiggy.android.feature.landing.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.ui.n;
import androidx.compose.ui.text.h;
import androidx.compose.ui.text.s0;
import androidx.core.view.d2;
import com.appsflyer.AppsFlyerLib;
import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.i;
import in.swiggy.android.dls.compose.superbutton.j;
import in.swiggy.android.dls.compose.superbutton.k;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.tooltip.ArrowDirection;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.u;
import in.swiggy.android.feature.vegmode.q;
import in.swiggy.android.feature.vegmode.r;
import in.swiggy.android.search.navigation.tabs.compose.p;
import in.swiggy.android.swiggylynx.model.DeliveryRatingClickEventNavArgs;
import in.swiggy.android.swiggylynx.model.DeliveryRatingContextData;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuNudgeTagInfo;
import in.swiggy.android.widget.deal.and.offer.compose.kit.v;
import in.swiggy.android.widget.dish.compose.t;
import in.swiggy.android.widget.grid.dish.first.compose.kit.j0;
import in.swiggy.android.widget.menu.header.compose.kit.e0;
import in.swiggy.android.widget.menu.header.compose.kit.g1;
import in.swiggy.android.widget.menu.header.compose.kit.m1;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49298a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f49299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f49300d;

    public /* synthetic */ b(int i2, Object obj, Object obj2, Object obj3) {
        this.f49298a = i2;
        this.b = obj;
        this.f49299c = obj2;
        this.f49300d = obj3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f49298a;
        w0 w0Var = l.f6605a;
        boolean z = false;
        final int i3 = 1;
        Object obj3 = this.f49300d;
        Object obj4 = this.f49299c;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                h hVar = (h) obj5;
                in.swiggy.android.tejas.feature.listing.collection.model.g gVar = (in.swiggy.android.tejas.feature.listing.collection.model.g) obj4;
                d dVar = (d) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h0.c(hVar, gVar, dVar, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.feature.vegmode.l lVar = (in.swiggy.android.feature.vegmode.l) obj5;
                AppType appType = (AppType) obj4;
                View view = (View) obj3;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o oVar = new o(lVar.f50599f);
                    appType.getClass();
                    in.swiggy.android.foodcartcommons.services.c cVar = q.f50612a[appType.ordinal()] == 1 ? k.b : j.b;
                    ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                    String str = lVar.f50598e;
                    boolean zI = i0Var2.i(view) | i0Var2.i(lVar);
                    Object objU = i0Var2.U();
                    if (zI || objU == w0Var) {
                        objU = new r(view, lVar, 0);
                        i0Var2.t0(objU);
                    }
                    in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, cVar, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str, (String) null, (i) null, (Function0) objU, 1792), androidx.compose.foundation.layout.k.o(n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), null, null, null, null, i0Var2, 48, 60);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj4;
                in.swiggy.android.menu.componentviewmodel.pop.b bVar = (in.swiggy.android.menu.componentviewmodel.pop.b) obj3;
                MenuNudgeTagInfo menuNudgeTagInfo = (MenuNudgeTagInfo) obj;
                String str2 = (String) obj2;
                menuNudgeTagInfo.getClass();
                str2.getClass();
                String string = ((SpannableString) obj5).toString();
                string.getClass();
                String strT = x.t(string, "<TagInfo>", " ".concat(str2), false);
                ref$ObjectRef.f87429a = new SpannableString(strT);
                int iR = StringsKt.R(strT, str2, 0, false, 6);
                int length = str2.length() + iR;
                int iV = in.swiggy.android.instamart_widgets.di.b.V(menuNudgeTagInfo.getSeparatorColor(), bVar.f4().a(in.swiggy.android.foodcartcommons.b.offer_icon_color));
                LabelFont fontName = menuNudgeTagInfo.getFontName();
                Font font = Font.CondensedBold;
                font.getClass();
                switch (fontName == null ? -1 : in.swiggy.android.utils.n.f68081a[fontName.ordinal()]) {
                    case 1:
                        font = Font.Black;
                        break;
                    case 2:
                        font = Font.Bold;
                        break;
                    case 3:
                        font = Font.ExtraBold;
                        break;
                    case 4:
                        font = Font.Light;
                        break;
                    case 5:
                        font = Font.Medium;
                        break;
                    case 6:
                        font = Font.Regular;
                        break;
                    case 7:
                        font = Font.SemiBold;
                        break;
                }
                int iV2 = in.swiggy.android.instamart_widgets.di.b.V(menuNudgeTagInfo.getTextColor(), bVar.f4().a(in.swiggy.android.foodcartcommons.b.offer_icon_color));
                int iV3 = in.swiggy.android.instamart_widgets.di.b.V(menuNudgeTagInfo.getBackgroundColor(), bVar.f4().a(in.swiggy.android.foodcartcommons.b.default_menu_discount_tag_color));
                ((SpannableString) ref$ObjectRef.f87429a).setSpan(new androidx.compose.ui.text.android.style.j(), iR, length, 18);
                ((SpannableString) ref$ObjectRef.f87429a).setSpan(new BackgroundColorSpan(iV), iR - 1, iR, 18);
                ((SpannableString) ref$ObjectRef.f87429a).setSpan(new androidx.compose.ui.text.android.style.l(bVar.W3().a(font)), iR, length, 18);
                SpannableString spannableString = (SpannableString) ref$ObjectRef.f87429a;
                int iN = bVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_2dp);
                bVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                int iN2 = bVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                in.swiggy.android.view.h hVar2 = new in.swiggy.android.view.h();
                hVar2.f68256a = iV3;
                hVar2.b = iV2;
                hVar2.f68257c = iN;
                hVar2.f68258d = iN2;
                hVar2.f68263i = true;
                hVar2.f68264j = true;
                spannableString.setSpan(hVar2, iR, length, 18);
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.rating.compose.screen.b.b((in.swiggy.android.viewmodelfactoryutils.d) obj5, (in.swiggy.android.dls.imageloading.a) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.rating.compose.screen.i.d((in.swiggy.android.rating.compose.screen.c) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.search.navigation.tabs.compose.o.c((p) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 6:
                final LynxActivity lynxActivity = (LynxActivity) obj5;
                final ArrayList arrayList = (ArrayList) obj4;
                final Bundle bundle = (Bundle) obj3;
                final int iIntValue3 = ((Integer) obj).intValue();
                final int iIntValue4 = ((Integer) obj2).intValue();
                in.swiggy.android.swiggylynx.ui.h hVar3 = LynxActivity.Companion;
                com.facebook.internal.x.E(new Callable() { // from class: in.swiggy.android.swiggylynx.ui.g
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
                        Map<String, String> headers;
                        Object failure;
                        FrameLayout frameLayout;
                        Object obj6;
                        boolean z2;
                        in.swiggy.android.swiggylynx.b bVar2;
                        String ratingSource;
                        h hVar4 = LynxActivity.Companion;
                        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(n.class);
                        LynxActivity lynxActivity2 = lynxActivity;
                        Intent intent = lynxActivity2.getIntent();
                        if (intent == null) {
                            d2.o(lynxActivity2, "Activity ", " has a null Intent");
                            return null;
                        }
                        Bundle extras = intent.getExtras();
                        if (extras == null) {
                            d2.i("Activity ", lynxActivity2, " has null extras in ", intent);
                            return null;
                        }
                        androidx.collection.g gVar2 = androidx.navigation.h.b;
                        Method method = (Method) gVar2.get(fVarA);
                        if (method == null) {
                            method = com.facebook.appevents.internal.e.u(fVarA).getMethod("fromBundle", (Class[]) Arrays.copyOf(androidx.navigation.h.f10983a, 1));
                            gVar2.put(fVarA, method);
                            method.getClass();
                        }
                        Object objInvoke = method.invoke(null, extras);
                        objInvoke.getClass();
                        LynxData lynxData = ((n) ((androidx.navigation.g) objInvoke)).f66010a;
                        String url = lynxData.getUrl();
                        url.getClass();
                        lynxActivity2.F2 = url;
                        if (lynxData.getAddDefaultHeaders()) {
                            Map<String, String> headers2 = lynxData.getHeaders();
                            in.swiggy.android.swiggylynx.headers.b bVar3 = lynxActivity2.v;
                            if (bVar3 == null) {
                                Intrinsics.l("defaultHeaders");
                                throw null;
                            }
                            headers = p0.k(headers2, in.swiggy.android.swiggylynx.headers.b.a(bVar3, AppsFlyerLib.getInstance().getAppsFlyerUID(lynxActivity2), lynxActivity2.a1(), null, 4));
                        } else {
                            headers = lynxData.getHeaders();
                        }
                        lynxActivity2.I2 = headers;
                        String str3 = headers.get(SubscriptionPurchaseResolver.QUERY_PARAM_BL);
                        if (str3 == null) {
                            str3 = "";
                        }
                        lynxActivity2.K2 = str3;
                        if (str3.length() == 0) {
                            Map map = lynxActivity2.I2;
                            Locale locale = Locale.getDefault();
                            locale.getClass();
                            String lowerCase = SubscriptionPurchaseResolver.QUERY_PARAM_BL.toLowerCase(locale);
                            lowerCase.getClass();
                            String str4 = (String) map.get(lowerCase);
                            if (str4 == null) {
                                str4 = "";
                            }
                            lynxActivity2.K2 = str4;
                        }
                        Set<SwiggyLynxPluginData> pluginSet = lynxData.getPluginSet();
                        pluginSet.getClass();
                        lynxActivity2.H2 = pluginSet;
                        lynxActivity2.M2 = lynxData.getRequestCode();
                        lynxActivity2.G2 = lynxActivity2.I2.containsKey("x-web-checkout-flow") ? String.valueOf(lynxActivity2.I2.get("x-web-checkout-flow")) : "";
                        if (lynxData.getInitiatePhonePeSDK()) {
                            ((k) lynxActivity2.q2.getF87262a()).init(lynxActivity2);
                        }
                        Map<String, String> extraParameters = lynxData.getExtraParameters();
                        extraParameters.getClass();
                        lynxActivity2.J2 = extraParameters;
                        lynxActivity2.P2 = StringsKt.K(lynxData.getUrl(), in.swiggy.android.instamart.deeplink.b.c(lynxActivity2.K0()), false);
                        boolean zQ = kotlin.text.x.q((String) lynxActivity2.I2.get("applyDineoutV2LoaderBg"), "true", true);
                        Intent intent2 = lynxActivity2.getIntent();
                        boolean booleanExtra = intent2 != null ? intent2.getBooleanExtra("darkTheme", false) : false;
                        try {
                            kotlin.k kVar = Result.b;
                            failure = Boolean.valueOf(kotlin.text.x.q(Uri.parse(lynxActivity2.r1()).getQueryParameter(CollectionLinkProcessor.THEME), "dineout", true));
                        } catch (Throwable th) {
                            kotlin.k kVar2 = Result.b;
                            failure = new Result.Failure(th);
                        }
                        Object obj7 = Boolean.FALSE;
                        if (failure instanceof Result.Failure) {
                            failure = obj7;
                        }
                        boolean zBooleanValue = ((Boolean) failure).booleanValue();
                        if ((zQ || booleanExtra || zBooleanValue) && (frameLayout = (FrameLayout) lynxActivity2.findViewById(in.swiggy.android.swiggylynx.e.loaderContainer)) != null) {
                            TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(lynxActivity2, booleanExtra ? in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light).getTheme().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.canvasSecondary});
                            typedArrayObtainStyledAttributes.getClass();
                            int color = typedArrayObtainStyledAttributes.getColor(0, -1);
                            typedArrayObtainStyledAttributes.recycle();
                            frameLayout.setBackgroundColor(color);
                        }
                        String stringExtra = lynxActivity2.getIntent().getStringExtra("httpHeaders");
                        if (stringExtra == null) {
                            stringExtra = "";
                        }
                        if (stringExtra.length() > 0) {
                            Object objB = kotlin.jvm.internal.m.t().b(stringExtra, new LynxActivity$updateHeadersWithHttpHeadersFromPayload$payloadHeaders$1().getType());
                            objB.getClass();
                            lynxActivity2.I2 = p0.k(lynxActivity2.I2, (Map) objB);
                        }
                        lynxActivity2.L2 = lynxActivity2.getIntent().getBooleanExtra("overrideJSBridgeHeadersWithPassedValues", false);
                        kotlin.jvm.internal.f fVarA2 = kotlin.jvm.internal.q.a(n.class);
                        Intent intent3 = lynxActivity2.getIntent();
                        if (intent3 == null) {
                            d2.o(lynxActivity2, "Activity ", " has a null Intent");
                            return null;
                        }
                        Bundle extras2 = intent3.getExtras();
                        if (extras2 == null) {
                            d2.i("Activity ", lynxActivity2, " has null extras in ", intent3);
                            return null;
                        }
                        androidx.collection.g gVar3 = androidx.navigation.h.b;
                        Method method2 = (Method) gVar3.get(fVarA2);
                        if (method2 == null) {
                            method2 = com.facebook.appevents.internal.e.u(fVarA2).getMethod("fromBundle", (Class[]) Arrays.copyOf(androidx.navigation.h.f10983a, 1));
                            gVar3.put(fVarA2, method2);
                            method2.getClass();
                        }
                        Object objInvoke2 = method2.invoke(null, extras2);
                        objInvoke2.getClass();
                        String str5 = ((n) ((androidx.navigation.g) objInvoke2)).f66013e;
                        if (str5 != null) {
                            lynxActivity2.U2 = str5;
                        }
                        kotlin.jvm.internal.f fVarA3 = kotlin.jvm.internal.q.a(n.class);
                        Intent intent4 = lynxActivity2.getIntent();
                        if (intent4 == null) {
                            d2.o(lynxActivity2, "Activity ", " has a null Intent");
                            return null;
                        }
                        Bundle extras3 = intent4.getExtras();
                        if (extras3 == null) {
                            d2.i("Activity ", lynxActivity2, " has null extras in ", intent4);
                            return null;
                        }
                        Method method3 = (Method) gVar3.get(fVarA3);
                        if (method3 == null) {
                            method3 = com.facebook.appevents.internal.e.u(fVarA3).getMethod("fromBundle", (Class[]) Arrays.copyOf(androidx.navigation.h.f10983a, 1));
                            gVar3.put(fVarA3, method3);
                            method3.getClass();
                        }
                        Object objInvoke3 = method3.invoke(null, extras3);
                        objInvoke3.getClass();
                        String str6 = ((n) ((androidx.navigation.g) objInvoke3)).f66012d;
                        if (str6 != null) {
                            lynxActivity2.R2 = str6;
                        }
                        kotlin.jvm.internal.f fVarA4 = kotlin.jvm.internal.q.a(n.class);
                        Intent intent5 = lynxActivity2.getIntent();
                        if (intent5 == null) {
                            d2.o(lynxActivity2, "Activity ", " has a null Intent");
                            return null;
                        }
                        Bundle extras4 = intent5.getExtras();
                        if (extras4 == null) {
                            d2.i("Activity ", lynxActivity2, " has null extras in ", intent5);
                            return null;
                        }
                        Method method4 = (Method) gVar3.get(fVarA4);
                        if (method4 == null) {
                            method4 = com.facebook.appevents.internal.e.u(fVarA4).getMethod("fromBundle", (Class[]) Arrays.copyOf(androidx.navigation.h.f10983a, 1));
                            gVar3.put(fVarA4, method4);
                            method4.getClass();
                        }
                        Object objInvoke4 = method4.invoke(null, extras4);
                        objInvoke4.getClass();
                        String str7 = ((n) ((androidx.navigation.g) objInvoke4)).f66014f;
                        if (str7 != null) {
                            lynxActivity2.S2 = str7;
                        }
                        kotlin.jvm.internal.f fVarA5 = kotlin.jvm.internal.q.a(n.class);
                        Intent intent6 = lynxActivity2.getIntent();
                        if (intent6 == null) {
                            d2.o(lynxActivity2, "Activity ", " has a null Intent");
                            return null;
                        }
                        Bundle extras5 = intent6.getExtras();
                        if (extras5 == null) {
                            d2.i("Activity ", lynxActivity2, " has null extras in ", intent6);
                            return null;
                        }
                        Method method5 = (Method) gVar3.get(fVarA5);
                        if (method5 == null) {
                            method5 = com.facebook.appevents.internal.e.u(fVarA5).getMethod("fromBundle", (Class[]) Arrays.copyOf(androidx.navigation.h.f10983a, 1));
                            gVar3.put(fVarA5, method5);
                            method5.getClass();
                        }
                        Object objInvoke5 = method5.invoke(null, extras5);
                        objInvoke5.getClass();
                        String str8 = ((n) ((androidx.navigation.g) objInvoke5)).f66015g;
                        if (str8 != null) {
                            obj6 = "true";
                            com.swiggy.lynx.webinterface.b.b(lynxActivity2, true, x0.k(str8), new d(lynxActivity2, 11), null, 20);
                        } else {
                            obj6 = "true";
                        }
                        Map mapL = p0.l(lynxActivity2.I2, new Pair("fullscreenStatusbarHeight", String.valueOf(iIntValue3)));
                        lynxActivity2.I2 = mapL;
                        lynxActivity2.I2 = p0.l(mapL, new Pair("fullscreenBottomOffset", String.valueOf(iIntValue4)));
                        kotlin.jvm.internal.f fVarA6 = kotlin.jvm.internal.q.a(n.class);
                        Intent intent7 = lynxActivity2.getIntent();
                        if (intent7 == null) {
                            d2.o(lynxActivity2, "Activity ", " has a null Intent");
                            return null;
                        }
                        Bundle extras6 = intent7.getExtras();
                        if (extras6 == null) {
                            d2.i("Activity ", lynxActivity2, " has null extras in ", intent7);
                            return null;
                        }
                        Method method6 = (Method) gVar3.get(fVarA6);
                        if (method6 == null) {
                            method6 = com.facebook.appevents.internal.e.u(fVarA6).getMethod("fromBundle", (Class[]) Arrays.copyOf(androidx.navigation.h.f10983a, 1));
                            gVar3.put(fVarA6, method6);
                            method6.getClass();
                        }
                        Object objInvoke6 = method6.invoke(null, extras6);
                        objInvoke6.getClass();
                        DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs = ((n) ((androidx.navigation.g) objInvoke6)).f66011c;
                        if (deliveryRatingClickEventNavArgs != null && (bVar2 = lynxActivity2.g3) != null && (ratingSource = deliveryRatingClickEventNavArgs.getRatingSource()) != null && !StringsKt.T(ratingSource)) {
                            String pnTitle = deliveryRatingClickEventNavArgs.getPnTitle();
                            String orderId = deliveryRatingClickEventNavArgs.getOrderId();
                            DeliveryRatingContextData deliveryRatingContextData = new DeliveryRatingContextData(ratingSource, pnTitle);
                            in.swiggy.android.analytics.interfaces.a aVar = bVar2.f64832d;
                            if (aVar == null) {
                                Intrinsics.l("swiggyEventHandler");
                                throw null;
                            }
                            aVar.d(aVar.f(9999, "delivery-rating", "click-delivery-rating", orderId, kotlin.jvm.internal.m.t().c(deliveryRatingContextData).toString()));
                        }
                        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) lynxActivity2.N0()).f85010f.getValue()).f84864a;
                        lynxActivity2.Z2 = Double.valueOf(eVar.f85061a);
                        lynxActivity2.a3 = Double.valueOf(eVar.b);
                        in.swiggy.android.swiggylynx.b bVar4 = lynxActivity2.g3;
                        if (bVar4 != null) {
                            bVar4.R3().a();
                        }
                        in.swiggy.android.swiggylynx.b bVar5 = lynxActivity2.g3;
                        if (bVar5 != null) {
                            lynxActivity2.k1().b(in.swiggy.android.commons.utils.p.a(bVar5.R3().f65392c, new e(lynxActivity2, 1)));
                        }
                        View viewFindViewById = lynxActivity2.findViewById(in.swiggy.android.swiggylynx.e.defaultLynxView);
                        viewFindViewById.getClass();
                        lynxActivity2.y1((SwiggyLynxWebView) viewFindViewById, arrayList);
                        com.swiggy.lynx.webinterface.b.a(lynxActivity2, lynxActivity2.r1(), lynxActivity2.I2, 252);
                        in.swiggy.android.swiggylynx.state.b bVarI1 = lynxActivity2.i1();
                        Bundle bundle2 = bundle;
                        if (bVarI1.c(bundle2)) {
                            lynxActivity2.i1();
                            String string2 = bundle2 != null ? bundle2.getString("last_visited_url", "") : null;
                            if (string2 == null) {
                                string2 = "";
                            }
                            lynxActivity2.Y0().a("web_cart_killed", com.airbnb.lottie.compose.a.s("last_visited_url", string2, "source", "lynx_activity"));
                            in.swiggy.android.analytics.interfaces.a aVarS0 = lynxActivity2.S0();
                            HashMap map2 = new HashMap();
                            map2.put("last_visited_url", string2);
                            String string3 = map2.toString();
                            z2 = false;
                            aVarS0.a(aVarS0.t("lynx_activity", "web_cart_killed", string3, 0));
                        } else {
                            z2 = false;
                        }
                        if (lynxActivity2.i1().i(bundle2)) {
                            String string4 = lynxActivity2.f1().getString("android_enable_webview_refresh_handling_lynx_activity", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                            if ((string4 != null ? string4 : "").equals(obj6)) {
                                SwiggyLynxWebView swiggyLynxWebView = lynxActivity2.C0;
                                String strB = lynxActivity2.i1().b();
                                if (swiggyLynxWebView != null) {
                                    swiggyLynxWebView.addJavascriptInterface(new v(strB), "__webview_state__");
                                }
                                in.swiggy.android.widget.grid.meals.view.di.a.y(lynxActivity2.Y0(), lynxActivity2.i1(), "lynx_activity");
                                in.swiggy.android.widget.grid.meals.view.di.a.x(lynxActivity2.S0(), lynxActivity2.i1(), "lynx_activity");
                                in.swiggy.android.swiggylynx.state.b.e(lynxActivity2.i1());
                            }
                        }
                        lynxActivity2.F1(z2);
                        return Unit.f87273a;
                    }
                }, io.reactivex.android.schedulers.b.a());
                return Unit.f87273a;
            case 7:
                String str3 = (String) obj5;
                String str4 = (String) obj4;
                in.swiggy.android.track.editreceiverdetails.handlers.a aVar = (in.swiggy.android.track.editreceiverdetails.handlers.a) obj3;
                m mVar3 = (m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    Lazy lazy = in.swiggy.android.track.editreceiverdetails.utils.a.f66335a;
                    str3.getClass();
                    str4.getClass();
                    String strT2 = x.t(x.t("Now delivering to {RvName}, {RvPhone}", "{RvName}", str3, false), "{RvPhone}", str4, false);
                    String str5 = (String) in.swiggy.android.track.editreceiverdetails.utils.a.f66335a.getF87262a();
                    boolean zI2 = i0Var3.i(aVar);
                    Object objU2 = i0Var3.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.track.editreceiverdetails.ui.a(aVar, 0);
                        i0Var3.t0(objU2);
                    }
                    in.swiggy.android.composer.common.g.i(null, strT2, str5, 1, (Function0) objU2, i0Var3, 221568);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 8:
                View view2 = (View) obj5;
                String str6 = (String) obj4;
                in.swiggy.android.referral.y yVar = (in.swiggy.android.referral.y) obj3;
                m mVar4 = (m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    View viewFindViewById = view2.findViewById(in.swiggy.dls.componentkit.g.chest_of_drawer_end_icon);
                    if (viewFindViewById == null || viewFindViewById.getVisibility() != 0 || viewFindViewById.getWidth() <= 0) {
                        viewFindViewById = view2;
                    }
                    int[] iArr = new int[2];
                    viewFindViewById.getLocationInWindow(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    int width = viewFindViewById.getWidth();
                    int height = viewFindViewById.getHeight();
                    float f2 = view2.getResources().getDisplayMetrics().density;
                    int i6 = (int) (240.0f * f2);
                    int i7 = (int) (8.0f * f2);
                    int i8 = (int) (26.0f * f2);
                    int i9 = (int) (f2 * 14.0f);
                    int i10 = (width / 2) + i4;
                    int i11 = (view2.getResources().getDisplayMetrics().widthPixels - i6) - i7;
                    if (i11 < i7) {
                        i11 = i7;
                    }
                    int iD = i10 - (i6 / 2);
                    ArrowPosition arrowPosition = iD < i7 ? ArrowPosition.START : iD > i11 ? ArrowPosition.END : ArrowPosition.CENTER;
                    int i12 = in.swiggy.android.track.v4.tooltips.a.f67308a[arrowPosition.ordinal()];
                    if (i12 == 1) {
                        iD = kotlin.ranges.r.d(i10 - i8, i7, i11);
                    } else if (i12 == 2) {
                        iD = kotlin.ranges.r.d(i10 - (i6 - i8), i7, i11);
                    } else if (i12 != 3) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    int i13 = (i5 + height) - i9;
                    androidx.compose.ui.q qVarS = n2.s(n.b, 240.0f);
                    boolean zG = i0Var4.g(yVar);
                    Object objU3 = i0Var4.U();
                    Object obj6 = objU3;
                    if (zG || objU3 == w0Var) {
                        in.swiggy.android.swiggylynx.webchromeclient.a aVar2 = new in.swiggy.android.swiggylynx.webchromeclient.a(yVar, 17);
                        i0Var4.t0(aVar2);
                        obj6 = aVar2;
                    }
                    Function1 function1 = (Function1) obj6;
                    ArrowDirection arrowDirection = ArrowDirection.NORTH;
                    in.swiggy.android.dls.compose.tooltip.k kVar = new in.swiggy.android.dls.compose.tooltip.k(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, TextStyleV2.BODY3_NEUTRAL_MEDIUM, str6);
                    i0Var4.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var4.s(false);
                    long jD1 = wVar.d1();
                    long j2 = (((long) iD) << 32) | (((long) i13) & 4294967295L);
                    in.swiggy.android.dls.icon.compose.b bVar2 = com.google.android.play.core.splitinstall.l.f22822c;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_dark_16dp);
                        com.google.android.play.core.splitinstall.l.f22822c = bVar2;
                    }
                    in.swiggy.android.dls.icon.compose.b bVar3 = bVar2;
                    boolean zG2 = i0Var4.g(function1);
                    Object objU4 = i0Var4.U();
                    Object obj7 = objU4;
                    if (zG2 || objU4 == w0Var) {
                        in.swiggy.android.mvvm.lifecycle.b bVar4 = new in.swiggy.android.mvvm.lifecycle.b(1, function1);
                        i0Var4.t0(bVar4);
                        obj7 = bVar4;
                    }
                    in.swiggy.android.dls.compose.tooltip.e.a(qVarS, null, new in.swiggy.android.dls.compose.tooltip.i(arrowPosition, arrowDirection, true, null, kVar, jD1, j2, 5000L, new in.swiggy.android.dls.compose.tooltip.j(bVar3, null, false, str6, (Function1) obj7), function1), i0Var4, 6, 2);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 9:
                String str7 = (String) obj;
                String str8 = (String) obj2;
                str7.getClass();
                str8.getClass();
                ((in.swiggy.android.widget.commons.helpers.a) obj5).b = str7;
                return VideoPlayerUtil.INSTANCE.providesMediaSource((Context) obj4, (SharedPreferences) obj3, str7, str8);
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.compact.item.v2.compose.g.g((in.swiggy.android.widget.compact.item.v2.compose.kit.g) obj5, (kotlinx.coroutines.flow.p0) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(385));
                return Unit.f87273a;
            case 11:
                List list = (List) obj5;
                v vVar = (v) obj4;
                in.swiggy.android.widget.compose.kit.y yVar2 = (in.swiggy.android.widget.compose.kit.y) obj3;
                m mVar5 = (m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    in.swiggy.android.widget.deal.and.offer.compose.r.v(list, vVar.b, vVar.f70172d, kotlin.ranges.r.d(vVar.f70171c, 0, a0.i(list)), yVar2, i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.deal.and.offer.compose.r.h((in.swiggy.android.widget.deal.and.offer.compose.kit.l) obj5, (in.swiggy.android.widget.compose.kit.y) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 13:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.delivery.rating.compose.a.a((in.swiggy.android.widget.delivery.rating.compose.kit.d) obj5, (Function1) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 14:
                ((Integer) obj2).getClass();
                t.E((in.swiggy.android.widget.dish.compose.kit.v) obj5, (String) obj4, (BusinessLine) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.dynamic.banner.compose.f.b((in.swiggy.dls.componentkit.eatapp.datamodel.a) obj5, (androidx.compose.ui.q) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.entity.masthead.compose.m.g((in.swiggy.android.widget.entity.masthead.compose.kit.i) obj5, (in.swiggy.android.widget.compose.kit.y) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 17:
                String str9 = (String) obj5;
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj4;
                j0 j0Var = (j0) obj3;
                m mVar6 = (m) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                i0 i0Var6 = (i0) mVar6;
                if (!i0Var6.Z(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    i0Var6.c0();
                } else if (str9 == null) {
                    i0Var6.j0(-559669067);
                    in.swiggy.android.dls.compose.addbutton.p.d(qVar, j0Var.q, null, i0Var6, 0, 252);
                    i0Var6.s(false);
                } else {
                    i0Var6.j0(-559474542);
                    in.swiggy.android.dls.compose.addbutton.p.d(qVar, j0Var.q, str9, i0Var6, 0, 248);
                    i0Var6.s(false);
                }
                return Unit.f87273a;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.open.item.v4.compose.y.i((in.swiggy.android.widget.grid.open.item.v4.compose.kit.q) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.restaurant.collection.item.compose.c.d((u) obj5, (TextColor) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.nux.loginlimit.h.h((String) obj5, (in.swiggy.android.widget.grid.text.box.v2.compose.kit.a) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 21:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.im.cross.sell.compose.factory.k) obj5).a((androidx.compose.foundation.lazy.grid.y) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(513));
                return Unit.f87273a;
            case 22:
                in.swiggy.android.widget.label.compose.f fVar = (in.swiggy.android.widget.label.compose.f) obj5;
                Locale locale = (Locale) obj4;
                androidx.compose.ui.q qVar2 = (androidx.compose.ui.q) obj3;
                m mVar7 = (m) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                i0 i0Var7 = (i0) mVar7;
                if (i0Var7.Z(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    locale.getClass();
                    s0 s0VarA = s0.a(androidx.compose.ui.text.android.k.g(fVar.f74571g, i0Var7).f8379a, androidx.compose.ui.text.android.k.e(fVar.f74574j, i0Var7), 0L, null, null, 0L, null, 65534);
                    s0 s0VarA2 = s0.a(androidx.compose.ui.text.android.k.g(fVar.f74572h, i0Var7).f8379a, androidx.compose.ui.text.android.k.e(fVar.f74575k, i0Var7), 0L, null, null, 0L, fVar.f74576l ? androidx.compose.ui.text.style.k.f8660c : androidx.compose.ui.text.style.k.b, 61438);
                    androidx.compose.ui.text.d dVar2 = new androidx.compose.ui.text.d();
                    for (in.swiggy.android.widget.label.compose.e eVar : fVar.f74569e) {
                        int i14 = dVar2.i(eVar.b ? s0VarA2 : s0VarA);
                        try {
                            boolean z2 = fVar.f74573i;
                            String upperCase = eVar.f74566a;
                            if (z2) {
                                upperCase = upperCase.toUpperCase(locale);
                                upperCase.getClass();
                            }
                            dVar2.c(upperCase);
                            dVar2.f(i14);
                        } catch (Throwable th) {
                            dVar2.f(i14);
                            throw th;
                        }
                    }
                    com.facebook.internal.x.c(qVar2, dVar2.j(), fVar.f74571g, fVar.f74574j, fVar.u, null, 2, false, null, null, false, i0Var7, 1572864, 1952);
                } else {
                    i0Var7.c0();
                }
                return Unit.f87273a;
            case 23:
                ((Integer) obj2).getClass();
                com.google.android.play.core.splitinstall.o.i((in.swiggy.android.widget.menu.combo.item.compose.kit.d) obj5, (androidx.compose.ui.q) obj4, (Function0) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.cross.sell.compose.i.l((String) obj5, (String) obj4, (in.swiggy.android.widget.menu.cross.sell.compose.kit.p) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 25:
                ((Integer) obj2).getClass();
                com.google.common.util.concurrent.c.e((in.swiggy.android.widget.menu.empty.filter.compose.f) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 26:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.J((g1) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.C((m1) obj5, (in.swiggy.android.widget.compose.kit.y) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 28:
                m1 m1Var = (m1) obj5;
                final h1 h1Var = (h1) obj4;
                final in.swiggy.android.widget.compose.kit.y yVar3 = (in.swiggy.android.widget.compose.kit.y) obj3;
                m mVar8 = (m) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                i0 i0Var8 = (i0) mVar8;
                if (i0Var8.Z(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    boolean z3 = m1Var.v;
                    boolean z4 = m1Var.y;
                    boolean z5 = m1Var.z;
                    boolean zG3 = i0Var8.g(h1Var) | i0Var8.g(yVar3);
                    Object objU5 = i0Var8.U();
                    if (zG3 || objU5 == w0Var) {
                        final boolean z6 = z ? 1 : 0;
                        objU5 = new Function0() { // from class: in.swiggy.android.widget.menu.header.compose.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i15 = z6;
                                h1 h1Var2 = h1Var;
                                in.swiggy.android.widget.compose.kit.y yVar4 = yVar3;
                                switch (i15) {
                                    case 0:
                                        h1Var2.setValue(Boolean.FALSE);
                                        yVar4.f69998a.invoke(in.swiggy.android.widget.menu.header.compose.kit.o.f75590a);
                                        break;
                                    default:
                                        h1Var2.setValue(Boolean.FALSE);
                                        yVar4.f69998a.invoke(in.swiggy.android.widget.menu.header.compose.kit.z.f75617a);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var8.t0(objU5);
                    }
                    Function0 function0 = (Function0) objU5;
                    boolean zG4 = i0Var8.g(h1Var) | i0Var8.g(yVar3);
                    Object objU6 = i0Var8.U();
                    if (zG4 || objU6 == w0Var) {
                        objU6 = new Function0() { // from class: in.swiggy.android.widget.menu.header.compose.h
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i15 = i3;
                                h1 h1Var2 = h1Var;
                                in.swiggy.android.widget.compose.kit.y yVar4 = yVar3;
                                switch (i15) {
                                    case 0:
                                        h1Var2.setValue(Boolean.FALSE);
                                        yVar4.f69998a.invoke(in.swiggy.android.widget.menu.header.compose.kit.o.f75590a);
                                        break;
                                    default:
                                        h1Var2.setValue(Boolean.FALSE);
                                        yVar4.f69998a.invoke(in.swiggy.android.widget.menu.header.compose.kit.z.f75617a);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var8.t0(objU6);
                    }
                    in.swiggy.android.widget.menu.header.compose.h0.I(z3, z4, z5, function0, (Function0) objU6, i0Var8, 0);
                } else {
                    i0Var8.c0();
                }
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.menu.header.compose.h0.l((e0) obj5, (Function0) obj4, (androidx.compose.ui.q) obj3, (m) obj, androidx.compose.runtime.j.t(385));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f49298a = i3;
        this.b = obj;
        this.f49299c = obj2;
        this.f49300d = obj3;
    }
}
