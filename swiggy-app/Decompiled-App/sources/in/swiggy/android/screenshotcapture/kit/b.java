package in.swiggy.android.screenshotcapture.kit;

import android.app.Activity;
import java.util.Map;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f63327a;
    public final CaptureTrigger b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Activity f63328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f63329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f63330e;

    public b(String str, CaptureTrigger captureTrigger, Activity activity, boolean z) {
        Map mapC = p0.c();
        str.getClass();
        captureTrigger.getClass();
        this.f63327a = str;
        this.b = captureTrigger;
        this.f63328c = activity;
        this.f63329d = mapC;
        this.f63330e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f63327a, bVar.f63327a) && this.b == bVar.b && Intrinsics.e(this.f63328c, bVar.f63328c) && Intrinsics.e(this.f63329d, bVar.f63329d) && this.f63330e == bVar.f63330e;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f63327a.hashCode() * 31)) * 31;
        Activity activity = this.f63328c;
        return Boolean.hashCode(this.f63330e) + androidx.activity.a.d(this.f63329d, (iHashCode + (activity == null ? 0 : activity.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CaptureRequest(screenName=");
        sb.append(this.f63327a);
        sb.append(", trigger=");
        sb.append(this.b);
        sb.append(", hostActivity=");
        sb.append(this.f63328c);
        sb.append(", extras=");
        sb.append(this.f63329d);
        sb.append(", userInteractedSinceLastCapture=");
        return defpackage.w.q(sb, this.f63330e, ")");
    }
}
