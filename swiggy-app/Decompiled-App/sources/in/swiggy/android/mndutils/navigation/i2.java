package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57299a;
    public final BusinessLine b;

    public i2(BusinessLine businessLine, String str) {
        str.getClass();
        businessLine.getClass();
        this.f57299a = str;
        this.b = businessLine;
    }

    public final BusinessLine a() {
        return this.b;
    }

    public final String b() {
        return this.f57299a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i2)) {
            return false;
        }
        i2 i2Var = (i2) obj;
        return Intrinsics.e(this.f57299a, i2Var.f57299a) && this.b == i2Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57299a.hashCode() * 31);
    }

    public final String toString() {
        return "OpenVoiceSearchHalfCard(source=" + this.f57299a + ", businessLine=" + this.b + ")";
    }

    public /* synthetic */ i2(String str) {
        this(BusinessLine.Food, str);
    }
}
