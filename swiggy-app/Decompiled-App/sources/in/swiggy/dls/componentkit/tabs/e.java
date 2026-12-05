package in.swiggy.dls.componentkit.tabs;

import com.swiggy.assure.v1.x0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82133a;
    public final in.swiggy.android.dls.imageloading.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82134c;

    public e(String str, in.swiggy.android.dls.imageloading.a aVar, int i2) {
        str.getClass();
        this.f82133a = str;
        this.b = aVar;
        this.f82134c = i2;
    }

    @Override // in.swiggy.dls.componentkit.tabs.c
    public final int a() {
        return this.f82134c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f82133a, eVar.f82133a) && this.b.equals(eVar.b) && this.f82134c == eVar.f82134c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f82134c) + x0.b(this.b, this.f82133a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Image(assetId=");
        sb.append(this.f82133a);
        sb.append(", imageBuilder=");
        sb.append(this.b);
        sb.append(", placeholder=");
        return androidx.camera.camera2.internal.l.r(sb, this.f82134c, ")");
    }
}
