package in.swiggy.dls.componentkit.util;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.q;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class ExpandCollapseDlsTextView extends DlsTextView {
    public static final /* synthetic */ int I = 0;
    public int D;
    public int E;
    public String F;
    public DoTextInfoV2 G;
    public DoTextInfoV2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandCollapseDlsTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.D = -1;
        this.E = -1;
        this.F = "";
        setOnClickListener(new q(this, 7));
    }

    public static SpannableString E(Context context, DoTextInfoV2 doTextInfoV2) {
        if (doTextInfoV2 == null) {
            return new SpannableString("");
        }
        SpannableString spannableString = new SpannableString(doTextInfoV2.f79601a);
        Resources.Theme theme = context.getTheme();
        theme.getClass();
        spannableString.setSpan(new ForegroundColorSpan(context.getColor(m.O(theme, doTextInfoV2.b.getColorAttr()))), 0, spannableString.length(), 0);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            Resources.Theme theme2 = context.getTheme();
            theme2.getClass();
            spannableString.setSpan(new TextAppearanceSpan(context, m.O(theme2, textStyleV2.getFontStyleAttr())), 0, spannableString.length(), 0);
        }
        return spannableString;
    }

    public final void D() {
        Layout layout = getLayout();
        if (layout == null) {
            return;
        }
        if (this.E == -1) {
            this.E = layout.getLineCount();
        }
        if (this.E <= this.D) {
            return;
        }
        if (layout.getLineCount() <= getMaxLines()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.F);
            Context context = getContext();
            context.getClass();
            spannableStringBuilder.append((CharSequence) E(context, this.H));
            setText(spannableStringBuilder);
            return;
        }
        DoTextInfoV2 doTextInfoV2 = this.G;
        if (doTextInfoV2 != null) {
            String strSubstring = this.F.substring(0, layout.getLineEnd(getMaxLines() - 1) - doTextInfoV2.f79601a.length());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) strSubstring);
            Context context2 = getContext();
            context2.getClass();
            spannableStringBuilder2.append((CharSequence) E(context2, doTextInfoV2));
            setText(spannableStringBuilder2);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.F.length() == 0) {
            this.F = getText().toString();
            D();
        }
    }

    public final void setCollapseOptionEllipsis(DoTextInfoV2 doTextInfoV2) {
        this.H = doTextInfoV2;
    }

    public final void setExpandOptionEllipsis(DoTextInfoV2 doTextInfoV2) {
        this.G = doTextInfoV2;
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i2) {
        super.setMaxLines(i2);
        if (this.D == -1) {
            this.D = i2;
        }
    }
}
