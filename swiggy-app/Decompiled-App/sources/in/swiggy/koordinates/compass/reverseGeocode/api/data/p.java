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
public final class p {

    @NotNull
    public static final o Companion = new o();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy[] f85029f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f85030a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f85031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f85032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PlaceType f85033e;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f85029f = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.klytics.transformer.b(15)), null, null, null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new in.swiggy.klytics.transformer.b(16))};
    }

    public /* synthetic */ p(int i2, List list, String str, c cVar, String str2, PlaceType placeType) {
        if ((i2 & 1) == 0) {
            this.f85030a = null;
        } else {
            this.f85030a = list;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i2 & 4) == 0) {
            this.f85031c = null;
        } else {
            this.f85031c = cVar;
        }
        if ((i2 & 8) == 0) {
            this.f85032d = null;
        } else {
            this.f85032d = str2;
        }
        if ((i2 & 16) == 0) {
            this.f85033e = null;
        } else {
            this.f85033e = placeType;
        }
    }

    public final String a() {
        return this.b;
    }

    public final List b() {
        return this.f85030a;
    }

    public final c c() {
        return this.f85031c;
    }

    public final String d() {
        return this.f85032d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f85030a, pVar.f85030a) && Intrinsics.e(this.b, pVar.b) && Intrinsics.e(this.f85031c, pVar.f85031c) && Intrinsics.e(this.f85032d, pVar.f85032d) && this.f85033e == pVar.f85033e;
    }

    public final int hashCode() {
        List list = this.f85030a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        c cVar = this.f85031c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        String str2 = this.f85032d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PlaceType placeType = this.f85033e;
        return iHashCode4 + (placeType != null ? placeType.hashCode() : 0);
    }

    public final String toString() {
        return "RgData(addressComponents=" + this.f85030a + ", address=" + this.b + ", geometry=" + this.f85031c + ", placeId=" + this.f85032d + ", placeType=" + this.f85033e + ')';
    }
}
