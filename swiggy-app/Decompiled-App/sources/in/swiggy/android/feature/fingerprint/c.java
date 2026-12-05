package in.swiggy.android.feature.fingerprint;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.constraintlayout.core.motion.utils.f;
import androidx.work.impl.model.z;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.nux.utils.FraudDetectionUtils$ClonedAppStrings;
import in.swiggy.android.utils.c0;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f48835a;
    public final f b;

    public c(b bVar, f fVar) {
        bVar.getClass();
        this.f48835a = bVar;
        this.b = fVar;
    }

    public final in.swiggy.android.tejas.feature.dataplatform.model.a a(d dVar) throws NoSuchAlgorithmException {
        String str;
        String strK;
        String ssid;
        String macAddress;
        String str2;
        b bVar = this.f48835a;
        SharedPreferences sharedPreferences = bVar.f48829a;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        in.swiggy.android.tejas.feature.dataplatform.model.c cVar = new in.swiggy.android.tejas.feature.dataplatform.model.c(sharedPreferences.getInt("fingerprint_event_id", 1), bVar.b, "swiggy-android", System.currentTimeMillis(), "1.0.3", "CustomerAndroidDeviceFingerPrint");
        f fVar = this.b;
        in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) fVar.f9032e;
        String string = Settings.Secure.getString(((Context) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) fVar.b)).u().b).getContentResolver(), "android_id");
        string.getClass();
        Build.VERSION.RELEASE.getClass();
        ((in.swiggy.android.commoninterfaces.d) fVar.f9036i).getClass();
        Build.DISPLAY.getClass();
        Build.FINGERPRINT.getClass();
        Context context = (Context) fVar.f9030c;
        String networkOperatorName = ((TelephonyManager) context.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER)).getNetworkOperatorName();
        String str3 = (String) z.r().get("Processor");
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) z.r().get("Hardware");
        String str6 = str5 == null ? "" : str5;
        boolean zBooleanValue = m.I(context.getPackageManager(), "in.swiggy.deliveryapp").booleanValue();
        String upperCase = Build.MANUFACTURER.toUpperCase();
        upperCase.getClass();
        String upperCase2 = Build.MODEL.toUpperCase();
        upperCase2.getClass();
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        String strA = f.a(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        String strA2 = f.a(memoryInfo.totalMem);
        boolean zI = in.swiggy.android.feature.logout.a.I();
        String property = System.getProperty("os.name");
        property.getClass();
        String property2 = System.getProperty("os.version");
        property2.getClass();
        String property3 = System.getProperty("os.arch");
        property3.getClass();
        String displayLanguage = Locale.getDefault().getDisplayLanguage();
        displayLanguage.getClass();
        String displayName = TimeZone.getDefault().getDisplayName();
        displayName.getClass();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        int i2 = displayMetrics.heightPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics2);
        int i3 = displayMetrics2.widthPixels;
        int i4 = context.getResources().getDisplayMetrics().densityDpi;
        String packageName = context.getPackageName();
        packageName.getClass();
        try {
            String packageName2 = context.getPackageName();
            packageName2.getClass();
            strK = c0.k(context, packageName2);
            str = null;
        } catch (Exception e2) {
            str = null;
            w.l("FingerprintEventHelper", e2);
            strK = "";
        }
        boolean z = androidx.compose.ui.graphics.b.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
        try {
            ssid = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getSSID();
        } catch (NullPointerException unused) {
            ssid = str;
        }
        try {
            macAddress = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress();
        } catch (NullPointerException unused2) {
            macAddress = str;
        }
        String strW = m.w();
        String string2 = ((SharedPreferences) fVar.f9031d).getString("adId", "");
        boolean zI2 = z.I();
        in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        String strG = fVar2.G();
        strG.getClass();
        String strT = fVar2.t();
        strT.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        boolean zE = Intrinsics.e(com.facebook.appevents.cloudbridge.c.x(applicationContext).get(FraudDetectionUtils$ClonedAppStrings.IS_CORRECT.getValue()), FraudDetectionUtils$ClonedAppStrings.TRUE.getValue());
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        boolean zI3 = com.facebook.appevents.cloudbridge.c.i(applicationContext2, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) fVar.f9033f)).a());
        boolean zG = com.facebook.appevents.cloudbridge.c.G(new in.swiggy.android.dodigitalmenu.navigator.b(fVar, 21), com.bumptech.glide.e.y((IFeatureFlags) fVar.f9035h));
        String path = context.getFilesDir().getPath();
        path.getClass();
        Context applicationContext3 = context.getApplicationContext();
        applicationContext3.getClass();
        String str7 = (String) com.facebook.appevents.cloudbridge.c.x(applicationContext3).get(FraudDetectionUtils$ClonedAppStrings.DATA.getValue());
        String str8 = str7 == null ? "" : str7;
        Context applicationContext4 = context.getApplicationContext();
        applicationContext4.getClass();
        return new in.swiggy.android.tejas.feature.dataplatform.model.a(cVar, new in.swiggy.android.tejas.feature.fingerprint.a(string, networkOperatorName, str4, str6, zBooleanValue, upperCase, upperCase2, strA, strA2, zI, property, property2, property3, displayLanguage, displayName, i2, i3, i4, packageName, strK, z, ssid, macAddress, strW, string2, zI2, strG, strT, zE, zI3, zG, path, str8, Settings.Secure.getInt(applicationContext4.getContentResolver(), "development_settings_enabled", 0) == 1, dVar != null ? dVar.f48836a : "", (dVar == null || (str2 = dVar.b) == null) ? "" : str2));
    }
}
