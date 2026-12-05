package in.swiggy.android.composer.feature.referral.data;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38303a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f38304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f38305d;

    public w(String str, ArrayList arrayList, Function0 function0) {
        str.getClass();
        this.f38303a = str;
        this.b = arrayList;
        this.f38304c = function0;
        this.f38305d = LazyKt.lazy(new in.swiggy.android.compose.search.screen.m(14));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f38303a, wVar.f38303a) && this.b.equals(wVar.b) && this.f38304c.equals(wVar.f38304c);
    }

    public final int hashCode() {
        return this.f38304c.hashCode() + androidx.activity.a.c(this.b, this.f38303a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralFAQState(title=");
        sb.append(this.f38303a);
        sb.append(", faqList=");
        sb.append(this.b);
        sb.append(", logImpressionEvent=");
        return com.swiggy.assure.v1.x0.o(sb, this.f38304c, ")");
    }
}
