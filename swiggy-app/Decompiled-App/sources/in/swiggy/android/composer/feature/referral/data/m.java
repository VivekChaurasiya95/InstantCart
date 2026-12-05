package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38251a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f38252c;

    public m(String str, String str2, Function0 function0) {
        str.getClass();
        str2.getClass();
        this.f38251a = str;
        this.b = str2;
        this.f38252c = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f38251a, mVar.f38251a) && Intrinsics.e(this.b, mVar.b) && this.f38252c.equals(mVar.f38252c);
    }

    public final int hashCode() {
        return this.f38252c.hashCode() + defpackage.w.b(this.f38251a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return com.swiggy.assure.v1.x0.o(defpackage.w.w("FAQState(title=", this.f38251a, ", description=", this.b, ", logClickFaqEvent="), this.f38252c, ")");
    }
}
