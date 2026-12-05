package com.moengage.core.internal.authorization;

import android.content.Context;
import com.google.android.play.core.integrity.d;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.p;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.moengage.core.internal.listeners.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f23991d = new d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f23992a;
    public final AtomicInteger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f23993c;

    public a(t tVar) {
        tVar.getClass();
        this.f23992a = tVar;
        this.b = new AtomicInteger(0);
        this.f23993c = new AtomicReference();
    }

    @Override // com.moengage.core.internal.listeners.a
    public final void a(Context context) {
        context.getClass();
        try {
            this.b.set(0);
        } catch (Throwable th) {
            g.a(this.f23992a.a(), 1, th, null, new p(this, 6), 4);
        }
    }

    public final void b() {
        t tVar = this.f23992a;
        try {
            if (!tVar.b.d().b.f23983a) {
                g.a(tVar.a(), 0, null, null, new p(this, 9), 7);
                return;
            }
            g.a(tVar.a(), 0, null, null, new p(this, 10), 7);
            this.f23993c.set(null);
            this.b.set(0);
        } catch (Throwable th) {
            g.a(tVar.a(), 1, th, null, new p(this, 11), 4);
        }
    }
}
