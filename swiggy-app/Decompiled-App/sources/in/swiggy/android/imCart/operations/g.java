package in.swiggy.android.imCart.operations;

import com.appsflyer.internal.k;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f52430a;

    public g(ArrayList arrayList) {
        this.f52430a = arrayList;
    }

    public final List a() {
        return this.f52430a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f52430a.equals(((g) obj).f52430a);
    }

    public final int hashCode() {
        return this.f52430a.hashCode() - 1926654189;
    }

    public final String toString() {
        return k.i("UpdateCategoryItems(itemType=PRINT, updatedItems=", ")", this.f52430a);
    }
}
