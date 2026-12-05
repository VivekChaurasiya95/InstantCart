package com.moengage.pushamp.internal.model;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();
    public static final KSerializer[] b = {new r0(z1.f88597a, n.f88699a)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f24639a;

    public /* synthetic */ d(int i2, Map map) {
        if (1 == (i2 & 1)) {
            this.f24639a = map;
        } else {
            a2.b(i2, 1, b.f24638a.getDescriptor());
            throw null;
        }
    }

    public final Map a() {
        return this.f24639a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f24639a, ((d) obj).f24639a);
    }

    public final int hashCode() {
        return this.f24639a.hashCode();
    }

    public final String toString() {
        return "MessageMap(data=" + this.f24639a + ')';
    }
}
