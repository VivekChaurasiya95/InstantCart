package in.swiggy.dls.componentkit.reminderWidgetV2.datamodels;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81718a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.c f81719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f81721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f81722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f81723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.c f81724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f81725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f81726j;

    public a(String str, String str2, in.swiggy.dls.common_component_kit.model.c cVar, String str3, b bVar, String str4, Boolean bool, in.swiggy.dls.common_component_kit.model.c cVar2, Boolean bool2, int i2) {
        this.f81718a = str;
        this.b = str2;
        this.f81719c = cVar;
        this.f81720d = str3;
        this.f81721e = bVar;
        this.f81722f = str4;
        this.f81723g = bool;
        this.f81724h = cVar2;
        this.f81725i = bool2;
        this.f81726j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f81718a, aVar.f81718a) && Intrinsics.e(this.b, aVar.b) && this.f81719c.equals(aVar.f81719c) && Intrinsics.e(this.f81720d, aVar.f81720d) && this.f81721e.equals(aVar.f81721e) && Intrinsics.e(this.f81722f, aVar.f81722f) && Intrinsics.e(this.f81723g, aVar.f81723g) && this.f81724h.equals(aVar.f81724h) && Intrinsics.e(this.f81725i, aVar.f81725i) && this.f81726j == aVar.f81726j;
    }

    public final int hashCode() {
        String str = this.f81718a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.f81719c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.f81720d;
        int iHashCode3 = (this.f81721e.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.f81722f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f81723g;
        int iHashCode5 = (this.f81724h.hashCode() + ((iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31)) * 31;
        Boolean bool2 = this.f81725i;
        return Integer.hashCode(this.f81726j) + ((iHashCode5 + (bool2 != null ? bool2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("HeaderInfo(title=", this.f81718a, ", subtitle=", this.b, ", action=");
        sbW.append(this.f81719c);
        sbW.append(", imageId=");
        sbW.append(this.f81720d);
        sbW.append(", headerStyling=");
        sbW.append(this.f81721e);
        sbW.append(", leadingText=");
        sbW.append(this.f81722f);
        sbW.append(", visibility=");
        sbW.append(this.f81723g);
        sbW.append(", secondaryAction=");
        sbW.append(this.f81724h);
        sbW.append(", chevronHidden=");
        sbW.append(this.f81725i);
        sbW.append(", chevronTintColor=");
        sbW.append(this.f81726j);
        sbW.append(")");
        return sbW.toString();
    }
}
