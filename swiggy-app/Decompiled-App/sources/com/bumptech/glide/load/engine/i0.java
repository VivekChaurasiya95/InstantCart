package com.bumptech.glide.load.engine;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements h, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f15247a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f15248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile e f15249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f15250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile com.bumptech.glide.load.model.u f15251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile f f15252g;

    public i0(i iVar, l lVar) {
        this.f15247a = iVar;
        this.b = lVar;
    }

    @Override // com.bumptech.glide.load.engine.g
    public final void a(com.bumptech.glide.load.d dVar, Exception exc, com.bumptech.glide.load.data.d dVar2, DataSource dataSource) {
        this.b.a(dVar, exc, dVar2, this.f15251f.f15380c.d());
    }

    public final boolean b(Object obj) throws Throwable {
        Throwable th;
        int i2 = com.bumptech.glide.util.h.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            com.bumptech.glide.load.data.f fVarG = this.f15247a.f15236c.a().g(obj);
            Object objE = fVarG.e();
            com.bumptech.glide.load.a aVarD = this.f15247a.d(objE);
            com.facebook.applinks.c cVar = new com.facebook.applinks.c(9, aVarD, objE, this.f15247a.f15242i);
            com.bumptech.glide.load.d dVar = this.f15251f.f15379a;
            i iVar = this.f15247a;
            f fVar = new f(dVar, iVar.n);
            com.bumptech.glide.load.engine.cache.b bVarA = iVar.f15241h.a();
            bVarA.q(fVar, cVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                LogInstrumentation.v("SourceGenerator", "Finished encoding source to cache, key: " + fVar + ", data: " + obj + ", encoder: " + aVarD + ", duration: " + com.bumptech.glide.util.h.a(jElapsedRealtimeNanos));
            }
            if (bVarA.l(fVar) != null) {
                this.f15252g = fVar;
                this.f15249d = new e(Collections.singletonList(this.f15251f.f15379a), this.f15247a, this);
                this.f15251f.f15380c.c();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                LogInstrumentation.d("SourceGenerator", "Attempt to write: " + this.f15252g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.b.d(this.f15251f.f15379a, fVarG.e(), this.f15251f.f15380c, this.f15251f.f15380c.d(), this.f15251f.f15379a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.f15251f.f15380c.c();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // com.bumptech.glide.load.engine.h
    public final boolean c() {
        boolean z;
        if (this.f15250e == null) {
            if (this.f15249d != null) {
            }
            this.f15249d = null;
            this.f15251f = null;
            z = false;
            while (!z) {
                ArrayList arrayListB = this.f15247a.b();
                int i2 = this.f15248c;
                this.f15248c = i2 + 1;
                this.f15251f = (com.bumptech.glide.load.model.u) arrayListB.get(i2);
                if (this.f15251f == null) {
                }
            }
            return z;
        }
        Object obj = this.f15250e;
        this.f15250e = null;
        try {
            if (b(obj)) {
                if (this.f15249d != null || !this.f15249d.c()) {
                    this.f15249d = null;
                    this.f15251f = null;
                    z = false;
                    while (!z && this.f15248c < this.f15247a.b().size()) {
                        ArrayList arrayListB2 = this.f15247a.b();
                        int i3 = this.f15248c;
                        this.f15248c = i3 + 1;
                        this.f15251f = (com.bumptech.glide.load.model.u) arrayListB2.get(i3);
                        if (this.f15251f == null && (this.f15247a.p.a(this.f15251f.f15380c.d()) || this.f15247a.c(this.f15251f.f15380c.a()) != null)) {
                            this.f15251f.f15380c.e(this.f15247a.o, new h0(this, this.f15251f));
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } catch (IOException e2) {
            if (Log.isLoggable("SourceGenerator", 3)) {
                LogInstrumentation.d("SourceGenerator", "Failed to properly rewind or write data to cache", e2);
            }
        }
        return true;
    }

    @Override // com.bumptech.glide.load.engine.h
    public final void cancel() {
        com.bumptech.glide.load.model.u uVar = this.f15251f;
        if (uVar != null) {
            uVar.f15380c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.g
    public final void d(com.bumptech.glide.load.d dVar, Object obj, com.bumptech.glide.load.data.d dVar2, DataSource dataSource, com.bumptech.glide.load.d dVar3) {
        this.b.d(dVar, obj, dVar2, this.f15251f.f15380c.d(), dVar);
    }
}
