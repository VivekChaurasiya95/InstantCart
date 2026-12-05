package com.google.android.exoplayer2.util;

import android.content.SharedPreferences;
import android.os.SystemClock;
import com.google.android.exoplayer2.j1;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.measurement.internal.q0;

/* JADX INFO: loaded from: classes3.dex */
public final class s implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f19749a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f19750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f19751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f19752e;

    public s(q0 q0Var, String str, long j2) {
        this.f19752e = q0Var;
        c0.f(str);
        this.f19751d = str;
        this.f19749a = j2;
    }

    @Override // com.google.android.exoplayer2.util.l
    public j1 a() {
        return (j1) this.f19752e;
    }

    public void b(long j2) {
        this.f19749a = j2;
        if (this.b) {
            ((t) this.f19751d).getClass();
            this.f19750c = SystemClock.elapsedRealtime();
        }
    }

    @Override // com.google.android.exoplayer2.util.l
    public void c(j1 j1Var) {
        if (this.b) {
            b(d());
        }
        this.f19752e = j1Var;
    }

    @Override // com.google.android.exoplayer2.util.l
    public long d() {
        long j2 = this.f19749a;
        if (!this.b) {
            return j2;
        }
        ((t) this.f19751d).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f19750c;
        j1 j1Var = (j1) this.f19752e;
        return (j1Var.f17874a == 1.0f ? x.D(jElapsedRealtime) : jElapsedRealtime * ((long) j1Var.f17875c)) + j2;
    }

    public void e() {
        if (this.b) {
            return;
        }
        ((t) this.f19751d).getClass();
        this.f19750c = SystemClock.elapsedRealtime();
        this.b = true;
    }

    public long f() {
        if (!this.b) {
            this.b = true;
            this.f19750c = ((q0) this.f19752e).E().getLong((String) this.f19751d, this.f19749a);
        }
        return this.f19750c;
    }

    public void g(long j2) {
        SharedPreferences.Editor editorEdit = ((q0) this.f19752e).E().edit();
        editorEdit.putLong((String) this.f19751d, j2);
        editorEdit.apply();
        this.f19750c = j2;
    }

    public s(t tVar) {
        this.f19751d = tVar;
        this.f19752e = j1.f17873d;
    }
}
