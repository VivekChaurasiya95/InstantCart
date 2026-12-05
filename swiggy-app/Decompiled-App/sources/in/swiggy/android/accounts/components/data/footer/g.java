package in.swiggy.android.accounts.components.data.footer;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29291a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29293d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f29294e;

    public g(boolean z, String str, String str2, String str3, Function0 function0) {
        str.getClass();
        str3.getClass();
        function0.getClass();
        this.f29291a = z;
        this.b = str;
        this.f29292c = str2;
        this.f29293d = str3;
        this.f29294e = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f29291a == gVar.f29291a && Intrinsics.e(this.b, gVar.b) && this.f29292c.equals(gVar.f29292c) && Intrinsics.e(this.f29293d, gVar.f29293d) && Intrinsics.e(this.f29294e, gVar.f29294e);
    }

    public final int hashCode() {
        return this.f29294e.hashCode() + w.b(w.b(w.b(Boolean.hashCode(this.f29291a) * 31, 31, this.b), 31, this.f29292c), 31, this.f29293d);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("RetryUIState(showDivider=", ", retryTextTitle=", this.b, this.f29291a, ", retryText=");
        androidx.compose.ui.unit.a.z(sbH, this.f29292c, ", retryButtonText=", this.f29293d, ", retryClickAction=");
        return x0.o(sbH, this.f29294e, ")");
    }
}
