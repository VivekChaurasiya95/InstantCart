package in.swiggy.android.widget.rxcards.viewmodels;

import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextColor f77956a;
    public final in.swiggy.android.dovoucher.di.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dovoucher.di.a f77957c;

    public d(TextColor textColor, in.swiggy.android.dovoucher.di.a aVar, in.swiggy.android.dovoucher.di.a aVar2) {
        textColor.getClass();
        this.f77956a = textColor;
        this.b = aVar;
        this.f77957c = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f77956a == dVar.f77956a && this.b.equals(dVar.b) && this.f77957c.equals(dVar.f77957c);
    }

    public final int hashCode() {
        return this.f77957c.hashCode() + ((this.b.hashCode() + (this.f77956a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "RestaurantCardInfo(slaTextColor=" + this.f77956a + ", swiggyIcon=" + this.b + ", offersSwiggyIcon=" + this.f77957c + ")";
    }
}
