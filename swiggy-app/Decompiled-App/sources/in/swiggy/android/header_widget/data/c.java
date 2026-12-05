package in.swiggy.android.header_widget.data;

import android.graphics.drawable.Drawable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51809a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Drawable f51810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f51811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f51812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f51813f;

    public c(String str, String str2, Drawable drawable, boolean z, int i2, Integer num) {
        str.getClass();
        str2.getClass();
        this.f51809a = str;
        this.b = str2;
        this.f51810c = drawable;
        this.f51811d = z;
        this.f51812e = i2;
        this.f51813f = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f51809a, cVar.f51809a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f51810c, cVar.f51810c) && this.f51811d == cVar.f51811d && this.f51812e == cVar.f51812e && Intrinsics.e(this.f51813f, cVar.f51813f);
    }

    public final int hashCode() {
        int iB = w.b(this.f51809a.hashCode() * 31, 31, this.b);
        Drawable drawable = this.f51810c;
        int iB2 = l.b(this.f51812e, w.c((iB + (drawable == null ? 0 : drawable.hashCode())) * 31, 31, this.f51811d), 31);
        Integer num = this.f51813f;
        return iB2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("GlobalPMMSurgeData(headerText=", this.f51809a, ", subText=", this.b, ", icon=");
        sbW.append(this.f51810c);
        sbW.append(", skipAnimation=");
        sbW.append(this.f51811d);
        sbW.append(", animationKey=");
        sbW.append(this.f51812e);
        sbW.append(", iconTintColor=");
        sbW.append(this.f51813f);
        sbW.append(")");
        return sbW.toString();
    }
}
