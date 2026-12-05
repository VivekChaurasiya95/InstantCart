package in.swiggy.dls.im.componentkit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.common_component_kit.view.stackedimageview.StackedImagesView;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f83652a;
    public final MaterialCardView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f83653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f83654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConstraintLayout f83655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConstraintLayout f83656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f83657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MaterialCardView f83658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final StackedImagesView f83659i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DlsTextView f83660j;

    public h(ViewGroup viewGroup, MaterialCardView materialCardView, DlsTextView dlsTextView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, DlsTextView dlsTextView2, MaterialCardView materialCardView2, StackedImagesView stackedImagesView, DlsTextView dlsTextView3) {
        this.f83652a = viewGroup;
        this.b = materialCardView;
        this.f83653c = dlsTextView;
        this.f83654d = constraintLayout;
        this.f83655e = constraintLayout2;
        this.f83656f = constraintLayout3;
        this.f83657g = dlsTextView2;
        this.f83658h = materialCardView2;
        this.f83659i = stackedImagesView;
        this.f83660j = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f83652a;
    }
}
