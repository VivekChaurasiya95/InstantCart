package in.swiggy.android.dls.compose.filterchip.dropdown;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.marker.c f44228a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f44229c;

    public h(in.swiggy.android.widget.instamart.item.kit.marker.c cVar, c cVar2, i iVar) {
        this.f44228a = cVar;
        this.b = cVar2;
        this.f44229c = iVar;
    }

    public static h a(h hVar, in.swiggy.android.widget.instamart.item.kit.marker.c cVar, c cVar2, int i2) {
        if ((i2 & 1) != 0) {
            cVar = hVar.f44228a;
        }
        if ((i2 & 2) != 0) {
            cVar2 = hVar.b;
        }
        i iVar = hVar.f44229c;
        hVar.getClass();
        cVar2.getClass();
        return new h(cVar, cVar2, iVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f44228a.equals(hVar.f44228a) && this.b.equals(hVar.b) && this.f44229c.equals(hVar.f44229c);
    }

    public final int hashCode() {
        return this.f44229c.hashCode() + ((this.b.hashCode() + (this.f44228a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DropdownChipDataModel(state=" + this.f44228a + ", chip=" + this.b + ", delegate=" + this.f44229c + ")";
    }
}
