package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;

/* JADX INFO: loaded from: classes5.dex */
public final class qe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItemV2Entity f35486a;

    public qe(MenuItemV2Entity menuItemV2Entity) {
        this.f35486a = menuItemV2Entity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qe) && this.f35486a == ((qe) obj).f35486a;
    }

    public final int hashCode() {
        return this.f35486a.hashCode();
    }

    public final String toString() {
        return "OpenDish(entity=" + this.f35486a + ")";
    }
}
