package androidx.compose.ui.autofill;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6869a;

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f6869a == ((e) obj).f6869a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6869a);
    }

    public final String toString() {
        return "AndroidContentDataType(androidAutofillType=" + this.f6869a + ')';
    }
}
