package in.swiggy.android.composer.feature.referral.data;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38306a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f38308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f38310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.pnrscan_kit.l f38311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f38312h;

    public w0(String str, String str2, String str3, int i2, String str4, List list, in.swiggy.android.pnrscan_kit.l lVar) {
        list.getClass();
        this.f38306a = str;
        this.b = str2;
        this.f38307c = str3;
        this.f38308d = i2;
        this.f38309e = str4;
        this.f38310f = list;
        this.f38311g = lVar;
        this.f38312h = LazyKt.lazy(new in.swiggy.android.compose.search.screen.m(19));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w0) {
            w0 w0Var = (w0) obj;
            return this.f38306a.equals(w0Var.f38306a) && this.b.equals(w0Var.b) && this.f38307c.equals(w0Var.f38307c) && this.f38308d == w0Var.f38308d && this.f38309e.equals(w0Var.f38309e) && Intrinsics.e(this.f38310f, w0Var.f38310f) && this.f38311g == w0Var.f38311g;
        }
        return false;
    }

    public final int hashCode() {
        return this.f38311g.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.f38308d, defpackage.w.b(defpackage.w.b(this.f38306a.hashCode() * 31, 31, this.b), 31, this.f38307c), 31), 31, this.f38309e), 31, this.f38310f);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ReferralsDataState(title=", this.f38306a, ", subTitle=", this.b, ", link=");
        androidx.compose.ui.unit.a.y(sbW, this.f38307c, ", pageSize=", this.f38308d, ", expandCTA=");
        androidx.activity.a.A(sbW, this.f38309e, ", list=", this.f38310f, ", logImpressionEvent=");
        sbW.append(this.f38311g);
        sbW.append(")");
        return sbW.toString();
    }
}
