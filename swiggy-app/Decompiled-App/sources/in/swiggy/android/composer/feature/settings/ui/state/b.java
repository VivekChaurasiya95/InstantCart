package in.swiggy.android.composer.feature.settings.ui.state;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f38889a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f38893f;

    public b(String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        this.f38889a = z;
        this.b = z2;
        this.f38890c = str;
        this.f38891d = z3;
        this.f38892e = str2;
        this.f38893f = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f38889a == bVar.f38889a && this.b == bVar.b && Intrinsics.e(this.f38890c, bVar.f38890c) && this.f38891d == bVar.f38891d && Intrinsics.e(this.f38892e, bVar.f38892e) && Intrinsics.e(this.f38893f, bVar.f38893f);
    }

    public final int hashCode() {
        int iC = w.c(Boolean.hashCode(this.f38889a) * 31, 31, this.b);
        String str = this.f38890c;
        return this.f38893f.hashCode() + w.b(w.c((iC + (str == null ? 0 : str.hashCode())) * 31, 31, this.f38891d), 31, this.f38892e);
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("DeleteUserAccountState(shouldShowDeleteActionDialog=", ", shouldShowErrorMessage=", ", errorMessage=", this.f38889a, this.b);
        androidx.compose.ui.unit.a.A(sbQ, this.f38890c, ", shouldShowAccountScreen=", this.f38891d, ", deleteDialogTitle=");
        return l.w(sbQ, this.f38892e, ", deleteDialogMessage=", this.f38893f, ")");
    }
}
