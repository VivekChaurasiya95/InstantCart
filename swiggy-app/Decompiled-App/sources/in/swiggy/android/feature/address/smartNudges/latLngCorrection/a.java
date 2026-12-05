package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import defpackage.w;
import in.swiggy.android.composer.feature.referral.ui.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47681a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f47684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t f47685f;

    public a(String str, String str2, String str3, String str4, h hVar, t tVar) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f47681a = str;
        this.b = str2;
        this.f47682c = str3;
        this.f47683d = str4;
        this.f47684e = hVar;
        this.f47685f = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return Intrinsics.e(this.f47681a, aVar.f47681a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f47682c, aVar.f47682c) && Intrinsics.e(this.f47683d, aVar.f47683d) && this.f47684e == aVar.f47684e && this.f47685f == aVar.f47685f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f47685f.hashCode() + ((this.f47684e.hashCode() + w.b(w.b(w.b(this.f47681a.hashCode() * 31, 31, this.b), 31, this.f47682c), 31, this.f47683d)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ErrorState(title=", this.f47681a, ", description=", this.b, ", positiveText=");
        androidx.compose.ui.unit.a.z(sbW, this.f47682c, ", negativeText=", this.f47683d, ", onPositiveAction=");
        sbW.append(this.f47684e);
        sbW.append(", onNegativeAction=");
        sbW.append(this.f47685f);
        sbW.append(")");
        return sbW.toString();
    }
}
