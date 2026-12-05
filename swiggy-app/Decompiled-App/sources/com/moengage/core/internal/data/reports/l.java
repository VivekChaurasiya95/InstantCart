package com.moengage.core.internal.data.reports;

import android.content.SharedPreferences;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.v0;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.model.data.a0;
import com.moengage.core.internal.model.initialisation.OperationBlocker;
import com.moengage.core.internal.model.logging.RemoteLogSource;
import com.moengage.core.model.environment.MoEngageEnvironment;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.room.TempStorageDatabase_Impl;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.deeplinks.processor.DashWebLinkProcessor;
import in.swiggy.android.deeplinks.processor.DinersCartLinkProcessor;
import in.swiggy.android.deeplinks.processor.WebLinkProcessor;
import in.swiggy.android.network.interceptors.v;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24039a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l(int i2, Object obj, Object obj2) {
        this.f24039a = i2;
        this.b = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        String string;
        int i2 = this.f24039a;
        boolean z = false;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return "Core_ReportsHandler syncData() : response: " + ((com.moengage.core.internal.model.network.a) obj);
            case 1:
                return "Core_SyncHandler scheduleDataSending() : Sync Meta " + ((com.moengage.core.internal.model.reports.c) obj);
            case 2:
                return androidx.camera.camera2.internal.l.v(new StringBuilder("Core_TaskHandlerImpl onJobComplete() : Job with tag "), ((com.moengage.core.internal.executor.e) obj).f24085a, " removed from the queue");
            case 3:
                return "Core_FeaturesUsageTracker getUsage(): Returning usage info " + ((com.moengage.core.internal.featureusage.c) obj).f24108c;
            case 4:
                return "Core_FeaturesUsageTracker addUsageInfo(): " + ((Map) obj);
            case 5:
                return "Core_EnvironmentHandler setupEnvironment() : Saved Environment: " + ((MoEngageEnvironment) obj);
            case 6:
                return "Core__RemoteLogManager setupLogger() : " + ((RemoteLogSource) obj);
            case 7:
                return "Core_ActionNotifier onEventTracked() : Data: " + ((com.moengage.core.internal.collection.impl.a) obj);
            case 8:
                return "Core_ActionNotifier notifyObservers() : Notifying observers - " + ((com.moengage.core.internal.notifier.action.a) obj);
            case 9:
                String string2 = JSONObjectInstrumentation.toString((JSONObject) obj, 4);
                string2.getClass();
                return "Core_RemoteConfigHandler loadConfig() : Stored Config: ".concat(string2);
            case 10:
                return z.c(new com.moengage.core.internal.model.logging.d("BatchData", ((a0) obj).toString()));
            case 11:
                return androidx.camera.camera2.internal.l.v(new StringBuilder(), (String) ((androidx.work.impl.model.z) obj).f12686d, " execute(): ");
            case 12:
                return "Core_SdkOperationBlockerManager evaluateAndUpdateInstanceStateBlocker() : " + ((OperationBlocker) obj);
            case 13:
                return androidx.camera.camera2.internal.l.v(new StringBuilder(), (String) ((androidx.work.impl.model.o) obj).f12639e, " fetchCampaignsFromServer() : Will fetch campaigns from server.");
            case 14:
                in.swiggy.android.application.h hVar = (in.swiggy.android.application.h) obj;
                if (((in.swiggy.android.dependencyconfig.d) hVar.f30193d).a() == AppType.Swiggy && com.facebook.appevents.j.O(((IFeatureFlags) hVar.f30194e.get()).getValue("android_system_theme_tracking_enabled"), true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 15:
                return in.swiggy.android.apputils.r.b(((in.swiggy.android.apputils.o) obj).f30378a);
            case 16:
                Lazy lazy = in.swiggy.android.bottombar.l.f30816a;
                Object obj2 = ((in.swiggy.android.apputils.bottombar.d) obj).f30294d.get();
                obj2.getClass();
                return Integer.valueOf(in.swiggy.android.bottombar.l.d((IFeatureFlags) obj2));
            case 17:
                return ViewModelKt.getViewModelScope((in.swiggy.android.base.h) obj);
            case 18:
                return Boolean.valueOf(Intrinsics.e(((IFeatureFlags) ((in.swiggy.android.commons.breadcrumb.a) obj).f31856a.get()).getValue("breadcrumb_logging_enabled_v3"), "true"));
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new in.swiggy.android.commons.room.c((TempStorageDatabase_Impl) obj);
            case 20:
                return Boolean.valueOf(com.facebook.appevents.j.O(((in.swiggy.android.commons.utils.j) obj).f32002a.getString("lazy_metrics_enable", "true"), true));
            case 21:
                return new in.swiggy.android.commonsui.ui.binding.e(((in.swiggy.android.commonsui.ui.binding.f) obj).f32415a);
            case 22:
                return new in.swiggy.android.commonsui.ui.binding.j((v0) obj);
            case 23:
                Object obj3 = ((in.swiggy.android.dataencryption.userdetails.e) obj).f41398a.get();
                obj3.getClass();
                return new in.swiggy.android.dataencryption.d((in.swiggy.android.analytics.newrelic.b) obj3);
            case 24:
                return Boolean.valueOf(DashWebLinkProcessor.isBrandOfTheDayEnabled_delegate$lambda$0((DashWebLinkProcessor) obj));
            case 25:
                return DinersCartLinkProcessor.corePluginSharedPreferences_delegate$lambda$0((SwiggyApplication) obj);
            case 26:
                return Boolean.valueOf(WebLinkProcessor.isTrackKeepOpenOnExternalLinkRedirection_delegate$lambda$0((WebLinkProcessor) obj));
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) obj;
                SharedPreferences sharedPreferences = dVar.f41468c;
                if (((sharedPreferences == null || (string = sharedPreferences.getString("geekstats_chucker_enabled", "true")) == null || string.length() <= 0) ? com.facebook.appevents.j.O("true", false) : v.t(sharedPreferences, "geekstats_chucker_enabled", "true")) && dVar.f()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 28:
                return Integer.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(100, "100"), ((in.swiggy.android.discovery.datamanager.c) obj).f41791h.getValue("page_skeleton_distance_diff_trigger")));
            default:
                return Boolean.valueOf(Intrinsics.e(((in.swiggy.android.discovery.utils.k) obj).f43209a.getValue("hide_overlays_v2"), "hide_location_and_bottom_bar"));
        }
    }

    public /* synthetic */ l(Object obj, int i2) {
        this.f24039a = i2;
        this.b = obj;
    }
}
