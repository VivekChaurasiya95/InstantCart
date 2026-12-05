package in.swiggy.dls.componentkit.orderTracking.orderStatus;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextSwitcher;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.databinding.j2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class SlaTextSwitcher extends TextSwitcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j2 f81261a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlaTextSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, SlaTextSwitcher$binding$1.b);
        aVarO.getClass();
        this.f81261a = (j2) aVarO;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, in.swiggy.dls.componentkit.c.dls_ck_sla_time_slide_down);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, in.swiggy.dls.componentkit.c.dls_ck_sla_time_slide_down_out);
        setInAnimation(animationLoadAnimation);
        setOutAnimation(animationLoadAnimation2);
    }

    public final void setTextColor(@NotNull TextColor textColor) {
        textColor.getClass();
        j2 j2Var = this.f81261a;
        j2Var.b.setTextColor(textColor);
        j2Var.f80537c.setTextColor(textColor);
    }

    public final void setTextStyle(@NotNull TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        j2 j2Var = this.f81261a;
        j2Var.b.setTextStyleV2(textStyleV2);
        j2Var.f80537c.setTextStyleV2(textStyleV2);
    }
}
