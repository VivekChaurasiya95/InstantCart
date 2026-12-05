package in.swiggy.dls.componentkit.rdpmasthead.datamodels;

import defpackage.w;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81625a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.jvm.functions.c f81628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function2 f81629f;

    public c(in.swiggy.android.dls.imageloading.e eVar, String str, String str2, String str3, in.swiggy.android.dogallery.ui.gallery.tab.a aVar, in.swiggy.android.mvvm.viewmodels.address.e eVar2) {
        this.f81625a = eVar;
        this.b = str;
        this.f81626c = str2;
        this.f81627d = str3;
        this.f81628e = aVar;
        this.f81629f = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f81625a.equals(cVar.f81625a) && this.b.equals(cVar.b) && Intrinsics.e(this.f81626c, cVar.f81626c) && Intrinsics.e(this.f81627d, cVar.f81627d) && Intrinsics.e(this.f81628e, cVar.f81628e) && Intrinsics.e(this.f81629f, cVar.f81629f);
    }

    public final int hashCode() {
        int iB = w.b(this.f81625a.hashCode() * 31, 31, this.b);
        String str = this.f81626c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f81627d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        kotlin.jvm.functions.c cVar = this.f81628e;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Function2 function2 = this.f81629f;
        return iHashCode3 + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EntityMastheadImage(imageData=");
        sb.append(this.f81625a);
        sb.append(", imageId=");
        sb.append(this.b);
        sb.append(", name=");
        androidx.compose.ui.unit.a.z(sb, this.f81626c, ", tag=", this.f81627d, ", onImpressionEvent=");
        sb.append(this.f81628e);
        sb.append(", onSwipeEvent=");
        sb.append(this.f81629f);
        sb.append(")");
        return sb.toString();
    }
}
