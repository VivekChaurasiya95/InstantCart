package in.swiggy.android.tejas.commons.oldapi.models.menu;

import androidx.camera.camera2.internal.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final List<e> badges;

    @NotNull
    private final BadgePosition position;
    private final in.swiggy.android.tejas.commons.model.a separatorConfig;
    private final c style;

    public d(BadgePosition badgePosition, ArrayList arrayList, c cVar, in.swiggy.android.tejas.commons.model.a aVar) {
        this.position = badgePosition;
        this.badges = arrayList;
        this.style = cVar;
        this.separatorConfig = aVar;
    }

    public final List a() {
        return this.badges;
    }

    public final BadgePosition b() {
        return this.position;
    }

    public final in.swiggy.android.tejas.commons.model.a c() {
        return this.separatorConfig;
    }

    public final c d() {
        return this.style;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.position == dVar.position && Intrinsics.e(this.badges, dVar.badges) && Intrinsics.e(this.style, dVar.style) && Intrinsics.e(this.separatorConfig, dVar.separatorConfig);
    }

    public final int hashCode() {
        int iD = l.d(this.position.hashCode() * 31, 31, this.badges);
        c cVar = this.style;
        int iHashCode = (iD + (cVar == null ? 0 : cVar.hashCode())) * 31;
        in.swiggy.android.tejas.commons.model.a aVar = this.separatorConfig;
        return iHashCode + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        return "PositionedWidgetBadges(position=" + this.position + ", badges=" + this.badges + ", style=" + this.style + ", separatorConfig=" + this.separatorConfig + ")";
    }
}
