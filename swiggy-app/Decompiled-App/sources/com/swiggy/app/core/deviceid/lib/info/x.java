package com.swiggy.app.core.deviceid.lib.info;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class x {

    @NotNull
    public static final w Companion = new w();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KSerializer[] f26510c = {null, new kotlinx.serialization.internal.e(kotlinx.serialization.internal.z1.f88597a, 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26511a;
    public final List b;

    public /* synthetic */ x(String str, int i2, List list) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, v.f26497a.getDescriptor());
            throw null;
        }
        this.f26511a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return Intrinsics.e(this.f26511a, xVar.f26511a) && Intrinsics.e(this.b, xVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f26511a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("Codec(name=", this.f26511a, ", capabilities=", this.b, ")");
    }

    public x(String str, ArrayList arrayList) {
        this.f26511a = str;
        this.b = arrayList;
    }
}
