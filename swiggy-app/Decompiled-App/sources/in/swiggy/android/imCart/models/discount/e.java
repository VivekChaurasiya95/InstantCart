package in.swiggy.android.imCart.models.discount;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f52405a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StealDealDataSource f52406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f52407d;

    public e(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, StealDealDataSource stealDealDataSource, int i2) {
        linkedHashMap = (i2 & 1) != 0 ? null : linkedHashMap;
        linkedHashMap2 = (i2 & 2) != 0 ? null : linkedHashMap2;
        stealDealDataSource = (i2 & 4) != 0 ? StealDealDataSource.OTHER : stealDealDataSource;
        Random.f87473a.getClass();
        int iB = Random.b.b();
        stealDealDataSource.getClass();
        this.f52405a = linkedHashMap;
        this.b = linkedHashMap2;
        this.f52406c = stealDealDataSource;
        this.f52407d = iB;
    }

    public final c a(int i2, String str) {
        Map map;
        c cVar;
        Map map2 = this.b;
        if (map2 == null || (map = (Map) map2.get(String.valueOf(i2))) == null) {
            return null;
        }
        return (str == null || (cVar = (c) map.get(str)) == null) ? (c) map.get("default") : cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f52405a, eVar.f52405a) && Intrinsics.e(this.b, eVar.b) && this.f52406c == eVar.f52406c && this.f52407d == eVar.f52407d;
    }

    public final int hashCode() {
        Map map = this.f52405a;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map map2 = this.b;
        return Integer.hashCode(this.f52407d) + ((this.f52406c.hashCode() + ((iHashCode + (map2 != null ? map2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "StealDealOffer(data=" + this.f52405a + ", rupeeXOfferData=" + this.b + ", source=" + this.f52406c + ", uId=" + this.f52407d + ")";
    }
}
