package in.swiggy.android.menu.adapter;

import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.track.views.SavingsFlipTextView;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements ViewSwitcher.ViewFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55646a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f55646a = i2;
        this.b = obj;
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public final View makeView() {
        int i2 = this.f55646a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Context context = ((TextSwitcher) obj).getContext();
                context.getClass();
                DlsTextView dlsTextView = new DlsTextView(context, null, 2, null);
                dlsTextView.setMaxLines(1);
                TextStyle textStyle = TextStyle.BODY2_MEDIUM;
                if (textStyle != null) {
                    dlsTextView.setTextStyle(textStyle);
                }
                dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                return dlsTextView;
            default:
                PathInterpolator pathInterpolator = SavingsFlipTextView.f67883k;
                DlsTextView dlsTextView2 = new DlsTextView((Context) obj, null, 2, null);
                dlsTextView2.setMaxLines(1);
                dlsTextView2.setGravity(17);
                dlsTextView2.setIncludeFontPadding(false);
                dlsTextView2.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_BOLD);
                dlsTextView2.setTextColor(TextColor.COLOR_POSITIVE);
                dlsTextView2.setEllipsize(null);
                dlsTextView2.setHorizontallyScrolling(true);
                return dlsTextView2;
        }
    }
}
