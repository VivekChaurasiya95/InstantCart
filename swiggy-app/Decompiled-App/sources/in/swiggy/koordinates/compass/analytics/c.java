package in.swiggy.koordinates.compass.analytics;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f84821a;
    public Double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Double f84822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Double f84823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f84824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f84825f;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c(String str, Double d2, Double d3, Double d4, Integer num, int i2) {
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? dValueOf : d2, (i2 & 4) != 0 ? dValueOf : d3, (i2 & 8) != 0 ? dValueOf : d4, (i2 & 16) != 0 ? -1 : num, (Boolean) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f84821a, cVar.f84821a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f84822c, cVar.f84822c) && Intrinsics.e(this.f84823d, cVar.f84823d) && Intrinsics.e(this.f84824e, cVar.f84824e) && Intrinsics.e(this.f84825f, cVar.f84825f);
    }

    public final int hashCode() {
        String str = this.f84821a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d2 = this.b;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f84822c;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.f84823d;
        int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
        Integer num = this.f84824e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f84825f;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "AddressAttribute(Id=" + this.f84821a + ", lat=" + this.b + ", lng=" + this.f84822c + ", addressScore=" + this.f84823d + ", addressRank=" + this.f84824e + ", nudgeFlag=" + this.f84825f + ')';
    }

    public c(String str, Double d2, Double d3, Double d4, Integer num, Boolean bool) {
        this.f84821a = str;
        this.b = d2;
        this.f84822c = d3;
        this.f84823d = d4;
        this.f84824e = num;
        this.f84825f = bool;
    }
}
