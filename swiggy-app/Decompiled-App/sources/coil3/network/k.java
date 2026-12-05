package coil3.network;

import com.newrelic.agent.android.util.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class k {
    public static final k b = new k(p0.o(new LinkedHashMap()));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f13737a;

    public k(Map map) {
        this.f13737a = map;
    }

    public final String a() {
        String lowerCase = Constants.Network.CONTENT_TYPE_HEADER.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List list = (List) this.f13737a.get(lowerCase);
        if (list != null) {
            return (String) CollectionsKt.d0(list);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.f13737a, ((k) obj).f13737a);
    }

    public final int hashCode() {
        return this.f13737a.hashCode();
    }

    public final String toString() {
        return "NetworkHeaders(data=" + this.f13737a + ")";
    }
}
