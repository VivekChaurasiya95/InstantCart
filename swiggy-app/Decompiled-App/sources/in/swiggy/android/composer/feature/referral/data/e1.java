package in.swiggy.android.composer.feature.referral.data;

import androidx.compose.runtime.h1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38199a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x0 f38200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f38201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f38203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f38204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f38205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f38206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f38207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h1 f38208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f38209l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f38210m;
    public final Function1 n;
    public final Function1 o;
    public final Function1 p;
    public final Function1 q;
    public final Function2 r;
    public final Function0 s;

    public e1(String str, String str2, x0 x0Var, String str3, String str4, String str5, String str6, int i2, String str7, a aVar, h1 h1Var, ArrayList arrayList, List list, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function2 function5, Function0 function0) {
        h1Var.getClass();
        this.f38199a = str;
        this.b = str2;
        this.f38200c = x0Var;
        this.f38201d = str3;
        this.f38202e = str4;
        this.f38203f = str5;
        this.f38204g = str6;
        this.f38205h = i2;
        this.f38206i = str7;
        this.f38207j = aVar;
        this.f38208k = h1Var;
        this.f38209l = arrayList;
        this.f38210m = list;
        this.n = function1;
        this.o = function2;
        this.p = function3;
        this.q = function4;
        this.r = function5;
        this.s = function0;
    }

    public final boolean a(int i2, int i3, boolean z) {
        int i4;
        return !z && i3 > (i4 = this.f38205h) && i2 == i4 - 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return Intrinsics.e(this.f38199a, e1Var.f38199a) && Intrinsics.e(this.b, e1Var.b) && this.f38200c.equals(e1Var.f38200c) && Intrinsics.e(this.f38201d, e1Var.f38201d) && Intrinsics.e(this.f38202e, e1Var.f38202e) && Intrinsics.e(this.f38203f, e1Var.f38203f) && Intrinsics.e(this.f38204g, e1Var.f38204g) && this.f38205h == e1Var.f38205h && Intrinsics.e(this.f38206i, e1Var.f38206i) && Intrinsics.e(this.f38207j, e1Var.f38207j) && Intrinsics.e(this.f38208k, e1Var.f38208k) && Intrinsics.e(this.f38209l, e1Var.f38209l) && Intrinsics.e(this.f38210m, e1Var.f38210m) && this.n.equals(e1Var.n) && this.o.equals(e1Var.o) && this.p.equals(e1Var.p) && this.q.equals(e1Var.q) && this.r.equals(e1Var.r) && this.s.equals(e1Var.s);
    }

    public final int hashCode() {
        String str = this.f38199a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.f38200c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.f38201d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f38202e;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f38203f;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f38204g;
        int iB = androidx.camera.camera2.internal.l.b(this.f38205h, (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31, 31);
        String str7 = this.f38206i;
        int iHashCode6 = (iB + (str7 == null ? 0 : str7.hashCode())) * 31;
        a aVar = this.f38207j;
        int iHashCode7 = (this.f38208k.hashCode() + ((iHashCode6 + (aVar == null ? 0 : aVar.hashCode())) * 31)) * 31;
        List list = this.f38209l;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f38210m;
        return this.s.hashCode() + ((this.r.hashCode() + androidx.activity.a.b(androidx.activity.a.b(androidx.activity.a.b(androidx.activity.a.b((iHashCode8 + (list2 != null ? list2.hashCode() : 0)) * 31, 31, this.n), 31, this.o), 31, this.p), 31, this.q)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("TabModel(type=", this.f38199a, ", title=", this.b, ", search=");
        sbW.append(this.f38200c);
        sbW.append(", cta=");
        sbW.append(this.f38201d);
        sbW.append(", clickedCta=");
        androidx.compose.ui.unit.a.z(sbW, this.f38202e, ", link=", this.f38203f, ", expandData=");
        androidx.compose.ui.unit.a.y(sbW, this.f38204g, ", pageSize=", this.f38205h, ", subtitle=");
        sbW.append(this.f38206i);
        sbW.append(", contactRequestBanner=");
        sbW.append(this.f38207j);
        sbW.append(", contactTabApiState=");
        sbW.append(this.f38208k);
        sbW.append(", contactList=");
        sbW.append(this.f38209l);
        sbW.append(", referralList=");
        sbW.append(this.f38210m);
        sbW.append(", logImpressionInviteFriendsTab=");
        sbW.append(this.n);
        sbW.append(", logClickInviteFriendsTab=");
        sbW.append(this.o);
        sbW.append(", logImpressionRemainderFriendsTab=");
        sbW.append(this.p);
        sbW.append(", logClickRemainderFriendsTab=");
        sbW.append(this.q);
        sbW.append(", logClickSeeMore=");
        sbW.append(this.r);
        sbW.append(", logImpressionSeeMore=");
        return com.swiggy.assure.v1.x0.o(sbW, this.s, ")");
    }
}
