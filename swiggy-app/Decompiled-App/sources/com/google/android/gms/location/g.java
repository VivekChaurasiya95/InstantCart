package com.google.android.gms.location;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Feature f21148a;
    public static final Feature b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Feature f21149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Feature f21150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Feature f21151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Feature f21152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Feature[] f21153g;

    static {
        Feature feature = new Feature("name_ulr_private", 1L);
        Feature feature2 = new Feature("name_sleep_segment_request", 1L);
        f21148a = feature2;
        Feature feature3 = new Feature("get_last_activity_feature_id", 1L);
        Feature feature4 = new Feature("support_context_feature_id", 1L);
        Feature feature5 = new Feature("get_current_location", 2L);
        b = feature5;
        Feature feature6 = new Feature("get_last_location_with_request", 1L);
        f21149c = feature6;
        Feature feature7 = new Feature("set_mock_mode_with_callback", 1L);
        f21150d = feature7;
        Feature feature8 = new Feature("set_mock_location_with_callback", 1L);
        f21151e = feature8;
        Feature feature9 = new Feature("inject_location_with_callback", 1L);
        Feature feature10 = new Feature("location_updates_with_callback", 1L);
        f21152f = feature10;
        f21153g = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, feature9, feature10, new Feature("use_safe_parcelable_in_intents", 1L)};
    }

    public static void a(int i2) {
        boolean z = true;
        if (i2 != 100 && i2 != 102 && i2 != 104) {
            if (i2 == 105) {
                i2 = 105;
            } else {
                z = false;
            }
        }
        c0.c(z, "priority %d must be a Priority.PRIORITY_* constant", Integer.valueOf(i2));
    }

    public static String b(int i2) {
        if (i2 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i2 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i2 == 104) {
            return "LOW_POWER";
        }
        if (i2 == 105) {
            return "PASSIVE";
        }
        kotlinx.io.a.w();
        return null;
    }
}
