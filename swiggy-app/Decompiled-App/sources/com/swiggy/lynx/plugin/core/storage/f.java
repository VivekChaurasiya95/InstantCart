package com.swiggy.lynx.plugin.core.storage;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26999a;

    public f(int i2, HashMap map) {
        if ((i2 & 1) == 0) {
            this.f26999a = null;
        } else {
            this.f26999a = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f26999a, ((f) obj).f26999a);
    }

    public final int hashCode() {
        HashMap map = this.f26999a;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        return "StorageResponsePayload(data=" + this.f26999a + ')';
    }

    public f(HashMap map) {
        this.f26999a = map;
    }
}
