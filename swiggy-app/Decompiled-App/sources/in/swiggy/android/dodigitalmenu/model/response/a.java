package in.swiggy.android.dodigitalmenu.model.response;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f46016a;
    public final String b;

    public a(Integer num, String str) {
        this.f46016a = num;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f46016a.equals(aVar.f46016a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f46016a.hashCode() * 31);
    }

    public final String toString() {
        return "QuickActionData(statusCode=" + this.f46016a + ", statusMessage=" + this.b + ")";
    }
}
