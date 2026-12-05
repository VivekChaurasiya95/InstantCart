package in.swiggy.android.overlays.preSearchOverlay;

import defpackage.w;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61442a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61444d;

    public d(int i2, String str, String str2, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.f61442a = str;
        this.b = arrayList;
        this.f61443c = str2;
        this.f61444d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f61442a, dVar.f61442a) && this.b.equals(dVar.b) && Intrinsics.e(this.f61443c, dVar.f61443c) && this.f61444d == dVar.f61444d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f61444d) + w.b(androidx.activity.a.c(this.b, this.f61442a.hashCode() * 31, 31), 31, this.f61443c);
    }

    public final String toString() {
        return "PreSearchSuggestions(title=" + this.f61442a + ", suggestions=" + this.b + ", businessLineName=" + this.f61443c + ", suggestionTextTruncateLimit=" + this.f61444d + ")";
    }
}
