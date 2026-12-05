package in.swiggy.android.cappingsdk;

import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30835a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrequencyCapping f30836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30837d;

    public a(String str, String str2, FrequencyCapping frequencyCapping, boolean z) {
        str.getClass();
        str2.getClass();
        this.f30835a = str;
        this.b = str2;
        this.f30836c = frequencyCapping;
        this.f30837d = z;
    }

    public final String a() {
        return this.f30835a;
    }

    public final String b() {
        return this.b;
    }

    public final FrequencyCapping c() {
        return this.f30836c;
    }

    public final boolean d() {
        return this.f30837d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f30835a, aVar.f30835a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f30836c, aVar.f30836c) && this.f30837d == aVar.f30837d;
    }

    public final int hashCode() {
        int iB = w.b(this.f30835a.hashCode() * 31, 31, this.b);
        FrequencyCapping frequencyCapping = this.f30836c;
        return Boolean.hashCode(this.f30837d) + ((iB + (frequencyCapping == null ? 0 : frequencyCapping.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("FrequencyCappingDataHolder(entityId=", this.f30835a, ", entityType=", this.b, ", frequencyCapping=");
        sbW.append(this.f30836c);
        sbW.append(", isRealTime=");
        sbW.append(this.f30837d);
        sbW.append(")");
        return sbW.toString();
    }
}
