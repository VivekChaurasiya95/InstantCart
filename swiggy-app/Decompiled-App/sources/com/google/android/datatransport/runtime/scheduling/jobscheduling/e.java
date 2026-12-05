package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.cct.internal.t;
import com.google.android.datatransport.runtime.j;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements com.google.android.datatransport.runtime.synchronization.a, com.google.android.gms.tasks.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f16793a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16794c;

    public /* synthetic */ e(t tVar, j jVar, long j2) {
        this.b = tVar;
        this.f16794c = jVar;
        this.f16793a = j2;
    }

    @Override // com.google.android.datatransport.runtime.synchronization.a
    public Object execute() {
        t tVar = (t) this.b;
        j jVar = (j) this.f16794c;
        com.google.android.datatransport.runtime.scheduling.persistence.j jVar2 = (com.google.android.datatransport.runtime.scheduling.persistence.j) tVar.f16682c;
        long jE = ((com.google.android.datatransport.runtime.time.a) tVar.f16686g).e() + this.f16793a;
        jVar2.getClass();
        jVar2.e(new com.google.android.datatransport.runtime.scheduling.persistence.e(jE, jVar));
        return null;
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        return ((ConfigFetchHandler) this.b).lambda$fetch$0(this.f16793a, (HashMap) this.f16794c, task);
    }

    public /* synthetic */ e(ConfigFetchHandler configFetchHandler, long j2, HashMap map) {
        this.b = configFetchHandler;
        this.f16793a = j2;
        this.f16794c = map;
    }
}
