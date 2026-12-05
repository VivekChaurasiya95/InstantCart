package in.swiggy.android.widget.restaurant.card.compose.factory;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f76859a;
    public final Function0 b;

    public d(c cVar, Function0 function0) {
        this.f76859a = cVar;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f76859a == dVar.f76859a && this.b.equals(dVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f76859a.hashCode() * 31);
    }

    public final String toString() {
        return "PendingHideFeedback(owner=" + this.f76859a + ", onSubmitted=" + this.b + ")";
    }
}
