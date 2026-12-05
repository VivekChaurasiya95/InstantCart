package in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.databinding.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dlsutils.e;
import in.swiggy.dls.componentkit.snackbar.helpers.c;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.g;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends w1 {
    public final h u;
    public final Lazy v;
    public final c w;
    public final /* synthetic */ b x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, h hVar) {
        super((ConstraintLayout) hVar.f44995d);
        this.x = bVar;
        this.u = hVar;
        this.v = LazyKt.lazy(new in.swiggy.dls.componentkit.searchbar.hint.c(6, this, bVar));
        this.w = new c(2);
    }

    public final void Q(boolean z) {
        b bVar = this.x;
        g gVar = z ? bVar.f83202g : bVar.f83203h;
        h hVar = this.u;
        ConstraintLayout constraintLayout = (ConstraintLayout) hVar.f44995d;
        DlsTextView dlsTextView = (DlsTextView) hVar.b;
        FrameLayout frameLayout = (FrameLayout) hVar.f44996e;
        Context context = constraintLayout.getContext();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        context.getClass();
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 15.0f, context.getResources().getDisplayMetrics()));
        gradientDrawable.setColor(0);
        if (gVar != null) {
            gradientDrawable.setStroke((int) TypedValue.applyDimension(1, gVar.f83225c.floatValue(), context.getResources().getDisplayMetrics()), androidx.compose.ui.contentcapture.b.l(context, e.g(e.f(z ? gVar.b : gVar.f83224a, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS)));
        }
        frameLayout.setBackground(gradientDrawable);
        if (gVar != null) {
            int iApplyDimension = (int) TypedValue.applyDimension(1, gVar.f83225c.floatValue(), context.getResources().getDisplayMetrics());
            frameLayout.setPadding(iApplyDimension, iApplyDimension, iApplyDimension, iApplyDimension);
        } else {
            frameLayout.setPadding(0, 0, 0, 0);
        }
        dlsTextView.setTextStyleV2(z ? TextStyleV2.BODY3_NEUTRAL_BOLD : TextStyleV2.BODY3_NEUTRAL_MEDIUM);
        dlsTextView.setTextColor(z ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE : TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE);
    }
}
