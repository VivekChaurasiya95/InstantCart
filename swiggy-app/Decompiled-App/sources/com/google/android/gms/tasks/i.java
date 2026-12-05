package com.google.android.gms.tasks;

import androidx.appcompat.app.w;
import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f21802a = new q();

    public i(a aVar) {
        w wVar = new w(this);
        l lVar = (l) aVar;
        lVar.getClass();
        lVar.f21811a.h(j.f21803a, new w(wVar));
    }

    public final void a(Exception exc) {
        this.f21802a.w(exc);
    }

    public final void b(Object obj) {
        this.f21802a.u(obj);
    }

    public final boolean c(Exception exc) {
        q qVar = this.f21802a;
        qVar.getClass();
        c0.j(exc, "Exception must not be null");
        synchronized (qVar.f21818a) {
            try {
                if (qVar.f21819c) {
                    return false;
                }
                qVar.f21819c = true;
                qVar.f21822f = exc;
                qVar.b.i(qVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(Object obj) {
        this.f21802a.v(obj);
    }

    public i() {
    }
}
