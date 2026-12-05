package com.moengage.core.internal.model.network.config;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class e {

    @NotNull
    public static final d Companion = new d();
    public static final KSerializer[] b = {new kotlinx.serialization.internal.e(com.moengage.core.internal.model.k.f24345a, 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f24366a;

    public /* synthetic */ e(int i2, List list) {
        if (1 == (i2 & 1)) {
            this.f24366a = list;
        } else {
            a2.b(i2, 1, c.f24365a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f24366a, ((e) obj).f24366a);
    }

    public final int hashCode() {
        return this.f24366a.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.p(new StringBuilder("ConfigMeta(integrations="), this.f24366a, ')');
    }

    public e(ArrayList arrayList) {
        this.f24366a = arrayList;
    }
}
