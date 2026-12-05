package in.swiggy.android.perfkit.jankstats.internal;

import defpackage.w;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61885a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Boolean f61889f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f61890g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f61891h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f61892i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f61893j;

    public h(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, Map map, String str8) {
        str4.getClass();
        map.getClass();
        this.f61885a = str;
        this.b = str2;
        this.f61886c = str3;
        this.f61887d = str4;
        this.f61888e = str5;
        this.f61889f = bool;
        this.f61890g = str6;
        this.f61891h = str7;
        this.f61892i = map;
        this.f61893j = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f61885a.equals(hVar.f61885a) && this.b.equals(hVar.b) && this.f61886c.equals(hVar.f61886c) && Intrinsics.e(this.f61887d, hVar.f61887d) && this.f61888e.equals(hVar.f61888e) && Intrinsics.e(this.f61889f, hVar.f61889f) && Intrinsics.e(this.f61890g, hVar.f61890g) && Intrinsics.e(this.f61891h, hVar.f61891h) && Intrinsics.e(this.f61892i, hVar.f61892i) && this.f61893j.equals(hVar.f61893j);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(w.b(this.f61885a.hashCode() * 31, 31, this.b), 31, this.f61886c), 31, this.f61887d), 31, this.f61888e);
        Boolean bool = this.f61889f;
        int iHashCode = (iB + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f61890g;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61891h;
        return this.f61893j.hashCode() + androidx.activity.a.d(this.f61892i, (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ScreenVisitContext(screenName=", this.f61885a, ", screenOwner=", this.b, ", hostActivityName=");
        androidx.compose.ui.unit.a.z(sbW, this.f61886c, ", screenKeySource=", this.f61887d, ", surfaceType=");
        com.appsflyer.internal.k.B(sbW, this.f61888e, ", composeShowChrome=", this.f61889f, ", screenInstanceKey=");
        androidx.compose.ui.unit.a.z(sbW, this.f61890g, ", reproDeeplink=", this.f61891h, ", additionalAttributes=");
        sbW.append(this.f61892i);
        sbW.append(", monitorDeepLink=");
        sbW.append(this.f61893j);
        sbW.append(")");
        return sbW.toString();
    }
}
