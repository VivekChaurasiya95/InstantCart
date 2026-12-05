package androidx.camera.core.impl;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class e1 {
    public static final d1 b = new d1(true, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e1 f1445c = new e1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w0 f1446a;

    public e1() {
        w0 w0Var = new w0();
        w0Var.f1638c = new Object();
        w0Var.b = 0;
        w0Var.f1637a = false;
        w0Var.f1640e = new HashMap();
        w0Var.f1641f = new CopyOnWriteArraySet();
        w0Var.f1639d = new AtomicReference(b);
        this.f1446a = w0Var;
    }
}
