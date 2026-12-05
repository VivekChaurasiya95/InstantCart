package in.swiggy.android.analytics.newrelic;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30088a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f30089c;

    public e(String str, String str2, Map map) {
        this.f30088a = str;
        this.b = str2;
        this.f30089c = map;
    }

    public final Map a() {
        return this.f30089c;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.f30088a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f30088a.equals(eVar.f30088a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f30089c, eVar.f30089c);
    }

    public final int hashCode() {
        int iHashCode = this.f30088a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map map = this.f30089c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return a1.n(w.w("NewRelicEventPayload(eventType=", this.f30088a, ", eventName=", this.b, ", attrs="), this.f30089c, ")");
    }
}
