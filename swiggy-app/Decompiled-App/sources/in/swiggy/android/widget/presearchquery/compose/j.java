package in.swiggy.android.widget.presearchquery.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PreSearchQueryLocalIcon f76220a;
    public final PreSearchQueryIconTint b;

    public j(PreSearchQueryLocalIcon preSearchQueryLocalIcon, PreSearchQueryIconTint preSearchQueryIconTint) {
        preSearchQueryLocalIcon.getClass();
        preSearchQueryIconTint.getClass();
        this.f76220a = preSearchQueryLocalIcon;
        this.b = preSearchQueryIconTint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f76220a == jVar.f76220a && this.b == jVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f76220a.hashCode() * 31);
    }

    public final String toString() {
        return "Local(icon=" + this.f76220a + ", tint=" + this.b + ")";
    }
}
