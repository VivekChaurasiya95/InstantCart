package com.swiggy.lynx.plugin.core.storage;

import java.util.HashMap;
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
    public final String f26997a;
    public final HashMap b;

    public c(int i2, String str, HashMap map) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, a.b);
            throw null;
        }
        this.f26997a = str;
        if ((i2 & 2) == 0) {
            this.b = new HashMap();
        } else {
            this.b = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f26997a, cVar.f26997a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f26997a.hashCode() * 31);
    }

    public final String toString() {
        return "StorageRequestPayload(type=" + this.f26997a + ", data=" + this.b + ')';
    }
}
