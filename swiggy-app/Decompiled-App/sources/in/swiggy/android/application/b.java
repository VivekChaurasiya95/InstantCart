package in.swiggy.android.application;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.Build;
import android.os.SystemClock;
import androidx.activity.f0;
import androidx.compose.runtime.composer.gapbuffer.changelist.m0;
import androidx.work.e0;
import androidx.work.g0;
import androidx.work.impl.q;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.multiprocess.p;
import androidx.work.t;
import app.rive.runtime.kotlin.core.RendererType;
import app.rive.runtime.kotlin.core.Rive;
import com.airbnb.lottie.AsyncUpdates;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.deeplink.DeepLinkListener;
import com.facebook.appevents.j;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.swiggy.gandalf.widgets.v2.Layout;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.analytics.appsflyer.n;
import in.swiggy.android.apputils.x;
import in.swiggy.android.cachemanager.CacheCleanUpWorker;
import in.swiggy.android.cachemanager.CachePartitionLoggerWorker;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.GeekStatsUtil$fetchAnalyticsObjectNames$$inlined$toClass$1;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.i;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.imCart.v0;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.utils.OFOUtil$loadNudgesCountMap$mapType$1;
import in.swiggy.android.utils.c0;
import io.reactivex.s;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlin.text.r;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final /* synthetic */ int E = 0;
    public dagger.a A;
    public dagger.a B;
    public dagger.a C;
    public final Lazy D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f30172a;
    public final LocationManager b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f30173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f30174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f30175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f30176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f30177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f30178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f30179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f30180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f30181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f30182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f30183m;
    public dagger.a n;
    public dagger.a o;
    public dagger.a p;
    public dagger.a q;
    public dagger.a r;
    public dagger.a s;
    public in.swiggy.android.analytics.newrelic.b t;
    public dagger.a u;
    public dagger.a v;
    public dagger.a w;
    public dagger.a x;
    public dagger.a y;
    public dagger.a z;

    public b(Application application, LocationManager locationManager) {
        application.getClass();
        locationManager.getClass();
        this.f30172a = application;
        this.b = locationManager;
        this.D = LazyKt.lazy(new com.moengage.pushamp.internal.e(23));
    }

    public static final void a(b bVar, AppType appType, boolean z) {
        bVar.getClass();
        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
        Object obj = bVar.f().get();
        obj.getClass();
        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj;
        appType.getClass();
        boolean z2 = false;
        boolean zO = j.O(iFeatureFlags.getValue("lite_listing_kill_switch"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        boolean zO2 = j.O(iFeatureFlags.getValue("xp_lite_listing"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        in.swiggy.android.commons.liteListing.f fVarA = in.swiggy.android.commons.liteListing.g.a(iFeatureFlags);
        if (appType == AppType.Swiggy && z && !zO && zO2) {
            z2 = true;
        }
        in.swiggy.android.commons.liteListing.g.f31891a = new in.swiggy.android.commons.liteListing.h(fVarA, z2);
        in.swiggy.android.commons.liteListing.g.b.W(Unit.f87273a);
        StringBuilder sb = new StringBuilder("\n            [LiteMode Init]\n            App type:           ");
        sb.append(appType);
        sb.append("\n            Eligible (device):  ");
        com.airbnb.lottie.compose.a.A(sb, z, "\n            Kill switch ON:     ", zO, "\n            XP ON:     ");
        sb.append(zO2);
        sb.append("\n            Behavior config:    ");
        sb.append(fVarA);
        sb.append("\n            → isLiteMode:       ");
        sb.append(z2);
        sb.append("\n            ");
        w.e("LiteListingConfig", r.c(sb.toString()));
    }

    public final void b() {
        Object objB;
        String value;
        Object objE;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) d().get())).a())) {
            try {
                k kVar = Result.b;
                Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK theme_type_dark = Layout.Theme.ThemeInfo.ThemeType.THEME_TYPE_DARK.INSTANCE;
            } catch (Throwable th) {
                k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
        dagger.a aVar = this.x;
        if (aVar == null) {
            Intrinsics.l("userDetailsUseCase");
            throw null;
        }
        aVar.get();
        Application application = this.f30172a;
        dagger.a aVar2 = this.f30178h;
        if (aVar2 == null) {
            Intrinsics.l("analyticsFeatureGate");
            throw null;
        }
        dagger.a aVar3 = this.f30176f;
        if (aVar3 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        Object obj = aVar3.get();
        obj.getClass();
        in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) obj;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) f().get();
        dagger.a aVar5 = this.f30179i;
        if (aVar5 == null) {
            Intrinsics.l("buildConfigDataProvider");
            throw null;
        }
        Object obj2 = aVar5.get();
        obj2.getClass();
        in.swiggy.android.feature.moengage.b.c(application, aVar2, aVar4, iFeatureFlags, (in.swiggy.android.commoninterfaces.d) obj2);
        if (Build.VERSION.SDK_INT >= 26) {
            String string = application.getString(m.moengage_notification_channel_id);
            string.getClass();
            String string2 = application.getString(m.moengage_notification_channel);
            string2.getClass();
            String string3 = application.getString(m.moengage_notification_channel_description);
            string3.getClass();
            NotificationChannel notificationChannel = new NotificationChannel(string, string2, 4);
            notificationChannel.setDescription(string3);
            Object systemService = application.getSystemService("notification");
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        Context applicationContext = this.f30172a.getApplicationContext();
        dagger.a aVar6 = this.f30178h;
        if (aVar6 == null) {
            Intrinsics.l("analyticsFeatureGate");
            throw null;
        }
        in.swiggy.android.dependencyconfig.a aVar7 = (in.swiggy.android.dependencyconfig.a) aVar6.get();
        dagger.a aVar8 = this.f30179i;
        if (aVar8 == null) {
            Intrinsics.l("buildConfigDataProvider");
            throw null;
        }
        ((in.swiggy.android.commoninterfaces.d) aVar8.get()).getClass();
        dagger.a aVar9 = this.f30181k;
        if (aVar9 == null) {
            Intrinsics.l("appsFlyerUdlDeepLinkListener");
            throw null;
        }
        DeepLinkListener deepLinkListener = (DeepLinkListener) aVar9.get();
        dagger.a aVar10 = this.f30180j;
        if (aVar10 == null) {
            Intrinsics.l("appsFlyerConversionListener");
            throw null;
        }
        int i2 = 0;
        try {
            AppsFlyerLib appsFlyerLibA = n.a(applicationContext, aVar7, false, (AppsFlyerConversionListener) aVar10.get());
            if (appsFlyerLibA != null && deepLinkListener != null) {
                appsFlyerLibA.subscribeForDeepLink(deepLinkListener);
            }
        } catch (Throwable th2) {
            w.l("n", th2);
        }
        if (((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) d().get())).f()) {
            if (!in.swiggy.android.network.interceptors.v.t(g(), "geekstats_device_id_persist", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                g().edit().putString("geekstats_device_id", "").apply();
            }
            if (!in.swiggy.android.network.interceptors.v.t(g(), "geekstats_version_number_persist", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                g().edit().putString("geekstats_version_number", "").apply();
            }
            if (!in.swiggy.android.network.interceptors.v.t(g(), "geekstats_pl_version_persist", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                g().edit().putString("geekstats_pl_version", "").apply();
            }
            if (!in.swiggy.android.network.interceptors.v.t(g(), "geekstats_pl_version_number_persist", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                g().edit().putString("geekstats_pl_version_number", "149").apply();
            }
            if (!in.swiggy.android.network.interceptors.v.t(g(), "geekstats_proto_enabled_persist", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                g().edit().putString("geekstats_proto_enabled", "").apply();
            }
            if (!in.swiggy.android.network.interceptors.v.t(g(), "geekstats_charly_enabled_persist", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                g().edit().putString("geekstats_charly_enabled", in.swiggy.android.constants.g.a()).apply();
            }
            if (!in.swiggy.android.network.interceptors.v.t(g(), "geekstats_charly_mock_enabled_persist", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                g().edit().putString("geekstats_charly_mock_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).apply();
            }
            if (!in.swiggy.android.network.interceptors.v.t(g(), "geekstats_local_server_ip_persist", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                g().edit().putString("geekstats_local_server_ip", "").apply();
            }
            if (!in.swiggy.android.network.interceptors.v.t(g(), "geekstats_tid_sid_invalid_check_disabled_persist", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                g().edit().putString("geekstats_tid_sid_invalid_check_disabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).apply();
            }
        }
        SharedPreferences.Editor editorEdit = g().edit();
        editorEdit.remove("app_launch_source");
        editorEdit.remove("app_launch_referrer");
        editorEdit.remove("app_launch_url");
        editorEdit.apply();
        int i3 = 1;
        if (h().get() != null) {
            new m0(16).a(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) h().get())).O.i(io.reactivex.android.schedulers.b.a()).l(new f0(new a(this, i3), 17), new f0(new in.swiggy.android.analytics.newrelic.h(2), 18)));
        }
        io.reactivex.processors.c cVar = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) h().get())).O;
        s sVar = io.reactivex.schedulers.f.f86927c;
        cVar.p(sVar).i(sVar).l(new f0(new a(this, i2), 15), new f0(new in.swiggy.android.analytics.newrelic.h(1), 16));
        int i4 = 3;
        kotlinx.coroutines.n.w((d0) this.D.getF87262a(), null, null, new BackgroundThreadInitialisation$setStaticCrashlyticsDetails$1(this, null), 3);
        SharedPreferences sharedPreferencesG = g();
        Object obj3 = h().get();
        obj3.getClass();
        in.swiggy.android.feature.logout.a.f49546d = sharedPreferencesG;
        in.swiggy.android.feature.logout.a.f49547e = (in.swiggy.android.repositories.interfaces.a) obj3;
        in.swiggy.android.feature.logout.a.f0();
        if (((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) d().get())).f()) {
            try {
                l.y(this.f30172a);
            } catch (Throwable unused) {
            }
        }
        try {
            dagger.a aVar11 = this.q;
            if (aVar11 == null) {
                Intrinsics.l("flipperInitializer");
                throw null;
            }
            in.swiggy.android.commonapp.impl.a aVar12 = (in.swiggy.android.commonapp.impl.a) aVar11.get();
            this.f30172a.getApplicationContext().getClass();
            aVar12.getClass();
            SharedPreferences sharedPreferencesG2 = g();
            String str = x.f30426a;
            String string4 = sharedPreferencesG2.getString("key-analytics-object-names", "");
            String str2 = string4 != null ? string4 : "";
            try {
                in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
                cVarU.getClass();
                objB = cVarU.b(str2, new GeekStatsUtil$fetchAnalyticsObjectNames$$inlined$toClass$1().getType());
            } catch (Throwable th3) {
                w.l("Extension", th3);
                objB = null;
            }
            List list = (List) objB;
            if (list != null && !list.isEmpty()) {
                x.b = list;
            }
            Application application2 = this.f30172a;
            io.reactivex.j jVarOfType = in.swiggy.android.commons.rxjava.d.f31917a.ofType(in.swiggy.android.analytics.gtm.c.class);
            jVarOfType.getClass();
            jVarOfType.subscribe(new androidx.compose.ui.text.font.a(application2, false));
            if (Build.VERSION.SDK_INT < 29) {
                Context applicationContext2 = this.f30172a.getApplicationContext();
                applicationContext2.getClass();
                if (com.facebook.appevents.c.f(applicationContext2, this.b)) {
                    kotlinx.coroutines.n.w((d0) this.D.getF87262a(), null, null, new BackgroundThreadInitialisation$initializeGpsRequests$1(this, null), 3);
                }
            }
            g().edit().putBoolean("first_app_launch_after_install", false).apply();
            Context applicationContext3 = this.f30172a.getApplicationContext();
            applicationContext3.getClass();
            AtomicBoolean atomicBoolean = in.swiggy.android.commonsui.utils.j.f32649a;
            try {
                androidx.emoji.text.j jVar = new androidx.emoji.text.j(applicationContext3.getApplicationContext(), new androidx.core.provider.d(in.swiggy.android.commonsui.ui.c.com_google_android_gms_fonts_certs));
                jVar.b = true;
                i iVar = new i();
                if (jVar.f10554c == null) {
                    jVar.f10554c = new androidx.collection.h(0);
                }
                jVar.f10554c.add(iVar);
                if (androidx.emoji.text.d.f10528h == null) {
                    synchronized (androidx.emoji.text.d.f10527g) {
                        try {
                            if (androidx.emoji.text.d.f10528h == null) {
                                androidx.emoji.text.d.f10528h = new androidx.emoji.text.d(jVar);
                            }
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            } catch (Exception e2) {
                w.l("EmojiUtils", e2);
            }
            String value2 = ((IFeatureFlags) f().get()).getValue("android_crash_on_non_fatal_debug");
            if (value2 == null) {
                value2 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            boolean zO = j.O(value2, false);
            Application application3 = this.f30172a;
            application3.getClass();
            String string5 = ((SwiggyApplication) ((CommonAppApplication) application3)).getString(in.swiggy.android.w.app_name);
            string5.getClass();
            dagger.a aVar13 = this.f30179i;
            if (aVar13 == null) {
                Intrinsics.l("buildConfigDataProvider");
                throw null;
            }
            ((in.swiggy.android.commoninterfaces.d) aVar13.get()).getClass();
            boolean zF = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) d().get())).f();
            dagger.a aVar14 = this.f30183m;
            if (aVar14 == null) {
                Intrinsics.l("exceptionLogger");
                throw null;
            }
            in.swiggy.android.feature.logging.a aVar15 = (in.swiggy.android.feature.logging.a) aVar14.get();
            w.f32026a = string5;
            w.b = true;
            w.f32027c = zF;
            w.f32029e = aVar15;
            w.f32028d = zO;
            dagger.a aVar16 = this.n;
            if (aVar16 == null) {
                Intrinsics.l("firebaseAnalyticsUtils");
                throw null;
            }
            Object obj4 = aVar16.get();
            in.swiggy.android.analytics.firebase.b bVar = obj4 instanceof in.swiggy.android.analytics.firebase.b ? (in.swiggy.android.analytics.firebase.b) obj4 : null;
            if (bVar != null && bVar.f30000c) {
                bVar.c();
                ((in.swiggy.android.repositories.saveablecontexts.f) bVar.f29999a).O.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).n(new in.swiggy.android.analytics.firebase.a(bVar, 0));
            }
            if (!j.O(g().getString("media_migration_kill_switch_lottie_v2", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
                AsyncUpdates asyncUpdates = AsyncUpdates.AUTOMATIC;
                com.moengage.pushbase.a aVar17 = new com.moengage.pushbase.a(9);
                dagger.a aVar18 = this.s;
                if (aVar18 == null) {
                    Intrinsics.l("lottieNetworkFetcher");
                    throw null;
                }
                com.airbnb.lottie.network.c cVar2 = (com.airbnb.lottie.network.c) aVar18.get();
                com.airbnb.lottie.network.c cVar3 = com.airbnb.lottie.d.b;
                if ((cVar3 != null || cVar2 != null) && (cVar3 == null || !cVar3.equals(cVar2))) {
                    com.airbnb.lottie.d.b = cVar2;
                    com.airbnb.lottie.d.f14274c = null;
                }
                com.airbnb.lottie.d.f14273a = asyncUpdates;
                com.airbnb.lottie.d.f14276e = aVar17;
            }
            if (j.O(g().getString("too_large_tool_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
                in.swiggy.android.utils.toolargetool.d.I(this.f30172a, i());
            }
            String value3 = ((IFeatureFlags) f().get()).getValue("is_haptics_enabled");
            if (value3 == null) {
                value3 = "true";
            }
            boolean zO2 = j.O(value3, true);
            Haptic.Companion.getClass();
            Haptic.isHapticsEnabled = zO2;
            String value4 = ((IFeatureFlags) f().get()).getValue("enable_new_shimmer");
            if (value4 == null) {
                value4 = "true";
            }
            if (j.O(value4, false)) {
                com.bumptech.glide.d.f14991h = Integer.valueOf(in.swiggy.android.commonapp.g.grey_bg_placeholder);
            }
            dagger.a aVar19 = this.z;
            if (aVar19 == null) {
                Intrinsics.l("awsWafHandler");
                throw null;
            }
            ((in.swiggy.android.network.waf.d) aVar19.get()).c();
            dagger.a aVar20 = this.f30175e;
            if (aVar20 == null) {
                Intrinsics.l("screenNameGenerator");
                throw null;
            }
            ((in.swiggy.android.commonapp.impl.b) aVar20.get()).getClass();
            in.swiggy.android.constants.h.b = new in.swiggy.android.cappingsdk.periodic.module.b(16);
            g().edit().putBoolean("PHONEPE_INIT", false).apply();
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f30172a);
                advertisingIdInfo.getClass();
                String id = advertisingIdInfo.getId();
                g().edit().putString("adId", id != null ? c0.n(id) : null).putBoolean(in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN, !advertisingIdInfo.isLimitAdTrackingEnabled()).apply();
            } catch (Exception e3) {
                w.l("b", e3);
            }
            dagger.a aVar21 = this.o;
            if (aVar21 == null) {
                Intrinsics.l("superAppUpgradeHandler");
                throw null;
            }
            SharedPreferences sharedPreferences = ((in.swiggy.android.feature.superv2.a) aVar21.get()).f50522a;
            if (!sharedPreferences.getBoolean("super_v2_cache_cleared", false)) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.putBoolean("isPlanAdded", false);
                editorEdit2.putInt("planID", 0);
                editorEdit2.putBoolean("super_v2_cache_cleared", true);
                editorEdit2.apply();
            }
            dagger.a aVar22 = this.r;
            if (aVar22 == null) {
                Intrinsics.l("ofoUtil");
                throw null;
            }
            ((in.swiggy.android.utils.w) aVar22.get()).f();
            dagger.a aVar23 = this.r;
            if (aVar23 == null) {
                Intrinsics.l("ofoUtil");
                throw null;
            }
            in.swiggy.android.utils.w wVar = (in.swiggy.android.utils.w) aVar23.get();
            LinkedHashMap linkedHashMap = wVar.f68113e;
            try {
                SharedPreferences sharedPreferences2 = wVar.f68111c;
                if (sharedPreferences2 == null) {
                    Intrinsics.l("mSharedPreferences");
                    throw null;
                }
                String string6 = sharedPreferences2.getString("OFO_NUDGES_COUNT_CACHE", "{}");
                if (string6 == null) {
                    string6 = "";
                }
                Map map = (Map) in.swiggy.android.tejas.commons.utils.a.a().b(string6, new OFOUtil$loadNudgesCountMap$mapType$1().getType());
                if (map != null && !map.isEmpty()) {
                    linkedHashMap.clear();
                    linkedHashMap.putAll(map);
                }
                if (j.O(((IFeatureFlags) f().get()).getValue("log_media_codec_details"), false)) {
                    Context applicationContext4 = this.f30172a.getApplicationContext();
                    applicationContext4.getClass();
                    Object obj5 = f().get();
                    obj5.getClass();
                    String value5 = ((IFeatureFlags) obj5).getValue("use_remote_work");
                    boolean zO3 = j.O("true", true);
                    if (value5 != null) {
                        zO3 = StringsKt.T(value5) ? false : j.O(value5, zO3);
                    }
                    if (zO3) {
                        objE = p.c(applicationContext4);
                    } else {
                        objE = q.e(applicationContext4);
                        objE.getClass();
                    }
                    _COROUTINE.a.J(objE);
                }
                IFeatureFlags iFeatureFlags2 = (IFeatureFlags) f().get();
                if (iFeatureFlags2 == null || (value = iFeatureFlags2.getValue("log_cache_partition")) == null) {
                    value = "true";
                }
                if (j.O(value, true)) {
                    c(new t(CachePartitionLoggerWorker.class).b());
                }
                c(new t(CacheCleanUpWorker.class).b());
                kotlinx.coroutines.n.w((d0) this.D.getF87262a(), null, null, new BackgroundThreadInitialisation$init$1(this, null), 3);
                try {
                    Rive rive = Rive.INSTANCE;
                    Context applicationContext5 = this.f30172a.getApplicationContext();
                    applicationContext5.getClass();
                    rive.init(applicationContext5, RendererType.Rive);
                } catch (Throwable th5) {
                    w.k(th5);
                }
                kotlinx.coroutines.n.w((d0) this.D.getF87262a(), null, null, new BackgroundThreadInitialisation$initPerfProfilingAndLiteListingConfig$1(this, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) d().get())).a(), null), 3);
                in.swiggy.android.tejas.feature.address.model.c cVar4 = in.swiggy.android.tejas.feature.address.model.c.INSTANCE;
                String value6 = ((IFeatureFlags) f().get()).getValue("floor_field_prefix");
                if (value6 == null) {
                    value6 = in.swiggy.android.tejas.feature.address.model.c.FLOOR_FIELD_PREFIX_DEFAULT;
                }
                cVar4.getClass();
                in.swiggy.android.tejas.feature.address.model.c.b(value6);
                in.swiggy.android.utils.k.j(i(), (d0) this.D.getF87262a());
                dagger.a aVar24 = v0.f52491a;
                Application application4 = this.f30172a;
                dagger.a aVarF = f();
                in.swiggy.android.analytics.newrelic.b bVarI = i();
                dagger.a aVar25 = this.f30176f;
                if (aVar25 == null) {
                    Intrinsics.l("mSwiggyEventHandler");
                    throw null;
                }
                dagger.a aVar26 = this.y;
                if (aVar26 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                application4.getClass();
                Context applicationContext6 = application4.getApplicationContext();
                applicationContext6.getClass();
                v0.f52494e = applicationContext6;
                v0.f52491a = aVarF;
                v0.b = aVar25;
                v0.f52492c = bVarI;
                v0.f52493d = aVar26;
                String value7 = ((IFeatureFlags) f().get()).getValue("android_enable_api_response_parse_error_logging");
                if (value7 == null) {
                    value7 = "true";
                }
                if (j.O(value7, false)) {
                    androidx.compose.foundation.text.input.internal.f fVar = new androidx.compose.foundation.text.input.internal.f(this, i4);
                    in.swiggy.android.tejas.network.utils.i iVar2 = in.swiggy.android.tejas.network.utils.i.INSTANCE;
                    in.swiggy.android.tejas.network.utils.i.parseErrorReporter = fVar;
                }
                String value8 = ((IFeatureFlags) f().get()).getValue("android_enable_im_card_decode_recovery");
                if (value8 == null) {
                    value8 = "true";
                }
                in.swiggy.android.tejas.network.utils.i.imCardRecoveryEnabled = j.O(value8, true);
                dagger.a aVar27 = this.u;
                if (aVar27 == null) {
                    Intrinsics.l("mediaObservabilityGate");
                    throw null;
                }
                Object obj6 = aVar27.get();
                obj6.getClass();
                com.bumptech.glide.e.f15018a = (in.swiggy.android.analytics.newrelic.a) obj6;
                i().e("bg_thread_initialisation", SystemClock.uptimeMillis() - jUptimeMillis, new LinkedHashMap());
            } catch (Exception e4) {
                w.l("OFOUtil", e4);
            }
        } catch (Exception e5) {
            w.l("b", e5);
        }
    }

    public final void c(g0 g0Var) {
        Context applicationContext = this.f30172a.getApplicationContext();
        applicationContext.getClass();
        Object obj = f().get();
        obj.getClass();
        Object objY = kotlin.jvm.internal.m.y(applicationContext, kotlin.jvm.internal.m.o0((IFeatureFlags) obj));
        g0Var.getClass();
        if (objY instanceof p) {
            RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) ((p) objY);
            androidx.work.multiprocess.k.a(remoteWorkManagerClient.f(new androidx.appcompat.app.w(Collections.singletonList(g0Var))), RemoteWorkManagerClient.f12850k, remoteWorkManagerClient.f12853d);
        } else if (objY instanceof e0) {
            ((e0) objY).a(g0Var);
        }
    }

    public final dagger.a d() {
        dagger.a aVar = this.v;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final dagger.a e() {
        dagger.a aVar = this.A;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final dagger.a f() {
        dagger.a aVar = this.p;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlag");
        throw null;
    }

    public final SharedPreferences g() {
        SharedPreferences sharedPreferences = this.f30173c;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final dagger.a h() {
        dagger.a aVar = this.f30174d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final in.swiggy.android.analytics.newrelic.b i() {
        in.swiggy.android.analytics.newrelic.b bVar = this.t;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicPerformanceUtils");
        throw null;
    }
}
