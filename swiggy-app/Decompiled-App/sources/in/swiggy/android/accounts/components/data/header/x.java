package in.swiggy.android.accounts.components.data.header;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f29409a;

    public x(ArrayList arrayList) {
        this.f29409a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && this.f29409a.equals(((x) obj).f29409a);
    }

    public final int hashCode() {
        return this.f29409a.hashCode();
    }

    public final String toString() {
        return com.appsflyer.internal.k.i("VerticalRowState(accountHeaderState=", ")", this.f29409a);
    }
}
