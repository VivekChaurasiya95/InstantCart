package in.swiggy.dls.do_component_kit.bottomNavigationWidget.model;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82396a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f82400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f82401g;

    public e(Integer num, String str, String str2, String str3, String str4, String str5, Map map) {
        this.f82396a = str;
        this.b = str2;
        this.f82397c = str3;
        this.f82398d = str4;
        this.f82399e = str5;
        this.f82400f = num;
        this.f82401g = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f82396a, eVar.f82396a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f82397c, eVar.f82397c) && Intrinsics.e(this.f82398d, eVar.f82398d) && Intrinsics.e(this.f82399e, eVar.f82399e) && Intrinsics.e(this.f82400f, eVar.f82400f) && Intrinsics.e(this.f82401g, eVar.f82401g);
    }

    public final int hashCode() {
        String str = this.f82396a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82397c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f82398d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f82399e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.f82400f;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Map map = this.f82401g;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BottomNavAnalyticsData(screenName=", this.f82396a, ", objectValue=", this.b, ", context=");
        androidx.compose.ui.unit.a.z(sbW, this.f82397c, ", impressionObjectName=", this.f82398d, ", clickObjectName=");
        androidx.activity.a.y(this.f82400f, this.f82399e, ", position=", ", extraData=", sbW);
        return a1.n(sbW, this.f82401g, ")");
    }
}
