package in.swiggy.android.widget.animated.carousel.compose.kit;

import defpackage.w;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f68904a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f68905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f68906d;

    public i(Map map, String str, long j2, Integer num) {
        map.getClass();
        str.getClass();
        this.f68904a = map;
        this.b = str;
        this.f68905c = j2;
        this.f68906d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f68904a, iVar.f68904a) && Intrinsics.e(this.b, iVar.b) && this.f68905c == iVar.f68905c && Intrinsics.e(this.f68906d, iVar.f68906d);
    }

    public final int hashCode() {
        int iC = androidx.camera.camera2.internal.l.c(w.b(this.f68904a.hashCode() * 31, 31, this.b), 31, this.f68905c);
        Integer num = this.f68906d;
        return iC + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "VideoLoadCompleted(responseHeaders=" + this.f68904a + ", uri=" + this.b + ", loadDurationMillis=" + this.f68905c + ", responseCode=" + this.f68906d + ")";
    }
}
