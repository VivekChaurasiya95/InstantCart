package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.ComposeView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class d1 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f80416a;
    public final CardContainer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinearLayout f80417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AppCompatImageView f80418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CardContainer f80419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DLSLottieAnimationView f80420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinearLayout f80421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearLayout f80422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearLayout f80423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ComposeView f80424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ComposeView f80425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsTextView f80426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DlsTextView f80427m;

    public d1(ViewGroup viewGroup, CardContainer cardContainer, LinearLayout linearLayout, AppCompatImageView appCompatImageView, CardContainer cardContainer2, DLSLottieAnimationView dLSLottieAnimationView, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, ComposeView composeView, ComposeView composeView2, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        this.f80416a = viewGroup;
        this.b = cardContainer;
        this.f80417c = linearLayout;
        this.f80418d = appCompatImageView;
        this.f80419e = cardContainer2;
        this.f80420f = dLSLottieAnimationView;
        this.f80421g = linearLayout2;
        this.f80422h = linearLayout3;
        this.f80423i = linearLayout4;
        this.f80424j = composeView;
        this.f80425k = composeView2;
        this.f80426l = dlsTextView;
        this.f80427m = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80416a;
    }
}
