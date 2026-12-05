package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f72860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72862f;

    public d(String str, f fVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        this.f72859c = str;
        this.f72860d = fVar;
        this.f72861e = aVar;
        this.f72862f = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f72859c, dVar.f72859c) && Intrinsics.e(this.f72860d, dVar.f72860d) && Intrinsics.e(this.f72861e, dVar.f72861e) && Intrinsics.e(this.f72862f, dVar.f72862f);
    }

    public final int hashCode() {
        return this.f72862f.hashCode() + com.swiggy.gandalf.widgets.v2.h.c(this.f72861e, (this.f72860d.hashCode() + (this.f72859c.hashCode() * 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f72862f;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f72859c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f72861e;
    }

    public final String toString() {
        return "GridRestaurantCollectionItemUiItem(id=" + this.f72859c + ", restuarantCollectionComposeModel=" + this.f72860d + ", widthDimension=" + this.f72861e + ", heightDimension=" + this.f72862f + ")";
    }
}
