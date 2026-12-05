package in.swiggy.android.perfkit.startup.internal.data;

import android.app.ApplicationExitInfo;
import androidx.camera.camera2.internal.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppUpdateStartStatus f62082a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f62083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f62084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f62085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f62086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f62087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f62088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f62089i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ApplicationExitInfo f62090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f62091k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.perfkit.memory.a f62092l;

    public a(AppUpdateStartStatus appUpdateStartStatus, long j2, long j3, long j4, List list, ArrayList arrayList, Boolean bool, String str, Boolean bool2, ApplicationExitInfo applicationExitInfo, b bVar, in.swiggy.android.perfkit.memory.a aVar) {
        appUpdateStartStatus.getClass();
        list.getClass();
        this.f62082a = appUpdateStartStatus;
        this.b = j2;
        this.f62083c = j3;
        this.f62084d = j4;
        this.f62085e = list;
        this.f62086f = arrayList;
        this.f62087g = bool;
        this.f62088h = str;
        this.f62089i = bool2;
        this.f62090j = applicationExitInfo;
        this.f62091k = bVar;
        this.f62092l = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f62082a == aVar.f62082a && this.b == aVar.b && this.f62083c == aVar.f62083c && this.f62084d == aVar.f62084d && Intrinsics.e(this.f62085e, aVar.f62085e) && this.f62086f.equals(aVar.f62086f) && Intrinsics.e(this.f62087g, aVar.f62087g) && Intrinsics.e(this.f62088h, aVar.f62088h) && Intrinsics.e(this.f62089i, aVar.f62089i) && Intrinsics.e(this.f62090j, aVar.f62090j) && this.f62091k.equals(aVar.f62091k) && Intrinsics.e(this.f62092l, aVar.f62092l);
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f62086f, l.d(l.c(l.c(l.c(this.f62082a.hashCode() * 31, 31, this.b), 31, this.f62083c), 31, this.f62084d), 31, this.f62085e), 31);
        Boolean bool = this.f62087g;
        int iHashCode = (iC + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f62088h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.f62089i;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ApplicationExitInfo applicationExitInfo = this.f62090j;
        int iHashCode4 = (this.f62091k.hashCode() + ((iHashCode3 + (applicationExitInfo == null ? 0 : applicationExitInfo.hashCode())) * 31)) * 31;
        in.swiggy.android.perfkit.memory.a aVar = this.f62092l;
        return iHashCode4 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        ApplicationExitInfo applicationExitInfo = this.f62090j;
        StringBuilder sb = new StringBuilder("AppStateInfo(status=");
        sb.append(this.f62082a);
        sb.append(", firstInstallTimeMillis=");
        sb.append(this.b);
        l.C(this.f62083c, ", lastUpdateTimeMillis=", ", lastColdLaunchTimeMillis=", sb);
        sb.append(this.f62084d);
        sb.append(", allInstalledVersionNames=");
        sb.append(this.f62085e);
        sb.append(", allInstalledVersionCodes=");
        sb.append(this.f62086f);
        sb.append(", crashedInLastProcess=");
        sb.append(this.f62087g);
        sb.append(", lastCrashMessage=");
        sb.append(this.f62088h);
        sb.append(", updatedOsSinceLastStart=");
        sb.append(this.f62089i);
        sb.append(", lastExitInformation=");
        sb.append(applicationExitInfo);
        sb.append(", exitInfoSnapshot=");
        sb.append(this.f62091k);
        sb.append(", deviceMemoryInfo=");
        sb.append(this.f62092l);
        sb.append(")");
        return sb.toString();
    }
}
