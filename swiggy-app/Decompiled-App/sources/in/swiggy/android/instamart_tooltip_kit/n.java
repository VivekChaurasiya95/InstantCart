package in.swiggy.android.instamart_tooltip_kit;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.ImageTooltipConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements in.swiggy.dls.im.componentkit.items.tooltip.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54399a;

    public /* synthetic */ n(int i2) {
        this.f54399a = i2;
    }

    @Override // in.swiggy.dls.im.componentkit.items.tooltip.b
    public final void a(View view, ToolTipConfig toolTipConfig) {
        switch (this.f54399a) {
            case 0:
                if (toolTipConfig instanceof ImageTooltipConfig) {
                    com.google.android.play.core.splitinstall.l.K((ImageView) view, ((ImageTooltipConfig) toolTipConfig).f84064c, u.f54442a);
                }
                break;
            default:
                if (toolTipConfig instanceof ImageTooltipConfig) {
                    com.google.android.play.core.splitinstall.l.K((ImageView) view, ((ImageTooltipConfig) toolTipConfig).f84064c, u.f54442a);
                }
                break;
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.tooltip.b
    public final View b(Context context, ToolTipConfig toolTipConfig) {
        int i2 = this.f54399a;
        context.getClass();
        switch (i2) {
            case 0:
                AppCompatImageView appCompatImageView = new AppCompatImageView(context);
                appCompatImageView.setId(R.id.icon);
                appCompatImageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                return appCompatImageView;
            default:
                AppCompatImageView appCompatImageView2 = new AppCompatImageView(context);
                appCompatImageView2.setId(R.id.icon);
                appCompatImageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                appCompatImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
                appCompatImageView2.setBackgroundColor(Color.parseColor("#F6EDFF"));
                return appCompatImageView2;
        }
    }
}
