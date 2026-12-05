package com.mixpanel.android.sessionreplay.network;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f23727a;

    public /* synthetic */ i(int i2, f fVar) {
        if (1 == (i2 & 1)) {
            this.f23727a = fVar;
        } else {
            a2.b(i2, 1, g.f23726a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.f23727a, ((i) obj).f23727a);
    }

    public final int hashCode() {
        return this.f23727a.hashCode();
    }

    public final String toString() {
        return "SettingsResponse(recording=" + this.f23727a + ")";
    }
}
