package in.swiggy.android.accounts.components.data.activeOrder;

import defpackage.w;
import in.swiggy.android.accounts.dataModel.d;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29276a;

    public b(String str) {
        this.f29276a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f29276a.equals(((b) obj).f29276a);
    }

    public final int hashCode() {
        return this.f29276a.hashCode();
    }

    public final String toString() {
        return w.D("ActiveOrdersHeadingUIState(title=", this.f29276a, ")");
    }
}
