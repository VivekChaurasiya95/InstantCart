package in.swiggy.android.track.v4.data.trackactions;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66750a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f66751c;

    public k(String str, String str2, List list) {
        str2.getClass();
        list.getClass();
        this.f66750a = str;
        this.b = str2;
        this.f66751c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f66750a.equals(kVar.f66750a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f66751c, kVar.f66751c);
    }

    public final int hashCode() {
        return this.f66751c.hashCode() + w.b(this.f66750a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return a1.m(w.w("TrackActionScreenToolbarUIState(title=", this.f66750a, ", orderId=", this.b, ", pills="), this.f66751c, ")");
    }
}
