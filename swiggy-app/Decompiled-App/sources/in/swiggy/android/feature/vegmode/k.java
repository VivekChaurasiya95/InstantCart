package in.swiggy.android.feature.vegmode;

import com.swiggy.assure.v1.x0;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50589a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f50590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f50591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f50592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f50593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f50594g;

    public k(String str, String str2, String str3, ArrayList arrayList, Function0 function0, Function1 function1, Function0 function2) {
        str.getClass();
        str2.getClass();
        this.f50589a = str;
        this.b = str2;
        this.f50590c = str3;
        this.f50591d = arrayList;
        this.f50592e = function0;
        this.f50593f = function1;
        this.f50594g = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f50589a, kVar.f50589a) && Intrinsics.e(this.b, kVar.b) && this.f50590c.equals(kVar.f50590c) && this.f50591d.equals(kVar.f50591d) && this.f50592e.equals(kVar.f50592e) && this.f50593f.equals(kVar.f50593f) && this.f50594g.equals(kVar.f50594g);
    }

    public final int hashCode() {
        return this.f50594g.hashCode() + androidx.activity.a.b(androidx.activity.a.e(this.f50592e, androidx.activity.a.c(this.f50591d, defpackage.w.b(defpackage.w.b(this.f50589a.hashCode() * 31, 31, this.b), 31, this.f50590c), 31), 31), 31, this.f50593f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("Disable(title=", this.f50589a, ", subtitle=", this.b, ", imageUrl=");
        sbW.append(this.f50590c);
        sbW.append(", options=");
        sbW.append(this.f50591d);
        sbW.append(", onDismiss=");
        sbW.append(this.f50592e);
        sbW.append(", optionSelected=");
        sbW.append(this.f50593f);
        sbW.append(", onCtaClick=");
        return x0.o(sbW, this.f50594g, ")");
    }
}
