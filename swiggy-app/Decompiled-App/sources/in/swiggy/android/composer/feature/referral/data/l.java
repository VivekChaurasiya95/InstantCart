package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38246a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f38248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f38249e;

    public /* synthetic */ l(String str, String str2, String str3) {
        this(str, str2, str3, new in.swiggy.android.compose.search.screen.m(11), new in.swiggy.android.compose.search.screen.m(12));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f38246a, lVar.f38246a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f38247c, lVar.f38247c) && Intrinsics.e(this.f38248d, lVar.f38248d) && Intrinsics.e(this.f38249e, lVar.f38249e);
    }

    public final int hashCode() {
        return this.f38249e.hashCode() + androidx.activity.a.e(this.f38248d, defpackage.w.b(defpackage.w.b(this.f38246a.hashCode() * 31, 31, this.b), 31, this.f38247c), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ErrorModel(title=", this.f38246a, ", description=", this.b, ", cta=");
        sbW.append(this.f38247c);
        sbW.append(", logImpressionErrorContact=");
        sbW.append(this.f38248d);
        sbW.append(", logClickErrorContact=");
        return com.swiggy.assure.v1.x0.o(sbW, this.f38249e, ")");
    }

    public l(String str, String str2, String str3, Function0 function0, Function0 function1) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f38246a = str;
        this.b = str2;
        this.f38247c = str3;
        this.f38248d = function0;
        this.f38249e = function1;
    }
}
