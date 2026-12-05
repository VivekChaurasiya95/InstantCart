package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.feature.menuprogressbar.model.InlineImage;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class q9 implements r9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35464a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MenuOfferProgressMilestone f35467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MenuOfferProgressMilestone f35468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final InlineImage f35469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InlineImage f35470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35471i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f35472j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f35473k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f35474l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f35475m;
    public final List n;
    public final List o;

    public q9(String str, String str2, int i2, int i3, MenuOfferProgressMilestone menuOfferProgressMilestone, MenuOfferProgressMilestone menuOfferProgressMilestone2, InlineImage inlineImage, InlineImage inlineImage2, boolean z, int i4, int i5, boolean z2, boolean z3, EmptyList emptyList, List list) {
        str2.getClass();
        menuOfferProgressMilestone.getClass();
        menuOfferProgressMilestone2.getClass();
        emptyList.getClass();
        list.getClass();
        this.f35464a = str;
        this.b = str2;
        this.f35465c = i2;
        this.f35466d = i3;
        this.f35467e = menuOfferProgressMilestone;
        this.f35468f = menuOfferProgressMilestone2;
        this.f35469g = inlineImage;
        this.f35470h = inlineImage2;
        this.f35471i = z;
        this.f35472j = i4;
        this.f35473k = i5;
        this.f35474l = z2;
        this.f35475m = z3;
        this.n = emptyList;
        this.o = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q9)) {
            return false;
        }
        q9 q9Var = (q9) obj;
        return this.f35464a.equals(q9Var.f35464a) && Intrinsics.e(this.b, q9Var.b) && this.f35465c == q9Var.f35465c && this.f35466d == q9Var.f35466d && this.f35467e == q9Var.f35467e && this.f35468f == q9Var.f35468f && Intrinsics.e(this.f35469g, q9Var.f35469g) && Intrinsics.e(this.f35470h, q9Var.f35470h) && this.f35471i == q9Var.f35471i && this.f35472j == q9Var.f35472j && this.f35473k == q9Var.f35473k && this.f35474l == q9Var.f35474l && this.f35475m == q9Var.f35475m && Intrinsics.e(this.n, q9Var.n) && Intrinsics.e(this.o, q9Var.o);
    }

    public final int hashCode() {
        int iHashCode = (this.f35468f.hashCode() + ((this.f35467e.hashCode() + androidx.camera.camera2.internal.l.b(this.f35466d, androidx.camera.camera2.internal.l.b(this.f35465c, defpackage.w.b(this.f35464a.hashCode() * 31, 31, this.b), 31), 31)) * 31)) * 31;
        InlineImage inlineImage = this.f35469g;
        int iHashCode2 = (iHashCode + (inlineImage == null ? 0 : inlineImage.hashCode())) * 31;
        InlineImage inlineImage2 = this.f35470h;
        return this.o.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f35473k, androidx.camera.camera2.internal.l.b(this.f35472j, defpackage.w.c((iHashCode2 + (inlineImage2 != null ? inlineImage2.hashCode() : 0)) * 31, 31, this.f35471i), 31), 31), 31, this.f35474l), 31, this.f35475m), 31, this.n);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OfferProgress(header=", this.f35464a, ", subHeader=", this.b, ", progress=");
        androidx.camera.camera2.internal.l.B(this.f35465c, this.f35466d, ", previousProgress=", ", milestone=", sbW);
        sbW.append(this.f35467e);
        sbW.append(", previousMilestone=");
        sbW.append(this.f35468f);
        sbW.append(", headerImage=");
        sbW.append(this.f35469g);
        sbW.append(", subHeaderImage=");
        sbW.append(this.f35470h);
        sbW.append(", isForwardProgress=");
        com.swiggy.gandalf.widgets.v2.h.C(sbW, this.f35471i, ", unlockRequestKey=", this.f35472j, ", unlockAnimationRequestKey=");
        com.swiggy.gandalf.widgets.v2.h.B(sbW, this.f35473k, ", isBackendForwardProgress=", this.f35474l, ", isInitialPresentation=");
        com.airbnb.lottie.compose.a.z(sbW, this.f35475m, ", headerEmphasizedRanges=", this.n, ", subHeaderEmphasizedRanges=");
        return androidx.appcompat.widget.a1.m(sbW, this.o, ")");
    }
}
