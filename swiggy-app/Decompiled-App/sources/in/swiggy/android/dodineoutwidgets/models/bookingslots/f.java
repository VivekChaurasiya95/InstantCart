package in.swiggy.android.dodineoutwidgets.models.bookingslots;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f46648a;

    public f(ArrayList arrayList) {
        this.f46648a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f46648a.equals(((f) obj).f46648a);
    }

    public final int hashCode() {
        return this.f46648a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("Available(slots=", ")", this.f46648a);
    }
}
