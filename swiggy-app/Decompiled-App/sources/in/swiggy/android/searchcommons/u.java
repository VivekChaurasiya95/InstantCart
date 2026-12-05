package in.swiggy.android.searchcommons;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.m f63576a;
    public final int b;

    public u(in.swiggy.android.tejas.feature.home.model.m mVar, int i2) {
        mVar.getClass();
        this.f63576a = mVar;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f63576a, uVar.f63576a) && this.b == uVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f63576a.hashCode() * 31);
    }

    public final String toString() {
        return "TabPaginationResponse(paginationResponse=" + this.f63576a + ", nextTriggerPosition=" + this.b + ")";
    }
}
