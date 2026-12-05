package in.swiggy.android.widget_instamart_item.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.imagecard.ImageCard;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f79039a;
    public final ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f79040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MaterialCardView f79041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageCard f79042e;

    public c0(ViewGroup viewGroup, ImageView imageView, FrameLayout frameLayout, MaterialCardView materialCardView, ImageCard imageCard) {
        this.f79039a = viewGroup;
        this.b = imageView;
        this.f79040c = frameLayout;
        this.f79041d = materialCardView;
        this.f79042e = imageCard;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f79039a;
    }
}
