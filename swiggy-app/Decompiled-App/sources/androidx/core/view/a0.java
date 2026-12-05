package androidx.core.view;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScrollFeedbackProvider f9865a;

    public a0(NestedScrollView nestedScrollView) {
        this.f9865a = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // androidx.core.view.b0
    public final void onScrollLimit(int i2, int i3, int i4, boolean z) {
        this.f9865a.onScrollLimit(i2, i3, i4, z);
    }

    @Override // androidx.core.view.b0
    public final void onScrollProgress(int i2, int i3, int i4, int i5) {
        this.f9865a.onScrollProgress(i2, i3, i4, i5);
    }
}
