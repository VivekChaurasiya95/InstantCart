package in.swiggy.android.composer.feature.referral.data;

import android.content.Context;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReferralState f38169a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f38172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f38173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f38174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f38175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.referral.j0 f38176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.referral.j0 f38177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f38178k;

    public c1(ReferralState referralState, String str, String str2, boolean z, String str3, int i2, int i3, boolean z2, in.swiggy.android.referral.j0 j0Var, in.swiggy.android.referral.j0 j0Var2) {
        referralState.getClass();
        str3.getClass();
        this.f38169a = referralState;
        this.b = str;
        this.f38170c = str2;
        this.f38171d = z;
        this.f38172e = str3;
        this.f38173f = i2;
        this.f38174g = i3;
        this.f38175h = z2;
        this.f38176i = j0Var;
        this.f38177j = j0Var2;
    }

    public final String a(Context context, String str, boolean z) {
        int i2;
        context.getClass();
        str.getClass();
        int i3 = context.getResources().getDisplayMetrics().widthPixels;
        int i4 = b1.f38159a[this.f38169a.ordinal()];
        if (i4 == 1) {
            int i5 = (int) (i3 * (str.equals(MastheadContactSynWidget.EXPANDED) ? 0.616f : 0.5f));
            if (!z) {
                this.f38178k = i5;
            }
            i2 = i5;
        } else {
            if (i4 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            int i6 = (i3 * 5) / 9;
            this.f38178k = i6;
            i2 = i6;
        }
        return in.swiggy.android.commons.utils.imageutil.g.j(context, str.equals(MastheadContactSynWidget.EXPANDED) ? this.b : this.f38170c, i3, i2, false, true, false, BusinessLine.Food, false, false, 1664);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c1) {
            c1 c1Var = (c1) obj;
            return this.f38169a == c1Var.f38169a && Intrinsics.e(this.b, c1Var.b) && Intrinsics.e(this.f38170c, c1Var.f38170c) && this.f38171d == c1Var.f38171d && Intrinsics.e(this.f38172e, c1Var.f38172e) && this.f38173f == c1Var.f38173f && this.f38174g == c1Var.f38174g && this.f38175h == c1Var.f38175h && this.f38176i == c1Var.f38176i && this.f38177j == c1Var.f38177j;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f38169a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f38170c;
        return this.f38177j.hashCode() + ((this.f38176i.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f38174g, androidx.camera.camera2.internal.l.b(this.f38173f, defpackage.w.b(defpackage.w.c((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f38171d), 31, this.f38172e), 31), 31), 31, this.f38175h)) * 31);
    }

    public final String toString() {
        String str = this.f38172e;
        StringBuilder sb = new StringBuilder("SnaccReferralMastheadState(state=");
        sb.append(this.f38169a);
        sb.append(", expandImageId=");
        sb.append(this.b);
        sb.append(", collapseImageId=");
        androidx.compose.ui.unit.a.A(sb, this.f38170c, ", isExpandable=", this.f38171d, ", mastHeadState=");
        androidx.compose.ui.unit.a.y(sb, str, ", collapsedAspectRatio=", this.f38173f, ", expandAspectRatio=");
        com.swiggy.gandalf.widgets.v2.h.B(sb, this.f38174g, ", showFaqIcon=", this.f38175h, ", logImpressionEvent=");
        sb.append(this.f38176i);
        sb.append(", logClickEvent=");
        sb.append(this.f38177j);
        sb.append(")");
        return sb.toString();
    }
}
