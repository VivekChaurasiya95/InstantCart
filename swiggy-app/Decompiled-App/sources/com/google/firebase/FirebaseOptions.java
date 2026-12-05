package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.impl.model.m;
import com.facebook.appevents.j;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.util.h;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseOptions {
    private static final String API_KEY_RESOURCE_NAME = "google_api_key";
    private static final String APP_ID_RESOURCE_NAME = "google_app_id";
    private static final String DATABASE_URL_RESOURCE_NAME = "firebase_database_url";
    private static final String GA_TRACKING_ID_RESOURCE_NAME = "ga_trackingId";
    private static final String GCM_SENDER_ID_RESOURCE_NAME = "gcm_defaultSenderId";
    private static final String PROJECT_ID_RESOURCE_NAME = "project_id";
    private static final String STORAGE_BUCKET_RESOURCE_NAME = "google_storage_bucket";
    private final String apiKey;
    private final String applicationId;
    private final String databaseUrl;
    private final String gaTrackingId;
    private final String gcmSenderId;
    private final String projectId;
    private final String storageBucket;

    private FirebaseOptions(@NonNull String str, @NonNull String str2, String str3, String str4, String str5, String str6, String str7) {
        int i2 = h.f20899a;
        c0.l(true ^ (str == null || str.trim().isEmpty()), "ApplicationId must be set.");
        this.applicationId = str;
        this.apiKey = str2;
        this.databaseUrl = str3;
        this.gaTrackingId = str4;
        this.gcmSenderId = str5;
        this.storageBucket = str6;
        this.projectId = str7;
    }

    public static FirebaseOptions fromResource(@NonNull Context context) {
        m mVar = new m(context, 9);
        String strE = mVar.e(APP_ID_RESOURCE_NAME);
        if (TextUtils.isEmpty(strE)) {
            return null;
        }
        return new FirebaseOptions(strE, mVar.e(API_KEY_RESOURCE_NAME), mVar.e(DATABASE_URL_RESOURCE_NAME), mVar.e(GA_TRACKING_ID_RESOURCE_NAME), mVar.e(GCM_SENDER_ID_RESOURCE_NAME), mVar.e(STORAGE_BUCKET_RESOURCE_NAME), mVar.e("project_id"));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FirebaseOptions)) {
            return false;
        }
        FirebaseOptions firebaseOptions = (FirebaseOptions) obj;
        return j.t(this.applicationId, firebaseOptions.applicationId) && j.t(this.apiKey, firebaseOptions.apiKey) && j.t(this.databaseUrl, firebaseOptions.databaseUrl) && j.t(this.gaTrackingId, firebaseOptions.gaTrackingId) && j.t(this.gcmSenderId, firebaseOptions.gcmSenderId) && j.t(this.storageBucket, firebaseOptions.storageBucket) && j.t(this.projectId, firebaseOptions.projectId);
    }

    @NonNull
    public String getApiKey() {
        return this.apiKey;
    }

    @NonNull
    public String getApplicationId() {
        return this.applicationId;
    }

    public String getDatabaseUrl() {
        return this.databaseUrl;
    }

    public String getGaTrackingId() {
        return this.gaTrackingId;
    }

    public String getGcmSenderId() {
        return this.gcmSenderId;
    }

    public String getProjectId() {
        return this.projectId;
    }

    public String getStorageBucket() {
        return this.storageBucket;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.applicationId, this.apiKey, this.databaseUrl, this.gaTrackingId, this.gcmSenderId, this.storageBucket, this.projectId});
    }

    public String toString() {
        in.swiggy.android.mndutils.m mVar = new in.swiggy.android.mndutils.m(this);
        mVar.l(this.applicationId, "applicationId");
        mVar.l(this.apiKey, "apiKey");
        mVar.l(this.databaseUrl, "databaseUrl");
        mVar.l(this.gcmSenderId, "gcmSenderId");
        mVar.l(this.storageBucket, "storageBucket");
        mVar.l(this.projectId, "projectId");
        return mVar.toString();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {
        private String apiKey;
        private String applicationId;
        private String databaseUrl;
        private String gaTrackingId;
        private String gcmSenderId;
        private String projectId;
        private String storageBucket;

        public Builder(@NonNull FirebaseOptions firebaseOptions) {
            this.applicationId = firebaseOptions.applicationId;
            this.apiKey = firebaseOptions.apiKey;
            this.databaseUrl = firebaseOptions.databaseUrl;
            this.gaTrackingId = firebaseOptions.gaTrackingId;
            this.gcmSenderId = firebaseOptions.gcmSenderId;
            this.storageBucket = firebaseOptions.storageBucket;
            this.projectId = firebaseOptions.projectId;
        }

        @NonNull
        public FirebaseOptions build() {
            return new FirebaseOptions(this.applicationId, this.apiKey, this.databaseUrl, this.gaTrackingId, this.gcmSenderId, this.storageBucket, this.projectId);
        }

        @NonNull
        public Builder setApiKey(@NonNull String str) {
            c0.g(str, "ApiKey must be set.");
            this.apiKey = str;
            return this;
        }

        @NonNull
        public Builder setApplicationId(@NonNull String str) {
            c0.g(str, "ApplicationId must be set.");
            this.applicationId = str;
            return this;
        }

        @NonNull
        public Builder setDatabaseUrl(String str) {
            this.databaseUrl = str;
            return this;
        }

        @NonNull
        public Builder setGaTrackingId(String str) {
            this.gaTrackingId = str;
            return this;
        }

        @NonNull
        public Builder setGcmSenderId(String str) {
            this.gcmSenderId = str;
            return this;
        }

        @NonNull
        public Builder setProjectId(String str) {
            this.projectId = str;
            return this;
        }

        @NonNull
        public Builder setStorageBucket(String str) {
            this.storageBucket = str;
            return this;
        }

        public Builder() {
        }
    }
}
