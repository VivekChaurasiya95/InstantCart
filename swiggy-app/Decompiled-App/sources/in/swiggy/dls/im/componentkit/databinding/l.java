package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f83671a;
    public final DlsTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageCard f83672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CardView f83673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f83674e;

    public l(ViewGroup viewGroup, DlsTextView dlsTextView, ImageCard imageCard, CardView cardView, DlsTextView dlsTextView2) {
        this.f83671a = viewGroup;
        this.b = dlsTextView;
        this.f83672c = imageCard;
        this.f83673d = cardView;
        this.f83674e = dlsTextView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83671a;
    }
}
