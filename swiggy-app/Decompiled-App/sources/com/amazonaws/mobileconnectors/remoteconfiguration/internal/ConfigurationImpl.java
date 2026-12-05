package com.amazonaws.mobileconnectors.remoteconfiguration.internal;

import com.amazonaws.mobileconnectors.remoteconfiguration.Configuration;
import com.google.gson.internal.c;
import java.util.Date;
import kotlinx.io.a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ConfigurationImpl implements Configuration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14854a;
    public final Date b;

    public ConfigurationImpl(String str, Date date) {
        if (str == null) {
            c.s("The JSON may not be null.");
            throw null;
        }
        this.f14854a = str;
        this.b = date;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Configuration
    public JSONObject getAsJsonObject() {
        try {
            return new JSONObject(this.f14854a);
        } catch (JSONException e2) {
            a.l("The configuration is invalid.", e2);
            return null;
        }
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Configuration
    public String getAsJsonString() {
        return this.f14854a;
    }

    @Override // com.amazonaws.mobileconnectors.remoteconfiguration.Configuration
    public Date getTimestamp() {
        return this.b;
    }

    public ConfigurationImpl(String str) {
        this(str, null);
    }
}
