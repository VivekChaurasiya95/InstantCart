package in.swiggy.android.mndutils.navigation;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f57409a;
    public final String b;

    public w(String str, ArrayList arrayList) {
        this.f57409a = arrayList;
        this.b = str;
    }

    public final List a() {
        return this.f57409a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f57409a.equals(wVar.f57409a) && this.b.equals(wVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57409a.hashCode() * 31);
    }

    public final String toString() {
        return "FetchMastheadAssets(data=" + this.f57409a + ", widgetId=" + this.b + ")";
    }
}
