package in.swiggy.android.widget.delivery.rating.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70232a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f70233c;

    public a(String str, String str2, boolean z) {
        str.getClass();
        this.f70232a = str;
        this.b = str2;
        this.f70233c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f70232a, aVar.f70232a) && this.b.equals(aVar.b) && this.f70233c == aVar.f70233c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f70233c) + w.b(this.f70232a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return w.q(w.w("DispositionToggled(entityId=", this.f70232a, ", dispositionId=", this.b, ", isSelected="), this.f70233c, ")");
    }
}
