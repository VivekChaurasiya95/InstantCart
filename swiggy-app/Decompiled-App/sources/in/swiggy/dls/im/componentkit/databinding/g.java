package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.view.stackedimageview.StackedImagesView;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f83645a;
    public final MaterialCardView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f83646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f83647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f83648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MaterialCardView f83649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StackedImagesView f83650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f83651h;

    public g(ViewGroup viewGroup, MaterialCardView materialCardView, DlsTextView dlsTextView, ConstraintLayout constraintLayout, DlsTextView dlsTextView2, MaterialCardView materialCardView2, StackedImagesView stackedImagesView, DlsTextView dlsTextView3) {
        this.f83645a = viewGroup;
        this.b = materialCardView;
        this.f83646c = dlsTextView;
        this.f83647d = constraintLayout;
        this.f83648e = dlsTextView2;
        this.f83649f = materialCardView2;
        this.f83650g = stackedImagesView;
        this.f83651h = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83645a;
    }
}
