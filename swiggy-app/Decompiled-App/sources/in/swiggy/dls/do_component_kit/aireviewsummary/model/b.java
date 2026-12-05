package in.swiggy.dls.do_component_kit.aireviewsummary.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82339a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.ui.bottomsheet.b f82341d;

    public b(String str, String str2, String str3, in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar) {
        this.f82339a = str;
        this.b = str2;
        this.f82340c = str3;
        this.f82341d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            return Intrinsics.e(this.f82339a, bVar.f82339a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f82340c, bVar.f82340c) && this.f82341d == bVar.f82341d;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f82339a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82340c;
        return this.f82341d.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CTADataModel(text=", this.f82339a, ", link=", this.b, ", type=");
        sbW.append(this.f82340c);
        sbW.append(", onClick=");
        sbW.append(this.f82341d);
        sbW.append(")");
        return sbW.toString();
    }
}
