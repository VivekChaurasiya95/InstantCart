package in.swiggy.android.track.v4.data.mapwidget.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66501a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f66502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f66506g;

    public e(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        this.f66501a = str;
        this.b = str2;
        this.f66502c = str3;
        this.f66503d = str4;
        this.f66504e = str5;
        this.f66505f = str6;
        this.f66506g = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f66501a, eVar.f66501a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f66502c, eVar.f66502c) && Intrinsics.e(this.f66503d, eVar.f66503d) && Intrinsics.e(this.f66504e, eVar.f66504e) && Intrinsics.e(this.f66505f, eVar.f66505f) && Intrinsics.e(this.f66506g, eVar.f66506g);
    }

    public final int hashCode() {
        return this.f66506g.hashCode() + w.b(w.b(w.b(w.b(w.b(this.f66501a.hashCode() * 31, 31, this.b), 31, this.f66502c), 31, this.f66503d), 31, this.f66504e), 31, this.f66505f);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StylizedText(body=", this.f66501a, ", highlightPreString=", this.b, ", highlightPostString=");
        androidx.compose.ui.unit.a.z(sbW, this.f66502c, ", highlightedTextColour=", this.f66503d, ", normalTextColour=");
        androidx.compose.ui.unit.a.z(sbW, this.f66504e, ", startImageId=", this.f66505f, ", endImageId=");
        return l.v(sbW, this.f66506g, ")");
    }
}
