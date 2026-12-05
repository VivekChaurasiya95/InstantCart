package com.moengage.richnotification.internal.builder;

import android.content.Context;
import android.hardware.SensorManager;
import android.hardware.display.DisplayManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.FieldOrOneOfBinding;
import in.swiggy.address.formV2.statemanagers.r;
import in.swiggy.address.v5.ui.p;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.accounts.activity.AccountContainerActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24791a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f24791a = i2;
        this.b = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String title;
        int i2 = this.f24791a;
        boolean z = false;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return "RichPush_6.4.1_CollapsedTemplateBuilder build() : Given collapsed type not supported. Type: " + ((String) ((io.ktor.client.plugins.api.c) ((f) obj).f24793c.f11313f).b);
            case 1:
                return "RichPush_6.4.1_ExpandedTemplateBuilder build() : Given expanded state not supported. Mode: " + ((String) ((androidx.browser.customtabs.d) ((f) obj).f24793c.f11314g).f896c);
            case 2:
                return "RichPush_6.4.1_ImageBannerBuilder buildCollapsedImageBanner() : Collapsed template: " + ((io.ktor.client.plugins.api.c) obj);
            case 3:
                return "RichPush_6.4.1_StylizedBasicTemplateBuilder buildExpandedStylizedBasic() : Template: " + ((androidx.browser.customtabs.d) ((h) obj).b.f11314g);
            case 4:
                DisplayMetrics displayMetrics = (DisplayMetrics) obj;
                return "RichPush_6.4.1_TemplateHelper scaleBitmap() : Device dimensions: width: " + displayMetrics.widthPixels + " height: " + displayMetrics.heightPixels;
            case 5:
                return ReverseProtoWriter.forwardWriter_delegate$lambda$1((ReverseProtoWriter) obj);
            case 6:
                return FieldOrOneOfBinding.adapter_delegate$lambda$0((FieldOrOneOfBinding) obj);
            case 7:
                return Float.valueOf(((com.swiggy.android.dw.renderer.view.h) obj).f25691a.getResources().getDisplayMetrics().densityDpi / 160.0f);
            case 8:
                Object systemService = ((Context) ((in.swiggy.android.widget.compact.item.v2.compose.factory.j) obj).b).getSystemService("batterymanager");
                if (systemService instanceof BatteryManager) {
                    return (BatteryManager) systemService;
                }
                return null;
            case 9:
                Object systemService2 = ((Context) ((in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) obj).b).getSystemService("batterymanager");
                if (systemService2 instanceof BatteryManager) {
                    return (BatteryManager) systemService2;
                }
                return null;
            case 10:
                Object systemService3 = ((Context) ((in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj).f73254a).getSystemService(FirebaseAnalytics.Param.LOCATION);
                if (systemService3 instanceof LocationManager) {
                    return (LocationManager) systemService3;
                }
                return null;
            case 11:
                Object systemService4 = ((Context) ((com.airbnb.lottie.network.f) obj).b).getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                if (systemService4 instanceof TelephonyManager) {
                    return (TelephonyManager) systemService4;
                }
                return null;
            case 12:
                Object systemService5 = ((Context) ((com.google.net.cronet.okhttptransport.b) obj).f23455a).getSystemService("connectivity");
                if (systemService5 instanceof ConnectivityManager) {
                    return (ConnectivityManager) systemService5;
                }
                return null;
            case 13:
                Object systemService6 = ((Context) ((in.swiggy.android.mndutils.m) obj).b).getApplicationContext().getSystemService("wifi");
                if (systemService6 instanceof WifiManager) {
                    return (WifiManager) systemService6;
                }
                return null;
            case 14:
                Object systemService7 = ((Context) ((in.swiggy.android.mndutils.n) obj).b).getSystemService("display");
                if (systemService7 instanceof DisplayManager) {
                    return (DisplayManager) systemService7;
                }
                return null;
            case 15:
                Object systemService8 = ((Context) ((in.swiggy.android.web.intentChooser.a) obj).b).getSystemService("sensor");
                if (systemService8 instanceof SensorManager) {
                    return (SensorManager) systemService8;
                }
                return null;
            case 16:
                Object systemService9 = ((Context) ((in.swiggy.android.web.intentChooser.b) obj).b).getSystemService("audio");
                if (systemService9 instanceof AudioManager) {
                    return (AudioManager) systemService9;
                }
                return null;
            case 17:
                Object systemService10 = ((Context) ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) obj).b).getSystemService("audio");
                if (systemService10 instanceof AudioManager) {
                    return (AudioManager) systemService10;
                }
                return null;
            case 18:
                return Integer.valueOf(com.facebook.appevents.j.S(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, ((in.swiggy.address.formV2.statemanagers.j) obj).f28043h.getValue("address_form_distance_threshold")));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return Integer.valueOf(com.facebook.appevents.j.S(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, ((r) obj).f28079j.getValue("address_form_distance_threshold")));
            case 20:
                return Integer.valueOf(((in.swiggy.address.formV2.data.j) obj).f27848a.size());
            case 21:
                in.swiggy.address.searchLocation.c cVar = (in.swiggy.address.searchLocation.c) obj;
                cVar.f28485l.getClass();
                IFeatureFlags iFeatureFlags = cVar.P;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                String value = iFeatureFlags.getValue("enable_request_address");
                if (value == null) {
                    value = "default";
                }
                if (value.equals("default")) {
                    return new in.swiggy.address.searchLocation.data.c();
                }
                try {
                    kotlinx.serialization.json.r rVar = t.f32023a;
                    rVar.getClass();
                    return (in.swiggy.address.searchLocation.data.c) rVar.b(value, in.swiggy.address.searchLocation.data.c.Companion.serializer());
                } catch (Exception unused) {
                    return new in.swiggy.address.searchLocation.data.c();
                }
            case 22:
                String value2 = ((in.swiggy.address.searchLocation.service.nuxService.a) obj).f28540f.getValue("address_defaulting_kill_switch_for_eu");
                return Boolean.valueOf(value2 != null ? com.facebook.appevents.j.O(value2, com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) : false);
            case 23:
                return ((in.swiggy.address.v5.e) obj).O3().getUuid();
            case 24:
                return Boolean.valueOf(!(((in.swiggy.address.v5.ui.k) obj).f29061e instanceof p));
            case 25:
                String str = CommonAppApplication.c0;
                int i3 = LoginActivity.I;
                in.swiggy.android.mxn_common.helpers.b.c((in.swiggy.android.mvvm.services.m) obj, "sessionExpiredDialogTag");
                return Unit.f87273a;
            case 26:
                AccountContainerActivity accountContainerActivity = (AccountContainerActivity) obj;
                int i4 = AccountContainerActivity.C;
                if (accountContainerActivity.w == null) {
                    accountContainerActivity.w = new in.swiggy.android.accounts.activityservices.impl.a(accountContainerActivity);
                }
                androidx.work.impl.model.j jVar = accountContainerActivity.w;
                jVar.getClass();
                return new in.swiggy.android.accounts.viewmodel.a((in.swiggy.android.accounts.activityservices.impl.a) jVar);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                swiggy.android.tejas.feature.referral.model.a aVar = ((in.swiggy.android.accounts.components.data.header.t) obj).f29399m;
                if (aVar != null && (title = aVar.getIn.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer.TITLE java.lang.String()) != null && title.length() != 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 28:
                ((in.swiggy.android.accounts.components.data.footer.b) obj).b.invoke();
                return Unit.f87273a;
            default:
                ((in.swiggy.android.accounts.components.data.header.c) obj).f29309g.invoke();
                return Unit.f87273a;
        }
    }

    public /* synthetic */ e(Object obj, int i2) {
        this.f24791a = i2;
        this.b = obj;
    }
}
