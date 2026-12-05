package in.swiggy.android.widget.clustercard.itemwidget;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f69357a;

    public c(Function0 function0) {
        this.f69357a = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f69357a.equals(((c) obj).f69357a);
    }

    public final int hashCode() {
        return this.f69357a.hashCode();
    }

    public final String toString() {
        return "DisabledAddButton(onClick=" + this.f69357a + ")";
    }
}
