package in.swiggy.dls.im.componentkit.stackedWidget;

import in.swiggy.android.mxn.feature.stackedwidget.tabs.o;
import in.swiggy.android.mxn.feature.stackedwidget.tabs.u;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f84328a;
    public final o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f84329c;

    public m(ArrayList arrayList, o oVar, o oVar2) {
        this.f84328a = arrayList;
        this.b = oVar;
        this.f84329c = oVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            return this.f84328a.equals(mVar.f84328a) && this.b == mVar.b && this.f84329c == mVar.f84329c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f84329c.hashCode() + ((this.b.hashCode() + ((u.f59309a.hashCode() + (this.f84328a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ThemedImageWithTextBelowTabStripModel(tabs=" + this.f84328a + ", colorResolver=" + u.f59309a + ", onTabSelected=" + this.b + ", onTabImpression=" + this.f84329c + ")";
    }
}
