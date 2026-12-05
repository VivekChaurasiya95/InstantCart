package in.swiggy.android.composer.feature.deliveryInstructions.data;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37860a;
    public final in.swiggy.android.track.deliveryInstructions.a b;

    public c(String str, in.swiggy.android.track.deliveryInstructions.a aVar) {
        this.f37860a = str;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return this.f37860a.equals(cVar.f37860a) && this.b == cVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f37860a.hashCode() * 31);
    }

    public final String toString() {
        return "DialogState(message=" + this.f37860a + ", onAction=" + this.b + ")";
    }
}
