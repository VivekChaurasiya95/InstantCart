package in.swiggy.android.discovery.category;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.categoryTab.TopNavigationTabBarV2;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f41679a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f41680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DlsTextView f41681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f41682e;

    public g(TopNavigationTabBarV2 topNavigationTabBarV2, float f2, DlsTextView dlsTextView, DlsTextView dlsTextView2, ConstraintLayout constraintLayout) {
        this.f41679a = topNavigationTabBarV2;
        this.b = f2;
        this.f41680c = dlsTextView;
        this.f41681d = dlsTextView2;
        this.f41682e = constraintLayout;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        String name;
        FrameLayout frameLayout = this.f41679a;
        frameLayout.getViewTreeObserver().removeOnPreDrawListener(this);
        float f2 = this.b;
        frameLayout.setTranslationX(f2);
        this.f41680c.setTranslationX(f2);
        this.f41681d.setTranslationX(f2);
        this.f41682e.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        try {
            frameLayout.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        } catch (Exception e2) {
            if (g.class.isAnonymousClass()) {
                name = g.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = g.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            return true;
        }
    }
}
