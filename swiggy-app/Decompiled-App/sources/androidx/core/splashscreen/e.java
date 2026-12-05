package androidx.core.splashscreen;

import android.R;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.work.impl.model.m;
import in.swiggy.android.commonsui.ui.arch.BaseMvvmActivity;

/* JADX INFO: loaded from: classes.dex */
public final class e extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f9841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f9842d;

    public e(BaseMvvmActivity baseMvvmActivity) {
        super(baseMvvmActivity);
        this.f9842d = new c(this, baseMvvmActivity);
    }

    @Override // androidx.work.impl.model.m
    public final void f() {
        int i2;
        BaseMvvmActivity baseMvvmActivity = (BaseMvvmActivity) this.f12634a;
        Resources.Theme theme = baseMvvmActivity.getTheme();
        theme.getClass();
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(a.postSplashScreenTheme, typedValue, true) && (i2 = typedValue.resourceId) != 0) {
            baseMvvmActivity.setTheme(i2);
        }
        ((ViewGroup) baseMvvmActivity.getWindow().getDecorView()).setOnHierarchyChangeListener(this.f9842d);
    }

    @Override // androidx.work.impl.model.m
    public final void m(f fVar) {
        this.b = fVar;
        View viewFindViewById = ((BaseMvvmActivity) this.f12634a).findViewById(R.id.content);
        ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
        if (this.f9841c != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.f9841c);
        }
        d dVar = new d(this, viewFindViewById);
        this.f9841c = dVar;
        viewTreeObserver.addOnPreDrawListener(dVar);
    }
}
