package in.swiggy.dls.im.componentkit.items.tooltip;

import in.swiggy.dls.common_component_kit.model.CornerRadius;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CKToolTipType f84155a;
    public final CornerRadius b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f84156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f84157d;

    public e(CKToolTipType cKToolTipType, CornerRadius cornerRadius, Function0 function0, Function0 function1) {
        cKToolTipType.getClass();
        this.f84155a = cKToolTipType;
        this.b = cornerRadius;
        this.f84156c = function0;
        this.f84157d = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f84155a == eVar.f84155a && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f84156c, eVar.f84156c) && Intrinsics.e(this.f84157d, eVar.f84157d);
    }

    public final int hashCode() {
        int iHashCode = this.f84155a.hashCode() * 31;
        CornerRadius cornerRadius = this.b;
        int iHashCode2 = (iHashCode + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        Function0 function0 = this.f84156c;
        return this.f84157d.hashCode() + ((iHashCode2 + (function0 != null ? function0.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TooltipDataModel(tooltipType=" + this.f84155a + ", cornerRadius=" + this.b + ", horizontalBounds=" + this.f84156c + ", anchorView=" + this.f84157d + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(CKToolTipType cKToolTipType, Function0 function0) {
        this(cKToolTipType, null, null, function0);
        cKToolTipType.getClass();
    }
}
