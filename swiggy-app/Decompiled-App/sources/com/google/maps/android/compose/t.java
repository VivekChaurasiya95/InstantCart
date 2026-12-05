package com.google.maps.android.compose;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23429a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f23431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f23432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f23433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f23434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f23435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f23436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f23437j;

    public t(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.f23429a = z;
        this.b = z2;
        this.f23430c = z3;
        this.f23431d = z4;
        this.f23432e = z5;
        this.f23433f = z6;
        this.f23434g = z7;
        this.f23435h = z8;
        this.f23436i = z9;
        this.f23437j = z10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f23429a == tVar.f23429a && this.b == tVar.b && this.f23430c == tVar.f23430c && this.f23431d == tVar.f23431d && this.f23432e == tVar.f23432e && this.f23433f == tVar.f23433f && this.f23434g == tVar.f23434g && this.f23435h == tVar.f23435h && this.f23436i == tVar.f23436i && this.f23437j == tVar.f23437j;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f23429a), Boolean.valueOf(this.b), Boolean.valueOf(this.f23430c), Boolean.valueOf(this.f23431d), Boolean.valueOf(this.f23432e), Boolean.valueOf(this.f23433f), Boolean.valueOf(this.f23434g), Boolean.valueOf(this.f23435h), Boolean.valueOf(this.f23436i), Boolean.valueOf(this.f23437j));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapUiSettings(compassEnabled=");
        sb.append(this.f23429a);
        sb.append(", indoorLevelPickerEnabled=");
        sb.append(this.b);
        sb.append(", mapToolbarEnabled=");
        sb.append(this.f23430c);
        sb.append(", myLocationButtonEnabled=");
        sb.append(this.f23431d);
        sb.append(", rotationGesturesEnabled=");
        sb.append(this.f23432e);
        sb.append(", scrollGesturesEnabled=");
        sb.append(this.f23433f);
        sb.append(", scrollGesturesEnabledDuringRotateOrZoom=");
        sb.append(this.f23434g);
        sb.append(", tiltGesturesEnabled=");
        sb.append(this.f23435h);
        sb.append(", zoomControlsEnabled=");
        sb.append(this.f23436i);
        sb.append(", zoomGesturesEnabled=");
        return androidx.camera.camera2.internal.l.x(sb, this.f23437j, ')');
    }
}
