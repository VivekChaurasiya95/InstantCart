package in.swiggy.android.feature.featureFlags.v2.model;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48733a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConfigType f48734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f48735d;

    public a(String str, String str2, ConfigType configType, List list) {
        str.getClass();
        str2.getClass();
        configType.getClass();
        list.getClass();
        this.f48733a = str;
        this.b = str2;
        this.f48734c = configType;
        this.f48735d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f48733a, aVar.f48733a) && Intrinsics.e(this.b, aVar.b) && this.f48734c == aVar.f48734c && Intrinsics.e(this.f48735d, aVar.f48735d);
    }

    public final int hashCode() {
        return this.f48735d.hashCode() + ((this.f48734c.hashCode() + w.b(this.f48733a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("FeatureFlagDetails(key=", this.f48733a, ", value=", this.b, ", configType=");
        sbW.append(this.f48734c);
        sbW.append(", configSource=");
        sbW.append(this.f48735d);
        sbW.append(")");
        return sbW.toString();
    }
}
