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
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f85020d = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.klytics.transformer.b(12))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85021a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f85022c;

    public /* synthetic */ j(int i2, String str, String str2, List list) {
        if ((i2 & 1) == 0) {
            this.f85021a = null;
        } else {
            this.f85021a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f85022c = null;
        } else {
            this.f85022c = list;
        }
    }

    public final List a() {
        return this.f85022c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f85021a, jVar.f85021a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f85022c, jVar.f85022c);
    }

    public final int hashCode() {
        String str = this.f85021a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List list = this.f85022c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReverseGeocodeApiResponse(status=");
        sb.append(this.f85021a);
        sb.append(", error=");
        sb.append(this.b);
        sb.append(", data=");
        return androidx.activity.a.p(sb, this.f85022c, ')');
    }
}
