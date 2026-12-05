package in.swiggy.android.commonsui.ui.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.basecrouton.ui.CroutonsHalfCard;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32425a = 0;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DlsTextView f32426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DlsTextView f32427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DlsTextView f32428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f32429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewGroup f32430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ViewGroup f32431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ViewGroup f32432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewGroup f32433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ViewGroup f32434k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f32435l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final View f32436m;
    public final View n;

    public q(LinearLayout linearLayout, FrameLayout frameLayout, View view, ImageView imageView, View view2, ImageView imageView2, LinearLayout linearLayout2, FrameLayout frameLayout2, ProgressBar progressBar, LinearLayout linearLayout3, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3) {
        this.f32430g = linearLayout;
        this.f32433j = frameLayout;
        this.b = view;
        this.f32435l = imageView;
        this.f32429f = view2;
        this.f32436m = imageView2;
        this.f32431h = linearLayout2;
        this.f32434k = frameLayout2;
        this.n = progressBar;
        this.f32432i = linearLayout3;
        this.f32426c = dlsTextView;
        this.f32427d = dlsTextView2;
        this.f32428e = dlsTextView3;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f32425a;
        ViewGroup viewGroup = this.f32430g;
        switch (i2) {
            case 0:
                return (LinearLayout) viewGroup;
            default:
                return (CroutonsHalfCard) viewGroup;
        }
    }

    public q(CroutonsHalfCard croutonsHalfCard, CardView cardView, CardContainer cardContainer, CardContainer cardContainer2, ConstraintLayout constraintLayout, View view, DlsTextView dlsTextView, DlsTextView dlsTextView2, DlsTextView dlsTextView3, RecyclerView recyclerView, View view2, ConstraintLayout constraintLayout2, Guideline guideline) {
        this.f32430g = croutonsHalfCard;
        this.f32431h = cardView;
        this.f32432i = cardContainer;
        this.f32433j = cardContainer2;
        this.f32434k = constraintLayout;
        this.b = view;
        this.f32426c = dlsTextView;
        this.f32427d = dlsTextView2;
        this.f32428e = dlsTextView3;
        this.f32435l = recyclerView;
        this.f32429f = view2;
        this.f32436m = constraintLayout2;
        this.n = guideline;
    }
}
