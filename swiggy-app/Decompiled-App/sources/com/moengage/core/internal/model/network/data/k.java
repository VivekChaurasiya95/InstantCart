package com.moengage.core.internal.model.network.data;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class k {

    @NotNull
    public static final j Companion = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24404a;

    public /* synthetic */ k(int i2, boolean z) {
        if (1 == (i2 & 1)) {
            this.f24404a = z;
        } else {
            a2.b(i2, 1, i.f24403a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f24404a == ((k) obj).f24404a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24404a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.x(new StringBuilder("DeviceTrackingPreference(isDataTrackingOptedIn="), this.f24404a, ')');
    }

    public k(boolean z) {
        this.f24404a = z;
    }
}
