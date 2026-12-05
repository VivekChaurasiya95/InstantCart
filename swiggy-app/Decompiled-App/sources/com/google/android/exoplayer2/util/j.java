package com.google.android.exoplayer2.util;

import androidx.appcompat.app.t0;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19713a;
    public t0 b = new t0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19715d;

    public j(Object obj) {
        this.f19713a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        return this.f19713a.equals(((j) obj).f19713a);
    }

    public final int hashCode() {
        return this.f19713a.hashCode();
    }
}
