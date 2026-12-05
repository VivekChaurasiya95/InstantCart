package in.swiggy.dls.componentkit.restaurantcard.datamodel;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends com.payu.crashlogger.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f81780a;
    public final in.swiggy.android.widget.rxcards.viewmodels.c b;

    public j(ArrayList arrayList, in.swiggy.android.widget.rxcards.viewmodels.c cVar) {
        this.f81780a = arrayList;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return this.f81780a.equals(jVar.f81780a) && this.b == jVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f81780a.hashCode() * 31);
    }

    public final String toString() {
        return "Offers(offerInfo=" + this.f81780a + ", expandOffers=" + this.b + ")";
    }
}
