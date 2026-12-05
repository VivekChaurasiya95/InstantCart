package in.swiggy.android.crosspollination.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39200a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f39201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f39202d;

    public /* synthetic */ c(int i2, String str, String str2, Long l2, Long l3) {
        if ((i2 & 1) == 0) {
            this.f39200a = null;
        } else {
            this.f39200a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f39201c = null;
        } else {
            this.f39201c = l2;
        }
        if ((i2 & 8) == 0) {
            this.f39202d = null;
        } else {
            this.f39202d = l3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f39200a, cVar.f39200a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f39201c, cVar.f39201c) && Intrinsics.e(this.f39202d, cVar.f39202d);
    }

    public final int hashCode() {
        String str = this.f39200a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.f39201c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.f39202d;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CrossPollinationTimeStamps(tabIdentifier=", this.f39200a, ", tabName=", this.b, ", hpTakeoverLastShownTime=");
        sbW.append(this.f39201c);
        sbW.append(", bbPopupLastShownTime=");
        sbW.append(this.f39202d);
        sbW.append(")");
        return sbW.toString();
    }

    public c(String str, String str2, Long l2, Long l3) {
        this.f39200a = str;
        this.b = str2;
        this.f39201c = l2;
        this.f39202d = l3;
    }
}
