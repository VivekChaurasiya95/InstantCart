package in.swiggy.android.widget.clustercard.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.clustercard.itemwidget.ItemPassClusterCardComponent;
import in.swiggy.android.widget.instamart.item.component.ValuePerceptionItem;
import in.swiggy.dls.im.componentkit.items.productRating.IMProductRating;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69284a = 0;
    public final AddItemButtonV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f69285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f69286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f69287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DlsTextView f69288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f69289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ViewGroup f69290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f69291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AppCompatImageView f69292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final View f69293k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f69294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DlsTextView f69295m;

    public d(ValuePerceptionItem valuePerceptionItem, AddItemButtonV2 addItemButtonV2, DlsTextView dlsTextView, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, DlsTextView dlsTextView2, DlsTextView dlsTextView3, AppCompatImageView appCompatImageView3, DlsTextView dlsTextView4, DlsTextView dlsTextView5, IMProductRating iMProductRating, DlsTextView dlsTextView6) {
        this.f69290h = valuePerceptionItem;
        this.b = addItemButtonV2;
        this.f69285c = dlsTextView;
        this.f69291i = appCompatImageView;
        this.f69292j = appCompatImageView2;
        this.f69286d = dlsTextView2;
        this.f69287e = dlsTextView3;
        this.f69293k = appCompatImageView3;
        this.f69288f = dlsTextView4;
        this.f69289g = dlsTextView5;
        this.f69294l = iMProductRating;
        this.f69295m = dlsTextView6;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f69284a;
        ViewGroup viewGroup = this.f69290h;
        switch (i2) {
            case 0:
                return (ItemPassClusterCardComponent) viewGroup;
            default:
                return (ValuePerceptionItem) viewGroup;
        }
    }

    public d(ItemPassClusterCardComponent itemPassClusterCardComponent, AddItemButtonV2 addItemButtonV2, ImageCard imageCard, DLSLottieAnimationView dLSLottieAnimationView, ConstraintLayout constraintLayout, View view, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsStrikethroughTextView dlsStrikethroughTextView, DlsTextView dlsTextView3, DlsTextView dlsTextView4, DlsTextView dlsTextView5) {
        this.f69290h = itemPassClusterCardComponent;
        this.b = addItemButtonV2;
        this.f69291i = imageCard;
        this.f69292j = dLSLottieAnimationView;
        this.f69293k = constraintLayout;
        this.f69294l = view;
        this.f69285c = dlsTextView;
        this.f69286d = dlsTextView2;
        this.f69295m = dlsStrikethroughTextView;
        this.f69287e = dlsTextView3;
        this.f69288f = dlsTextView4;
        this.f69289g = dlsTextView5;
    }
}
