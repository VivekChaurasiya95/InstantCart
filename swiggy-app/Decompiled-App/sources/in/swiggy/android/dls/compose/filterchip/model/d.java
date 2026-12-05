package in.swiggy.android.dls.compose.filterchip.model;

import defpackage.w;
import in.swiggy.android.dls.filterchip.inline.UIType;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.c f44273a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UIType f44275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f44276e;

    public /* synthetic */ d(in.swiggy.android.commons.utils.c cVar, String str, UIType uIType, Function1 function1, int i2) {
        this(cVar, (i2 & 2) != 0 ? null : str, true, (i2 & 8) != 0 ? UIType.DEFAULT : uIType, function1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f44273a, dVar.f44273a) && Intrinsics.e(this.b, dVar.b) && this.f44274c == dVar.f44274c && this.f44275d == dVar.f44275d && Intrinsics.e(this.f44276e, dVar.f44276e);
    }

    public final int hashCode() {
        int iHashCode = this.f44273a.hashCode() * 31;
        String str = this.b;
        return this.f44276e.hashCode() + ((this.f44275d.hashCode() + w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f44274c)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InlineChipDataModel(type=");
        sb.append(this.f44273a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", showCrossInSelectedState=");
        sb.append(this.f44274c);
        sb.append(", uiType=");
        sb.append(this.f44275d);
        sb.append(", onSelectionChanged=");
        return androidx.activity.a.q(sb, this.f44276e, ")");
    }

    public d(in.swiggy.android.commons.utils.c cVar, String str, boolean z, UIType uIType, Function1 function1) {
        uIType.getClass();
        function1.getClass();
        this.f44273a = cVar;
        this.b = str;
        this.f44274c = z;
        this.f44275d = uIType;
        this.f44276e = function1;
    }
}
