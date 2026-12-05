package utils;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlinx.datetime.v;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f91116a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f91117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f91118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f91119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f91120f;

    public b(int i2, float f2, float f3, int i3) {
        v vVar = new v(26);
        v vVar2 = new v(27);
        this.f91116a = f2;
        this.b = f3;
        this.f91117c = i2;
        this.f91118d = i3;
        this.f91119e = vVar;
        this.f91120f = vVar2;
    }

    public final Function0 a() {
        return this.f91120f;
    }

    public final int b() {
        return this.f91118d;
    }

    public final float c() {
        return this.f91116a;
    }

    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f91116a, bVar.f91116a) == 0 && Float.compare(this.b, bVar.b) == 0 && this.f91117c == bVar.f91117c && this.f91118d == bVar.f91118d && this.f91119e.equals(bVar.f91119e) && this.f91120f.equals(bVar.f91120f);
    }

    public final int hashCode() {
        return this.f91120f.hashCode() + androidx.activity.a.e(this.f91119e, l.b(this.f91118d, l.b(this.f91117c, a1.c(this.b, Float.hashCode(this.f91116a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        Function0 function0 = this.f91119e;
        Function0 function1 = this.f91120f;
        StringBuilder sbT = w.t("MilestoneViewBoundsData(x=", this.f91116a, ", y=", this.b, ", height=");
        l.B(this.f91117c, this.f91118d, ", width=", ", actionMileStoneVisible=", sbT);
        sbT.append(function0);
        sbT.append(", actionMileStoneInVisible=");
        sbT.append(function1);
        sbT.append(")");
        return sbT.toString();
    }
}
