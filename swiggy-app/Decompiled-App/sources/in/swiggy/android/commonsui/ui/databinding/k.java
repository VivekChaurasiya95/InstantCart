package in.swiggy.android.commonsui.ui.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import androidx.viewpager.widget.ViewPager;
import in.swiggy.android.commonsui.view.storyView.progress.StoriesProgressView;
import in.swiggy.android.dls.DLSLottieAnimationView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends z {
    public static final /* synthetic */ int A = 0;
    public final ConstraintLayout w;
    public final DLSLottieAnimationView x;
    public final StoriesProgressView y;
    public final ViewPager z;

    public k(androidx.databinding.g gVar, View view, ConstraintLayout constraintLayout, DLSLottieAnimationView dLSLottieAnimationView, StoriesProgressView storiesProgressView, ViewPager viewPager) {
        super(0, view, gVar);
        this.w = constraintLayout;
        this.x = dLSLottieAnimationView;
        this.y = storiesProgressView;
        this.z = viewPager;
    }
}
