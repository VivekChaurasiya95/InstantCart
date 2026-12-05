package in.swiggy.address.formV2.statemanagers;

import defpackage.w;
import in.swiggy.android.dls.icon.Icon;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Icon f28050a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28052d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f28053e;

    public l(Icon icon, String str, String str2, String str3, e0 e0Var) {
        icon.getClass();
        str.getClass();
        this.f28050a = icon;
        this.b = str;
        this.f28051c = str2;
        this.f28052d = str3;
        this.f28053e = e0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            return this.f28050a == lVar.f28050a && Intrinsics.e(this.b, lVar.b) && this.f28051c.equals(lVar.f28051c) && this.f28052d.equals(lVar.f28052d) && this.f28053e == lVar.f28053e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f28053e.hashCode() + w.b(w.b(w.b((this.f28050a.hashCode() + 1484296094) * 31, 31, this.b), 31, this.f28051c), 31, this.f28052d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SaveAddressDialogState(title=Confirm Details, addressIcon=");
        sb.append(this.f28050a);
        sb.append(", addressName=");
        sb.append(this.b);
        sb.append(", fullAddress=");
        androidx.compose.ui.unit.a.z(sb, this.f28051c, ", receiverDetails=", this.f28052d, ", isSaving=");
        sb.append(this.f28053e);
        sb.append(")");
        return sb.toString();
    }
}
