package in.swiggy.dls.do_component_kit.bottomNavigationWidget.model;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.g f82420a;
    public final in.swiggy.dls.common_component_kit.model.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f82421c;

    public h(in.swiggy.dls.common_component_kit.model.g gVar, in.swiggy.dls.common_component_kit.model.g gVar2, boolean z) {
        this.f82420a = gVar;
        this.b = gVar2;
        this.f82421c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f82420a.equals(hVar.f82420a) && this.b.equals(hVar.b) && this.f82421c == hVar.f82421c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f82421c) + ((this.b.hashCode() + (this.f82420a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FavouriteItemStyle(width=");
        sb.append(this.f82420a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", adaptive=");
        return w.q(sb, this.f82421c, ")");
    }
}
