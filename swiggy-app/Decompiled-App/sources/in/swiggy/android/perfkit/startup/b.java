package in.swiggy.android.perfkit.startup;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f62041a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f62042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f62043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f62044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f62045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f62046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f62047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f62048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f62049j;

    public b() {
        long j2 = m.f87450i;
        long j3 = m.f87446e;
        long j4 = j2 - j3;
        long j5 = m.f87447f;
        long j6 = j5 - j3;
        long j7 = m.f87448g;
        long j8 = j7 - j5;
        long j9 = m.f87449h;
        long j10 = j9 - j7;
        long j11 = m.f87451j;
        long j12 = j11 - j9;
        long j13 = m.n;
        long j14 = j13 - j11;
        long j15 = j2 - j11;
        long j16 = j13 - m.o;
        this.f62041a = j4;
        this.b = j6;
        this.f62042c = j8;
        this.f62043d = j10;
        this.f62044e = j12;
        this.f62045f = j14;
        this.f62046g = j15;
        this.f62047h = j2 - j13;
        this.f62048i = j2 - j9;
        this.f62049j = j16;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f62041a == bVar.f62041a && this.b == bVar.b && this.f62042c == bVar.f62042c && this.f62043d == bVar.f62043d && this.f62044e == bVar.f62044e && this.f62045f == bVar.f62045f && this.f62046g == bVar.f62046g && this.f62047h == bVar.f62047h && this.f62048i == bVar.f62048i && this.f62049j == bVar.f62049j;
    }

    public final int hashCode() {
        return Long.hashCode(this.f62049j) + l.c(l.c(l.c(l.c(l.c(l.c(l.c(l.c(Long.hashCode(this.f62041a) * 31, 31, this.b), 31, this.f62042c), 31, this.f62043d), 31, this.f62044e), 31, this.f62045f), 31, this.f62046g), 31, this.f62047h), 31, this.f62048i);
    }

    public final String toString() {
        StringBuilder sbS = w.s(this.f62041a, "Cold StartUp Time : ", "\n            PROCESS_FORK_TO_CONTENT_PROVIDER  : ");
        sbS.append(this.b);
        l.C(this.f62042c, "\n            CONTENT_PROVIDER_TO_APP_START: ", "\n            APP_ON_CREATE_TIME: ", sbS);
        sbS.append(this.f62043d);
        l.C(this.f62044e, "\n            APP_ON_CREATE_END_TO_FIRST_ACTIVITY_CREATE: ", ",\n            FIRST_ACTIVITY_CREATE_TO_RESUME: ", sbS);
        sbS.append(this.f62045f);
        l.C(this.f62046g, ",\n            FIRST_ACTIVITY_CREATE_TO_DRAW: ", ",\n            FIRST_ACTIVITY_RESUME_TO_DRAW: ", sbS);
        sbS.append(this.f62047h);
        return androidx.compose.ui.unit.a.k(this.f62048i, ",\n            APP_ON_CREATE_END_TO_FIRST_DRAW: ", ",\n        ", sbS);
    }
}
