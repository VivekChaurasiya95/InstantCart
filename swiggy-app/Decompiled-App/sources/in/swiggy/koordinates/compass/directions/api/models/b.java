package in.swiggy.koordinates.compass.directions.api.models;

import in.swiggy.koordinates.compass.directions.api.models.swiggy.o;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f84900a;

    public b(o oVar) {
        this.f84900a = oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f84900a.equals(((b) obj).f84900a);
    }

    public final int hashCode() {
        return this.f84900a.f84913a.hashCode();
    }

    public final String toString() {
        return "Success(data=" + this.f84900a + ')';
    }
}
