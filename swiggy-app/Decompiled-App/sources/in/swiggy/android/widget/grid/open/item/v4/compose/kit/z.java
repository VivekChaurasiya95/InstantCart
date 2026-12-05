package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72730a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OpenItemV4Classifier f72732d;

    public z(String str, boolean z, boolean z2, OpenItemV4Classifier openItemV4Classifier) {
        str.getClass();
        this.f72730a = str;
        this.b = z;
        this.f72731c = z2;
        this.f72732d = openItemV4Classifier;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.e(this.f72730a, zVar.f72730a) && this.b == zVar.b && this.f72731c == zVar.f72731c && this.f72732d == zVar.f72732d;
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c(this.f72730a.hashCode() * 31, 31, this.b), 31, this.f72731c);
        OpenItemV4Classifier openItemV4Classifier = this.f72732d;
        return iC + (openItemV4Classifier == null ? 0 : openItemV4Classifier.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("OpenItemV4ProductInfoUiModel(description=", this.f72730a, ", isRxRequired=", this.b, ", isKycRequired=");
        sbR.append(this.f72731c);
        sbR.append(", classifier=");
        sbR.append(this.f72732d);
        sbR.append(")");
        return sbR.toString();
    }
}
