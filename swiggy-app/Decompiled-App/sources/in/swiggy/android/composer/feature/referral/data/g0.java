package in.swiggy.android.composer.feature.referral.data;

import android.content.Context;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReferralState f38215a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f38217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f38218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f38219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f38220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.referral.w f38221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.referral.w f38222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f38223j;

    public g0(ReferralState referralState, String str, String str2, boolean z, String str3, int i2, int i3, in.swiggy.android.referral.w wVar, in.swiggy.android.referral.w wVar2) {
        referralState.getClass();
        str3.getClass();
        this.f38215a = referralState;
        this.b = str;
        this.f38216c = str2;
        this.f38217d = z;
        this.f38218e = str3;
        this.f38219f = i2;
        this.f38220g = i3;
        this.f38221h = wVar;
        this.f38222i = wVar2;
    }

    public final String a(Context context, String str, boolean z) {
        int i2;
        context.getClass();
        int i3 = context.getResources().getDisplayMetrics().widthPixels;
        int i4 = f0.f38212a[this.f38215a.ordinal()];
        if (i4 == 1) {
            int i5 = (int) (i3 * (str.equals(MastheadContactSynWidget.EXPANDED) ? 0.72f : 0.5f));
            if (!z) {
                this.f38223j = i5;
            }
            i2 = i5;
        } else {
            if (i4 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            int i6 = (i3 * 5) / 9;
            this.f38223j = i6;
            i2 = i6;
        }
        return in.swiggy.android.commons.utils.imageutil.g.j(context, str.equals(MastheadContactSynWidget.EXPANDED) ? this.b : this.f38216c, i3, i2, false, true, false, null, false, false, 1920);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            return this.f38215a == g0Var.f38215a && Intrinsics.e(this.b, g0Var.b) && Intrinsics.e(this.f38216c, g0Var.f38216c) && this.f38217d == g0Var.f38217d && this.f38218e.equals(g0Var.f38218e) && this.f38219f == g0Var.f38219f && this.f38220g == g0Var.f38220g && this.f38221h == g0Var.f38221h && this.f38222i == g0Var.f38222i;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f38215a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f38216c;
        return this.f38222i.hashCode() + ((this.f38221h.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f38220g, androidx.camera.camera2.internal.l.b(this.f38219f, defpackage.w.b(defpackage.w.c((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f38217d), 31, this.f38218e), 31), 31), 31, false)) * 31);
    }

    public final String toString() {
        String str = this.f38218e;
        StringBuilder sb = new StringBuilder("ReferralMastheadState(state=");
        sb.append(this.f38215a);
        sb.append(", expandImageId=");
        sb.append(this.b);
        sb.append(", collapseImageId=");
        androidx.compose.ui.unit.a.A(sb, this.f38216c, ", isExpandable=", this.f38217d, ", mastHeadState=");
        androidx.compose.ui.unit.a.y(sb, str, ", collapsedAspectRatio=", this.f38219f, ", expandAspectRatio=");
        sb.append(this.f38220g);
        sb.append(", showFaqIcon=false, logImpressionEvent=");
        sb.append(this.f38221h);
        sb.append(", logClickEvent=");
        sb.append(this.f38222i);
        sb.append(")");
        return sb.toString();
    }
}
