package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57413a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PopupInfo f57414c;

    public w3(PopupInfo popupInfo, String str, String str2) {
        str.getClass();
        popupInfo.getClass();
        this.f57413a = str;
        this.b = str2;
        this.f57414c = popupInfo;
    }

    public final PopupInfo a() {
        return this.f57414c;
    }

    public final String b() {
        return this.f57413a;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) obj;
        return Intrinsics.e(this.f57413a, w3Var.f57413a) && this.b.equals(w3Var.b) && Intrinsics.e(this.f57414c, w3Var.f57414c);
    }

    public final int hashCode() {
        return this.f57414c.hashCode() + defpackage.w.b(this.f57413a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ShowOfferInfoPopup(screenName=", this.f57413a, ", uniqueId=", this.b, ", popupInfo=");
        sbW.append(this.f57414c);
        sbW.append(")");
        return sbW.toString();
    }
}
