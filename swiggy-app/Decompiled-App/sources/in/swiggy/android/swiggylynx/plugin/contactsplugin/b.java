package in.swiggy.android.swiggylynx.plugin.contactsplugin;

import defpackage.w;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SwiggyLynxWebView f65136a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f65137c = false;

    public b(SwiggyLynxWebView swiggyLynxWebView, List list) {
        this.f65136a = swiggyLynxWebView;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f65136a == bVar.f65136a && Intrinsics.e(this.b, bVar.b) && this.f65137c == bVar.f65137c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f65136a.hashCode() * 31;
        List list = this.b;
        return Boolean.hashCode(this.f65137c) + ((iHashCode + (list == null ? 0 : list.hashCode())) * 31);
    }

    public final String toString() {
        boolean z = this.f65137c;
        StringBuilder sb = new StringBuilder("Pending(responseHandler=");
        sb.append(this.f65136a);
        sb.append(", preSelectedContacts=");
        sb.append(this.b);
        sb.append(", pickerLaunched=");
        return w.q(sb, z, ")");
    }
}
