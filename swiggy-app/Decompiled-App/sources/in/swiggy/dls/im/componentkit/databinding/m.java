package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.imageview.ShapeableImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f83675a;
    public final ShapeableImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MaterialCardView f83676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MaterialCardView f83677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MaterialCardView f83678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ShapeableImageView f83679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ShapeableImageView f83680g;

    public m(ViewGroup viewGroup, ShapeableImageView shapeableImageView, MaterialCardView materialCardView, MaterialCardView materialCardView2, MaterialCardView materialCardView3, ShapeableImageView shapeableImageView2, ShapeableImageView shapeableImageView3) {
        this.f83675a = viewGroup;
        this.b = shapeableImageView;
        this.f83676c = materialCardView;
        this.f83677d = materialCardView2;
        this.f83678e = materialCardView3;
        this.f83679f = shapeableImageView2;
        this.f83680g = shapeableImageView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83675a;
    }
}
