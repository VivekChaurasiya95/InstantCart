package in.swiggy.android.composer.feature.manageAddress.state;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37979a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.account.g f37982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.account.g f37983f;

    public c(String str, String str2, String str3, String str4, in.swiggy.android.mvvm.viewmodels.account.g gVar, in.swiggy.android.mvvm.viewmodels.account.g gVar2) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f37979a = str;
        this.b = str2;
        this.f37980c = str3;
        this.f37981d = str4;
        this.f37982e = gVar;
        this.f37983f = gVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return Intrinsics.e(this.f37979a, cVar.f37979a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f37980c, cVar.f37980c) && Intrinsics.e(this.f37981d, cVar.f37981d) && this.f37982e == cVar.f37982e && this.f37983f == cVar.f37983f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f37983f.hashCode() + ((this.f37982e.hashCode() + w.b(w.b(w.b(this.f37979a.hashCode() * 31, 31, this.b), 31, this.f37980c), 31, this.f37981d)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DeleteAddressDialogState(title=", this.f37979a, ", message=", this.b, ", positiveTextString=");
        androidx.compose.ui.unit.a.z(sbW, this.f37980c, ", negativeTextString=", this.f37981d, ", onDismiss=");
        sbW.append(this.f37982e);
        sbW.append(", onConfirm=");
        sbW.append(this.f37983f);
        sbW.append(")");
        return sbW.toString();
    }
}
