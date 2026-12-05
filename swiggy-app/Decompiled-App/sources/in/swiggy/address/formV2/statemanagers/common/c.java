package in.swiggy.address.formV2.statemanagers.common;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27972a;
    public final com.payu.crashlogger.e b;

    public c(String str, com.payu.crashlogger.e eVar) {
        this.f27972a = str;
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f27972a.equals(cVar.f27972a) && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f27972a.hashCode() * 31);
    }

    public final String toString() {
        return "LabelButton(label=" + this.f27972a + ", labelButtonComponentType=" + this.b + ")";
    }
}
