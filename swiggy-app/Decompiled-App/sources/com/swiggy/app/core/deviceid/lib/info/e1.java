package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class e1 {

    @NotNull
    public static final d1 Companion = new d1();
    public static final KSerializer[] b = {new kotlinx.serialization.internal.e(z0.f26515a, 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f26402a;

    public /* synthetic */ e1(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.f26402a = list;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, c1.f26396a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e1) && Intrinsics.e(this.f26402a, ((e1) obj).f26402a);
    }

    public final int hashCode() {
        return this.f26402a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("InputDevicesInfo(inputDevices=", ")", this.f26402a);
    }

    public e1(List list) {
        list.getClass();
        this.f26402a = list;
    }
}
