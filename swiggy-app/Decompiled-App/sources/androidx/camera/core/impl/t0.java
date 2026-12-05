package androidx.camera.core.impl;

import androidx.lifecycle.Observer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f1536a = new AtomicBoolean(true);
    public final androidx.camera.view.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f1537c;

    public t0(Executor executor, androidx.camera.view.c cVar) {
        this.f1537c = executor;
        this.b = cVar;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.f1537c.execute(new androidx.appcompat.app.q(15, this, (u0) obj));
    }
}
