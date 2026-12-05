package androidx.camera.core.impl;

import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1637a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Serializable f1639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Serializable f1640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Serializable f1641f;

    public GetSignInIntentRequest a() {
        return new GetSignInIntentRequest((String) this.f1638c, (String) this.f1639d, this.b, (String) this.f1640e, (String) this.f1641f, this.f1637a);
    }

    @Override // androidx.camera.core.impl.z0
    public void b(Executor executor, y0 y0Var) {
        q1 q1Var;
        synchronized (this.f1638c) {
            q1 q1Var2 = (q1) ((HashMap) this.f1640e).remove(y0Var);
            if (q1Var2 != null) {
                q1Var2.f1528c.set(false);
                ((CopyOnWriteArraySet) this.f1641f).remove(q1Var2);
            }
            q1Var = new q1((AtomicReference) this.f1639d, executor, y0Var);
            ((HashMap) this.f1640e).put(y0Var, q1Var);
            ((CopyOnWriteArraySet) this.f1641f).add(q1Var);
        }
        q1Var.a(0);
    }

    public void c(String str) {
        this.f1640e = str;
    }

    @Override // androidx.camera.core.impl.z0
    public void e(y0 y0Var) {
        synchronized (this.f1638c) {
            q1 q1Var = (q1) ((HashMap) this.f1640e).remove(y0Var);
            if (q1Var != null) {
                q1Var.f1528c.set(false);
                ((CopyOnWriteArraySet) this.f1641f).remove(q1Var);
            }
        }
    }
}
