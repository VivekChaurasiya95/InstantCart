package in.swiggy.android.commonsui.ui.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamartcommons.imReels.view.ImReelItemView;
import in.swiggy.dls.componentkit.tabs.MediaItemView;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32419a;
    public final ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f32420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f32421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f32422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f32423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f32424g;

    public j(ConstraintLayout constraintLayout, RecyclerView recyclerView, MaterialCardView materialCardView, ConstraintLayout constraintLayout2, View view, FrameLayout frameLayout) {
        this.f32419a = 3;
        this.b = constraintLayout;
        this.f32420c = recyclerView;
        this.f32421d = materialCardView;
        this.f32423f = constraintLayout2;
        this.f32422e = view;
        this.f32424g = frameLayout;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f32419a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                return (LinearLayout) viewGroup;
            case 1:
                return (ImReelItemView) viewGroup;
            case 2:
                return (CardContainer) viewGroup;
            case 3:
                return (ConstraintLayout) viewGroup;
            case 4:
                return (LinearLayout) viewGroup;
            case 5:
                return (ConstraintLayout) viewGroup;
            case 6:
                return (ConstraintLayout) viewGroup;
            default:
                return (MaterialCardView) this.f32420c;
        }
    }

    public /* synthetic */ j(ConstraintLayout constraintLayout, View view, View view2, DlsTextView dlsTextView, View view3, DlsTextView dlsTextView2, int i2) {
        this.f32419a = i2;
        this.b = constraintLayout;
        this.f32420c = view;
        this.f32422e = view2;
        this.f32421d = dlsTextView;
        this.f32423f = view3;
        this.f32424g = dlsTextView2;
    }

    public /* synthetic */ j(ViewGroup viewGroup, View view, View view2, Object obj, ImageView imageView, Object obj2, int i2) {
        this.f32419a = i2;
        this.b = viewGroup;
        this.f32420c = view;
        this.f32421d = view2;
        this.f32422e = obj;
        this.f32423f = imageView;
        this.f32424g = obj2;
    }

    public j(ConstraintLayout constraintLayout, MaterialCardView materialCardView, ConstraintLayout constraintLayout2, MediaItemView mediaItemView, DlsTextView dlsTextView, DlsTextView dlsTextView2) {
        this.f32419a = 6;
        this.b = constraintLayout;
        this.f32420c = materialCardView;
        this.f32422e = constraintLayout2;
        this.f32423f = mediaItemView;
        this.f32421d = dlsTextView;
        this.f32424g = dlsTextView2;
    }

    public j(MaterialCardView materialCardView, MaterialCardView materialCardView2, LinearLayout linearLayout, AppCompatImageView appCompatImageView, FrameLayout frameLayout, View view) {
        this.f32419a = 7;
        this.f32420c = materialCardView;
        this.f32421d = materialCardView2;
        this.b = linearLayout;
        this.f32423f = appCompatImageView;
        this.f32424g = frameLayout;
        this.f32422e = view;
    }

    public j(LinearLayout linearLayout, LinearLayout linearLayout2, DlsTextView dlsTextView, View view, RecyclerView recyclerView, RadioGroup radioGroup, View view2) {
        this.f32419a = 0;
        this.b = linearLayout;
        this.f32420c = linearLayout2;
        this.f32421d = dlsTextView;
        this.f32422e = view;
        this.f32424g = radioGroup;
        this.f32423f = view2;
    }
}
