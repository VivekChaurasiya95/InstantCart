package in.swiggy.android.commonsui.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import androidx.databinding.z;
import com.google.android.exoplayer2.ui.a0;
import com.google.android.exoplayer2.ui.b0;
import in.swiggy.android.commonsui.ui.l;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/commonsui/ui/fragment/BottomsheetFragment;", "Landroidx/databinding/z;", "VB", "VM", "Lin/swiggy/android/commonsui/ui/fragment/DataBindingFragment;", "Lin/swiggy/android/commonsui/ui/fragment/j;", "<init>", "()V", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BottomsheetFragment<VB extends z, VM> extends DataBindingFragment<VB, VM> implements j {
    public int P;
    public boolean Q;
    public final Lazy R = LazyKt.lazy(new a(this, 0));
    public final Lazy S = LazyKt.lazy(new a(this, 1));

    @Override // in.swiggy.android.commonsui.ui.fragment.j
    public final boolean onBackPress() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration2;
        if (!this.Q) {
            return false;
        }
        this.Q = false;
        View view = (View) this.S.getF87262a();
        if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate2.alpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) != null && (duration2 = viewPropertyAnimatorAlpha.setDuration(200L)) != null) {
            duration2.setInterpolator(new AccelerateInterpolator(1.0f));
        }
        FrameLayout frameLayout = (FrameLayout) this.R.getF87262a();
        if (frameLayout != null && (viewPropertyAnimatorAnimate = frameLayout.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(200L)) != null) {
            duration.setInterpolator(new AccelerateInterpolator(1.0f));
        }
        com.bumptech.glide.f.n(200L, new a(this, 2));
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        if (context != null) {
            this.P = in.swiggy.android.widget.grid.rxcards.view.di.b.A(context.getColor(in.swiggy.android.commonsui.ui.f.black50), getActivity());
        }
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(l.fragment_bottomsheet, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(in.swiggy.android.commonsui.ui.j.container);
        viewFindViewById.getClass();
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        frameLayout.addView(super.onCreateView(layoutInflater, frameLayout, bundle));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        in.swiggy.android.widget.grid.rxcards.view.di.b.A(this.P, getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        FrameLayout frameLayout = (FrameLayout) this.R.getF87262a();
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new a0(2));
        }
        com.bumptech.glide.f.n(200L, new a(this, 3));
        View view2 = (View) this.S.getF87262a();
        if (view2 != null) {
            view2.setOnClickListener(new b0(this, 8));
        }
    }
}
