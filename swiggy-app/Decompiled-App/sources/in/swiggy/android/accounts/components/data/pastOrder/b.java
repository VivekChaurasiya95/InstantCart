package in.swiggy.android.accounts.components.data.pastOrder;

import defpackage.w;
import in.swiggy.android.accounts.dataModel.d;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29422a;

    public b(String str) {
        this.f29422a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f29422a.equals(((b) obj).f29422a);
    }

    public final int hashCode() {
        return this.f29422a.hashCode();
    }

    public final String toString() {
        return w.D("PastOrdersHeadingUIState(title=", this.f29422a, ")");
    }
}
