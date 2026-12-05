package in.swiggy.android.utils.toolargetool;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68100a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f68101c;

    public c(String str, int i2, List list) {
        list.getClass();
        this.f68100a = str;
        this.b = i2;
        this.f68101c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f68100a.equals(cVar.f68100a) && this.b == cVar.b && Intrinsics.e(this.f68101c, cVar.f68101c);
    }

    public final int hashCode() {
        return this.f68101c.hashCode() + l.b(this.b, this.f68100a.hashCode() * 31, 31);
    }

    public final String toString() {
        return a1.m(androidx.activity.a.r(this.b, "SizeTree(key=", this.f68100a, ", totalSize=", ", subTrees="), this.f68101c, ")");
    }
}
