package in.swiggy.dls.componentkit.orderitemscallout;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f81424a;
    public final in.swiggy.android.dls.span.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f81425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81426d;

    public a(in.swiggy.android.dls.span.e eVar, in.swiggy.android.dls.span.e eVar2, ArrayList arrayList, boolean z) {
        this.f81424a = eVar;
        this.b = eVar2;
        this.f81425c = arrayList;
        this.f81426d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f81424a, aVar.f81424a) && Intrinsics.e(this.b, aVar.b) && this.f81425c.equals(aVar.f81425c) && this.f81426d == aVar.f81426d;
    }

    public final int hashCode() {
        in.swiggy.android.dls.span.e eVar = this.f81424a;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        in.swiggy.android.dls.span.e eVar2 = this.b;
        return Boolean.hashCode(this.f81426d) + androidx.activity.a.c(this.f81425c, (iHashCode + (eVar2 != null ? eVar2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        return "CalloutItemGroupData(title=" + this.f81424a + ", subtitle=" + this.b + ", items=" + this.f81425c + ", showDivider=" + this.f81426d + ")";
    }
}
