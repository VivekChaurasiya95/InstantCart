package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.cct.internal.t;
import com.google.android.datatransport.runtime.j;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponentDeferredProxy;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements com.google.android.datatransport.runtime.synchronization.a, Deferred.DeferredHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f16790a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16792d;

    public /* synthetic */ d(t tVar, Iterable iterable, j jVar, long j2) {
        this.b = tVar;
        this.f16791c = iterable;
        this.f16792d = jVar;
        this.f16790a = j2;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a
    public Object execute() {
        t tVar = (t) this.b;
        Iterable iterable = (Iterable) this.f16791c;
        j jVar = (j) this.f16792d;
        com.google.android.datatransport.runtime.scheduling.persistence.j jVar2 = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar.f16682c;
        jVar2.getClass();
        if (iterable.iterator().hasNext()) {
            jVar2.e(new androidx.camera.camera2.interop.d(14, jVar2, "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(com.google.android.datatransport.runtime.scheduling.persistence.j.s(iterable))));
        }
        jVar2.e(new com.google.android.datatransport.runtime.scheduling.persistence.e(((com.google.android.datatransport.runtime.time.a) tVar.f16686g).e() + this.f16790a, jVar));
        return null;
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void handle(Provider provider) {
        CrashlyticsNativeComponentDeferredProxy.lambda$prepareNativeSession$1((String) this.b, (String) this.f16791c, this.f16790a, (StaticSessionData) this.f16792d, provider);
    }

    public /* synthetic */ d(String str, String str2, long j2, StaticSessionData staticSessionData) {
        this.b = str;
        this.f16791c = str2;
        this.f16790a = j2;
        this.f16792d = staticSessionData;
    }
}
