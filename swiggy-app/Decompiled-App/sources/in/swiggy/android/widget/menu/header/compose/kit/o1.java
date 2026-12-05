package in.swiggy.android.widget.menu.header.compose.kit;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f75592a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f75594d;

    public o1(List list, long j2, String str, Integer num) {
        list.getClass();
        this.f75592a = list;
        this.b = j2;
        this.f75593c = str;
        this.f75594d = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return Intrinsics.e(this.f75592a, o1Var.f75592a) && this.b == o1Var.b && this.f75593c.equals(o1Var.f75593c) && Intrinsics.e(this.f75594d, o1Var.f75594d);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.c(this.f75592a.hashCode() * 31, 31, this.b), 31, this.f75593c);
        Integer num = this.f75594d;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "MenuMatchHourTimerUiData(messages=" + this.f75592a + ", messageChangeDurationMillis=" + this.b + ", iconUrl=" + this.f75593c + ", backgroundColorArgb=" + this.f75594d + ")";
    }
}
