package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends in.swiggy.android.nux.fragments.b {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f38270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f38271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f38272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f38273f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f38274g;

    public p(String str, Function0 function0, Function0 function1, Function0 function2, String str2, String str3) {
        this.b = str;
        this.f38270c = function0;
        this.f38271d = function1;
        this.f38272e = function2;
        this.f38273f = str2;
        this.f38274g = str3;
    }

    @Override // in.swiggy.android.nux.fragments.b
    public final String I() {
        return this.f38274g;
    }

    @Override // in.swiggy.android.nux.fragments.b
    public final String O() {
        return this.f38273f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.b, pVar.b) && this.f38270c.equals(pVar.f38270c) && this.f38271d.equals(pVar.f38271d) && this.f38272e.equals(pVar.f38272e) && Intrinsics.e(this.f38273f, pVar.f38273f) && Intrinsics.e(this.f38274g, pVar.f38274g);
    }

    public final int hashCode() {
        String str = this.b;
        int iE = androidx.activity.a.e(this.f38272e, androidx.activity.a.e(this.f38271d, androidx.activity.a.e(this.f38270c, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31);
        String str2 = this.f38273f;
        int iHashCode = (iE + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f38274g;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrimaryCTAModel(title=");
        sb.append(this.b);
        sb.append(", logFindFriendImpressionEvent=");
        sb.append(this.f38270c);
        sb.append(", logFindFriendClickEvent=");
        com.swiggy.assure.v1.x0.C(sb, this.f38271d, ", logReferNowClickEvent=", this.f38272e, ", type=");
        return androidx.camera.camera2.internal.l.w(sb, this.f38273f, ", link=", this.f38274g, ")");
    }
}
