package com.moengage.core.internal.global;

import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f24116a = LazyKt.lazy(new com.moengage.core.internal.featureusage.a(4));
    public static final Lazy b = LazyKt.lazy(new com.moengage.core.internal.featureusage.a(5));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f24117c = LazyKt.lazy(new com.moengage.core.internal.featureusage.a(6));

    public static ExecutorService a() {
        return (ExecutorService) f24116a.getF87262a();
    }
}
