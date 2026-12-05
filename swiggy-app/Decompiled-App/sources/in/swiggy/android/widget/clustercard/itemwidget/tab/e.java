package in.swiggy.android.widget.clustercard.itemwidget.tab;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.clustercard.itemwidget.usecase.c f69407a;

    public e(in.swiggy.android.widget.clustercard.itemwidget.usecase.c cVar) {
        this.f69407a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f69407a.equals(((e) obj).f69407a);
    }

    public final int hashCode() {
        return this.f69407a.hashCode();
    }

    public final String toString() {
        return "Failed(failure=" + this.f69407a + ")";
    }
}
