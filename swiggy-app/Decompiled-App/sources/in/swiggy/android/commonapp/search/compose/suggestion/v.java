package in.swiggy.android.commonapp.search.compose.suggestion;

/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31805a;
    public final int b;

    public v(int i2, int i3) {
        this.f31805a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f31805a == vVar.f31805a && this.b == vVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f31805a) * 31);
    }

    public final String toString() {
        return defpackage.w.l("Retry(labelResId=", ", backgroundColorResId=", this.f31805a, this.b, ")");
    }
}
