package in.swiggy.android.widget_instamart_item.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f79034a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageCard f79035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CardView f79036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f79037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.blpathways.databinding.h f79038f;

    public c(ViewGroup viewGroup, DlsTextView dlsTextView, ImageCard imageCard, CardView cardView, DlsTextView dlsTextView2, in.swiggy.android.blpathways.databinding.h hVar) {
        this.f79034a = viewGroup;
        this.b = dlsTextView;
        this.f79035c = imageCard;
        this.f79036d = cardView;
        this.f79037e = dlsTextView2;
        this.f79038f = hVar;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f79034a;
    }
}
