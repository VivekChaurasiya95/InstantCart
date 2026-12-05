package in.swiggy.android.perfkit.jankstats.internal;

import android.view.Window;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61880a;
    public final Window b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f61881c;

    public c(String str, Window window, k kVar) {
        this.f61880a = str;
        this.b = window;
        this.f61881c = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return this.f61880a.equals(cVar.f61880a) && this.b.equals(cVar.b) && this.f61881c == cVar.f61881c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f61881c.hashCode() + ((this.b.hashCode() + (this.f61880a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DialogWindowAggregator(activityKey=" + this.f61880a + ", window=" + this.b + ", aggregator=" + this.f61881c + ")";
    }
}
