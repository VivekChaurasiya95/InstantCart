package in.swiggy.android.discovery.pageskeleton.datamanager;

import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f42027a;

    public c(i iVar) {
        this.f42027a = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f42027a.equals(((c) obj).f42027a);
    }

    public final int hashCode() {
        return this.f42027a.hashCode();
    }

    public final String toString() {
        return "Completed(data=" + this.f42027a + ")";
    }
}
