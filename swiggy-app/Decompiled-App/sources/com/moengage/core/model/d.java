package com.moengage.core.model;

import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f24612a;
    public final double b;

    public /* synthetic */ d(int i2, double d2, double d3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, b.f24611a.getDescriptor());
            throw null;
        }
        this.f24612a = d2;
        this.b = d3;
    }

    public final String toString() {
        return "GeoLocation(latitude=" + this.f24612a + ", longitude=" + this.b + ')';
    }

    public d(double d2, double d3) {
        this.f24612a = d2;
        this.b = d3;
    }
}
