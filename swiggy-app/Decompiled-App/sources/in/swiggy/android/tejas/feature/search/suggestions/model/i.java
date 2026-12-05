package in.swiggy.android.tejas.feature.search.suggestions.model;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i {
    private final boolean availability;
    private final String deliveryTime;

    @NotNull
    private final IconType iconType;
    private final boolean serviceability;

    public i(boolean z, boolean z2, String str, IconType iconType) {
        iconType.getClass();
        this.serviceability = z;
        this.availability = z2;
        this.deliveryTime = str;
        this.iconType = iconType;
    }

    public final boolean a() {
        return this.availability;
    }

    public final String b() {
        return this.deliveryTime;
    }

    public final IconType c() {
        return this.iconType;
    }

    public final boolean d() {
        return this.serviceability;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.serviceability == iVar.serviceability && this.availability == iVar.availability && Intrinsics.e(this.deliveryTime, iVar.deliveryTime) && this.iconType == iVar.iconType;
    }

    public final int hashCode() {
        int iC = w.c(Boolean.hashCode(this.serviceability) * 31, 31, this.availability);
        String str = this.deliveryTime;
        return this.iconType.hashCode() + ((iC + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        boolean z = this.serviceability;
        boolean z2 = this.availability;
        String str = this.deliveryTime;
        IconType iconType = this.iconType;
        StringBuilder sbQ = x0.q("SuggestionsOrderability(serviceability=", ", availability=", ", deliveryTime=", z, z2);
        sbQ.append(str);
        sbQ.append(", iconType=");
        sbQ.append(iconType);
        sbQ.append(")");
        return sbQ.toString();
    }

    public i() {
        this(false, false, null, IconType.ICON_TYPE_EMPTY);
    }
}
