package in.swiggy.android.widget.clustercard.itemwidget;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.im.componentkit.items.selectButton.c f69358a;
    public final Function1 b;

    public d(in.swiggy.dls.im.componentkit.items.selectButton.c cVar, Function1 function1) {
        this.f69358a = cVar;
        this.b = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f69358a.equals(dVar.f69358a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f69358a.hashCode() * 31);
    }

    public final String toString() {
        return "SelectButton(dataModel=" + this.f69358a + ", onToolTipTargetsLocked=" + this.b + ")";
    }
}
