package com.mixpanel.android.sessionreplay;

import android.app.Application;
import androidx.concurrent.futures.q;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static void a(Application application, String str, com.mixpanel.android.sessionreplay.models.d dVar, in.swiggy.android.accounts.components.ui.header.e eVar) {
        h hVar;
        com.mixpanel.android.sessionreplay.services.b bVar;
        q qVar;
        i iVar = i.f23641a;
        synchronized (iVar) {
            try {
                i.a(dVar);
                hVar = i.b;
                i.b = null;
                bVar = new com.mixpanel.android.sessionreplay.services.b(application);
                q qVar2 = i.f23643d;
                if (qVar2 != null) {
                    n.h(qVar2, null);
                }
                i.f23643d = null;
                synchronized (iVar) {
                    q qVarA = i.f23643d;
                    if (qVarA == null) {
                        w1 w1VarD = n.d();
                        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                        qVarA = n.a(kotlin.coroutines.g.c(w1VarD, m.f88127a));
                        i.f23643d = qVarA;
                    }
                    qVar = qVarA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        n.w(qVar, i.f23644e, null, new SessionReplayManager$initialize$2(hVar, bVar, application, str, dVar, eVar, null), 2);
    }
}
