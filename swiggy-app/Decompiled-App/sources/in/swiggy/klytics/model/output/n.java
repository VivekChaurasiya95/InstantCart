package in.swiggy.klytics.model.output;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f84650a;
    public final LinkedHashMap b;

    public n(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        this.f84650a = linkedHashMap;
        this.b = linkedHashMap2;
    }

    public final LinkedHashMap a() {
        return this.b;
    }

    public final LinkedHashMap b() {
        return this.f84650a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f84650a.equals(nVar.f84650a) && this.b.equals(nVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f84650a.hashCode() * 31);
    }

    public final String toString() {
        return "SwiggylyticsOutputData(headerData=" + this.f84650a + ", bodyData=" + this.b + ')';
    }
}
