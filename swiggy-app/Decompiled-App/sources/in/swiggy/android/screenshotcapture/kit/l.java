package in.swiggy.android.screenshotcapture.kit;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63356a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f63358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f63359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f63360f;

    public l(String str, int i2, String str2, ArrayList arrayList, long j2, long j3) {
        str.getClass();
        str2.getClass();
        this.f63356a = str;
        this.b = i2;
        this.f63357c = str2;
        this.f63358d = arrayList;
        this.f63359e = j2;
        this.f63360f = j3;
    }

    public final ArrayList a() {
        ArrayList arrayList = this.f63358d;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((k) it.next()).f63349a);
        }
        return arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f63356a, lVar.f63356a) && this.b == lVar.b && Intrinsics.e(this.f63357c, lVar.f63357c) && this.f63358d.equals(lVar.f63358d) && this.f63359e == lVar.f63359e && this.f63360f == lVar.f63360f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f63360f) + androidx.camera.camera2.internal.l.c(androidx.activity.a.c(this.f63358d, defpackage.w.b(androidx.camera.camera2.internal.l.b(this.b, this.f63356a.hashCode() * 31, 31), 31, this.f63357c), 31), 31, this.f63359e);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "ScreenshotBatch(batchId=", this.f63356a, ", sequenceId=", ", sessionId=");
        sbR.append(this.f63357c);
        sbR.append(", screenshots=");
        sbR.append(this.f63358d);
        sbR.append(", startedAtMs=");
        sbR.append(this.f63359e);
        return androidx.compose.ui.unit.a.k(this.f63360f, ", endedAtMs=", ")", sbR);
    }
}
