package in.swiggy.android.accounts.components.data.pastOrdersServiceLines;

import com.appsflyer.internal.k;
import in.swiggy.android.accounts.dataModel.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f29425a;

    public b(ArrayList arrayList) {
        this.f29425a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f29425a.equals(((b) obj).f29425a);
    }

    public final int hashCode() {
        return this.f29425a.hashCode();
    }

    public final String toString() {
        return k.i("PastOrdersServiceLinesUIState(orderServiceLineItems=", ")", this.f29425a);
    }
}
