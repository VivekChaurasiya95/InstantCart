package com.moengage.core.internal.model.network.data;

import com.moengage.core.internal.model.data.d0;
import com.moengage.core.internal.model.data.e0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class n {

    @NotNull
    public static final m Companion = new m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final KSerializer[] f24406f = {null, new kotlinx.serialization.internal.e(e0.f24247a, 0), null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24407a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f24408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.core.internal.model.data.d f24409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f24410e;

    public /* synthetic */ n(int i2, int i3, List list, d0 d0Var, com.moengage.core.internal.model.data.d dVar, z zVar) {
        if (23 != (i2 & 23)) {
            a2.b(i2, 23, l.f24405a.getDescriptor());
            throw null;
        }
        this.f24407a = i3;
        this.b = list;
        this.f24408c = d0Var;
        if ((i2 & 8) == 0) {
            this.f24409d = null;
        } else {
            this.f24409d = dVar;
        }
        this.f24410e = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f24407a == nVar.f24407a && Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f24408c, nVar.f24408c) && Intrinsics.e(this.f24409d, nVar.f24409d) && Intrinsics.e(this.f24410e, nVar.f24410e);
    }

    public final int hashCode() {
        int iHashCode = (this.f24408c.hashCode() + androidx.camera.camera2.internal.l.d(Integer.hashCode(this.f24407a) * 31, 31, this.b)) * 31;
        com.moengage.core.internal.model.data.d dVar = this.f24409d;
        return this.f24410e.f88705a.hashCode() + ((iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31);
    }

    public final String toString() {
        return "ReportAddPayload(viewsCount=" + this.f24407a + ", viewsInfo=" + this.b + ", meta=" + this.f24408c + ", identifiers=" + this.f24409d + ", queryParams=" + this.f24410e + ')';
    }

    public n(int i2, List list, d0 d0Var, com.moengage.core.internal.model.data.d dVar, z zVar) {
        list.getClass();
        d0Var.getClass();
        this.f24407a = i2;
        this.b = list;
        this.f24408c = d0Var;
        this.f24409d = dVar;
        this.f24410e = zVar;
    }
}
