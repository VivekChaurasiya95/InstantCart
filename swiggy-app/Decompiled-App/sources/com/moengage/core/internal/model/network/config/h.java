package com.moengage.core.internal.model.network.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f24368a;
    public final e b;

    public /* synthetic */ h(int i2, z zVar, e eVar) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, f.f24367a.getDescriptor());
            throw null;
        }
        this.f24368a = zVar;
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = eVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f24368a, hVar.f24368a) && Intrinsics.e(this.b, hVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f24368a.f88705a.hashCode() * 31;
        e eVar = this.b;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "ConfigPayload(queryParams=" + this.f24368a + ", meta=" + this.b + ')';
    }

    public h(z zVar, e eVar) {
        this.f24368a = zVar;
        this.b = eVar;
    }
}
