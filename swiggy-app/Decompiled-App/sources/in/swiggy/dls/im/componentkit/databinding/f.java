package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.im.componentkit.items.MaxSaverPriceV2;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaxSaverPriceV2 f83640a;
    public final ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f83641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f83642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f83643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f83644f;

    public f(MaxSaverPriceV2 maxSaverPriceV2, ImageView imageView, ImageView imageView2, DlsTextView dlsTextView, TextView textView, TextView textView2) {
        this.f83640a = maxSaverPriceV2;
        this.b = imageView;
        this.f83641c = imageView2;
        this.f83642d = dlsTextView;
        this.f83643e = textView;
        this.f83644f = textView2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83640a;
    }
}
