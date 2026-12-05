package com.moengage.core.internal.model.data;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class s {

    @NotNull
    public static final r Companion = new r();
    public static final KSerializer[] b = {new kotlinx.serialization.internal.e(t.f24282a, 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f24281a;

    public /* synthetic */ s(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.f24281a = list;
        } else {
            a2.b(i2, 1, q.f24280a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && Intrinsics.e(this.f24281a, ((s) obj).f24281a);
    }

    public final int hashCode() {
        return this.f24281a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.p(new StringBuilder("Device(customDeviceAttributes="), this.f24281a, ')');
    }

    public s(List list) {
        this.f24281a = list;
    }
}
