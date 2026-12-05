package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.do_component_kit.offerwidget.v1.OfferTabLayoutV1;

/* JADX INFO: loaded from: classes8.dex */
public final class v0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f82674a;
    public final ConstraintLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewPager2 f82675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f82676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f82677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinearLayout f82678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CardContainer f82679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ViewPager2 f82680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DlsTextView f82681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final OfferTabLayoutV1 f82682j;

    public v0(ViewGroup viewGroup, ConstraintLayout constraintLayout, ViewPager2 viewPager2, DlsTextView dlsTextView, DlsTextView dlsTextView2, LinearLayout linearLayout, CardContainer cardContainer, ViewPager2 viewPager3, DlsTextView dlsTextView3, OfferTabLayoutV1 offerTabLayoutV1) {
        this.f82674a = viewGroup;
        this.b = constraintLayout;
        this.f82675c = viewPager2;
        this.f82676d = dlsTextView;
        this.f82677e = dlsTextView2;
        this.f82678f = linearLayout;
        this.f82679g = cardContainer;
        this.f82680h = viewPager3;
        this.f82681i = dlsTextView3;
        this.f82682j = offerTabLayoutV1;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f82674a;
    }
}
