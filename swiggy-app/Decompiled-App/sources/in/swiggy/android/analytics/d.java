package in.swiggy.android.analytics;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes.dex */
public final class d implements SwiggylyticsConfigManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f29992a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.e f29993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f29994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f29995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f29996f;

    public d(IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, in.swiggy.android.commoninterfaces.e eVar, in.swiggy.android.commons.utils.a aVar) {
        iFeatureFlags.getClass();
        sharedPreferences.getClass();
        eVar.getClass();
        aVar.getClass();
        this.f29992a = iFeatureFlags;
        this.b = sharedPreferences;
        this.f29993c = eVar;
        this.f29994d = aVar;
        final int i2 = 0;
        this.f29995e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.analytics.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = dVar.f29992a;
                        r rVar = m.f30070a;
                        iFeatureFlags2.getClass();
                        try {
                            r rVar2 = m.f30070a;
                            String value = iFeatureFlags2.getValue("swiggylytics_schema_config_v2");
                            if (value == null) {
                                value = "{\"clickStreamSchemaVersion\":\"1.0.1\",\"menuAttributionSchemaVersion\":\"1.0.4\",\"cartAttributionSchemaVersion\":\"1.0.4\",\"adsSchemaVersion\":\"1.0.3\",\"dpLaunchSchemaVersion\":\"1.0.3\"}";
                            }
                            rVar2.getClass();
                            return (l) rVar2.b(value, l.Companion.serializer());
                        } catch (Exception unused) {
                            return new l();
                        }
                    default:
                        IFeatureFlags iFeatureFlags3 = dVar.f29992a;
                        r rVar3 = m.f30070a;
                        iFeatureFlags3.getClass();
                        try {
                            r rVar4 = m.f30070a;
                            String value2 = iFeatureFlags3.getValue("swiggylytics_event_config");
                            if (value2 == null) {
                                value2 = "{\"realTimeMaxPersistEventsLimit\": 2000, \"nonRealTimeMaxPersistEventsLimit\": 2000}";
                            }
                            rVar4.getClass();
                            return (g) rVar4.b(value2, g.Companion.serializer());
                        } catch (Exception e2) {
                            w.l(iFeatureFlags3.getClass().getSimpleName(), new Throwable(defpackage.w.k("getSwiggylyticsEventConfig() Exception ", e2.getMessage())));
                            g.Companion.getClass();
                            return new g();
                        }
                }
            }
        });
        final int i3 = 1;
        this.f29996f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.analytics.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = dVar.f29992a;
                        r rVar = m.f30070a;
                        iFeatureFlags2.getClass();
                        try {
                            r rVar2 = m.f30070a;
                            String value = iFeatureFlags2.getValue("swiggylytics_schema_config_v2");
                            if (value == null) {
                                value = "{\"clickStreamSchemaVersion\":\"1.0.1\",\"menuAttributionSchemaVersion\":\"1.0.4\",\"cartAttributionSchemaVersion\":\"1.0.4\",\"adsSchemaVersion\":\"1.0.3\",\"dpLaunchSchemaVersion\":\"1.0.3\"}";
                            }
                            rVar2.getClass();
                            return (l) rVar2.b(value, l.Companion.serializer());
                        } catch (Exception unused) {
                            return new l();
                        }
                    default:
                        IFeatureFlags iFeatureFlags3 = dVar.f29992a;
                        r rVar3 = m.f30070a;
                        iFeatureFlags3.getClass();
                        try {
                            r rVar4 = m.f30070a;
                            String value2 = iFeatureFlags3.getValue("swiggylytics_event_config");
                            if (value2 == null) {
                                value2 = "{\"realTimeMaxPersistEventsLimit\": 2000, \"nonRealTimeMaxPersistEventsLimit\": 2000}";
                            }
                            rVar4.getClass();
                            return (g) rVar4.b(value2, g.Companion.serializer());
                        } catch (Exception e2) {
                            w.l(iFeatureFlags3.getClass().getSimpleName(), new Throwable(defpackage.w.k("getSwiggylyticsEventConfig() Exception ", e2.getMessage())));
                            g.Companion.getClass();
                            return new g();
                        }
                }
            }
        });
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final boolean a() {
        String value = this.f29992a.getValue("swiggylytics_daily_event_counts_enabled");
        if (value == null) {
            value = "true";
        }
        return Boolean.parseBoolean(value);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final String b() {
        return ((l) this.f29995e.getF87262a()).f30069e;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final boolean c() {
        String value = this.f29992a.getValue("swiggylytics_use_unique_work_enqueue");
        if (value == null) {
            value = "true";
        }
        return Boolean.parseBoolean(value);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final int d() {
        String value = this.f29992a.getValue("swiggylytics_max_persist_event_age_days");
        if (value == null) {
            value = "3000";
        }
        Integer intOrNull = StringsKt.toIntOrNull(value);
        return intOrNull != null ? intOrNull.intValue() : Integer.parseInt("3000");
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final String e() {
        return ((l) this.f29995e.getF87262a()).f30068d;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final boolean f() {
        String value = this.f29992a.getValue("swiggylytics_clickstream_instrumentation_enabled");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        return Boolean.parseBoolean(value);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final String g() {
        return ((l) this.f29995e.getF87262a()).f30067c;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final String h() {
        return ((l) this.f29995e.getF87262a()).f30066a;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final boolean i(int i2) {
        return this.b.edit().putInt("swiggylytics_in_memory_claims_update_value_local", i2).commit();
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final int j() {
        return ((g) this.f29996f.getF87262a()).b;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final boolean k(int i2) {
        return this.b.edit().putInt("swiggylytics_old_events_delete_update_value_local", i2).commit();
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final int l() {
        return this.b.getInt("swiggylytics_old_events_delete_update_value_local", 0);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final int m() {
        return this.b.getInt("swiggylytics_in_memory_claims_update_value_local", 0);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final boolean n() {
        String value = this.f29992a.getValue("swiggylytics_db_event_metadata_enabled");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        return Boolean.parseBoolean(value);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final int o() {
        String value = this.f29992a.getValue("swiggylytics_old_events_delete_update_value");
        if (value == null) {
            value = "0";
        }
        Integer intOrNull = StringsKt.toIntOrNull(value);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final String p() {
        return ((l) this.f29995e.getF87262a()).b;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final int q() {
        return ((g) this.f29996f.getF87262a()).f30006a;
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final boolean r() {
        return ((in.swiggy.android.config.c) this.f29993c).a(((in.swiggy.android.dependencyconfig.d) this.f29994d).a() == AppType.Instamart ? "android_im_swiggylytics_startup_db_snapshot_enabled" : "android_swiggylytics_startup_db_snapshot_enabled", false);
    }

    @Override // in.swiggy.swiggylytics.core.interfaces.SwiggylyticsConfigManager
    public final int s() {
        String value = this.f29992a.getValue("swiggylytics_in_memory_claims_update_value_v2");
        if (value == null) {
            value = "0";
        }
        Integer intOrNull = StringsKt.toIntOrNull(value);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }
}
