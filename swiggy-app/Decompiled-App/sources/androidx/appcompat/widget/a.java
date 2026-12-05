package androidx.appcompat.widget;

import android.view.View;
import com.bumptech.glide.load.DataSource;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements androidx.core.view.g1, com.bumptech.glide.request.transition.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f631a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f632c;

    public a(int i2, boolean z) {
        this.f631a = i2;
        this.b = z;
    }

    @Override // com.bumptech.glide.request.transition.e
    public com.bumptech.glide.request.transition.d a(DataSource dataSource) {
        if (dataSource == DataSource.MEMORY_CACHE) {
            return com.bumptech.glide.request.transition.c.f15599a;
        }
        if (((com.bumptech.glide.request.transition.a) this.f632c) == null) {
            this.f632c = new com.bumptech.glide.request.transition.a(this.f631a, this.b);
        }
        return (com.bumptech.glide.request.transition.a) this.f632c;
    }

    @Override // androidx.core.view.g1
    public void onAnimationCancel(View view) {
        this.b = true;
    }

    @Override // androidx.core.view.g1
    public void onAnimationEnd(View view) {
        if (this.b) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f632c;
        actionBarContextView.f533f = null;
        super/*android.view.View*/.setVisibility(this.f631a);
    }

    @Override // androidx.core.view.g1
    public void onAnimationStart(View view) {
        super/*android.view.View*/.setVisibility(0);
        this.b = false;
    }
}
