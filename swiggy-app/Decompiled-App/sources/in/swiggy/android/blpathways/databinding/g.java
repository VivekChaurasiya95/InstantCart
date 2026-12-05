package in.swiggy.android.blpathways.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30561a;
    public final AppCompatImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppCompatImageView f30562c;

    public /* synthetic */ g(AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, int i2) {
        this.f30561a = i2;
        this.b = appCompatImageView;
        this.f30562c = appCompatImageView2;
    }

    public static g a(View view) {
        if (view != null) {
            AppCompatImageView appCompatImageView = (AppCompatImageView) view;
            return new g(appCompatImageView, appCompatImageView, 5);
        }
        com.google.gson.internal.c.s("rootView");
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        int i2 = this.f30561a;
        return this.b;
    }
}
