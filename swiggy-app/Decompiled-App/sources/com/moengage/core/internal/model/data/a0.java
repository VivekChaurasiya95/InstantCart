package com.moengage.core.internal.model.data;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class a0 {

    @NotNull
    public static final z Companion = new z();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final KSerializer[] f24223e = {null, new kotlinx.serialization.internal.e(e0.f24247a, 0), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24224a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f24225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f24226d;

    public /* synthetic */ a0(int i2, int i3, List list, d0 d0Var, d dVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, y.f24295a.getDescriptor());
            throw null;
        }
        this.f24224a = i3;
        this.b = list;
        if ((i2 & 4) == 0) {
            this.f24225c = null;
        } else {
            this.f24225c = d0Var;
        }
        if ((i2 & 8) == 0) {
            this.f24226d = null;
        } else {
            this.f24226d = dVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f24224a == a0Var.f24224a && Intrinsics.e(this.b, a0Var.b) && Intrinsics.e(this.f24225c, a0Var.f24225c) && Intrinsics.e(this.f24226d, a0Var.f24226d);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(Integer.hashCode(this.f24224a) * 31, 31, this.b);
        d0 d0Var = this.f24225c;
        int iHashCode = (iD + (d0Var == null ? 0 : d0Var.hashCode())) * 31;
        d dVar = this.f24226d;
        return iHashCode + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "ReportPayload(viewsCount=" + this.f24224a + ", viewsInfo=" + this.b + ", meta=" + this.f24225c + ", identifiers=" + this.f24226d + ')';
    }

    public a0(int i2, List list, d0 d0Var, d dVar) {
        list.getClass();
        this.f24224a = i2;
        this.b = list;
        this.f24225c = d0Var;
        this.f24226d = dVar;
    }
}
