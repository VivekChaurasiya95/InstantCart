package in.swiggy.dls.do_component_kit.digitalmenuActionWidget.datamodel;

import in.swiggy.android.dash.tracking.cards.viewmodels.l;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f82686a;
    public final l b;

    public a(DoTextInfoV2 doTextInfoV2, l lVar) {
        this.f82686a = doTextInfoV2;
        this.b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f82686a.equals(aVar.f82686a) && this.b == aVar.b;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f82686a.hashCode() * 31);
    }

    public final String toString() {
        return "DigitalMenuSwitchNextCategoryEntity(categoryName=" + this.f82686a + ", onClick=" + this.b + ")";
    }
}
