package com.moengage.core.internal.model;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.k[] f24461g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f24462a;
    public final com.moengage.core.internal.initialisation.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.p f24463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f24464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f24465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f24466f;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(t.class, "remoteConfig", "getRemoteConfig()Lcom/moengage/core/internal/remoteconfig/RemoteConfig;", 0);
        kotlin.jvm.internal.q.f87457a.getClass();
        f24461g = new kotlin.reflect.k[]{mutablePropertyReference1Impl};
    }

    public t(j jVar, com.moengage.core.internal.initialisation.d dVar) {
        dVar.getClass();
        this.f24462a = jVar;
        this.b = dVar;
        this.f24463c = new com.bumptech.glide.load.engine.p((Function0) new com.moengage.core.internal.lifecycle.f(26));
        this.f24464d = LazyKt.lazy(new com.moengage.analytics.internal.a(this, 9));
        this.f24465e = LazyKt.lazy(new com.moengage.core.internal.lifecycle.f(27));
        this.f24466f = LazyKt.lazy(new com.moengage.analytics.internal.a(this, 10));
    }

    public final com.moengage.core.internal.logger.g a() {
        return (com.moengage.core.internal.logger.g) this.f24464d.getF87262a();
    }

    public final com.moengage.core.internal.remoteconfig.c b() {
        return (com.moengage.core.internal.remoteconfig.c) this.f24463c.b(f24461g[0]);
    }

    public final com.moengage.core.internal.executor.h c() {
        return (com.moengage.core.internal.executor.h) this.f24466f.getF87262a();
    }

    public final void d(com.moengage.core.internal.remoteconfig.c cVar) {
        this.f24463c.c(cVar, f24461g[0]);
    }
}
