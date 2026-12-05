package in.swiggy.android.header_widget.data;

import androidx.appcompat.widget.a1;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51807a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f51808c;

    public b(String str, String str2, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f51807a = str;
        this.b = str2;
        this.f51808c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f51807a, bVar.f51807a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f51808c, bVar.f51808c);
    }

    public final int hashCode() {
        return this.f51808c.hashCode() + w.b(this.f51807a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return a1.m(w.w("GlobalPMMStoryData(lottieUrl=", this.f51807a, ", backgroundImageUrl=", this.b, ", dynamicInfoV2="), this.f51808c, ")");
    }
}
