package in.swiggy.android.compose.screen.host;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class y9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f35935a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f35939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f35940g;

    public y9(List list, List list2, long j2, long j3, String str, Integer num, Function0 function0) {
        list.getClass();
        this.f35935a = list;
        this.b = list2;
        this.f35936c = j2;
        this.f35937d = j3;
        this.f35938e = str;
        this.f35939f = num;
        this.f35940g = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y9)) {
            return false;
        }
        y9 y9Var = (y9) obj;
        return Intrinsics.e(this.f35935a, y9Var.f35935a) && this.b.equals(y9Var.b) && this.f35936c == y9Var.f35936c && this.f35937d == y9Var.f35937d && this.f35938e.equals(y9Var.f35938e) && Intrinsics.e(this.f35939f, y9Var.f35939f) && this.f35940g.equals(y9Var.f35940g);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.d(this.f35935a.hashCode() * 31, 31, this.b), 31, this.f35936c), 31, this.f35937d), 31, this.f35938e);
        Integer num = this.f35939f;
        return this.f35940g.hashCode() + ((iB + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbN = com.appsflyer.internal.k.n(this.f35935a, this.b, "MatchHourContent(messages=", ", timeUpMessages=", ", messageChangeDurationMillis=");
        sbN.append(this.f35936c);
        androidx.camera.camera2.internal.l.C(this.f35937d, ", timeUpDisplayDurationMillis=", ", iconUrl=", sbN);
        androidx.activity.a.y(this.f35939f, this.f35938e, ", backgroundColorArgb=", ", onTimesUp=", sbN);
        return com.swiggy.assure.v1.x0.o(sbN, this.f35940g, ")");
    }
}
