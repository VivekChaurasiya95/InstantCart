package in.swiggy.android.dodigitalmenu.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a1;
import in.swiggy.android.clusterwidget.databinding.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f46283a;
    public final /* synthetic */ a1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f46284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ParentCategoryView f46285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f46286e;

    public c(RecyclerView recyclerView, a1 a1Var, View view, ParentCategoryView parentCategoryView, Function0 function0) {
        this.f46283a = recyclerView;
        this.b = a1Var;
        this.f46284c = view;
        this.f46285d = parentCategoryView;
        this.f46286e = function0;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.getClass();
        RecyclerView recyclerView = this.f46283a;
        recyclerView.setVisibility(4);
        recyclerView.setItemAnimator(this.b);
        recyclerView.setEnabled(true);
        View view = this.f46284c;
        if (view != null) {
            view.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        if (view != null) {
            view.setTranslationZ(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        ParentCategoryView parentCategoryView = this.f46285d;
        g gVar = parentCategoryView.b;
        if (gVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        RecyclerView recyclerView2 = (RecyclerView) gVar.f31141c;
        int childCount = recyclerView2.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = recyclerView2.getChildAt(i2);
            childAt.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            childAt.setRotation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            childAt.setAlpha(1.0f);
            childAt.setScaleX(1.0f);
            childAt.setScaleY(1.0f);
            childAt.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            childAt.setTranslationZ(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        parentCategoryView.f46270c = false;
        this.f46286e.invoke();
    }
}
