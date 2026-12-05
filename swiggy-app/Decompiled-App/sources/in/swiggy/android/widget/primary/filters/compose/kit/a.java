package in.swiggy.android.widget.primary.filters.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76350a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f76353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f76355g;

    public a(String str, String str2, String str3, String str4, Integer num, String str5, HashMap map) {
        str.getClass();
        this.f76350a = str;
        this.b = str2;
        this.f76351c = str3;
        this.f76352d = str4;
        this.f76353e = num;
        this.f76354f = str5;
        this.f76355g = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f76350a, aVar.f76350a) && this.b.equals(aVar.b) && Intrinsics.e(this.f76351c, aVar.f76351c) && Intrinsics.e(this.f76352d, aVar.f76352d) && this.f76353e.equals(aVar.f76353e) && Intrinsics.e(this.f76354f, aVar.f76354f) && this.f76355g.equals(aVar.f76355g);
    }

    public final int hashCode() {
        int iB = w.b(this.f76350a.hashCode() * 31, 31, this.b);
        String str = this.f76351c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f76352d;
        int iD = com.swiggy.gandalf.widgets.v2.h.d(this.f76353e, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.f76354f;
        return this.f76355g.hashCode() + ((iD + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("PrimaryFilterAnalyticsUiModel(screenName=", this.f76350a, ", impressionObjectName=", this.b, ", clickObjectName=");
        androidx.compose.ui.unit.a.z(sbW, this.f76351c, ", value=", this.f76352d, ", position=");
        a1.y(this.f76353e, ", context=", this.f76354f, ", extraData=", sbW);
        sbW.append(this.f76355g);
        sbW.append(")");
        return sbW.toString();
    }
}
