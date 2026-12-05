package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class a0 {

    @NotNull
    public static final z Companion = new z();
    public static final KSerializer[] b = {new kotlinx.serialization.internal.e(v.f26497a, 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f26385a;

    public /* synthetic */ a0(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.f26385a = list;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, y.f26513a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && Intrinsics.e(this.f26385a, ((a0) obj).f26385a);
    }

    public final int hashCode() {
        return this.f26385a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("CodecInfo(codecList=", ")", this.f26385a);
    }

    public a0(List list) {
        list.getClass();
        this.f26385a = list;
    }
}
