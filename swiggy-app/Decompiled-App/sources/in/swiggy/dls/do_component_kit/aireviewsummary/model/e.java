package in.swiggy.dls.do_component_kit.aireviewsummary.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82344a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f82346d;

    public e(int i2, String str, String str2, ArrayList arrayList) {
        this.f82344a = str;
        this.b = str2;
        this.f82345c = i2;
        this.f82346d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f82344a, eVar.f82344a) && Intrinsics.e(this.b, eVar.b) && this.f82345c == eVar.f82345c && this.f82346d.equals(eVar.f82346d);
    }

    public final int hashCode() {
        String str = this.f82344a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.f82346d.hashCode() + l.b(this.f82345c, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("MediaCardDataModel(title=", this.f82344a, ", countDescription=", this.b, ", autoPlayDuration=");
        sbW.append(this.f82345c);
        sbW.append(", mediaFiles=");
        sbW.append(this.f82346d);
        sbW.append(")");
        return sbW.toString();
    }
}
