package in.swiggy.dls.componentkit.checkbox;

import com.swiggy.assure.v1.x0;
import defpackage.h;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f80248a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f80249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsCheckBoxSize f80250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f80251e;

    public a(boolean z, Function0 function0, DlsCheckBoxSize dlsCheckBoxSize, Function1 function1) {
        function0.getClass();
        dlsCheckBoxSize.getClass();
        this.f80248a = z;
        this.b = true;
        this.f80249c = function0;
        this.f80250d = dlsCheckBoxSize;
        this.f80251e = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f80248a == aVar.f80248a && this.b == aVar.b && Intrinsics.e(this.f80249c, aVar.f80249c) && this.f80250d == aVar.f80250d && Intrinsics.e(this.f80251e, aVar.f80251e);
    }

    public final int hashCode() {
        int iHashCode = (this.f80250d.hashCode() + androidx.activity.a.e(this.f80249c, w.c(Boolean.hashCode(this.f80248a) * 31, 31, this.b), 31)) * 31;
        Function1 function1 = this.f80251e;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("DlsCheckBoxDataModel(isChecked=", ", isEnabled=", ", shouldToggleOnClick=", this.f80248a, this.b);
        sbQ.append(this.f80249c);
        sbQ.append(", size=");
        sbQ.append(this.f80250d);
        sbQ.append(", onDlsCheckBoxClicked=");
        return androidx.activity.a.q(sbQ, this.f80251e, ")");
    }

    public /* synthetic */ a(boolean z, DlsCheckBoxSize dlsCheckBoxSize, Function1 function1) {
        this(z, new h(23), dlsCheckBoxSize, function1);
    }
}
