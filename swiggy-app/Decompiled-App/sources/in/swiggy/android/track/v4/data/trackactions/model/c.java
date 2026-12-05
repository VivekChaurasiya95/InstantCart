package in.swiggy.android.track.v4.data.trackactions.model;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f66767a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientDirection f66768c;

    public c(GradientDirection gradientDirection, List list, List list2) {
        list.getClass();
        list2.getClass();
        gradientDirection.getClass();
        this.f66767a = list;
        this.b = list2;
        this.f66768c = gradientDirection;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f66767a, cVar.f66767a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f66768c, cVar.f66768c);
    }

    public final int hashCode() {
        return this.f66768c.hashCode() + l.d(this.f66767a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbN = k.n(this.f66767a, this.b, "GradientData(colors=", ", opacities=", ", direction=");
        sbN.append(this.f66768c);
        sbN.append(")");
        return sbN.toString();
    }
}
