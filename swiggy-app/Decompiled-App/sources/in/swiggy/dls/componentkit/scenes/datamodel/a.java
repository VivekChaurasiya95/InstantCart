package in.swiggy.dls.componentkit.scenes.datamodel;

import defpackage.w;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.l;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f81947a;
    public final CornerRadius b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f81949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f81950e;

    public a(l lVar, CornerRadius cornerRadius, String str, i iVar, g gVar) {
        this.f81947a = lVar;
        this.b = cornerRadius;
        this.f81948c = str;
        this.f81949d = iVar;
        this.f81950e = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81947a.equals(aVar.f81947a) && this.b.equals(aVar.b) && this.f81948c.equals(aVar.f81948c) && this.f81949d.equals(aVar.f81949d) && this.f81950e.equals(aVar.f81950e);
    }

    public final int hashCode() {
        return this.f81950e.hashCode() + ((this.f81949d.hashCode() + w.b((this.b.hashCode() + (this.f81947a.hashCode() * 31)) * 31, 31, this.f81948c)) * 31);
    }

    public final String toString() {
        return "ContainerStyle(containerPadding=" + this.f81947a + ", cornerRadius=" + this.b + ", containerColor=" + this.f81948c + ", containerSeparatorConfig=" + this.f81949d + ", containerBgGradient=" + this.f81950e + ")";
    }
}
