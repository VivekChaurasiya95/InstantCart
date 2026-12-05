package com.swiggy.app.core.deviceid.lib.info;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class v0 {

    @NotNull
    public static final r0 Companion = new r0();
    public static final KSerializer[] b = {new kotlinx.serialization.internal.e(s0.f26480a, 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f26498a;

    public /* synthetic */ v0(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.f26498a = list;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, q0.f26468a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v0) && Intrinsics.e(this.f26498a, ((v0) obj).f26498a);
    }

    public final int hashCode() {
        return this.f26498a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("FjsSignalsInfo(fjsSignals=", ")", this.f26498a);
    }

    public v0(ArrayList arrayList) {
        this.f26498a = arrayList;
    }
}
