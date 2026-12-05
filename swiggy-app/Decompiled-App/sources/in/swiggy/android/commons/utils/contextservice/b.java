package in.swiggy.android.commons.utils.contextservice;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.y;
import androidx.core.content.FileProvider;
import androidx.transition.o;
import androidx.work.impl.model.z;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.newrelic.agent.android.api.common.WanType;
import in.juspay.hyperupi.UPIConstants;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.utils.d;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.imageutil.g;
import in.swiggy.android.commons.utils.j;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.e;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.kmm.asseturlbuilder.ImageFormat;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f31948l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31949a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f31950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f31951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f31952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f31953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z f31954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f31955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f31956i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f31957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f31958k;

    public b(SwiggyApplication swiggyApplication, j jVar, y yVar, b3 b3Var, dagger.a aVar, e eVar) {
        swiggyApplication.getClass();
        jVar.getClass();
        aVar.getClass();
        this.f31949a = swiggyApplication;
        this.b = jVar;
        this.f31950c = yVar;
        this.f31951d = aVar;
        this.f31952e = eVar;
        ImageFormat imageFormat = ImageFormat.Avif;
        final int i2 = 0;
        this.f31955h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commons.utils.contextservice.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        BusinessLine businessLine = BusinessLine.Food;
                        y yVar2 = bVar.f31950c;
                        Pair pair = new Pair(businessLine, yVar2.invoke(businessLine));
                        BusinessLine businessLine2 = BusinessLine.Dineout;
                        Pair pair2 = new Pair(businessLine2, yVar2.invoke(businessLine2));
                        BusinessLine businessLine3 = BusinessLine.Events;
                        Pair pair3 = new Pair(businessLine3, yVar2.invoke(businessLine3));
                        BusinessLine businessLine4 = BusinessLine.Instamart;
                        Pair pair4 = new Pair(businessLine4, yVar2.invoke(businessLine4));
                        BusinessLine businessLine5 = BusinessLine.Gifting;
                        return p0.g(pair, pair2, pair3, pair4, new Pair(businessLine5, yVar2.invoke(businessLine5)));
                    case 1:
                        return in.swiggy.android.feature.logout.a.F(bVar.f31949a);
                    case 2:
                        boolean zO = false;
                        try {
                            SharedPreferences sharedPreferences = (SharedPreferences) bVar.f31956i.getF87262a();
                            if (sharedPreferences != null && (string = sharedPreferences.getString("android_enable_cross_faded_images", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) != null) {
                                zO = com.facebook.appevents.j.O(string, false);
                            }
                            break;
                        } catch (Exception e2) {
                            w.l("b", e2);
                        }
                        return Boolean.valueOf(zO);
                    default:
                        return (BusinessLine) bVar.f31952e.invoke();
                }
            }
        });
        final int i3 = 1;
        this.f31956i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commons.utils.contextservice.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        BusinessLine businessLine = BusinessLine.Food;
                        y yVar2 = bVar.f31950c;
                        Pair pair = new Pair(businessLine, yVar2.invoke(businessLine));
                        BusinessLine businessLine2 = BusinessLine.Dineout;
                        Pair pair2 = new Pair(businessLine2, yVar2.invoke(businessLine2));
                        BusinessLine businessLine3 = BusinessLine.Events;
                        Pair pair3 = new Pair(businessLine3, yVar2.invoke(businessLine3));
                        BusinessLine businessLine4 = BusinessLine.Instamart;
                        Pair pair4 = new Pair(businessLine4, yVar2.invoke(businessLine4));
                        BusinessLine businessLine5 = BusinessLine.Gifting;
                        return p0.g(pair, pair2, pair3, pair4, new Pair(businessLine5, yVar2.invoke(businessLine5)));
                    case 1:
                        return in.swiggy.android.feature.logout.a.F(bVar.f31949a);
                    case 2:
                        boolean zO = false;
                        try {
                            SharedPreferences sharedPreferences = (SharedPreferences) bVar.f31956i.getF87262a();
                            if (sharedPreferences != null && (string = sharedPreferences.getString("android_enable_cross_faded_images", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) != null) {
                                zO = com.facebook.appevents.j.O(string, false);
                            }
                            break;
                        } catch (Exception e2) {
                            w.l("b", e2);
                        }
                        return Boolean.valueOf(zO);
                    default:
                        return (BusinessLine) bVar.f31952e.invoke();
                }
            }
        });
        final int i4 = 2;
        this.f31957j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commons.utils.contextservice.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        BusinessLine businessLine = BusinessLine.Food;
                        y yVar2 = bVar.f31950c;
                        Pair pair = new Pair(businessLine, yVar2.invoke(businessLine));
                        BusinessLine businessLine2 = BusinessLine.Dineout;
                        Pair pair2 = new Pair(businessLine2, yVar2.invoke(businessLine2));
                        BusinessLine businessLine3 = BusinessLine.Events;
                        Pair pair3 = new Pair(businessLine3, yVar2.invoke(businessLine3));
                        BusinessLine businessLine4 = BusinessLine.Instamart;
                        Pair pair4 = new Pair(businessLine4, yVar2.invoke(businessLine4));
                        BusinessLine businessLine5 = BusinessLine.Gifting;
                        return p0.g(pair, pair2, pair3, pair4, new Pair(businessLine5, yVar2.invoke(businessLine5)));
                    case 1:
                        return in.swiggy.android.feature.logout.a.F(bVar.f31949a);
                    case 2:
                        boolean zO = false;
                        try {
                            SharedPreferences sharedPreferences = (SharedPreferences) bVar.f31956i.getF87262a();
                            if (sharedPreferences != null && (string = sharedPreferences.getString("android_enable_cross_faded_images", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) != null) {
                                zO = com.facebook.appevents.j.O(string, false);
                            }
                            break;
                        } catch (Exception e2) {
                            w.l("b", e2);
                        }
                        return Boolean.valueOf(zO);
                    default:
                        return (BusinessLine) bVar.f31952e.invoke();
                }
            }
        });
        final int i5 = 3;
        this.f31958k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.commons.utils.contextservice.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i6 = i5;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        BusinessLine businessLine = BusinessLine.Food;
                        y yVar2 = bVar.f31950c;
                        Pair pair = new Pair(businessLine, yVar2.invoke(businessLine));
                        BusinessLine businessLine2 = BusinessLine.Dineout;
                        Pair pair2 = new Pair(businessLine2, yVar2.invoke(businessLine2));
                        BusinessLine businessLine3 = BusinessLine.Events;
                        Pair pair3 = new Pair(businessLine3, yVar2.invoke(businessLine3));
                        BusinessLine businessLine4 = BusinessLine.Instamart;
                        Pair pair4 = new Pair(businessLine4, yVar2.invoke(businessLine4));
                        BusinessLine businessLine5 = BusinessLine.Gifting;
                        return p0.g(pair, pair2, pair3, pair4, new Pair(businessLine5, yVar2.invoke(businessLine5)));
                    case 1:
                        return in.swiggy.android.feature.logout.a.F(bVar.f31949a);
                    case 2:
                        boolean zO = false;
                        try {
                            SharedPreferences sharedPreferences = (SharedPreferences) bVar.f31956i.getF87262a();
                            if (sharedPreferences != null && (string = sharedPreferences.getString("android_enable_cross_faded_images", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) != null) {
                                zO = com.facebook.appevents.j.O(string, false);
                            }
                            break;
                        } catch (Exception e2) {
                            w.l("b", e2);
                        }
                        return Boolean.valueOf(zO);
                    default:
                        return (BusinessLine) bVar.f31952e.invoke();
                }
            }
        });
    }

    public final String A(BusinessLine businessLine, String str) {
        businessLine.getClass();
        return g.j(this.f31949a, str, -1, -1, false, false, false, businessLine, false, false, 1664);
    }

    public final String B() {
        try {
            int i2 = Build.VERSION.SDK_INT;
            Context context = this.f31949a;
            if (i2 < 30) {
                return E().getInstallerPackageName(context.getApplicationContext().getPackageName());
            }
            String installingPackageName = E().getInstallSourceInfo(context.getApplicationContext().getPackageName()).getInstallingPackageName();
            return installingPackageName == null ? E().getInstallSourceInfo(context.getApplicationContext().getPackageName()).getInitiatingPackageName() : installingPackageName;
        } catch (Exception e2) {
            return e2.toString();
        }
    }

    public final String C(int i2, int i3, BusinessLine businessLine, String str, Map map, boolean z, boolean z2) {
        str.getClass();
        businessLine.getClass();
        return ((in.swiggy.android.utils.metadata.a) ((in.swiggy.android.commons.utils.mediametadata.a) this.f31951d.get())).a(c.i(i2, i3, 192, this, businessLine, str, z, z2), map);
    }

    public final String D() {
        Object systemService = this.f31949a.getApplicationContext().getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return "-";
        }
        if (activeNetworkInfo.getType() == 1) {
            return UPIConstants.WIFI;
        }
        if (activeNetworkInfo.getType() != 0) {
            return "?";
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return WanType.LTE;
            default:
                return "Not Found";
        }
    }

    public final PackageManager E() {
        PackageManager packageManager = this.f31949a.getPackageManager();
        packageManager.getClass();
        return packageManager;
    }

    public final String F() {
        try {
            String str = this.f31949a.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionName;
            return str == null ? RegionUtil.REGION_STRING_NA : str;
        } catch (Exception e2) {
            e2.printStackTrace();
            return RegionUtil.REGION_STRING_NA;
        }
    }

    public final Uri G(String str) {
        Context context = this.f31949a;
        File file = new File(new File(context.getFilesDir(), "images"), str.concat(".png"));
        if (!file.exists()) {
            Uri uri = Uri.parse("");
            uri.getClass();
            return uri;
        }
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".provider", file);
        if (uriForFile != null) {
            return uriForFile;
        }
        Uri uri2 = Uri.parse("");
        uri2.getClass();
        return uri2;
    }

    public final boolean H() {
        boolean zO;
        String string;
        Lazy lazy = this.f31956i;
        List listSplit$default = null;
        try {
            SharedPreferences sharedPreferences = (SharedPreferences) lazy.getF87262a();
            zO = com.facebook.appevents.j.O(sharedPreferences != null ? sharedPreferences.getString("accessibility_feature_flag", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) : null, false);
        } catch (Exception e2) {
            w.l("b", e2);
            zO = false;
        }
        if (zO) {
            ArrayList<String> arrayListQ = q();
            SharedPreferences sharedPreferences2 = (SharedPreferences) lazy.getF87262a();
            if (sharedPreferences2 != null && (string = sharedPreferences2.getString("accessibility_whitelisted_package_names", "talkback")) != null) {
                listSplit$default = StringsKt__StringsKt.split$default(string, new String[]{","}, false, 0, 6, null);
            }
            if (listSplit$default != null) {
                for (String str : arrayListQ) {
                    Iterator it = listSplit$default.iterator();
                    while (it.hasNext()) {
                        if (StringsKt.K(str, (String) it.next(), false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean I() {
        Context context = this.f31949a;
        return o.z(context) || o.y(context);
    }

    public final boolean J() {
        Object systemService = this.f31949a.getApplicationContext().getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return Intrinsics.e(activeNetworkInfo != null ? Boolean.valueOf(activeNetworkInfo.isConnected()) : null, Boolean.TRUE);
    }

    public final boolean K() {
        return Build.VERSION.SDK_INT < 33 || androidx.compose.ui.graphics.b.a(this.f31949a, "android.permission.POST_NOTIFICATIONS") == 0;
    }

    public final boolean L() {
        Object systemService = this.f31949a.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public final void M(Class cls, String str) {
        Context context = this.f31949a;
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (H()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain.setClassName(cls.getName());
            accessibilityEventObtain.setPackageName(context.getPackageName());
            accessibilityEventObtain.getText().add(str);
            if (accessibilityManager != null) {
                try {
                    accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
                } catch (Exception e2) {
                    w.l("b", e2);
                }
            }
        }
    }

    public final float N(int i2) {
        return i2 / (this.f31949a.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public final void O(long j2) {
        Vibrator defaultVibrator;
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.f31949a;
        if (i2 < 26) {
            Object systemService = context.getSystemService("vibrator");
            Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
            if (vibrator != null) {
                vibrator.vibrate(j2);
                return;
            }
            return;
        }
        VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(j2, -1);
        if (i2 < 31) {
            Object systemService2 = context.getSystemService("vibrator");
            Vibrator vibrator2 = systemService2 instanceof Vibrator ? (Vibrator) systemService2 : null;
            if (vibrator2 != null) {
                vibrator2.vibrate(vibrationEffectCreateOneShot);
                return;
            }
            return;
        }
        Object systemService3 = context.getSystemService("vibrator_manager");
        VibratorManager vibratorManagerC = com.squareup.wire.a.f(systemService3) ? com.squareup.wire.a.c(systemService3) : null;
        if (vibratorManagerC == null || (defaultVibrator = vibratorManagerC.getDefaultVibrator()) == null) {
            return;
        }
        defaultVibrator.vibrate(vibrationEffectCreateOneShot);
    }

    public final Object n(kotlin.coroutines.d dVar) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new ContextService$cleanupExpiredAssets$2(this, null), dVar);
    }

    public final int o(float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2, this.f31949a);
    }

    public final void p(String str, String str2) {
        SharedPreferences sharedPreferences = this.f31949a.getSharedPreferences("non_config_dump", 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public final ArrayList q() {
        String str;
        Object systemService = this.f31949a.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        ArrayList arrayList = new ArrayList();
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager != null ? accessibilityManager.getEnabledAccessibilityServiceList(1) : null;
        if (enabledAccessibilityServiceList != null) {
            Iterator<T> it = enabledAccessibilityServiceList.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = ((AccessibilityServiceInfo) it.next()).getResolveInfo().serviceInfo;
                if (serviceInfo != null) {
                    str = serviceInfo.packageName;
                    str.getClass();
                } else {
                    str = "";
                }
                if (com.google.android.play.core.appupdate.b.v0(str)) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public final BusinessLine r() {
        return (BusinessLine) this.f31958k.getF87262a();
    }

    public final File s() {
        File cacheDir = this.f31949a.getCacheDir();
        cacheDir.getClass();
        return cacheDir;
    }

    public final float t() {
        return this.f31949a.getResources().getDisplayMetrics().density;
    }

    public final z u() {
        if (com.facebook.appevents.j.C(Boolean.valueOf(this.f31954g != null))) {
            this.f31954g = new z(this.f31949a);
        }
        z zVar = this.f31954g;
        if (zVar != null) {
            return zVar;
        }
        Intrinsics.l("mDeviceDetails");
        throw null;
    }

    public final d v() {
        if (com.facebook.appevents.j.C(Boolean.valueOf(this.f31953f != null))) {
            Context applicationContext = this.f31949a.getApplicationContext();
            applicationContext.getClass();
            this.f31953f = new d((Application) applicationContext);
        }
        d dVar = this.f31953f;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("mDeviceInfoUtils");
        throw null;
    }

    public final String w(int i2, int i3, BusinessLine businessLine, String str, Map map, boolean z, boolean z2) {
        businessLine.getClass();
        return ((in.swiggy.android.utils.metadata.a) ((in.swiggy.android.commons.utils.mediametadata.a) this.f31951d.get())).a(x(i2, i3, str, businessLine, z, z2), map);
    }

    public final String x(int i2, int i3, String str, BusinessLine businessLine, boolean z, boolean z2) {
        businessLine.getClass();
        return g.j(this.f31949a, str, i3, i2, false, false, false, businessLine, z, z2, 128);
    }

    public final String y(int i2, int i3, String str, boolean z, BusinessLine businessLine, Map map) {
        businessLine.getClass();
        return ((in.swiggy.android.utils.metadata.a) ((in.swiggy.android.commons.utils.mediametadata.a) this.f31951d.get())).a(g.j(this.f31949a, str, i3, i2, z, false, false, businessLine, false, false, 1664), map);
    }

    public final String z(int i2, int i3, String str, boolean z, boolean z2, BusinessLine businessLine, Map map, boolean z3, boolean z4) {
        businessLine.getClass();
        return ((in.swiggy.android.utils.metadata.a) ((in.swiggy.android.commons.utils.mediametadata.a) this.f31951d.get())).a(g.j(this.f31949a, str, i3, i2, z, z2, false, businessLine, z3, z4, 128), map);
    }
}
