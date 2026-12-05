package in.swiggy.android.track.v4.repository.local.crosssell;

import com.swiggy.gandalf.widgets.v2.CardList;
import in.swiggy.android.tejas.im.configs.i;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardList f66994a;
    public final i b;

    public b(CardList cardList, i iVar) {
        this.f66994a = cardList;
        this.b = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return this.f66994a.equals(bVar.f66994a) && this.b == bVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f66994a.hashCode() * 31);
    }

    public final String toString() {
        return "InstamartCrossSellEntity(card=" + this.f66994a + ", pageConfig=" + this.b + ")";
    }
}
