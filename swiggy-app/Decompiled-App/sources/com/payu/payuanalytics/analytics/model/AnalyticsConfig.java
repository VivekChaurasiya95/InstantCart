package com.payu.payuanalytics.analytics.model;

import java.util.HashMap;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR6\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\rj\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0015\u0010\bR\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/payu/payuanalytics/analytics/model/AnalyticsConfig;", "", "()V", "ctAccountId", "", "getCtAccountId", "()Ljava/lang/String;", "setCtAccountId", "(Ljava/lang/String;)V", "ctPassCode", "getCtPassCode", "setCtPassCode", "headers", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getHeaders", "()Ljava/util/HashMap;", "setHeaders", "(Ljava/util/HashMap;)V", "initiatorIdentifier", "getInitiatorIdentifier", "setInitiatorIdentifier", "isProduction", "", "()Z", "setProduction", "(Z)V", "urlString", "getUrlString", "setUrlString", "mobileanalytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnalyticsConfig {
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f25218c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f25220e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25217a = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public String f25219d = "DEFAULT";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public HashMap<String, String> f25221f = new HashMap<>();

    /* JADX INFO: renamed from: getCtAccountId, reason: from getter */
    public final String getB() {
        return this.b;
    }

    /* JADX INFO: renamed from: getCtPassCode, reason: from getter */
    public final String getF25218c() {
        return this.f25218c;
    }

    @NotNull
    public final HashMap<String, String> getHeaders() {
        return this.f25221f;
    }

    @NotNull
    /* JADX INFO: renamed from: getInitiatorIdentifier, reason: from getter */
    public final String getF25219d() {
        return this.f25219d;
    }

    /* JADX INFO: renamed from: getUrlString, reason: from getter */
    public final String getF25220e() {
        return this.f25220e;
    }

    /* JADX INFO: renamed from: isProduction, reason: from getter */
    public final boolean getF25217a() {
        return this.f25217a;
    }

    public final void setCtAccountId(String str) {
        this.b = str;
    }

    public final void setCtPassCode(String str) {
        this.f25218c = str;
    }

    public final void setHeaders(@NotNull HashMap<String, String> map) {
        map.getClass();
        this.f25221f = map;
    }

    public final void setInitiatorIdentifier(@NotNull String str) {
        str.getClass();
        this.f25219d = str;
    }

    public final void setProduction(boolean z) {
        this.f25217a = z;
    }

    public final void setUrlString(String str) {
        this.f25220e = str;
    }
}
