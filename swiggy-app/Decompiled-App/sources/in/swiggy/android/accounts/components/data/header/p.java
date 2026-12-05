package in.swiggy.android.accounts.components.data.header;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29368a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f29369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f29370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f29371e;

    public p(int i2, String str, Function0 function0, Function1 function1, Function1 function2) {
        str.getClass();
        this.f29368a = i2;
        this.b = str;
        this.f29369c = function0;
        this.f29370d = function1;
        this.f29371e = function2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f29368a == pVar.f29368a && Intrinsics.e(this.b, pVar.b) && this.f29369c.equals(pVar.f29369c) && this.f29370d.equals(pVar.f29370d) && this.f29371e.equals(pVar.f29371e);
    }

    public final int hashCode() {
        return this.f29371e.hashCode() + androidx.activity.a.b(androidx.activity.a.e(this.f29369c, defpackage.w.b(Integer.hashCode(this.f29368a) * 31, 31, this.b), 31), 31, this.f29370d);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f29368a, "SuperDropDownItem(iconDrawable=", ", title=", this.b, ", clickAction=");
        sbN.append(this.f29369c);
        sbN.append(", onImpression=");
        sbN.append(this.f29370d);
        sbN.append(", onClick=");
        return androidx.activity.a.q(sbN, this.f29371e, ")");
    }
}
