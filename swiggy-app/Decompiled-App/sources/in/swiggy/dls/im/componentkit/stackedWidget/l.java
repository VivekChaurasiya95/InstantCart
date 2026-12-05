package in.swiggy.dls.im.componentkit.stackedWidget;

import android.content.Context;
import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends HorizontalScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ThemedImageWithTextBelowTabStrip f84327a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip) {
        super(context);
        this.f84327a = themedImageWithTextBelowTabStrip;
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(2);
        setClipToPadding(false);
        setClipChildren(false);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            this.f84327a.o.invalidate();
        }
    }
}
