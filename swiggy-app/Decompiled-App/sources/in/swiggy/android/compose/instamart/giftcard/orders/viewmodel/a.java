package in.swiggy.android.compose.instamart.giftcard.orders.viewmodel;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33464a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PaginationState f33465c;

    public a(String str, ArrayList arrayList, PaginationState paginationState) {
        paginationState.getClass();
        this.f33464a = str;
        this.b = arrayList;
        this.f33465c = paginationState;
    }

    public static a a(a aVar, PaginationState paginationState) {
        String str = aVar.f33464a;
        ArrayList arrayList = aVar.b;
        paginationState.getClass();
        return new a(str, arrayList, paginationState);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f33464a.equals(aVar.f33464a) && this.b.equals(aVar.b) && this.f33465c == aVar.f33465c;
    }

    public final int hashCode() {
        return this.f33465c.hashCode() + androidx.activity.a.c(this.b, this.f33464a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "Content(headerTitle=" + this.f33464a + ", cards=" + this.b + ", pagination=" + this.f33465c + ")";
    }
}
