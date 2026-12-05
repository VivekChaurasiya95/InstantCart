package in.swiggy.dls.componentkit.menuitem.rating;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81130a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f81132d;

    public a(String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        this.f81130a = str;
        this.b = arrayList;
        this.f81131c = str2;
        this.f81132d = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f81130a, aVar.f81130a) && this.b.equals(aVar.b) && Intrinsics.e(this.f81131c, aVar.f81131c) && this.f81132d.equals(aVar.f81132d);
    }

    public final int hashCode() {
        String str = this.f81130a;
        int iC = androidx.activity.a.c(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.f81131c;
        return this.f81132d.hashCode() + ((iC + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "BrandLabelPresentationConfig(textColor=" + this.f81130a + ", strokeGradient=" + this.b + ", brandLabelText=" + this.f81131c + ", bgGradient=" + this.f81132d + ")";
    }
}
