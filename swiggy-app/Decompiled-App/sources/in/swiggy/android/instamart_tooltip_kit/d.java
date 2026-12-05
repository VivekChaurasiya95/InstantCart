package in.swiggy.android.instamart_tooltip_kit;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.tooltip.DineCashTooltipConfig;
import in.swiggy.dls.common_component_kit.model.tooltip.ToolTipConfig;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.dls.im.componentkit.items.tooltip.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54326a;
    public in.swiggy.android.instamart_tooltip_kit.databinding.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.mxn.instamart.grid.viewModel.a f54327c;

    public d(int i2) {
        this.f54326a = i2;
    }

    @Override // in.swiggy.dls.im.componentkit.items.tooltip.b
    public final void a(View view, ToolTipConfig toolTipConfig) {
        in.swiggy.android.instamart_tooltip_kit.databinding.c cVar;
        DlsTextView dlsTextView;
        DlsTextView dlsTextView2;
        DlsTextView dlsTextView3;
        DlsTextView dlsTextView4;
        DlsTextView dlsTextView5;
        if ((toolTipConfig instanceof DineCashTooltipConfig) && (cVar = this.b) != null) {
            DineCashTooltipConfig dineCashTooltipConfig = (DineCashTooltipConfig) toolTipConfig;
            String str = dineCashTooltipConfig.o;
            DoTextInfoV2 doTextInfoV2 = dineCashTooltipConfig.f79699m;
            DlsTextView dlsTextView6 = cVar.z;
            if (dlsTextView6 != null) {
                dlsTextView6.setText(doTextInfoV2.f79601a);
            }
            in.swiggy.android.instamart_tooltip_kit.databinding.c cVar2 = this.b;
            if (cVar2 == null || (dlsTextView5 = cVar2.z) == null) {
                in.swiggy.android.dls.textview.s sVar = TextColor.Companion;
            } else {
                dlsTextView5.setTextColor(doTextInfoV2.b);
            }
            in.swiggy.android.instamart_tooltip_kit.databinding.c cVar3 = this.b;
            if (cVar3 != null && (dlsTextView4 = cVar3.z) != null) {
                TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
                if (textStyleV2 == null) {
                    textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                }
                dlsTextView4.setTextStyleV2(textStyleV2);
            }
            DoTextInfoV2 doTextInfoV3 = dineCashTooltipConfig.n;
            in.swiggy.android.instamart_tooltip_kit.databinding.c cVar4 = this.b;
            if (cVar4 != null && (dlsTextView3 = cVar4.w) != null) {
                dlsTextView3.setText(doTextInfoV3.f79601a);
            }
            in.swiggy.android.instamart_tooltip_kit.databinding.c cVar5 = this.b;
            if (cVar5 == null || (dlsTextView2 = cVar5.w) == null) {
                in.swiggy.android.dls.textview.s sVar2 = TextColor.Companion;
            } else {
                dlsTextView2.setTextColor(doTextInfoV3.b);
            }
            in.swiggy.android.instamart_tooltip_kit.databinding.c cVar6 = this.b;
            if (cVar6 != null && (dlsTextView = cVar6.w) != null) {
                TextStyleV2 textStyleV3 = doTextInfoV3.f79602c;
                if (textStyleV3 == null) {
                    textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                }
                dlsTextView.setTextStyleV2(textStyleV3);
            }
            cVar.x.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 12));
            if (str == null || str.length() <= 0) {
                return;
            }
            com.google.android.play.core.splitinstall.l.K(cVar.y, str, BucketKey$BucketKeyValue.PASSIVE);
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.tooltip.b
    public final View b(Context context, ToolTipConfig toolTipConfig) {
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(new ContextThemeWrapper(context, this.f54326a));
        int i2 = in.swiggy.android.instamart_tooltip_kit.databinding.c.B;
        androidx.databinding.DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        in.swiggy.android.instamart_tooltip_kit.databinding.c cVar = (in.swiggy.android.instamart_tooltip_kit.databinding.c) androidx.databinding.z.s(layoutInflaterFrom, r0.tooltip_dinecash, null, false, null);
        cVar.getClass();
        this.b = cVar;
        View view = cVar.f10142e;
        view.getClass();
        return view;
    }
}
