package in.swiggy.android.mndutils.interfaces;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.AdditionalInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AdditionalInfo f57138a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f57139c;

    public h(AdditionalInfo additionalInfo, String str, BusinessLine businessLine) {
        additionalInfo.getClass();
        str.getClass();
        businessLine.getClass();
        this.f57138a = additionalInfo;
        this.b = str;
        this.f57139c = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f57138a, hVar.f57138a) && Intrinsics.e(this.b, hVar.b) && this.f57139c == hVar.f57139c;
    }

    public final int hashCode() {
        return this.f57139c.hashCode() + defpackage.w.b(this.f57138a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "LaunchAdditionalInfoHalfCard(additionalInfo=" + this.f57138a + ", screenName=" + this.b + ", businessLine=" + this.f57139c + ")";
    }
}
