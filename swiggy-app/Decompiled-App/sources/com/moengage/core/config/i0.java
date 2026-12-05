package com.moengage.core.config;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class i0 {

    @NotNull
    public static final h0 Companion = new h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23948a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f23950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f23951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23953g;

    public /* synthetic */ i0(int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4) {
        if ((i2 & 1) == 0) {
            this.f23948a = -1;
        } else {
            this.f23948a = i3;
        }
        if ((i2 & 2) == 0) {
            this.b = -1;
        } else {
            this.b = i4;
        }
        if ((i2 & 4) == 0) {
            this.f23949c = -1;
        } else {
            this.f23949c = i5;
        }
        if ((i2 & 8) == 0) {
            this.f23950d = false;
        } else {
            this.f23950d = z;
        }
        if ((i2 & 16) == 0) {
            this.f23951e = true;
        } else {
            this.f23951e = z2;
        }
        if ((i2 & 32) == 0) {
            this.f23952f = true;
        } else {
            this.f23952f = z3;
        }
        if ((i2 & 64) == 0) {
            this.f23953g = false;
        } else {
            this.f23953g = z4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f23948a == i0Var.f23948a && this.b == i0Var.b && this.f23949c == i0Var.f23949c && this.f23950d == i0Var.f23950d && this.f23951e == i0Var.f23951e && this.f23952f == i0Var.f23952f && this.f23953g == i0Var.f23953g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23953g) + defpackage.w.c(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f23949c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f23948a) * 31, 31), 31), 31, this.f23950d), 31, this.f23951e), 31, this.f23952f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotificationConfig(smallIcon=");
        sb.append(this.f23948a);
        sb.append(", largeIcon=");
        sb.append(this.b);
        sb.append(", notificationColor=");
        sb.append(this.f23949c);
        sb.append(", isMultipleNotificationInDrawerEnabled=");
        sb.append(this.f23950d);
        sb.append(", isBuildingBackStackEnabled=");
        sb.append(this.f23951e);
        sb.append(", isLargeIconDisplayEnabled=");
        sb.append(this.f23952f);
        sb.append(", isDirectPostingForHeadsUpEnabled=");
        return androidx.camera.camera2.internal.l.x(sb, this.f23953g, ')');
    }

    public i0(int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f23948a = i2;
        this.b = i3;
        this.f23949c = i4;
        this.f23950d = z;
        this.f23951e = z2;
        this.f23952f = z3;
        this.f23953g = z4;
    }

    public i0(int i2, int i3, int i4) {
        this(i2, i3, i4, true, true, true, false);
    }
}
