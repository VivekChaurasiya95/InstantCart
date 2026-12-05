package in.swiggy.android.discovery.reorder;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.localsearch.searchable.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f42327a;
    public final in.swiggy.android.tejas.feature.discovery.c b;

    public b(MenuItem menuItem, in.swiggy.android.tejas.feature.discovery.c cVar) {
        menuItem.getClass();
        this.f42327a = menuItem;
        this.b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f42327a, bVar.f42327a) && this.b.equals(bVar.b);
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final String getItemId() {
        return this.f42327a.mId;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final List getNestedProperties() {
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final List getProperties() {
        List properties = this.f42327a.getProperties();
        properties.getClass();
        return properties;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final float getWeight() {
        this.f42327a.getClass();
        return 1.0f;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f42327a.hashCode() * 31);
    }

    public final String toString() {
        return "MenuItemWithItemCollectionEntity(menuItem=" + this.f42327a + ", itemCollectionEntity=" + this.b + ")";
    }
}
