package in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory;

import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f78196a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SearchEntryPoint f78198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f78200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f78201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f78202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.phonepe.intent.sdk.api.c f78203i;

    public e(BusinessLine businessLine, String str, String str2, SearchEntryPoint searchEntryPoint, String str3, Integer num, com.phonepe.intent.sdk.api.c cVar, int i2) {
        businessLine = (i2 & 1) != 0 ? BusinessLine.Food : businessLine;
        str = (i2 & 2) != 0 ? "" : str;
        str2 = (i2 & 4) != 0 ? "" : str2;
        searchEntryPoint = (i2 & 8) != 0 ? SearchEntryPoint.FOOD : searchEntryPoint;
        str3 = (i2 & 16) != 0 ? "" : str3;
        num = (i2 & 64) != 0 ? null : num;
        cVar = (i2 & 256) != 0 ? null : cVar;
        businessLine.getClass();
        str.getClass();
        str2.getClass();
        searchEntryPoint.getClass();
        this.f78196a = businessLine;
        this.b = str;
        this.f78197c = str2;
        this.f78198d = searchEntryPoint;
        this.f78199e = str3;
        this.f78200f = "";
        this.f78201g = num;
        this.f78202h = false;
        this.f78203i = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f78196a == eVar.f78196a && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f78197c, eVar.f78197c) && this.f78198d == eVar.f78198d && Intrinsics.e(this.f78199e, eVar.f78199e) && Intrinsics.e(this.f78200f, eVar.f78200f) && Intrinsics.e(this.f78201g, eVar.f78201g) && this.f78202h == eVar.f78202h && Intrinsics.e(this.f78203i, eVar.f78203i);
    }

    public final int hashCode() {
        int iB = w.b(w.b((this.f78198d.hashCode() + w.b(w.b(this.f78196a.hashCode() * 31, 31, this.b), 31, this.f78197c)) * 31, 31, this.f78199e), 31, this.f78200f);
        Integer num = this.f78201g;
        int iC = w.c((iB + (num == null ? 0 : num.hashCode())) * 31, 31, this.f78202h);
        com.phonepe.intent.sdk.api.c cVar = this.f78203i;
        return iC + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchSuggestionItemNewRuntimeConfig(businessLine=");
        sb.append(this.f78196a);
        sb.append(", query=");
        sb.append(this.b);
        sb.append(", randomTrackingId=");
        sb.append(this.f78197c);
        sb.append(", searchEntryPoint=");
        sb.append(this.f78198d);
        sb.append(", selectedTab=");
        androidx.compose.ui.unit.a.z(sb, this.f78199e, ", collectionCategory=", this.f78200f, ", sourcePosition=");
        sb.append(this.f78201g);
        sb.append(", isIrctcFlow=");
        sb.append(this.f78202h);
        sb.append(", onSuggestionSelected=");
        sb.append(this.f78203i);
        sb.append(")");
        return sb.toString();
    }
}
