package in.swiggy.android.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.address.formV2.AddressFormActivityV2;
import in.swiggy.android.activities.AddressActivityV5;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.SearchLocationActivityV3;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.addresskit.models.AddressPageMetaData;
import in.swiggy.android.addresskit.models.EntryType;
import in.swiggy.android.addresskit.models.MovieBeamAddressContext;
import in.swiggy.android.addresskit.models.SearchLocationV3MetaData;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.apputils.OFOAddressFormFieldsConfig;
import in.swiggy.android.apputils.ScreenConfiguration;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.launchericons.LauncherType;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsDetailAnalyticsData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.notificationkit.interfaces.a {
    public static AddressFormConfig b(String str, String str2, BusinessLine businessLine, String str3, String str4, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str5, boolean z, String str6, AddressFormConfiguration addressFormConfiguration, AddressFormFocusField addressFormFocusField, boolean z2, Map map, int i2) {
        AddressFormConfiguration addressFormConfiguration2;
        BusinessLine businessLine2 = (i2 & 4) != 0 ? BusinessLine.Food : businessLine;
        String str7 = (i2 & 16) != 0 ? null : str4;
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration2 = (i2 & 32) != 0 ? null : searchedLocationUiDataConfiguration;
        String str8 = (i2 & 64) != 0 ? null : str5;
        String strG = (i2 & 256) != 0 ? androidx.compose.ui.unit.a.g() : str6;
        if ((i2 & 512) != 0) {
            addressFormConfiguration2 = new AddressFormConfiguration(false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 16383, null);
        } else {
            addressFormConfiguration2 = addressFormConfiguration;
        }
        AddressFormFocusField addressFormFocusField2 = (i2 & 1024) == 0 ? addressFormFocusField : null;
        boolean showChangeButton = (i2 & Barcode.FORMAT_PDF417) != 0 ? addressFormConfiguration2.getShowChangeButton() : z2;
        Map mapC = (i2 & 4096) != 0 ? p0.c() : map;
        str.getClass();
        businessLine2.getClass();
        str3.getClass();
        strG.getClass();
        addressFormConfiguration2.getClass();
        mapC.getClass();
        return new AddressFormConfig(str, str2, businessLine2, str3, str7, searchedLocationUiDataConfiguration2, str8, z, strG, null, addressFormFocusField2, addressFormConfiguration2.copy((12287 & 1) != 0 ? addressFormConfiguration2.enableAddressLine1 : false, (12287 & 2) != 0 ? addressFormConfiguration2.enableAddressLine2 : false, (12287 & 4) != 0 ? addressFormConfiguration2.enableDirectionsToReach : false, (12287 & 8) != 0 ? addressFormConfiguration2.enableVoiceDirections : false, (12287 & 16) != 0 ? addressFormConfiguration2.focusDirectionsToReach : false, (12287 & 32) != 0 ? addressFormConfiguration2.enableContactName : false, (12287 & 64) != 0 ? addressFormConfiguration2.enableContactMobile : false, (12287 & 128) != 0 ? addressFormConfiguration2.annotationsEditable : false, (12287 & 256) != 0 ? addressFormConfiguration2.annotationHomeEditable : false, (12287 & 512) != 0 ? addressFormConfiguration2.annotationWorkEditable : false, (12287 & 1024) != 0 ? addressFormConfiguration2.annotationOtherEditable : false, (12287 & Barcode.FORMAT_PDF417) != 0 ? addressFormConfiguration2.annotationFriendsAndFamilyEditable : false, (12287 & 4096) != 0 ? addressFormConfiguration2.showChangeButton : showChangeButton, (12287 & 8192) != 0 ? addressFormConfiguration2.editTextColor : 0), mapC, 512, null);
    }

    public static Intent c(Application application, String str, MovieBeamAddressContext movieBeamAddressContext, BusinessLine businessLine, AddressFormFocusField addressFormFocusField) {
        application.getClass();
        str.getClass();
        businessLine.getClass();
        AddressFormConfig addressFormConfig = new AddressFormConfig(str, null, businessLine, "add_address", null, null, null, false, null, movieBeamAddressContext, addressFormFocusField, null, null, 6400, null);
        Intent intent = new Intent(application, (Class<?>) AddressFormActivityV2.class);
        intent.putExtra("extra_address_form_config", addressFormConfig);
        return intent;
    }

    public static String d(int i2, String str, String str2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        str.getClass();
        LinkedHashMap linkedHashMapI = p0.i(new Pair("facetName", str));
        if (str2 != null) {
            linkedHashMapI.put("facetValue", str2);
        }
        String strC = kotlin.jvm.internal.m.t().c(linkedHashMapI);
        strC.getClass();
        return strC;
    }

    public static void e(String str, String str2, String str3, String str4, in.swiggy.android.analytics.interfaces.a aVar) {
        in.swiggy.android.analytics.interfaces.a aVar2;
        in.swiggy.android.analytics.gtm.c cVarI;
        str.getClass();
        str4.getClass();
        if (str4.equals("dash")) {
            aVar2 = aVar;
            cVarI = aVar2.i(str, str2, "", "-", str3, androidx.compose.ui.unit.a.q("screen_source", "dash"));
        } else {
            aVar2 = aVar;
            cVarI = aVar2.i(str, str2, "", "-", str3, androidx.compose.ui.unit.a.q("screen_source", "food"));
        }
        aVar2.d(cVarI);
    }

    public static void f(String str, String str2, String str3, String str4, in.swiggy.android.analytics.interfaces.a aVar) {
        in.swiggy.android.analytics.interfaces.a aVar2;
        in.swiggy.android.analytics.gtm.c cVarI;
        str.getClass();
        str4.getClass();
        if (str4.equals("dash")) {
            cVarI = aVar.i(str, str2, "", "-", str3, androidx.compose.ui.unit.a.q("screen_source", "dash"));
            aVar2 = aVar;
        } else {
            aVar2 = aVar;
            cVarI = aVar2.i(str, str2, "", "-", str3, androidx.compose.ui.unit.a.q("screen_source", "food"));
        }
        aVar2.a(cVarI);
    }

    public static final void g(String str, String str2, VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData, String str3, in.swiggy.android.analytics.interfaces.a aVar) {
        str.getClass();
        voiceDirectionsDetailAnalyticsData.getClass();
        str3.getClass();
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        rVar.getClass();
        e(str, str2, rVar.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData), str3, aVar);
    }

    public static final void h(String str, VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData, String str2, in.swiggy.android.analytics.interfaces.a aVar) {
        str.getClass();
        voiceDirectionsBaseAnalyticsData.getClass();
        str2.getClass();
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        rVar.getClass();
        e(str, in.swiggy.android.tejas.oldapi.models.googleplace.c.OK_RESPONSE, rVar.d(VoiceDirectionsBaseAnalyticsData.INSTANCE.serializer(), voiceDirectionsBaseAnalyticsData), str2, aVar);
    }

    public static final void i(String str, VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData, String str2, in.swiggy.android.analytics.interfaces.a aVar) {
        str.getClass();
        voiceDirectionsDetailAnalyticsData.getClass();
        str2.getClass();
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        rVar.getClass();
        f(str, "Recording complete", rVar.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData), str2, aVar);
    }

    public static final void j(String str, VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData, String str2, in.swiggy.android.analytics.interfaces.a aVar) {
        str.getClass();
        voiceDirectionsDetailAnalyticsData.getClass();
        str2.getClass();
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        rVar.getClass();
        f(str, "Tap to Record a Voice Direction", rVar.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData), str2, aVar);
    }

    public static final void k(String str, VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData, String str2, in.swiggy.android.analytics.interfaces.a aVar) {
        str.getClass();
        voiceDirectionsDetailAnalyticsData.getClass();
        str2.getClass();
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        rVar.getClass();
        e(str, "Tap to Record a Voice Direction", rVar.d(VoiceDirectionsDetailAnalyticsData.INSTANCE.serializer(), voiceDirectionsDetailAnalyticsData), str2, aVar);
    }

    public static void l(Fragment fragment, ScreenConfiguration screenConfiguration, int i2, String str, BusinessLine businessLine) {
        fragment.getClass();
        businessLine.getClass();
        AddressPageMetaData addressPageMetaDataT = t(screenConfiguration, null, str, null);
        Intent intent = new Intent(fragment.getActivity(), (Class<?>) AddressActivityV5.class);
        intent.putExtra("ADDRESS_PAGE_META_DATA", addressPageMetaDataT);
        intent.putExtra("extra_business_line", businessLine);
        fragment.startActivityForResult(intent, i2);
    }

    public static void m(Activity activity, androidx.activity.result.b bVar, ScreenConfiguration screenConfiguration, int i2, String str, String str2, Nudge nudge, BusinessLine businessLine, int i3) {
        androidx.activity.result.b bVar2 = (i3 & 2) != 0 ? null : bVar;
        Nudge nudge2 = (i3 & 64) == 0 ? nudge : null;
        BusinessLine businessLine2 = (i3 & 128) != 0 ? BusinessLine.Food : businessLine;
        activity.getClass();
        businessLine2.getClass();
        if ((Intrinsics.e(screenConfiguration.getF30245c(), "ofo-add-shared-address") || (screenConfiguration instanceof OFOAddressFormFieldsConfig)) && str2 != null) {
            o(activity, bVar2, b(str2, null, businessLine2, screenConfiguration.getF30245c(), screenConfiguration.getF30230d(), screenConfiguration.getF30246d(), null, false, null, screenConfiguration.getB(), screenConfiguration.getF30248f(), screenConfiguration.getF30247e(), null, 4352), i2);
            return;
        }
        AddressPageMetaData addressPageMetaDataT = t(screenConfiguration, str, str2, nudge2);
        Intent intent = new Intent(activity, (Class<?>) AddressActivityV5.class);
        intent.putExtra("ADDRESS_PAGE_META_DATA", addressPageMetaDataT);
        intent.putExtra("extra_business_line", businessLine2);
        if (bVar2 != null) {
            bVar2.a(intent);
        } else if (i2 != -1) {
            activity.startActivityForResult(intent, i2);
        } else {
            activity.startActivity(intent);
        }
    }

    public static void n(in.swiggy.android.mvvm.services.m mVar, AddressTwoStepScreen1Configuration addressTwoStepScreen1Configuration, String str) {
        BusinessLine businessLine = BusinessLine.Food;
        mVar.getClass();
        businessLine.getClass();
        AddressPageMetaData addressPageMetaDataT = t(addressTwoStepScreen1Configuration, null, str, null);
        Intent intent = new Intent(mVar.getActivity(), (Class<?>) AddressActivityV5.class);
        intent.putExtra("ADDRESS_PAGE_META_DATA", addressPageMetaDataT);
        intent.putExtra("extra_business_line", businessLine);
        mVar.C(intent, 146);
    }

    public static void o(Activity activity, androidx.activity.result.b bVar, AddressFormConfig addressFormConfig, int i2) {
        activity.getClass();
        Intent intent = new Intent(activity, (Class<?>) AddressFormActivityV2.class);
        intent.putExtra("extra_address_form_config", addressFormConfig);
        if (bVar != null) {
            bVar.a(intent);
        } else if (i2 != -1) {
            activity.startActivityForResult(intent, i2);
        } else {
            activity.startActivity(intent);
        }
    }

    public static void p(String str, in.swiggy.android.deeplink.c cVar, Activity activity) {
        cVar.getClass();
        Intent intent = new Intent();
        intent.setData(Uri.parse(str));
        Bundle bundleA = cVar.a(intent, activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null, false);
        if (bundleA == null) {
            if (activity != null) {
                int i2 = HomeActivity.r2;
                kotlin.jvm.internal.m.K(activity, str);
                u(activity);
                return;
            }
            return;
        }
        Intent intent2 = new Intent(activity, (Class<?>) HomeActivity.class);
        intent2.putExtras(bundleA);
        intent2.addFlags(268468224);
        if (activity != null) {
            activity.startActivity(intent2);
        }
        u(activity);
    }

    public static void q(Activity activity, in.swiggy.android.deeplink.interfaces.a aVar, io.reactivex.processors.a aVar2, io.reactivex.processors.a aVar3, SharedPreferences sharedPreferences, in.swiggy.android.deeplink.c cVar) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        sharedPreferences.getClass();
        cVar.getClass();
        if (activity != null) {
            ((in.swiggy.android.discovery.dynamicbottombar.b) aVar).b = null;
            in.swiggy.android.apputils.deeplink.a aVar4 = (in.swiggy.android.apputils.deeplink.a) aVar2.s();
            String string = sharedPreferences.getString("android_deferred_uris", "android-app://com.android.vending,android-app://in.swiggy.android,android-app://com.miui.global.packageinstaller,android-app://com.Slack,android-app://com.realme.securitycheck");
            if (string != null) {
                StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
            }
            String string2 = sharedPreferences.getString("deferred_deeplink", null);
            String str = aVar4 != null ? aVar4.f30317a : null;
            DeeplinkSource deeplinkSource = aVar4 != null ? aVar4.b : null;
            int i2 = deeplinkSource == null ? -1 : l.f68039a[deeplinkSource.ordinal()];
            if (i2 == 1) {
                p(aVar4.f30317a, cVar, activity);
                return;
            }
            if (i2 == 2) {
                if (string2 != null && aVar4.f30317a != null) {
                    p(string2, cVar, activity);
                    return;
                }
                if (aVar4.f30317a != null && !sharedPreferences.getBoolean("nux_skip_flow", false)) {
                    p(aVar4.f30317a, cVar, activity);
                    return;
                }
                androidx.compose.ui.unit.a.s(sharedPreferences, "nux_skip_flow");
                int i3 = HomeActivity.r2;
                if (str == null) {
                    str = "";
                }
                kotlin.jvm.internal.m.K(activity, str);
                u(activity);
                return;
            }
            if (i2 == 3) {
                if ((aVar4 != null ? aVar4.f30317a : null) != null) {
                    p(aVar4 != null ? aVar4.f30317a : null, cVar, activity);
                    return;
                }
                int i4 = HomeActivity.r2;
                if (str == null) {
                    str = "";
                }
                kotlin.jvm.internal.m.K(activity, str);
                u(activity);
                return;
            }
            if (i2 == 4) {
                String str2 = aVar4.f30317a;
                Intent intent = new Intent();
                intent.setData(Uri.parse(str2));
                activity.startActivity(cVar.b(intent));
                activity.finish();
                return;
            }
            if (string2 != null) {
                p(string2, cVar, activity);
                return;
            }
            int i5 = HomeActivity.r2;
            if (str == null) {
                str = "";
            }
            kotlin.jvm.internal.m.K(activity, str);
            u(activity);
        }
    }

    public static void r(Activity activity, androidx.activity.result.b bVar, int i2, BusinessLine businessLine, int i3) {
        if ((i3 & 2) != 0) {
            bVar = null;
        }
        boolean z = (i3 & 16) == 0;
        boolean z2 = (i3 & 64) == 0;
        if ((i3 & 128) != 0) {
            businessLine = BusinessLine.Food;
        }
        BusinessLine businessLine2 = businessLine;
        activity.getClass();
        businessLine2.getClass();
        Intent intent = new Intent(activity, (Class<?>) SearchLocationActivityV3.class);
        intent.putExtra("search_location_v3_meta_data", new SearchLocationV3MetaData(false, z, false, z2, businessLine2, null));
        if (bVar != null) {
            bVar.a(intent);
        } else {
            activity.startActivityForResult(intent, i2);
        }
    }

    public static void s(Fragment fragment, int i2, boolean z, boolean z2, BusinessLine businessLine, int i3) {
        boolean z3 = (i3 & 4) != 0 ? false : z;
        boolean z4 = (i3 & 16) != 0 ? false : z2;
        fragment.getClass();
        businessLine.getClass();
        Intent intent = new Intent(fragment.getContext(), (Class<?>) SearchLocationActivityV3.class);
        intent.putExtra("search_location_v3_meta_data", new SearchLocationV3MetaData(z3, false, z4, false, businessLine, null, 8, null));
        fragment.startActivityForResult(intent, i2);
    }

    public static AddressPageMetaData t(ScreenConfiguration screenConfiguration, String str, String str2, Nudge nudge) {
        EntryType entryType;
        String f30220e = screenConfiguration.getF30245c();
        String f30221f = screenConfiguration.getF30230d();
        SearchedLocationUiDataConfiguration f30222g = screenConfiguration.getF30246d();
        if (screenConfiguration.getF30253f()) {
            entryType = EntryType.SELECT_ADDRESS;
        } else {
            entryType = screenConfiguration.getB() ? EntryType.EDIT_ADDRESS : EntryType.ADD_ADDRESS;
        }
        return new AddressPageMetaData(f30220e, str, str2, f30221f, f30222g, nudge, entryType, null, 128, null);
    }

    public static void u(Activity activity) {
        if (activity != null) {
            activity.setResult(-1);
            activity.finish();
        }
        if (activity != null) {
            activity.getCallingActivity();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ea, code lost:
    
        if (r13.i(r11, false, false, r0) == r14) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0114, code lost:
    
        if (r13.i(r11, true, true, r0) == r14) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x013b, code lost:
    
        if (r13.i(r11, false, false, r0) == r14) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(SharedPreferences sharedPreferences, s sVar, ContinuationImpl continuationImpl) {
        LaunchersUseCase$appearOrDisAppearLauncherIcon$1 launchersUseCase$appearOrDisAppearLauncherIcon$1;
        String string;
        if (continuationImpl instanceof LaunchersUseCase$appearOrDisAppearLauncherIcon$1) {
            launchersUseCase$appearOrDisAppearLauncherIcon$1 = (LaunchersUseCase$appearOrDisAppearLauncherIcon$1) continuationImpl;
            int i2 = launchersUseCase$appearOrDisAppearLauncherIcon$1.f67983f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67983f = i2 - Integer.MIN_VALUE;
            } else {
                launchersUseCase$appearOrDisAppearLauncherIcon$1 = new LaunchersUseCase$appearOrDisAppearLauncherIcon$1(this, continuationImpl);
            }
        } else {
            launchersUseCase$appearOrDisAppearLauncherIcon$1 = new LaunchersUseCase$appearOrDisAppearLauncherIcon$1(this, continuationImpl);
        }
        Object obj = launchersUseCase$appearOrDisAppearLauncherIcon$1.f67981d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = launchersUseCase$appearOrDisAppearLauncherIcon$1.f67983f;
        if (i3 == 0) {
            kotlin.l.b(obj);
            string = sharedPreferences.getString("im_launcher_state_v2", "default");
            if (Intrinsics.e(sVar.f68088a.getString("enable_im_app_shortcut", "default"), in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67979a = sharedPreferences;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.b = sVar;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67980c = string;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67983f = 1;
                if (sVar.g(launchersUseCase$appearOrDisAppearLauncherIcon$1) != coroutineSingletons) {
                }
            } else if (Intrinsics.e(sVar.f68088a.getString("enable_im_app_shortcut", "default"), "true")) {
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67979a = sharedPreferences;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.b = sVar;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67980c = string;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67983f = 2;
                if (sVar.b(launchersUseCase$appearOrDisAppearLauncherIcon$1) != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        if (i3 != 1 && i3 != 2) {
            if (i3 == 3) {
                kotlin.l.b(obj);
                return Unit.f87273a;
            }
            if (i3 == 4) {
                kotlin.l.b(obj);
                return Unit.f87273a;
            }
            if (i3 == 5) {
                kotlin.l.b(obj);
                return Unit.f87273a;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str = launchersUseCase$appearOrDisAppearLauncherIcon$1.f67980c;
        sVar = launchersUseCase$appearOrDisAppearLauncherIcon$1.b;
        SharedPreferences sharedPreferences2 = launchersUseCase$appearOrDisAppearLauncherIcon$1.f67979a;
        kotlin.l.b(obj);
        string = str;
        sharedPreferences = sharedPreferences2;
        if (!sharedPreferences.getBoolean("user_consented_im_launch", false)) {
            if (Intrinsics.e(string, "disabled")) {
                if (!sVar.c()) {
                    return Unit.f87273a;
                }
                String icon = LauncherType.IM.getIcon();
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67979a = null;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.b = null;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67980c = null;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67983f = 5;
            }
            return Unit.f87273a;
        }
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -1609594047) {
                if (iHashCode != 270940796) {
                    if (iHashCode == 1544803905 && string.equals("default")) {
                        return Unit.f87273a;
                    }
                } else if (string.equals("disabled")) {
                    if (!sVar.c()) {
                        return Unit.f87273a;
                    }
                    String icon2 = LauncherType.IM.getIcon();
                    launchersUseCase$appearOrDisAppearLauncherIcon$1.f67979a = null;
                    launchersUseCase$appearOrDisAppearLauncherIcon$1.b = null;
                    launchersUseCase$appearOrDisAppearLauncherIcon$1.f67980c = null;
                    launchersUseCase$appearOrDisAppearLauncherIcon$1.f67983f = 4;
                }
            } else if (string.equals("enabled")) {
                if (sVar.c()) {
                    return Unit.f87273a;
                }
                String icon3 = LauncherType.IM.getIcon();
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67979a = null;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.b = null;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67980c = null;
                launchersUseCase$appearOrDisAppearLauncherIcon$1.f67983f = 3;
            }
        }
        return Unit.f87273a;
    }
}
