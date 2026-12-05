package in.swiggy.android.perfkit.jankstats;

import androidx.camera.camera2.internal.l;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f61871d = a0.j("surface_type", "screen_instance_key", "repro_deeplink", "compose_show_chrome", "jank_screen_attributes");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61872a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61873c;

    public d(String str, String str2, Map map) {
        str.getClass();
        map.getClass();
        this.f61872a = str;
        this.b = map;
        this.f61873c = str2;
    }

    public static d a(d dVar, Map map) {
        String str = dVar.f61872a;
        String str2 = dVar.f61873c;
        dVar.getClass();
        str.getClass();
        map.getClass();
        str2.getClass();
        return new d(str, str2, map);
    }

    public final Map b() {
        return this.b;
    }

    public final boolean c(d dVar) {
        if (dVar == null || !Intrinsics.e(this.f61872a, dVar.f61872a) || !Intrinsics.e(this.f61873c, dVar.f61873c)) {
            return false;
        }
        List<String> list = f61871d;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (String str : list) {
            if (!Intrinsics.e(this.b.get(str), dVar.b.get(str))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f61872a, dVar.f61872a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f61873c, dVar.f61873c);
    }

    public final int hashCode() {
        return this.f61873c.hashCode() + androidx.activity.a.d(this.b, this.f61872a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JankScreenMetadata(screenName=");
        sb.append(this.f61872a);
        sb.append(", summary=");
        sb.append(this.b);
        sb.append(", screenKeySource=");
        return l.v(sb, this.f61873c, ")");
    }

    public /* synthetic */ d(int i2, String str, Map map) {
        this(str, "provider", (i2 & 2) != 0 ? p0.c() : map);
    }
}
