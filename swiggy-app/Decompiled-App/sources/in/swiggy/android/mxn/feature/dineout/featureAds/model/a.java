package in.swiggy.android.mxn.feature.dineout.featureAds.model;

import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import com.appsflyer.internal.k;
import defpackage.w;
import in.swiggy.android.tejas.commons.container.model.ContainerAnimation;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58561a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ContainerAnimation f58562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f58563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f58564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ContainerStyleV2 f58565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f58566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f58567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.a f58568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f58569j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f58570k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f58571l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f58572m;
    public final boolean n;

    public a(int i2, f fVar, ContainerAnimation containerAnimation, int i3, int i4, ContainerStyleV2 containerStyleV2, boolean z, Integer num, in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.a aVar, ObservableBoolean observableBoolean, ObservableBoolean observableBoolean2, ObservableBoolean observableBoolean3, boolean z2, boolean z3) {
        this.f58561a = i2;
        this.b = fVar;
        this.f58562c = containerAnimation;
        this.f58563d = i3;
        this.f58564e = i4;
        this.f58565f = containerStyleV2;
        this.f58566g = z;
        this.f58567h = num;
        this.f58568i = aVar;
        this.f58569j = observableBoolean;
        this.f58570k = observableBoolean2;
        this.f58571l = observableBoolean3;
        this.f58572m = z2;
        this.n = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f58561a == aVar.f58561a && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f58562c, aVar.f58562c) && this.f58563d == aVar.f58563d && this.f58564e == aVar.f58564e && Intrinsics.e(this.f58565f, aVar.f58565f) && this.f58566g == aVar.f58566g && Intrinsics.e(this.f58567h, aVar.f58567h) && this.f58568i == aVar.f58568i && Intrinsics.e(this.f58569j, aVar.f58569j) && Intrinsics.e(this.f58570k, aVar.f58570k) && this.f58571l == aVar.f58571l && this.f58572m == aVar.f58572m && this.n == aVar.n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f58561a) * 31;
        f fVar = this.b;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        ContainerAnimation containerAnimation = this.f58562c;
        int iB = l.b(this.f58564e, l.b(this.f58563d, (iHashCode2 + (containerAnimation == null ? 0 : containerAnimation.hashCode())) * 31, 31), 31);
        ContainerStyleV2 containerStyleV2 = this.f58565f;
        int iC = w.c((iB + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31, 31, this.f58566g);
        Integer num = this.f58567h;
        int iHashCode3 = (this.f58568i.hashCode() + ((iC + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        ObservableBoolean observableBoolean = this.f58569j;
        int iHashCode4 = (iHashCode3 + (observableBoolean == null ? 0 : observableBoolean.hashCode())) * 31;
        ObservableBoolean observableBoolean2 = this.f58570k;
        return Boolean.hashCode(this.n) + w.c((this.f58571l.hashCode() + ((iHashCode4 + (observableBoolean2 != null ? observableBoolean2.hashCode() : 0)) * 31)) * 31, 31, this.f58572m);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimatedFeaturedDineoutRXDataModel(itemSize=");
        sb.append(this.f58561a);
        sb.append(", dotIndicatorDataModel=");
        sb.append(this.b);
        sb.append(", animation=");
        sb.append(this.f58562c);
        sb.append(", viewPagerWidth=");
        sb.append(this.f58563d);
        sb.append(", viewPagerHeight=");
        sb.append(this.f58564e);
        sb.append(", style=");
        sb.append(this.f58565f);
        sb.append(", autoScrollEnable=");
        sb.append(this.f58566g);
        sb.append(", autoScrollDurationInSec=");
        sb.append(this.f58567h);
        sb.append(", sendDWImpression=");
        sb.append(this.f58568i);
        sb.append(", viewVisibilityEvent=");
        sb.append(this.f58569j);
        sb.append(", stopAutoScroll=");
        sb.append(this.f58570k);
        sb.append(", isViewHidden=");
        sb.append(this.f58571l);
        sb.append(", isHapticEnabled=");
        return k.k(sb, this.f58572m, ", hideLeftPeek=", this.n, ")");
    }
}
