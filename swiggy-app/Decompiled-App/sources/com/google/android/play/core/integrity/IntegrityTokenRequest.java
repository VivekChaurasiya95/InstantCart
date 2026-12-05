package com.google.android.play.core.integrity;

/* JADX INFO: loaded from: classes.dex */
public abstract class IntegrityTokenRequest {

    public static abstract class Builder {
        public abstract IntegrityTokenRequest build();

        public abstract Builder setCloudProjectNumber(long j2);

        public abstract Builder setNonce(String str);
    }

    public static Builder builder() {
        return new j();
    }

    public abstract Long a();

    public abstract String b();
}
