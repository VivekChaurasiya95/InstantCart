package in.swiggy.android.blpathways.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.reels.OfferView;
import in.swiggy.dls.componentkit.util.ExpandCollapseDlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30563a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f30564c;

    public h(FrameLayout frameLayout, DLSLottieAnimationView dLSLottieAnimationView) {
        this.f30563a = 6;
        this.f30564c = frameLayout;
        this.b = dLSLottieAnimationView;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f30563a;
        View view = this.b;
        switch (i2) {
            case 0:
                return (DLSLottieAnimationView) view;
            case 1:
                return (AppCompatCheckBox) view;
            case 2:
                return (DlsTextView) view;
            case 3:
                return (OfferView) view;
            case 4:
                return (ConstraintLayout) view;
            case 5:
                return (ConstraintLayout) view;
            case 6:
                return (FrameLayout) this.f30564c;
            case 7:
                return (FrameLayout) view;
            case 8:
                return (ExpandCollapseDlsTextView) view;
            default:
                return (RecyclerView) view;
        }
    }

    public /* synthetic */ h(View view, View view2, int i2) {
        this.f30563a = i2;
        this.b = view;
        this.f30564c = view2;
    }

    public h(ConstraintLayout constraintLayout, MaterialTextView materialTextView, DlsStrikethroughTextView dlsStrikethroughTextView) {
        this.f30563a = 4;
        this.b = constraintLayout;
        this.f30564c = materialTextView;
    }
}
