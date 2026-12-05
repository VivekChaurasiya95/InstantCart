package com.swiggy.app.core.deviceid.lib;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.Signature;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.display.DisplayManager;
import android.location.LocationManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.BatteryManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import com.swiggy.android.dw.schema.properties.a8;
import com.swiggy.app.core.deviceid.lib.info.o2;
import com.swiggy.app.core.deviceid.lib.info.r2;
import com.swiggy.app.core.deviceid.lib.info.u;
import in.swiggy.android.mndutils.m;
import in.swiggy.android.mndutils.n;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class l {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26596a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f26597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f26598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f26599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f26600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f26601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f26602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f26603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f26604j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f26605k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f26606l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f26607m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public l(Context context) {
        context.getClass();
        this.f26596a = context;
        final int i2 = 4;
        this.b = LazyKt.lazy(new a8(4));
        final int i3 = 1;
        this.f26597c = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i4 = i3;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i5 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i4) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i6 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i6 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i5 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i5);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i4 = 10;
        this.f26598d = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i5 = i4;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i6 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i5) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i7 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i7 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i6 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i6);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i5 = 11;
        this.f26599e = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i6 = i5;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i7 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i6) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i8 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i8 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i7 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i7);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i6 = 12;
        this.f26600f = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i7 = i6;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i8 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i7) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i9 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i9 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i8 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i8);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i7 = 13;
        this.f26601g = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i8 = i7;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i9 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i8) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i10 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i10 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i9 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i9);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i8 = 14;
        this.f26602h = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i9 = i8;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i10 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i9) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i11 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i11 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i10 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i10);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i9 = 15;
        this.f26603i = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i10 = i9;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i11 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i10) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i12 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i12 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i11 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i11);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i10 = 16;
        this.f26604j = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i11 = i10;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i12 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i11) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i13 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i13 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i12 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i12);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i11 = 17;
        this.f26605k = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i12 = i11;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i13 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i12) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i14 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i14 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i13 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i13);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i12 = 8;
        this.f26606l = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i13 = i12;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i14 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i13) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i15 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i15 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i14 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i14);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i13 = 18;
        this.f26607m = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i14 = i13;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i15 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i14) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i16 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i16 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i15 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i15);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i14 = 19;
        this.n = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i15 = i14;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i16 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i15) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i17 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i17 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i16 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i16);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i15 = 20;
        this.o = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i16 = i15;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i17 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i16) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i18 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i18 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i17 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i17);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i16 = 21;
        this.p = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i17 = i16;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i18 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i17) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i19 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i19 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i18 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i18);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i17 = 22;
        this.q = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i18 = i17;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i19 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i18) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i110 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i110 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i19 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i19);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i18 = 23;
        this.r = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i19 = i18;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i110 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i19) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i111 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i111 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i110 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i110);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i19 = 24;
        this.s = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i110 = i19;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i111 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i110) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i112 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i112 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i111 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i111);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i20 = 25;
        this.t = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i110 = i20;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i111 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i110) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i112 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i112 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i111 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i111);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i21 = 0;
        this.u = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i110 = i21;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i111 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i110) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i112 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i112 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i111 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i111);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i22 = 2;
        this.v = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i110 = i22;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i111 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i110) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i112 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i112 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i111 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i111);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i23 = 3;
        this.w = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i110 = i23;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i111 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i110) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i112 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i112 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i111 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i111);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        this.x = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i110 = i2;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i111 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i110) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i112 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i112 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i111 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i111);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i24 = 5;
        this.y = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i110 = i24;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i111 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i110) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i112 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i112 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i111 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i111);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i25 = 6;
        this.z = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i110 = i25;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i111 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i110) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i112 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i112 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i111 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i111);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        this.A = LazyKt.lazy(new a8(5));
        this.B = LazyKt.lazy(new a8(6));
        final int i26 = 7;
        this.C = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i110 = i26;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i111 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i110) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i112 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i112 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i111 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i111);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        final int i27 = 9;
        this.D = LazyKt.lazy(new Function0(this) { // from class: com.swiggy.app.core.deviceid.lib.k
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LocationManager locationManager;
                AudioManager audioManager;
                String strT;
                Display[] displays;
                int i110 = i27;
                String str = "";
                string = null;
                strEncodeToString = null;
                String strEncodeToString = null;
                u uVar = null;
                r2 r2Var = null;
                String string = null;
                boolean z = true;
                int length = 0;
                int i111 = 0;
                boolean zE = false;
                boolean zE2 = false;
                length = 0;
                l lVar = this.b;
                switch (i110) {
                    case 0:
                        Context context2 = lVar.f26596a;
                        context2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.c(context2.getApplicationContext().getApplicationInfo().loadLabel(context2.getApplicationContext().getPackageManager()).toString());
                    case 1:
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(lVar.f26596a);
                        int i112 = Build.VERSION.SDK_INT;
                        com.swiggy.app.core.deviceid.lib.info.j jVar = com.swiggy.app.core.deviceid.lib.info.i.b;
                        if (i112 >= 26) {
                            BatteryManager batteryManager = (BatteryManager) ((Lazy) aVar.f73123c).getF87262a();
                            Integer numValueOf = batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(6)) : null;
                            if (numValueOf != null && numValueOf.intValue() == 2) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.e.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.f.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.g.b;
                            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                                jVar = com.swiggy.app.core.deviceid.lib.info.h.b;
                            } else if (numValueOf != null) {
                                numValueOf.intValue();
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.b(jVar);
                    case 2:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.a(lVar.f26596a).a();
                    case 3:
                        Context context3 = lVar.f26596a;
                        context3.getClass();
                        String str2 = context3.getApplicationContext().getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        str2.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.e(str2);
                    case 4:
                        Context context4 = lVar.f26596a;
                        context4.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.b(androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_FINE_LOCATION") == 0 && androidx.compose.ui.graphics.b.a(context4, "android.permission.ACCESS_COARSE_LOCATION") == 0);
                    case 5:
                        Context context5 = lVar.f26596a;
                        context5.getClass();
                        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar2 = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a();
                        aVar2.f73254a = context5;
                        aVar2.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(aVar2, 10));
                        Lazy lazy = (Lazy) aVar2.b;
                        LocationManager locationManager2 = (LocationManager) lazy.getF87262a();
                        if ((locationManager2 == null || !locationManager2.isProviderEnabled("gps")) && ((locationManager = (LocationManager) lazy.getF87262a()) == null || !locationManager.isProviderEnabled("network"))) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.location.a(z);
                    case 6:
                        Context context6 = lVar.f26596a;
                        context6.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.location.c(Settings.Secure.getInt(context6.getContentResolver(), "mock_location", 0) != 0);
                    case 7:
                        Lazy lazy2 = (Lazy) new in.swiggy.android.web.intentChooser.b(lVar.f26596a).f68557c;
                        AudioManager audioManager2 = (AudioManager) lazy2.getF87262a();
                        if ((audioManager2 == null || audioManager2.getRingerMode() != 0) && ((audioManager = (AudioManager) lazy2.getF87262a()) == null || audioManager.getRingerMode() != 1)) {
                            z = false;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.b(z);
                    case 8:
                        Context context7 = lVar.f26596a;
                        context7.getClass();
                        try {
                            i111 = Settings.System.getInt(context7.getContentResolver(), "screen_brightness", 0);
                            break;
                        } catch (Exception unused) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.a(i111);
                    case 9:
                        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar3 = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(lVar.f26596a);
                        Lazy lazy3 = (Lazy) aVar3.f73384d;
                        ArrayList arrayList = new ArrayList();
                        for (Pair pair : (List) aVar3.f73383c) {
                            AudioManager audioManager3 = (AudioManager) lazy3.getF87262a();
                            int streamVolume = audioManager3 != null ? audioManager3.getStreamVolume(((Number) pair.f87263a).intValue()) : -1;
                            AudioManager audioManager4 = (AudioManager) lazy3.getF87262a();
                            arrayList.add(new o2((String) pair.b, streamVolume, audioManager4 != null ? audioManager4.getStreamMaxVolume(((Number) pair.f87263a).intValue()) : -1));
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.system.e(arrayList);
                    case 10:
                        BatteryManager batteryManager2 = (BatteryManager) ((Lazy) new in.swiggy.android.widget.compact.item.v2.compose.factory.j(lVar.f26596a).f69783c).getF87262a();
                        return new com.swiggy.app.core.deviceid.lib.signals.battery.a(batteryManager2 != null ? batteryManager2.getIntProperty(4) : -1);
                    case 11:
                        Context context8 = lVar.f26596a;
                        context8.getClass();
                        try {
                            ApplicationInfo applicationInfo = context8.getPackageManager().getApplicationInfo(context8.getPackageName(), 0);
                            applicationInfo.getClass();
                            String str3 = applicationInfo.sourceDir;
                            str3.getClass();
                            str = str3;
                        } catch (Exception unused2) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.f(str);
                    case 12:
                        Context context9 = lVar.f26596a;
                        context9.getClass();
                        String packageName = context9.getPackageName();
                        packageName.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.h(packageName);
                    case 13:
                        Context context10 = lVar.f26596a;
                        context10.getClass();
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
                        bVar.f23455a = context10;
                        bVar.b = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(bVar, 12));
                        Lazy lazy4 = (Lazy) bVar.b;
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) lazy4.getF87262a();
                            Network activeNetwork = connectivityManager != null ? connectivityManager.getActiveNetwork() : null;
                            ConnectivityManager connectivityManager2 = (ConnectivityManager) lazy4.getF87262a();
                            NetworkCapabilities networkCapabilities = connectivityManager2 != null ? connectivityManager2.getNetworkCapabilities(activeNetwork) : null;
                            z = networkCapabilities != null && networkCapabilities.hasTransport(4);
                        } catch (Exception unused3) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.e(z);
                    case 14:
                        Context context11 = lVar.f26596a;
                        context11.getClass();
                        try {
                            zE = Intrinsics.e(Settings.Global.getString(context11.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused4) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.c(zE);
                    case 15:
                        Context context12 = lVar.f26596a;
                        context12.getClass();
                        try {
                            zE2 = Intrinsics.e(Settings.Global.getString(context12.getContentResolver(), "private_dns_mode"), "hostname");
                            break;
                        } catch (Exception unused5) {
                        }
                        if (zE2) {
                            try {
                                string = Settings.Global.getString(context12.getContentResolver(), "private_dns_specifier");
                                break;
                            } catch (Exception unused6) {
                            }
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.d(string);
                    case 16:
                        try {
                            WifiManager wifiManager = (WifiManager) ((Lazy) new m(lVar.f26596a).f57184c).getF87262a();
                            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
                            if ((connectionInfo != null ? connectionInfo.getSSID() : null) == null || Intrinsics.e(connectionInfo.getSSID(), "<unknown ssid>")) {
                                strT = null;
                            } else {
                                String ssid = connectionInfo.getSSID();
                                ssid.getClass();
                                strT = x.t(ssid, "\"", "", false);
                            }
                            r2Var = new r2(connectionInfo != null ? connectionInfo.getBSSID() : null, strT);
                        } catch (Exception unused7) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.f(r2Var);
                    case 17:
                        Lazy lazy5 = (Lazy) new com.airbnb.lottie.network.f(lVar.f26596a, 14).f14457c;
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) lazy5.getF87262a();
                            String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
                            TelephonyManager telephonyManager2 = (TelephonyManager) lazy5.getF87262a();
                            uVar = new u(networkOperatorName, telephonyManager2 != null ? telephonyManager2.getNetworkCountryIso() : null);
                        } catch (Exception unused8) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.network.a(uVar);
                    case 18:
                        Context context13 = lVar.f26596a;
                        context13.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.c(context13.getResources().getDisplayMetrics().density);
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        Context context14 = lVar.f26596a;
                        context14.getClass();
                        DisplayMetrics displayMetrics = context14.getResources().getDisplayMetrics();
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.d(new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
                    case 20:
                        DisplayManager displayManager = (DisplayManager) ((Lazy) new n(lVar.f26596a, 14).f57224c).getF87262a();
                        if (displayManager != null && (displays = displayManager.getDisplays()) != null) {
                            length = displays.length;
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.screen.b(length);
                    case 21:
                        SensorManager sensorManager = (SensorManager) ((Lazy) new in.swiggy.android.web.intentChooser.a(lVar.f26596a, 14).f68555c).getF87262a();
                        List<Sensor> sensorList = sensorManager != null ? sensorManager.getSensorList(8) : null;
                        return new com.swiggy.app.core.deviceid.lib.signals.sensor.a(sensorList != null ? !sensorList.isEmpty() : false);
                    case 22:
                        Context context15 = lVar.f26596a;
                        context15.getClass();
                        try {
                            Signature[] signatureArr = context15.getPackageManager().getPackageInfo(context15.getPackageName(), 64).signatures;
                            signatureArr.getClass();
                            if (signatureArr.length != 0) {
                                strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(signatureArr[0].toByteArray()), 0);
                                break;
                            }
                        } catch (Exception unused9) {
                        }
                        return new com.swiggy.app.core.deviceid.lib.signals.app.i(strEncodeToString);
                    case 23:
                        return new com.swiggy.app.core.deviceid.lib.signalproviders.app.b(lVar.f26596a).a();
                    case 24:
                        Context context16 = lVar.f26596a;
                        context16.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.a((context16.getApplicationContext().getApplicationInfo().flags & 2) != 0);
                    default:
                        Context context17 = lVar.f26596a;
                        context17.getClass();
                        return new com.swiggy.app.core.deviceid.lib.signals.app.b(context17.getApplicationContext().getPackageManager().getPackageInfo(context17.getPackageName(), 0).firstInstallTime);
                }
            }
        });
        this.E = LazyKt.lazy(new a8(7));
    }
}
