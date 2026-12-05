package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import in.swiggy.dls.im.componentkit.items.MaxSaverPrice;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaxSaverPrice f83634a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f83635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f83636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextView f83637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f83638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextView f83639g;

    public e(MaxSaverPrice maxSaverPrice, View view, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, TextView textView3) {
        this.f83634a = maxSaverPrice;
        this.b = view;
        this.f83635c = imageView;
        this.f83636d = imageView2;
        this.f83637e = textView;
        this.f83638f = textView2;
        this.f83639g = textView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83634a;
    }
}
