package in.swiggy.android.blpathways.datamodel;

import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f30587a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f30588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f30589d;

    public f(String str, String str2, int i2, long j2) {
        str.getClass();
        str2.getClass();
        this.f30587a = i2;
        this.b = str;
        this.f30588c = str2;
        this.f30589d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f30587a == fVar.f30587a && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f30588c, fVar.f30588c) && this.f30589d == fVar.f30589d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f30589d) + w.b(w.b(Integer.hashCode(this.f30587a) * 31, 31, this.b), 31, this.f30588c);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f30587a, "BlPathwaysTooltipData(anchorHIndex=", ", pathwayName=", this.b, ", text=");
        k.r(this.f30589d, this.f30588c, ", autoDismissalTimeInMs=", sbN);
        sbN.append(")");
        return sbN.toString();
    }
}
