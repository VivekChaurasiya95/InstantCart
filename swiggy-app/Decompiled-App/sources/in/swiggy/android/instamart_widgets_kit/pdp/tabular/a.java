package in.swiggy.android.instamart_widgets_kit.pdp.tabular;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55047a;
    public final String b;

    public a(String str, String str2) {
        this.f55047a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f55047a.equals(aVar.f55047a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f55047a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("TableRowData(label=", this.f55047a, ", value=", this.b, ")");
    }
}
