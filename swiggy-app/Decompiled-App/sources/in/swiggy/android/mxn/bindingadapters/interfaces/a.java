package in.swiggy.android.mxn.bindingadapters.interfaces;

import defpackage.w;
import in.swiggy.android.commonsui.rv.i;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58327a;

    public a(String str) {
        this.f58327a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f58327a.equals(((a) obj).f58327a);
    }

    public final int hashCode() {
        return this.f58327a.hashCode();
    }

    public final String toString() {
        return w.D("ClusterWidgetAdapterData(identifier=", this.f58327a, ")");
    }
}
