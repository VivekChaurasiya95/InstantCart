package com.moengage.core.internal.model.network.logger;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KSerializer[] f24425c = {new kotlinx.serialization.internal.e(b.f24417a, 0), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f24426a;
    public final z b;

    public /* synthetic */ j(int i2, List list, z zVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, h.f24424a.getDescriptor());
            throw null;
        }
        this.f24426a = list;
        this.b = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f24426a, jVar.f24426a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.f88705a.hashCode() + (this.f24426a.hashCode() * 31);
    }

    public final String toString() {
        return "LogRequestPayload(logs=" + this.f24426a + ", queryParams=" + this.b + ')';
    }

    public j(ArrayList arrayList, z zVar) {
        this.f24426a = arrayList;
        this.b = zVar;
    }
}
