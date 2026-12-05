package in.swiggy.koordinates.compass.reverseGeocode.api.data;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class m {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f85024e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f85025a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f85027d;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f85024e = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.klytics.transformer.b(13)), null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.klytics.transformer.b(14))};
    }

    public /* synthetic */ m(int i2, List list, String str, String str2, List list2) {
        if ((i2 & 1) == 0) {
            this.f85025a = null;
        } else {
            this.f85025a = list;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.f85026c = null;
        } else {
            this.f85026c = str2;
        }
        if ((i2 & 8) == 0) {
            this.f85027d = null;
        } else {
            this.f85027d = list2;
        }
    }

    public final List a() {
        return this.f85025a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f85026c;
    }

    public final List d() {
        return this.f85027d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f85025a, mVar.f85025a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f85026c, mVar.f85026c) && Intrinsics.e(this.f85027d, mVar.f85027d);
    }

    public final int hashCode() {
        List list = this.f85025a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f85026c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list2 = this.f85027d;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RgComponents(bounds=");
        sb.append(this.f85025a);
        sb.append(", longName=");
        sb.append(this.b);
        sb.append(", shortName=");
        sb.append(this.f85026c);
        sb.append(", types=");
        return androidx.activity.a.p(sb, this.f85027d, ')');
    }
}
