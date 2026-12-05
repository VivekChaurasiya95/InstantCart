package in.swiggy.android.track.v4.data.statuswidget.model;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66598a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f66599c;

    public b(String str, String str2, List list) {
        list.getClass();
        this.f66598a = str;
        this.b = str2;
        this.f66599c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f66598a.equals(bVar.f66598a) && this.b.equals(bVar.b) && Intrinsics.e(this.f66599c, bVar.f66599c);
    }

    public final int hashCode() {
        return this.f66599c.hashCode() + w.b(this.f66598a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return a1.m(w.w("IMRatingItems(text=", this.f66598a, ", link=", this.b, ", imageIds="), this.f66599c, ")");
    }
}
