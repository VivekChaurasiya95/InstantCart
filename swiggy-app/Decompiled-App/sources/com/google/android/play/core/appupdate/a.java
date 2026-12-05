package com.google.android.play.core.appupdate;

import android.app.PendingIntent;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22614a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f22616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PendingIntent f22617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22618f = false;

    public a(int i2, int i3, int i4, long j2, long j3, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4) {
        this.f22614a = i2;
        this.b = i3;
        this.f22615c = i4;
        this.f22616d = pendingIntent;
        this.f22617e = pendingIntent2;
    }

    public final boolean a(int i2) {
        return c(m.a(i2)) != null;
    }

    public final boolean b(m mVar) {
        return c(mVar) != null;
    }

    public final PendingIntent c(m mVar) {
        PendingIntent pendingIntent;
        int i2 = mVar.f22668a;
        if (i2 == 0) {
            PendingIntent pendingIntent2 = this.f22617e;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            return null;
        }
        if (i2 != 1 || (pendingIntent = this.f22616d) == null) {
            return null;
        }
        return pendingIntent;
    }

    public final void d() {
        this.f22618f = true;
    }

    public final boolean e() {
        return this.f22618f;
    }
}
