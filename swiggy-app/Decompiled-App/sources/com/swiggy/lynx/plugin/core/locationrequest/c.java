package com.swiggy.lynx.plugin.core.locationrequest;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class c extends com.swiggy.lynx.model.request.f {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26978a;

    public c(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.f26978a = str;
        } else {
            a2.b(i2, 1, a.b);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f26978a, ((c) obj).f26978a);
    }

    public final int hashCode() {
        return this.f26978a.hashCode();
    }

    public final String toString() {
        return l.t(new StringBuilder("LocationRequestPayload(accuracyLevel="), this.f26978a, ')');
    }
}
