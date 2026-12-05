package in.swiggy.android.screenshotcapture.kit;

import androidx.appcompat.widget.a1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f63337a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f63338c;

    public e0(List list, List list2, List list3) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.f63337a = list;
        this.b = list2;
        this.f63338c = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f63337a, e0Var.f63337a) && Intrinsics.e(this.b, e0Var.b) && Intrinsics.e(this.f63338c, e0Var.f63338c);
    }

    public final int hashCode() {
        return this.f63338c.hashCode() + androidx.camera.camera2.internal.l.d(this.f63337a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return a1.m(com.appsflyer.internal.k.n(this.f63337a, this.b, "Success(uploadedIds=", ", retryableFailedIds=", ", failedIds="), this.f63338c, ")");
    }
}
