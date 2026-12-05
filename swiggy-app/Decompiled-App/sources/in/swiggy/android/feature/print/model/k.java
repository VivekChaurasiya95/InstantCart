package in.swiggy.android.feature.print.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f49742a;
    public final ArrayList b;

    public k(ArrayList arrayList, ArrayList arrayList2) {
        this.f49742a = arrayList;
        this.b = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f49742a.equals(kVar.f49742a) && this.b.equals(kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f49742a.hashCode() * 31);
    }

    public final String toString() {
        return "PrintPreviewData(configurationControllers=" + this.f49742a + ", docPreview=" + this.b + ")";
    }
}
