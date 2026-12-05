package in.swiggy.dls.im.componentkit.items;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84160a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ItemBadgeType f84162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f84163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f84164f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f84165g;

    public u(String str, TextColor textColor, String str2, ItemBadgeType itemBadgeType, in.swiggy.android.dls.imageloading.e eVar, float f2, float f3) {
        str.getClass();
        str2.getClass();
        itemBadgeType.getClass();
        this.f84160a = str;
        this.b = textColor;
        this.f84161c = str2;
        this.f84162d = itemBadgeType;
        this.f84163e = eVar;
        this.f84164f = f2;
        this.f84165g = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f84160a, uVar.f84160a) && this.b == uVar.b && Intrinsics.e(this.f84161c, uVar.f84161c) && this.f84162d == uVar.f84162d && Intrinsics.e(this.f84163e, uVar.f84163e) && Float.compare(this.f84164f, uVar.f84164f) == 0 && Float.compare(this.f84165g, uVar.f84165g) == 0;
    }

    public final int hashCode() {
        int iHashCode = this.f84160a.hashCode() * 31;
        TextColor textColor = this.b;
        int iHashCode2 = (this.f84162d.hashCode() + defpackage.w.b((iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31, 31, this.f84161c)) * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.f84163e;
        return Float.hashCode(this.f84165g) + androidx.appcompat.widget.a1.c(this.f84164f, (iHashCode2 + (eVar != null ? eVar.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("ItemBadge(text=", this.f84160a, ", textColor=", this.b, ", backgroundColor=");
        sbS.append(this.f84161c);
        sbS.append(", badgeType=");
        sbS.append(this.f84162d);
        sbS.append(", imageData=");
        sbS.append(this.f84163e);
        sbS.append(", iconWidth=");
        sbS.append(this.f84164f);
        sbS.append(", iconHeight=");
        return androidx.activity.a.h(this.f84165g, ")", sbS);
    }
}
