package in.swiggy.klytics.model.output;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EventSyncType f84642a;
    public final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f84643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f84644d;

    public g(EventSyncType eventSyncType, LinkedHashMap linkedHashMap, n nVar, String str) {
        eventSyncType.getClass();
        str.getClass();
        this.f84642a = eventSyncType;
        this.b = linkedHashMap;
        this.f84643c = nVar;
        this.f84644d = str;
    }

    public final String a() {
        return this.f84644d;
    }

    public final n b() {
        return this.f84643c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f84642a == gVar.f84642a && this.b.equals(gVar.b) && Intrinsics.e(this.f84643c, gVar.f84643c) && Intrinsics.e(this.f84644d, gVar.f84644d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f84642a.hashCode() * 31)) * 31;
        n nVar = this.f84643c;
        return this.f84644d.hashCode() + ((iHashCode + (nVar == null ? 0 : nVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KlyticsEventOutputData(syncType=");
        sb.append(this.f84642a);
        sb.append(", gtmMap=");
        sb.append(this.b);
        sb.append(", swiggyLytics=");
        sb.append(this.f84643c);
        sb.append(", eventName=");
        return androidx.camera.camera2.internal.l.t(sb, this.f84644d, ')');
    }
}
