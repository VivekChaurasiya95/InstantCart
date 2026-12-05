package in.swiggy.android.dls.compose.inputfield.model;

/* JADX INFO: loaded from: classes.dex */
public final class u extends v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44430a;
    public final com.moengage.pushbase.internal.action.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.a f44431c;

    public u(String str, com.moengage.pushbase.internal.action.b bVar, in.swiggy.android.dls.a aVar) {
        this.f44430a = str;
        this.b = bVar;
        this.f44431c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f44430a.equals(uVar.f44430a) && this.b == uVar.b && this.f44431c.equals(uVar.f44431c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f44431c.hashCode() + ((this.b.hashCode() + (this.f44430a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TextButton(label=" + this.f44430a + ", clickListener=" + this.b + ", accessibilityInfo=" + this.f44431c + ")";
    }
}
