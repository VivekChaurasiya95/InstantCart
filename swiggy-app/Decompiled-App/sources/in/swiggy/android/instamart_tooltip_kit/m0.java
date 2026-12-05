package in.swiggy.android.instamart_tooltip_kit;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;
import in.swiggy.dls.im.componentkit.items.tooltip.OrderInfoTooltipConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 implements in.swiggy.dls.im.componentkit.items.tooltip.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.instamart_tooltip_kit.databinding.h f54397a;
    public in.swiggy.android.mxn.instamart.grid.viewModel.a b;

    @Override // in.swiggy.dls.im.componentkit.items.tooltip.b
    public final void a(View view, ToolTipConfig toolTipConfig) {
        in.swiggy.android.instamart_tooltip_kit.databinding.h hVar = this.f54397a;
        if (hVar != null) {
            AppCompatImageView appCompatImageView = hVar.A;
            DlsIcon dlsIcon = hVar.w;
            if (toolTipConfig instanceof OrderInfoTooltipConfig) {
                OrderInfoTooltipConfig orderInfoTooltipConfig = (OrderInfoTooltipConfig) toolTipConfig;
                com.google.android.play.core.splitinstall.l.G(appCompatImageView, orderInfoTooltipConfig.f84087c, appCompatImageView.getWidth(), appCompatImageView.getHeight(), BucketKey$BucketKeyValue.PASSIVE);
                hVar.z.setText(orderInfoTooltipConfig.f84090f);
                hVar.x.setText(orderInfoTooltipConfig.f84091g);
                dlsIcon.setScaleX(0.75f);
                dlsIcon.setScaleY(0.75f);
                dlsIcon.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 13));
            }
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.tooltip.b
    public final View b(Context context, ToolTipConfig toolTipConfig) {
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = in.swiggy.android.instamart_tooltip_kit.databinding.h.B;
        androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        in.swiggy.android.instamart_tooltip_kit.databinding.h hVar = (in.swiggy.android.instamart_tooltip_kit.databinding.h) androidx.databinding.z.s(layoutInflaterFrom, r0.tooltip_order_info, null, false, null);
        hVar.getClass();
        this.f54397a = hVar;
        View view = hVar.f10142e;
        view.getClass();
        return view;
    }
}
