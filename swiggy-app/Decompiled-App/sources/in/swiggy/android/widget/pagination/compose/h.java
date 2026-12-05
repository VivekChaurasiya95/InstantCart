package in.swiggy.android.widget.pagination.compose;

import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f76090e;

    public h(BusinessLine businessLine) {
        businessLine.getClass();
        this.f76088c = "paging_append_loading";
        this.f76089d = "";
        this.f76090e = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f76088c, hVar.f76088c) && Intrinsics.e(this.f76089d, hVar.f76089d) && this.f76090e == hVar.f76090e;
    }

    public final int hashCode() {
        return this.f76090e.hashCode() + w.b(this.f76088c.hashCode() * 31, 31, this.f76089d);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76088c;
    }

    public final String toString() {
        StringBuilder sbW = w.w("PaginationUiItem(id=", this.f76088c, ", color=", this.f76089d, ", businessLine=");
        sbW.append(this.f76090e);
        sbW.append(")");
        return sbW.toString();
    }
}
