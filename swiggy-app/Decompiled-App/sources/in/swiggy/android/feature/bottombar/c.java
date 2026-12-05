package in.swiggy.android.feature.bottombar;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.work.impl.model.m;
import com.facebook.appevents.j;
import com.google.mlkit.genai.common.GenAiException;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.instamart.repository.i;
import in.swiggy.android.mvvm.services.g;
import in.swiggy.android.mvvm.viewmodels.a0;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import in.swiggy.android.perfmetrics.startup.StartupConfig;
import in.swiggy.android.screenshotcapture.internal.store.db.ScreenshotDatabase_Impl;
import in.swiggy.android.screenshotcapture.kit.ImageFormat;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.network.responses.p;
import in.swiggy.swiggylytics.core.utils.IOUtils;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.serialization.json.r;
import okhttp3.OkHttpClient;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.chromium.net.CronetEngine;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47765a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f47765a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0286  */
    /* JADX WARN: Code duplicated, block: B:49:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x013e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0141  */
    /* JADX WARN: Code duplicated, block: B:56:0x0149  */
    /* JADX WARN: Code duplicated, block: B:57:0x014c  */
    /* JADX WARN: Code duplicated, block: B:60:0x0154  */
    /* JADX WARN: Code duplicated, block: B:61:0x0157  */
    /* JADX WARN: Code duplicated, block: B:64:0x0161  */
    /* JADX WARN: Code duplicated, block: B:65:0x0164  */
    /* JADX WARN: Code duplicated, block: B:68:0x016c  */
    /* JADX WARN: Code duplicated, block: B:71:0x017a  */
    /* JADX WARN: Code duplicated, block: B:72:0x017d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0185  */
    /* JADX WARN: Code duplicated, block: B:76:0x0188  */
    /* JADX WARN: Code duplicated, block: B:79:0x0190  */
    /* JADX WARN: Code duplicated, block: B:80:0x0193  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:92:0x01e1 A[LOOP:1: B:90:0x01db->B:92:0x01e1, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.tejas.oldapi.network.responses.f fVarC;
        Object objB;
        Object objB2;
        ImageFormat imageFormat;
        long jI;
        long j2;
        int iG;
        int i2;
        int iK;
        int i3;
        long jH;
        long j3;
        int iR;
        int iM;
        int i4;
        int iE;
        int i5;
        int iF;
        int i6;
        int iS;
        int i7;
        long jN;
        long j4;
        LinkedHashSet linkedHashSet;
        Iterator it;
        int i8 = this.f47765a;
        String str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        Object croutonId = null;
        boolean zA = false;
        Object obj = this.b;
        switch (i8) {
            case 0:
                if (((f) obj).n != null) {
                    return 0;
                }
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            case 1:
                dagger.a aVar = ((in.swiggy.android.feature.featureFlags.v2.usecase.a) obj).f48740d;
                if (aVar != null) {
                    return Boolean.valueOf(j.O(((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) aVar.get())).c("android_cp_migration_enabled"), true));
                }
                Intrinsics.l(PaymentConstants.Category.CONFIG);
                throw null;
            case 2:
                return r1.b((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.feature.header.e) obj).f48920d);
            case 3:
                in.swiggy.android.analytics.interfaces.a aVar2 = ((in.swiggy.android.feature.home.bookinghud.j) obj).f49015c;
                aVar2.getClass();
                return new in.swiggy.android.overlays.trackCrouton.analytics.a(aVar2, "");
            case 4:
                return Boolean.valueOf(Intrinsics.e(((in.swiggy.android.feature.location.a) obj).f49535a.getValue("fetch_from_cache_location_fetch"), "true"));
            case 5:
                SharedPreferences sharedPreferences = ((in.swiggy.android.feature.logout.b) obj).b;
                sharedPreferences.getClass();
                return Boolean.valueOf(in.swiggy.android.network.interceptors.v.t(sharedPreferences, "android_interceptor_force_logout_enable", "true"));
            case 6:
                return ((Application) ((androidx.work.impl.model.e) obj).b).getSharedPreferences("prefs_coupon_state_sync", 0);
            case 7:
                return coil.a.a((Context) ((androidx.work.impl.model.e) obj).b);
            case 8:
                return com.airbnb.lottie.compose.a.i("true", ((in.swiggy.android.imCart.data.network.a) obj).f52297f.getValue("im_cart_sync_gate"), false);
            case 9:
                Object obj2 = ((i) obj).f54082a.get();
                obj2.getClass();
                return Boolean.valueOf(in.swiggy.android.network.interceptors.v.t((SharedPreferences) obj2, "android_skip_clear_session_map", "true"));
            case 10:
                return new in.swiggy.android.instamart_widgets.pdp.infocard.d((in.swiggy.android.menu.componentviewmodel.pop.b) obj, 13);
            case 11:
                return new in.swiggy.android.instamart_widgets.pdp.infocard.d((in.swiggy.android.menu.componentviewmodel.pop.c) obj, 14);
            case 12:
                g gVar = (g) obj;
                AppCompatActivity appCompatActivityJ = gVar.J();
                in.swiggy.android.customisationsheets.cart.b bVar = gVar.f57928d;
                in.swiggy.android.foodcartcommons.services.d dVar = new in.swiggy.android.foodcartcommons.services.d(appCompatActivityJ, null, bVar, bVar, new in.swiggy.android.mvvm.services.b(gVar, 1));
                dVar.J(gVar.f57934j);
                dVar.F();
                return dVar;
            case 13:
                p pVar = (p) ((a0) obj).a().s();
                if (pVar != null && (fVarC = pVar.c()) != null) {
                    croutonId = fVarC.getCroutonId();
                }
                String str2 = croutonId != null ? croutonId : "";
                Locale locale = Locale.ENGLISH;
                locale.getClass();
                String lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
                return lowerCase;
            case 14:
                in.swiggy.android.network.cronet.d dVar2 = (in.swiggy.android.network.cronet.d) obj;
                try {
                    zA = com.google.android.gms.net.a.a();
                    break;
                } catch (Exception unused) {
                }
                if (!zA) {
                    return null;
                }
                Object f87262a = dVar2.f60205a.f60203d.getF87262a();
                f87262a.getClass();
                return com.google.net.cronet.okhttptransport.d.a((CronetEngine) f87262a).n();
            case 15:
                Context context = ((in.swiggy.android.network.interceptors.a) obj).f60211a;
                context.getClass();
                try {
                    String strA = IOUtils.a(context, "enable_gzip_analytics", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
                    if (strA != null) {
                        zA = strA.equals("true");
                        break;
                    }
                } catch (Exception unused2) {
                }
                return Boolean.valueOf(zA);
            case 16:
                String string = ((in.swiggy.android.network.interceptors.i) obj).b.getString("swiggy_downloaded_max_image_size", "1048576");
                return Long.valueOf(j.U(FileUtils.ONE_MB, string != null ? string : ""));
            case 17:
                return ((OkHttpClient.Builder) obj).build();
            case 18:
                in.swiggy.android.nux.onboarding.a aVar3 = (in.swiggy.android.nux.onboarding.a) obj;
                aVar3.f60868c.invoke(aVar3.f60867a, aVar3.b);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                FragmentActivity activity = ((in.swiggy.android.nux.onboarding.services.c) obj).f60895a.getActivity();
                if (activity != null) {
                    return activity.getSupportFragmentManager();
                }
                return null;
            case 20:
                return com.airbnb.lottie.compose.a.h((IFeatureFlags) ((in.swiggy.android.nux.utils.c) obj).f61018c.get(), "android_new_launch_header_logic", true);
            case 21:
                return ((in.swiggy.android.perfkit.crashrecovery.b) obj).f61845a.getSharedPreferences("crash_tracker", 0);
            case 22:
                ActivityManager activityManager = (ActivityManager) ((m) obj).f12634a;
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                try {
                    k kVar = Result.b;
                    if (activityManager != null) {
                        activityManager.getMemoryInfo(memoryInfo);
                    }
                    break;
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    new Result.Failure(th);
                }
                return new in.swiggy.android.perfkit.memory.a(memoryInfo.totalMem / FileUtils.ONE_MB, activityManager != null ? activityManager.getMemoryClass() : 0, activityManager != null ? activityManager.isLowRamDevice() : false);
            case 23:
                return Boolean.valueOf(j.O(((StartupConfig) ((in.swiggy.android.perfkit.perfkit.e) obj).b.get()).getValue("android_startup_tracker_kill_switch_v4", "true"), false));
            case 24:
                in.swiggy.android.perfkit.startup.internal.b bVar2 = (in.swiggy.android.perfkit.startup.internal.b) obj;
                boolean z = bVar2.f62076e;
                in.swiggy.android.perfkit.utils.b bVar3 = bVar2.f62074c;
                if (!z) {
                    bVar2.f62076e = true;
                    kotlin.jvm.internal.m.f87450i = SystemClock.uptimeMillis();
                    bVar3.getClass();
                    PerfkitLogLevel perfkitLogLevel = PerfkitLogLevel.DEBUG;
                    bVar3.b(perfkitLogLevel, "First Draw Invoked");
                    long j5 = kotlin.jvm.internal.m.f87446e;
                    if (j5 == 0 || kotlin.jvm.internal.m.f87447f == 0 || kotlin.jvm.internal.m.f87448g == 0 || kotlin.jvm.internal.m.f87449h == 0) {
                        bVar3.b(perfkitLogLevel, "Invalid App Start Up Measure");
                    } else {
                        long j6 = kotlin.jvm.internal.m.f87450i;
                        if (j6 == 0 || j6 - j5 >= 30000) {
                            bVar3.b(perfkitLogLevel, "Invalid App Start Up Measure");
                        }
                    }
                }
                return Unit.f87273a;
            case 25:
                return ((in.swiggy.android.perfkit.startup.internal.d) obj).f62081a.getSharedPreferences("appUpgradeInfoPref", 0);
            case 26:
                String value = ((in.swiggy.android.repositories.address.a) obj).b.getValue("location_context_cache_ttl");
                if (value != null) {
                    return StringsKt.toIntOrNull(value);
                }
                return null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Object obj3 = ((in.swiggy.android.screenshotcapture.internal.config.a) obj).f63061a.get();
                obj3.getClass();
                IFeatureFlags iFeatureFlags = (IFeatureFlags) obj3;
                String value2 = iFeatureFlags.getValue("screenshot_capture_kill_switch");
                String value3 = iFeatureFlags.getValue("screenshot_capture_config");
                if (!com.bumptech.glide.e.J(value2, value3)) {
                    return in.swiggy.android.screenshotcapture.kit.a.z;
                }
                r rVar = t.f32023a;
                if (value3 == null) {
                    value3 = "{\"screenshot_capture_enabled\":false,\"sampling_percentage\":0,\"extra_params\":{}}";
                }
                if (!StringsKt.T(value3)) {
                    try {
                        r rVar2 = t.f32023a;
                        rVar2.getClass();
                        objB = rVar2.b(value3, in.swiggy.android.screenshotcapture.internal.config.d.Companion.serializer());
                    } catch (Throwable th2) {
                        w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
                        objB = null;
                    }
                    break;
                } else {
                    objB = null;
                }
                in.swiggy.android.screenshotcapture.internal.config.d dVar3 = (in.swiggy.android.screenshotcapture.internal.config.d) objB;
                if (dVar3 == null) {
                    return in.swiggy.android.screenshotcapture.kit.a.z;
                }
                r rVar3 = t.f32023a;
                String value4 = iFeatureFlags.getValue("screenshot_capture_tuning");
                if (value4 == null) {
                    value4 = "{\"max_long_edge_px\":1080,\"quality\":60,\"format\":\"WEBP\",\"max_file_size_bytes\":30000,\"max_captures_per_session\":15,\"max_freq_capping_per_day\":30,\"max_queue_size\":100,\"max_freq_capping_per_screen_per_day\":2,\"daily_device_sampling_percent\":100,\"max_disk_bytes\":2097152,\"retention_days\":2,\"max_upload_attempts\":2,\"wifi_only_upload\":false,\"wifi_only_background_sync\":true,\"upload_batch_size\":4,\"max_upload_batch_bytes\":512000,\"upload_flush_interval_ms\":20000,\"denied_screens\":[],\"periodic_capture_interval_ms\":5000,\"min_capture_interval_ms\":5000,\"max_shimmer_delay_ms\":600,\"enable_software_bitmap_copy\":false}";
                }
                if (!StringsKt.T(value4)) {
                    try {
                        r rVar4 = t.f32023a;
                        rVar4.getClass();
                        objB2 = rVar4.b(value4, in.swiggy.android.screenshotcapture.internal.config.g.Companion.serializer());
                    } catch (Throwable th3) {
                        w.l(t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th3.getMessage())));
                        objB2 = null;
                    }
                    break;
                } else {
                    objB2 = null;
                }
                in.swiggy.android.screenshotcapture.internal.config.g gVar2 = (in.swiggy.android.screenshotcapture.internal.config.g) objB2;
                if (gVar2 == null) {
                    gVar2 = new in.swiggy.android.screenshotcapture.internal.config.g();
                }
                int iD = kotlin.ranges.r.d(dVar3.b(), 0, 100);
                int iD2 = kotlin.ranges.r.d(gVar2.j(), 240, 2560);
                int iD3 = kotlin.ranges.r.d(gVar2.q(), 10, 100);
                String strD = gVar2.d();
                for (Object obj4 : ImageFormat.getEntries()) {
                    if (x.q(((ImageFormat) obj4).name(), strD, true)) {
                        croutonId = obj4;
                        imageFormat = (ImageFormat) croutonId;
                        if (imageFormat == null) {
                            imageFormat = ImageFormat.WEBP;
                        }
                        ImageFormat imageFormat2 = imageFormat;
                        jI = gVar2.i();
                        if (jI < 16384) {
                            j2 = 16384;
                        } else {
                            j2 = jI;
                        }
                        iG = gVar2.g();
                        if (iG < 0) {
                            i2 = 0;
                        } else {
                            i2 = iG;
                        }
                        iK = gVar2.k();
                        if (iK < 0) {
                            i3 = 0;
                        } else {
                            i3 = iK;
                        }
                        jH = gVar2.h();
                        if (jH < 0) {
                            j3 = 0;
                        } else {
                            j3 = jH;
                        }
                        iR = gVar2.r();
                        if (iR < 1) {
                            iR = 1;
                        }
                        long millis = TimeUnit.DAYS.toMillis(iR);
                        iM = gVar2.m();
                        if (iM < 1) {
                            i4 = 1;
                        } else {
                            i4 = iM;
                        }
                        iE = gVar2.e();
                        if (iE < 0) {
                            i5 = 0;
                        } else {
                            i5 = iE;
                        }
                        iF = gVar2.f();
                        if (iF < 0) {
                            i6 = 0;
                        } else {
                            i6 = iF;
                        }
                        int iD4 = kotlin.ranges.r.d(gVar2.a(), 0, 100);
                        boolean zV = gVar2.v();
                        boolean zU = gVar2.u();
                        iS = gVar2.s();
                        if (iS < 1) {
                            i7 = 1;
                        } else {
                            i7 = iS;
                        }
                        jN = gVar2.n();
                        if (jN < 20480) {
                            j4 = 20480;
                        } else {
                            j4 = jN;
                        }
                        long jF = kotlin.ranges.r.f(gVar2.t(), 1000L, 300000L);
                        List listB = gVar2.b();
                        linkedHashSet = new LinkedHashSet();
                        it = listB.iterator();
                        while (it.hasNext()) {
                            String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ROOT);
                            lowerCase2.getClass();
                            linkedHashSet.add(lowerCase2);
                        }
                        return new in.swiggy.android.screenshotcapture.kit.a(true, iD, iD2, iD3, imageFormat2, j2, i2, i3, j3, millis, i5, i6, iD4, i4, zV, zU, i7, j4, jF, linkedHashSet, kotlin.ranges.r.f(gVar2.p(), 500L, 30000L), kotlin.ranges.r.f(gVar2.o(), 500L, 30000L), kotlin.ranges.r.f(gVar2.l(), 0L, 5000L), gVar2.c(), dVar3.a());
                    }
                }
                imageFormat = (ImageFormat) croutonId;
                if (imageFormat == null) {
                    imageFormat = ImageFormat.WEBP;
                }
                ImageFormat imageFormat3 = imageFormat;
                jI = gVar2.i();
                if (jI < 16384) {
                    j2 = 16384;
                } else {
                    j2 = jI;
                }
                iG = gVar2.g();
                if (iG < 0) {
                    i2 = 0;
                } else {
                    i2 = iG;
                }
                iK = gVar2.k();
                if (iK < 0) {
                    i3 = 0;
                } else {
                    i3 = iK;
                }
                jH = gVar2.h();
                if (jH < 0) {
                    j3 = 0;
                } else {
                    j3 = jH;
                }
                iR = gVar2.r();
                if (iR < 1) {
                    iR = 1;
                }
                long millis2 = TimeUnit.DAYS.toMillis(iR);
                iM = gVar2.m();
                if (iM < 1) {
                    i4 = 1;
                } else {
                    i4 = iM;
                }
                iE = gVar2.e();
                if (iE < 0) {
                    i5 = 0;
                } else {
                    i5 = iE;
                }
                iF = gVar2.f();
                if (iF < 0) {
                    i6 = 0;
                } else {
                    i6 = iF;
                }
                int iD5 = kotlin.ranges.r.d(gVar2.a(), 0, 100);
                boolean zV2 = gVar2.v();
                boolean zU2 = gVar2.u();
                iS = gVar2.s();
                if (iS < 1) {
                    i7 = 1;
                } else {
                    i7 = iS;
                }
                jN = gVar2.n();
                if (jN < 20480) {
                    j4 = 20480;
                } else {
                    j4 = jN;
                }
                long jF2 = kotlin.ranges.r.f(gVar2.t(), 1000L, 300000L);
                List listB2 = gVar2.b();
                linkedHashSet = new LinkedHashSet();
                it = listB2.iterator();
                while (it.hasNext()) {
                    String lowerCase3 = ((String) it.next()).toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                    linkedHashSet.add(lowerCase3);
                }
                return new in.swiggy.android.screenshotcapture.kit.a(true, iD, iD2, iD3, imageFormat3, j2, i2, i3, j3, millis2, i5, i6, iD5, i4, zV2, zU2, i7, j4, jF2, linkedHashSet, kotlin.ranges.r.f(gVar2.p(), 500L, 30000L), kotlin.ranges.r.f(gVar2.o(), 500L, 30000L), kotlin.ranges.r.f(gVar2.l(), 0L, 5000L), gVar2.c(), dVar3.a());
            case 28:
                return new in.swiggy.android.screenshotcapture.internal.store.db.c((ScreenshotDatabase_Impl) obj);
            default:
                String value5 = ((in.swiggy.android.swiggylocation.reverseGeocode.a) obj).f64811c.getValue("enable_splash_reverse_geocoding_optimisation");
                if (value5 != null) {
                    str = value5;
                }
                return Boolean.valueOf(j.O(str, false));
        }
    }
}
