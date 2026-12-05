package androidx.metrics.performance;

import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f10915a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f10917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10918e;

    public c(ArrayList arrayList) {
        arrayList.getClass();
        arrayList.getClass();
        this.f10915a = arrayList;
        this.b = 0L;
        this.f10916c = 0L;
        this.f10917d = false;
        this.f10918e = 0L;
    }

    public final boolean a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        c cVar = (c) obj;
        return this.b == cVar.b && this.f10916c == cVar.f10916c && this.f10917d == cVar.f10917d && Intrinsics.e(this.f10915a, cVar.f10915a);
    }

    public final int b() {
        return this.f10915a.hashCode() + w.c(androidx.camera.camera2.internal.l.c(Long.hashCode(this.b) * 31, 31, this.f10916c), 31, this.f10917d);
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && a(obj) && this.f10918e == ((c) obj).f10918e;
    }

    public int hashCode() {
        return Long.hashCode(this.f10918e) + (b() * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FrameData(frameStartNanos=");
        sb.append(this.b);
        sb.append(", frameDurationUiNanos=");
        sb.append(this.f10916c);
        sb.append(", frameDurationCpuNanos=");
        sb.append(this.f10918e);
        sb.append(", isJank=");
        sb.append(this.f10917d);
        sb.append(", states=");
        return androidx.activity.a.p(sb, this.f10915a, ')');
    }
}
