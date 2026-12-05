package in.swiggy.android.widget.pagination.compose;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76080c = "paging_append_error";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f76080c, ((c) obj).f76080c);
    }

    public final int hashCode() {
        return this.f76080c.hashCode();
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76080c;
    }

    public final String toString() {
        return w.D("PaginationErrorUiItem(id=", this.f76080c, ")");
    }
}
