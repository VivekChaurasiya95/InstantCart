package com.google.android.gms.maps.model;

import com.google.android.gms.common.internal.c0;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f21302a = Double.POSITIVE_INFINITY;
    public double b = Double.NEGATIVE_INFINITY;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f21303c = Double.NaN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f21304d = Double.NaN;

    public final LatLngBounds a() {
        c0.l(!Double.isNaN(this.f21303c), "no included points");
        return new LatLngBounds(new LatLng(this.f21302a, this.f21303c), new LatLng(this.b, this.f21304d));
    }

    public final void b(LatLng latLng) {
        c0.j(latLng, "point must not be null");
        double d2 = this.f21302a;
        double d3 = latLng.f21233a;
        this.f21302a = Math.min(d2, d3);
        this.b = Math.max(this.b, d3);
        double d4 = latLng.b;
        if (Double.isNaN(this.f21303c)) {
            this.f21303c = d4;
            this.f21304d = d4;
            return;
        }
        double d5 = this.f21303c;
        double d6 = this.f21304d;
        if (d5 <= d6) {
            if (d5 <= d4 && d4 <= d6) {
                return;
            }
        } else if (d5 <= d4 || d4 <= d6) {
            return;
        }
        if (((d5 - d4) + 360.0d) % 360.0d < ((d4 - d6) + 360.0d) % 360.0d) {
            this.f21303c = d4;
        } else {
            this.f21304d = d4;
        }
    }
}
