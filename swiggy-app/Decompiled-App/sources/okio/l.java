package okio;

import com.swiggy.assure.v1.x0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f88883a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f88884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f88885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Long f88886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Long f88887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Long f88888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f88889h;

    public l(boolean z, boolean z2, e0 e0Var, Long l2, Long l3, Long l4, Long l5, Map map) {
        this.f88883a = z;
        this.b = z2;
        this.f88884c = e0Var;
        this.f88885d = l2;
        this.f88886e = l3;
        this.f88887f = l4;
        this.f88888g = l5;
        this.f88889h = kotlin.collections.p0.o(map);
    }

    public final boolean a() {
        return this.b;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f88883a) {
            arrayList.add("isRegularFile");
        }
        if (this.b) {
            arrayList.add("isDirectory");
        }
        Long l2 = this.f88885d;
        if (l2 != null) {
            arrayList.add("byteCount=" + l2.longValue());
        }
        Long l3 = this.f88886e;
        if (l3 != null) {
            arrayList.add("createdAt=" + l3.longValue());
        }
        Long l4 = this.f88887f;
        if (l4 != null) {
            arrayList.add("lastModifiedAt=" + l4.longValue());
        }
        Long l5 = this.f88888g;
        if (l5 != null) {
            arrayList.add("lastAccessedAt=" + l5.longValue());
        }
        Map map = this.f88889h;
        if (!map.isEmpty()) {
            x0.A("extras=", map, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }

    public /* synthetic */ l(boolean z, boolean z2, e0 e0Var, Long l2, Long l3, Long l4, Long l5) {
        this(z, z2, e0Var, l2, l3, l4, l5, kotlin.collections.p0.c());
    }
}
