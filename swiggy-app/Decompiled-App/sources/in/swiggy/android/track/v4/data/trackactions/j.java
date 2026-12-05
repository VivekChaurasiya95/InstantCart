package in.swiggy.android.track.v4.data.trackactions;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66744a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f66746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f66747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f66749g;

    public j(String str, String str2, String str3, List list, List list2, String str4, Function0 function0) {
        str2.getClass();
        str3.getClass();
        list2.getClass();
        this.f66744a = str;
        this.b = str2;
        this.f66745c = str3;
        this.f66746d = list;
        this.f66747e = list2;
        this.f66748f = str4;
        this.f66749g = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f66744a, jVar.f66744a) && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f66745c, jVar.f66745c) && this.f66746d.equals(jVar.f66746d) && Intrinsics.e(this.f66747e, jVar.f66747e) && Intrinsics.e(this.f66748f, jVar.f66748f) && Intrinsics.e(this.f66749g, jVar.f66749g);
    }

    public final int hashCode() {
        String str = this.f66744a;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(w.b(w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.f66745c), 31, this.f66746d), 31, this.f66747e);
        String str2 = this.f66748f;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        Function0 function0 = this.f66749g;
        return iHashCode + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("TrackActionScreenInstructionsUIState(imageId=", this.f66744a, ", title=", this.b, ", subtitle=");
        androidx.activity.a.A(sbW, this.f66745c, ", pills=", this.f66746d, ", instructions=");
        androidx.activity.a.B(sbW, this.f66747e, ", footerText=", this.f66748f, ", onImpression=");
        return x0.o(sbW, this.f66749g, ")");
    }
}
