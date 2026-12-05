package com.amazonaws.mobileconnectors.remoteconfiguration.internal.model;

import com.amazonaws.mobileconnectors.remoteconfiguration.Configuration;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes3.dex */
public class RemoteConfigurationImpl implements RemoteConfiguration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Configuration f14856a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14859e;

    public RemoteConfigurationImpl(Configuration configuration, String str, int i2, String str2, boolean z) {
        if (str == null) {
            c.s("The Application Configuration ID may not be null");
            throw null;
        }
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            c.t("Invalid configuration origin.");
            throw null;
        }
        this.f14856a = configuration;
        this.b = str;
        this.f14857c = i2;
        this.f14858d = str2;
        this.f14859e = z;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration
    public String getAppConfigurationId() {
        return this.b;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration
    public Configuration getConfiguration() {
        return this.f14856a;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration
    public String getEntityTag() {
        return this.f14858d;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration
    public int getOrigin() {
        return this.f14857c;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.internal.model.RemoteConfiguration
    public boolean isUpdate() {
        return this.f14859e;
    }
}
