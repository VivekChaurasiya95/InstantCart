package in.swiggy.grouporder.states;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84583a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f84585d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f84586e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.commons.helpers.a f84587f;

    public t(String str, int i2, int i3, p0 p0Var, SharedPreferences sharedPreferences, in.swiggy.android.widget.commons.helpers.a aVar) {
        p0Var.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        this.f84583a = str;
        this.b = i2;
        this.f84584c = i3;
        this.f84585d = p0Var;
        this.f84586e = sharedPreferences;
        this.f84587f = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f84583a.equals(tVar.f84583a) && this.b == tVar.b && this.f84584c == tVar.f84584c && Intrinsics.e(this.f84585d, tVar.f84585d) && Intrinsics.e(this.f84586e, tVar.f84586e) && Intrinsics.e(this.f84587f, tVar.f84587f);
    }

    public final int hashCode() {
        return this.f84587f.hashCode() + ((this.f84586e.hashCode() + ((this.f84585d.hashCode() + androidx.camera.camera2.internal.l.b(this.f84584c, androidx.camera.camera2.internal.l.b(this.b, this.f84583a.hashCode() * 31, 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "VideoState(videoId=", this.f84583a, ", height=", ", width=");
        sbR.append(this.f84584c);
        sbR.append(", loader=");
        sbR.append(this.f84585d);
        sbR.append(", sharedPreferences=");
        sbR.append(this.f84586e);
        sbR.append(", videoPlayerHelper=");
        sbR.append(this.f84587f);
        sbR.append(")");
        return sbR.toString();
    }
}
