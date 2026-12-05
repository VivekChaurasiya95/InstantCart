package in.swiggy.android.tejas.feature.menu.filter.model;

import androidx.appcompat.widget.a1;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
import in.swiggy.android.tejas.feature.menu.vegfilter.model.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final List<f> attributes;
    private final Badges badges;

    @NotNull
    private final List<in.swiggy.android.tejas.feature.menu.vegfilter.model.c> filters;

    public c(List list, Badges badges, List list2) {
        list.getClass();
        list2.getClass();
        this.filters = list;
        this.badges = badges;
        this.attributes = list2;
    }

    public static c a(c cVar, ArrayList arrayList) {
        Badges badges = cVar.badges;
        List<f> list = cVar.attributes;
        cVar.getClass();
        list.getClass();
        return new c(arrayList, badges, list);
    }

    public final List b() {
        return this.filters;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.filters, cVar.filters) && Intrinsics.e(this.badges, cVar.badges) && Intrinsics.e(this.attributes, cVar.attributes);
    }

    public final int hashCode() {
        int iHashCode = this.filters.hashCode() * 31;
        Badges badges = this.badges;
        return this.attributes.hashCode() + ((iHashCode + (badges == null ? 0 : badges.hashCode())) * 31);
    }

    public final String toString() {
        List<in.swiggy.android.tejas.feature.menu.vegfilter.model.c> list = this.filters;
        Badges badges = this.badges;
        List<f> list2 = this.attributes;
        StringBuilder sb = new StringBuilder("MenuFilterV2(filters=");
        sb.append(list);
        sb.append(", badges=");
        sb.append(badges);
        sb.append(", attributes=");
        return a1.m(sb, list2, ")");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c() {
        EmptyList emptyList = EmptyList.f87280a;
        this(emptyList, null, emptyList);
    }
}
