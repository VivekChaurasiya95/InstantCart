package androidx.compose.ui.input.indirect;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.listingkit.e;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7456a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f7458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f7463i;

    public b(long j2, long j3, long j4, boolean z, float f2, long j5, long j6, boolean z2) {
        this.f7456a = j2;
        this.b = j3;
        this.f7457c = j4;
        this.f7458d = z;
        this.f7459e = f2;
        this.f7460f = j5;
        this.f7461g = j6;
        this.f7462h = z2;
    }

    public final void a() {
        this.f7463i = true;
    }

    public final long b() {
        return this.f7457c;
    }

    public final boolean c() {
        return this.f7458d;
    }

    public final boolean d() {
        return this.f7462h;
    }

    public final boolean e() {
        return this.f7463i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IndirectPointerInputChange(id=");
        sb.append((Object) e.Q(this.f7456a));
        sb.append(", uptimeMillis=");
        sb.append(this.b);
        sb.append(", position=");
        sb.append((Object) androidx.compose.ui.geometry.b.i(this.f7457c));
        sb.append(", pressed=");
        sb.append(this.f7458d);
        sb.append(", pressure=");
        sb.append(this.f7459e);
        sb.append(", previousUptimeMillis=");
        sb.append(this.f7460f);
        sb.append(", previousPosition=");
        sb.append((Object) androidx.compose.ui.geometry.b.i(this.f7461g));
        sb.append(", previousPressed=");
        sb.append(this.f7462h);
        sb.append(", isConsumed=");
        return l.x(sb, this.f7463i, ')');
    }
}
