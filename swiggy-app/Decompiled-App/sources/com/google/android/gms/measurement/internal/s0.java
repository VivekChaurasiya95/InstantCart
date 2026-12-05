package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21610a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f21613e;

    public s0(q0 q0Var, String str, boolean z) {
        this.f21613e = q0Var;
        com.google.android.gms.common.internal.c0.f(str);
        this.f21610a = str;
        this.b = z;
    }

    public final void a(boolean z) {
        SharedPreferences.Editor editorEdit = this.f21613e.E().edit();
        editorEdit.putBoolean(this.f21610a, z);
        editorEdit.apply();
        this.f21612d = z;
    }

    public final boolean b() {
        if (!this.f21611c) {
            this.f21611c = true;
            this.f21612d = this.f21613e.E().getBoolean(this.f21610a, this.b);
        }
        return this.f21612d;
    }
}
