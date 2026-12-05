package in.swiggy.android.accounts.components.data.header;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f29311a;

    public d(ArrayList arrayList) {
        this.f29311a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f29311a.equals(((d) obj).f29311a);
    }

    public final int hashCode() {
        return this.f29311a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("HorizontalRowState(accountHeaderState=", ")", this.f29311a);
    }
}
