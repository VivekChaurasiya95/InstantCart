package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f59243a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f59244c;

    public e(d dVar, d dVar2, Rect rect) {
        this.f59243a = dVar;
        this.b = dVar2;
        this.f59244c = rect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f59243a.equals(eVar.f59243a) && this.b.equals(eVar.b) && this.f59244c.equals(eVar.f59244c);
    }

    public final int hashCode() {
        return this.f59244c.hashCode() + ((this.b.hashCode() + (this.f59243a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DineoutSelectionIndicatorStyle(selectedBar=" + this.f59243a + ", trackBar=" + this.b + ", paddingPx=" + this.f59244c + ")";
    }
}
