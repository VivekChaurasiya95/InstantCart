package com.moengage.sdk.debugger.internal.viewmodel;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.moengage.core.internal.h;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.sdk.debugger.internal.model.DebuggerStatus;
import in.swiggy.android.mndutils.m;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24880a;
    public final /* synthetic */ d b;

    public /* synthetic */ c(d dVar, int i2) {
        this.f24880a = i2;
        this.b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24880a;
        d dVar = this.b;
        int i3 = 0;
        switch (i2) {
            case 0:
                t tVar = dVar.b;
                int i4 = 1;
                try {
                    com.moengage.sdk.debugger.internal.repository.a aVar = dVar.f24882c;
                    g.a(tVar.a(), 0, null, null, new b(dVar, i3), 7);
                    m mVar = aVar.f24876a;
                    Context context = (Context) mVar.b;
                    t tVar2 = (t) mVar.f57184c;
                    tVar2.getClass();
                    com.moengage.core.internal.model.logging.c cVarK = h.f(context, tVar2).b.K();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    r rVar = com.moengage.core.internal.logger.e.f24174a;
                    cVarK.getClass();
                    if (cVarK.b && cVarK.f24348c > jCurrentTimeMillis) {
                        dVar.f24884e.postValue(DebuggerStatus.ENABLED);
                    } else {
                        tVar.c().f(new a(dVar, dVar.f24881a, i3));
                    }
                    dVar.f24885f.postValue(cVarK);
                    MutableLiveData mutableLiveData = dVar.f24886g;
                    Context context2 = (Context) mVar.b;
                    t tVar3 = (t) mVar.f57184c;
                    tVar3.getClass();
                    mutableLiveData.postValue(h.f(context2, tVar3).b.I());
                    MutableLiveData mutableLiveData2 = dVar.f24887h;
                    Context context3 = (Context) mVar.b;
                    t tVar4 = (t) mVar.f57184c;
                    tVar4.getClass();
                    mutableLiveData2.postValue(h.f(context3, tVar4).b.V());
                } catch (Throwable th) {
                    g.a(tVar.a(), 1, th, null, new b(dVar, i4), 4);
                }
                break;
            default:
                try {
                    t tVar5 = dVar.b;
                    com.moengage.sdk.debugger.internal.repository.a aVar2 = dVar.f24882c;
                    g.a(tVar5.a(), 0, null, null, new b(dVar, 3), 7);
                    com.moengage.core.internal.model.logging.c.Companion.getClass();
                    com.moengage.core.internal.model.logging.c cVar = new com.moengage.core.internal.model.logging.c(-1L, 3, false);
                    aVar2.a();
                    m mVar2 = aVar2.f24876a;
                    Context context4 = (Context) mVar2.b;
                    t tVar6 = (t) mVar2.f57184c;
                    tVar6.getClass();
                    ((com.moengage.core.internal.model.database.a) h.f(context4, tVar6).b.f7781e).f24296a.e("sdk_debugger_session_id");
                    dVar.f24885f.postValue(cVar);
                    dVar.f24884e.postValue(DebuggerStatus.DISABLED);
                } catch (Throwable th2) {
                    g.a(dVar.b.a(), 1, th2, null, new b(dVar, 4), 4);
                    return;
                }
                break;
        }
    }
}
