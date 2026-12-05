package com.moengage.core.internal.initialisation;

import com.bumptech.glide.load.engine.p;
import com.moengage.core.DataCenter;
import com.moengage.core.config.d1;
import com.moengage.core.config.f0;
import com.moengage.core.config.g1;
import com.moengage.core.config.k1;
import com.moengage.core.config.l0;
import com.moengage.core.config.o0;
import com.moengage.core.config.s;
import com.moengage.core.config.w;
import com.moengage.core.internal.model.initialisation.InitialisationConfigSource;
import com.moengage.core.model.IntegrationPartner;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g(with = androidx.navigation3.runtime.serialization.b.class)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24133a;
    public DataCenter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f24134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f24135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f24136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f24137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f24138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f24139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p f24140i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IntegrationPartner f24141j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p f24142k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p f24143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p f24144m;
    public final p n;
    public InitialisationConfigSource o;
    public final p p;
    public static final /* synthetic */ k[] q = {new MutablePropertyReference1Impl(d.class, "cardConfig", "getCardConfig()Lcom/moengage/core/config/CardConfig;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, d.class, "push", "getPush()Lcom/moengage/core/config/PushConfig;", 0), new MutablePropertyReference1Impl(d.class, "log", "getLog()Lcom/moengage/core/config/LogConfig;", 0), new MutablePropertyReference1Impl(d.class, "trackingOptOut", "getTrackingOptOut()Lcom/moengage/core/config/TrackingOptOutConfig;", 0), new MutablePropertyReference1Impl(d.class, "rtt", "getRtt()Lcom/moengage/core/config/RttConfig;", 0), new MutablePropertyReference1Impl(d.class, "inApp", "getInApp()Lcom/moengage/core/config/InAppConfig;", 0), new MutablePropertyReference1Impl(d.class, "dataSync", "getDataSync()Lcom/moengage/core/config/DataSyncConfig;", 0), new MutablePropertyReference1Impl(d.class, "storageSecurityConfig", "getStorageSecurityConfig()Lcom/moengage/core/config/StorageSecurityConfig;", 0), new MutablePropertyReference1Impl(d.class, "networkRequestConfig", "getNetworkRequestConfig()Lcom/moengage/core/config/NetworkRequestConfig;", 0), new MutablePropertyReference1Impl(d.class, "userRegistrationConfig", "getUserRegistrationConfig()Lcom/moengage/core/config/UserRegistrationConfig;", 0), new MutablePropertyReference1Impl(d.class, "environmentConfig", "getEnvironmentConfig()Lcom/moengage/core/config/MoEngageEnvironmentConfig;", 0), new MutablePropertyReference1Impl(d.class, "projectConfig", "getProjectConfig()Lcom/moengage/core/config/ProjectConfig;", 0)};

    @NotNull
    public static final c Companion = new c();

    public d(String str) {
        str.getClass();
        this.b = e.f24145a;
        this.f24134c = new p((Function0) new com.moengage.core.internal.featureusage.a(20));
        this.f24135d = new p((Function0) new com.moengage.core.internal.featureusage.a(23));
        this.f24136e = new p((Function0) new com.moengage.core.internal.featureusage.a(24));
        this.f24137f = new p((Function0) new com.moengage.core.internal.featureusage.a(25));
        this.f24138g = new p((Function0) new com.moengage.core.internal.featureusage.a(26));
        this.f24139h = new p((Function0) new com.moengage.core.internal.featureusage.a(27));
        this.f24140i = new p((Function0) new com.moengage.core.internal.featureusage.a(28));
        this.f24142k = new p((Function0) new com.moengage.core.internal.featureusage.a(17));
        this.f24143l = new p((Function0) new com.moengage.core.internal.featureusage.a(18));
        this.f24144m = new p((Function0) new com.moengage.core.internal.featureusage.a(19));
        this.n = new p((Function0) new com.moengage.core.internal.featureusage.a(21));
        this.o = InitialisationConfigSource.SOURCE_CODE;
        this.p = new p((Function0) new com.moengage.core.internal.featureusage.a(22));
        this.f24133a = str;
    }

    public final com.moengage.core.config.f a() {
        return (com.moengage.core.config.f) this.f24140i.b(q[6]);
    }

    public final w b() {
        return (w) this.n.b(q[10]);
    }

    public final s c() {
        return (s) this.f24136e.b(q[2]);
    }

    public final f0 d() {
        return (f0) this.f24143l.b(q[8]);
    }

    public final l0 e() {
        return (l0) this.p.b(q[11]);
    }

    public final o0 f() {
        return (o0) this.f24135d.b(q[1]);
    }

    public final d1 g() {
        return (d1) this.f24142k.b(q[7]);
    }

    public final g1 h() {
        return (g1) this.f24137f.b(q[3]);
    }

    public final k1 i() {
        return (k1) this.f24144m.b(q[9]);
    }

    public final void j(s sVar) {
        sVar.getClass();
        this.f24136e.c(sVar, q[2]);
    }
}
