package in.swiggy.dls.im.componentkit.croutons.cart;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f83545a;
    public final String b;

    public h(String str, ArrayList arrayList) {
        this.f83545a = arrayList;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f83545a.equals(hVar.f83545a) && this.b.equals(hVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f83545a.hashCode() * 31);
    }

    public final String toString() {
        return "ImCartStackedViewData(images=" + this.f83545a + ", quantityText=" + this.b + ")";
    }
}
