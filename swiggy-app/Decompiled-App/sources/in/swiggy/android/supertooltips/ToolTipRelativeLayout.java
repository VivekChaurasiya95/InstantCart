package in.swiggy.android.supertooltips;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.google.android.exoplayer2.upstream.p;
import in.swiggy.android.viewutils.f;
import in.swiggy.android.viewutils.g;

/* JADX INFO: loaded from: classes7.dex */
public class ToolTipRelativeLayout extends RelativeLayout {
    public ToolTipRelativeLayout(Context context) {
        super(context);
    }

    public final b a(p pVar, View view) {
        removeAllViews();
        b bVar = new b(getContext());
        bVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        bVar.setOrientation(1);
        LayoutInflater.from(bVar.getContext()).inflate(g.tooltip, (ViewGroup) bVar, true);
        bVar.f64703a = (ViewGroup) bVar.findViewById(f.tooltip_contentholder);
        bVar.f64705d = bVar.findViewById(f.tooltipShadow);
        bVar.setOnClickListener(bVar);
        bVar.getViewTreeObserver().addOnPreDrawListener(bVar);
        bVar.c(pVar, view);
        addView(bVar);
        return bVar;
    }

    public ToolTipRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ToolTipRelativeLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
