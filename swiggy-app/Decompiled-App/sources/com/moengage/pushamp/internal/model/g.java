package com.moengage.pushamp.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class g {

    @NotNull
    public static final f Companion = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f24641a;

    public /* synthetic */ g(int i2, z zVar) {
        if (1 == (i2 & 1)) {
            this.f24641a = zVar;
        } else {
            a2.b(i2, 1, e.f24640a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f24641a, ((g) obj).f24641a);
    }

    public final int hashCode() {
        return this.f24641a.f88705a.hashCode();
    }

    public final String toString() {
        return "PushAmpSyncPayload(queryParams=" + this.f24641a + ')';
    }

    public g(z zVar) {
        this.f24641a = zVar;
    }
}
