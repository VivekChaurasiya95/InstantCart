package com.amazonaws.mobileconnectors.remoteconfiguration;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteFullException;
import androidx.camera.camera2.internal.l;
import androidx.work.impl.utils.c;
import com.amazonaws.mobileconnectors.remoteconfiguration.exceptions.MalformedAppConfigIdException;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.ArcusThrottler;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.Arn;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.AttributesImpl;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.ConfigurationDb;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.ConfigurationImpl;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.gear.Checks;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.gear.LocalConfigInstanceIdGenerationHelper;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfigurationImpl;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.net.AndroidRemoteConfigurationFetcher;
import com.amazonaws.mobileconnectors.remoteconfiguration.internal.net.RemoteConfigurationFetcher;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.e;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlinx.io.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public class RemoteConfigurationManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14829a;
    public final ConfigurationDb b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RemoteConfigurationFetcher f14830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Attributes f14831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f14832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArcusThrottler f14834g;

    public RemoteConfigurationManager(Context context, String str, JSONObject jSONObject, ConfigurationDb configurationDb, String str2, boolean z) throws Throwable {
        this.f14834g = new ArcusThrottler();
        Checks.checkNotNull(context, "appContext cannot be null");
        Checks.checkNotNull(str, "appConfigId cannot be null");
        b(str);
        context = z ? context : context.getApplicationContext();
        try {
            URL url = new URL(str2);
            this.f14829a = str;
            this.f14832e = context.getSharedPreferences(a(), 0);
            AttributesImpl attributesImpl = new AttributesImpl(context);
            this.f14831d = attributesImpl;
            this.f14833f = attributesImpl.hashCode();
            this.b = configurationDb;
            this.f14830c = new AndroidRemoteConfigurationFetcher(context, url);
            if (jSONObject != null) {
                RemoteConfiguration remoteConfiguration = configurationDb.readRemoteConfiguration(str);
                if (remoteConfiguration == null || remoteConfiguration.getOrigin() == 1) {
                    try {
                        configurationDb.saveConfiguration(new RemoteConfigurationImpl(new ConfigurationImpl(JSONObjectInstrumentation.toString(jSONObject), new Date()), str, 1, null, false));
                    } catch (SQLiteFullException e2) {
                        a.l("Database operation failed due to full storage", e2);
                        throw null;
                    }
                }
            }
        } catch (MalformedURLException e3) {
            a.t("Invalid endpoint", e3);
            throw null;
        }
    }

    public static Builder forAppId(Context context, String str) {
        return new Builder(context, str);
    }

    public static RemoteConfigurationManager getInstance(String str) {
        Checks.checkNotNull(str, "The App Configuration ID may not be null");
        return Builder.f14835e.get(str);
    }

    public final String a() {
        return l.v(new StringBuilder(), this.f14829a, "_configuration.prefs");
    }

    public final void b(ConfigurationSyncCallback configurationSyncCallback) {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.submit(new c(3, this, configurationSyncCallback));
        executorServiceNewSingleThreadExecutor.shutdown();
    }

    public Attributes openAttributes() {
        return this.f14831d;
    }

    public Configuration openConfiguration() {
        return this.b.readConfiguration();
    }

    public void overwriteConfiguration(JSONObject jSONObject) throws Throwable {
        Checks.checkNotNull(jSONObject, "The Configuration cannot be null");
        this.b.saveConfiguration(new RemoteConfigurationImpl(new ConfigurationImpl(jSONObject == null ? jSONObject.toString() : JSONObjectInstrumentation.toString(jSONObject), new Date()), this.f14829a, 3, null, false));
    }

    public void setRampingKey(String str) {
        if (str == null) {
            com.google.gson.internal.c.s("The ramping key cannot be null.");
            return;
        }
        if (str.isEmpty() || str.length() > 64) {
            com.google.gson.internal.c.t("The ramping key cannot be empty and its length is limited to 64 characters.");
            return;
        }
        String strGenerateLocalConfigInstanceId = LocalConfigInstanceIdGenerationHelper.generateLocalConfigInstanceId(str);
        SharedPreferences.Editor editorEdit = this.f14832e.edit();
        editorEdit.putString("localConfigurationInstanceId", strGenerateLocalConfigInstanceId);
        editorEdit.apply();
    }

    public void sync(ConfigurationSyncCallback configurationSyncCallback) {
        Checks.checkNotNull(configurationSyncCallback, "ConfigurationSyncCallback cannot be null");
        b(configurationSyncCallback);
    }

    public static Builder forAppId(Context context, String str, boolean z) {
        return new Builder(context, str, z);
    }

    public static void a(String str) {
        try {
            Arn.fromArn(str);
        } catch (IllegalArgumentException e2) {
            throw new MalformedAppConfigIdException("Invalid appConfigId ARN.", e2);
        }
    }

    public static void b(String str) {
        try {
            Arn.fromArn(str);
        } catch (IllegalArgumentException e2) {
            throw new MalformedAppConfigIdException("Invalid appConfigId ARN.", e2);
        }
    }

    public static class Builder {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ConcurrentHashMap<String, RemoteConfigurationManager> f14835e = new ConcurrentHashMap<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f14836a;
        public final Context b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public JSONObject f14837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f14838d;

        public Builder(Context context, String str) {
            this.f14837c = new JSONObject();
            this.f14838d = false;
            if (context == null) {
                com.google.gson.internal.c.s("The Context may not be null");
                throw null;
            }
            if (str == null) {
                com.google.gson.internal.c.s("The App Configuration ID may not be null");
                throw null;
            }
            RemoteConfigurationManager.a(str);
            this.b = context;
            this.f14836a = str;
        }

        public RemoteConfigurationManager createOrGet() {
            String str = this.f14836a;
            if (str == null) {
                e.f("An App Configuration ID must be specified");
                return null;
            }
            ConcurrentHashMap<String, RemoteConfigurationManager> concurrentHashMap = f14835e;
            if (!concurrentHashMap.containsKey(str)) {
                if (this.b == null) {
                    e.f("The Context may not be null");
                    return null;
                }
                String str2 = this.f14836a;
                if (str2 == null) {
                    e.f("The App Configuration ID may not be null");
                    return null;
                }
                if (this.f14837c == null) {
                    e.f("The default configuration may not be null");
                    return null;
                }
                concurrentHashMap.putIfAbsent(str2, new RemoteConfigurationManager(this));
            }
            return concurrentHashMap.get(this.f14836a);
        }

        public Builder withDefaultConfiguration(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.f14837c = jSONObject;
                return this;
            }
            com.google.gson.internal.c.s("The default configuration may not be null");
            return null;
        }

        public Builder(Context context, String str, boolean z) {
            this(context, str);
            this.f14838d = z;
        }
    }

    public RemoteConfigurationManager(Context context, String str, JSONObject jSONObject, boolean z) {
        this(context, str, jSONObject, ConfigurationDb.getOrCreateInstance(context, str), "https://arcus-uswest.amazon.com", z);
    }

    public RemoteConfigurationManager(Builder builder) {
        this(builder.b, builder.f14836a, builder.f14837c, builder.f14838d);
    }
}
