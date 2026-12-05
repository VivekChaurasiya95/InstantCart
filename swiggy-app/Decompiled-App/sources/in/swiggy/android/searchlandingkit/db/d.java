package in.swiggy.android.searchlandingkit.db;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f63788a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f63789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f63790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f63791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Date f63792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f63793g;

    public d(Integer num, String str, String str2, String str3, String str4, Date date, String str5) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str5);
        this.f63788a = num;
        this.b = str;
        this.f63789c = str2;
        this.f63790d = str3;
        this.f63791e = str4;
        this.f63792f = date;
        this.f63793g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f63788a, dVar.f63788a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f63789c, dVar.f63789c) && Intrinsics.e(this.f63790d, dVar.f63790d) && Intrinsics.e(this.f63791e, dVar.f63791e) && this.f63792f.equals(dVar.f63792f) && Intrinsics.e(this.f63793g, dVar.f63793g);
    }

    public final int hashCode() {
        Integer num = this.f63788a;
        int iB = w.b(w.b(w.b((num == null ? 0 : num.hashCode()) * 31, 31, this.b), 31, this.f63789c), 31, this.f63790d);
        String str = this.f63791e;
        return this.f63793g.hashCode() + ((this.f63792f.hashCode() + ((iB + (str != null ? str.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecentsEntity(id=");
        sb.append(this.f63788a);
        sb.append(", queryString=");
        sb.append(this.b);
        sb.append(", restaurantId=");
        androidx.compose.ui.unit.a.z(sb, this.f63789c, ", businessLineId=", this.f63790d, ", deeplink=");
        sb.append(this.f63791e);
        sb.append(", modifiedAt=");
        sb.append(this.f63792f);
        sb.append(", imageId=");
        return l.v(sb, this.f63793g, ")");
    }
}
