package com.moengage.sdk.debugger.internal.viewmodel;

import android.content.Context;
import androidx.compose.foundation.pager.h0;
import androidx.lifecycle.MutableLiveData;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.logging.RemoteLogSource;
import com.moengage.core.internal.model.t;
import com.moengage.sdk.debugger.internal.model.DebuggerStatus;
import in.swiggy.android.mndutils.m;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24877a;
    public final /* synthetic */ d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24878c;

    public /* synthetic */ a(d dVar, int i2, int i3) {
        this.f24877a = i3;
        this.b = dVar;
        this.f24878c = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24877a;
        int i3 = this.f24878c;
        d dVar = this.b;
        switch (i2) {
            case 0:
                t tVar = dVar.b;
                try {
                    com.moengage.sdk.debugger.internal.repository.a aVar = dVar.f24882c;
                    g.a(tVar.a(), 0, null, null, new h0(dVar, i3, 5), 7);
                    com.moengage.core.internal.model.logging.c cVar = new com.moengage.core.internal.model.logging.c(System.currentTimeMillis() + 7200000, i3, true);
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append('-');
                    sb.append(UUID.randomUUID());
                    String string = sb.toString();
                    aVar.getClass();
                    m mVar = aVar.f24876a;
                    mVar.t(string);
                    mVar.r(cVar);
                    m mVar2 = aVar.f24876a;
                    com.moengage.core.internal.logger.m mVar3 = com.moengage.core.internal.logger.m.f24194a;
                    com.moengage.core.internal.logger.m.c((Context) mVar2.b, (t) mVar2.f57184c, RemoteLogSource.SDK_DEBUGGER);
                    dVar.f24885f.postValue(cVar);
                    dVar.f24884e.postValue(DebuggerStatus.ENABLED);
                } catch (Throwable th) {
                    g.a(tVar.a(), 1, th, null, new b(dVar, 2), 4);
                }
                break;
            default:
                try {
                    t tVar2 = dVar.b;
                    com.moengage.sdk.debugger.internal.repository.a aVar2 = dVar.f24882c;
                    MutableLiveData mutableLiveData = dVar.f24885f;
                    g.a(tVar2.a(), 0, null, null, new b(dVar, 5), 7);
                    long jCurrentTimeMillis = System.currentTimeMillis() + 7200000;
                    mutableLiveData.postValue(new com.moengage.core.internal.model.logging.c(jCurrentTimeMillis, i3, true));
                    if (((com.moengage.core.internal.model.logging.c) mutableLiveData.getValue()) != null) {
                        com.moengage.core.internal.model.logging.c cVar2 = new com.moengage.core.internal.model.logging.c(jCurrentTimeMillis, i3, true);
                        aVar2.getClass();
                        m mVar4 = aVar2.f24876a;
                        mVar4.r(cVar2);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append('-');
                        sb2.append(UUID.randomUUID());
                        mVar4.t(sb2.toString());
                    }
                } catch (Throwable th2) {
                    g.a(dVar.b.a(), 1, th2, null, new b(dVar, 6), 4);
                    return;
                }
                break;
        }
    }
}
