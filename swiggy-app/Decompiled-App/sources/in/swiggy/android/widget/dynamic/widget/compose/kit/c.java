package in.swiggy.android.widget.dynamic.widget.compose.kit;

import defpackage.w;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f71241a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f71242c;

    public c(ArrayList arrayList, b bVar, boolean z) {
        this.f71241a = arrayList;
        this.b = bVar;
        this.f71242c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f71241a.equals(cVar.f71241a) && Intrinsics.e(this.b, cVar.b) && this.f71242c == cVar.f71242c;
    }

    public final int hashCode() {
        int iHashCode = this.f71241a.hashCode() * 31;
        b bVar = this.b;
        return Boolean.hashCode(this.f71242c) + ((iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DwBadgeSlotUi(badges=");
        sb.append(this.f71241a);
        sb.append(", separator=");
        sb.append(this.b);
        sb.append(", isWrapEnabled=");
        return w.q(sb, this.f71242c, ")");
    }
}
