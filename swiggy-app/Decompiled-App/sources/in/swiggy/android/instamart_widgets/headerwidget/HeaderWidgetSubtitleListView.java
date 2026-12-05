package in.swiggy.android.instamart_widgets.headerwidget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import com.bumptech.glide.util.f;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.glide.e;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class HeaderWidgetSubtitleListView extends DlsTextView {
    public static final /* synthetic */ int D = 0;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeaderWidgetSubtitleListView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public final void D(List list, Drawable drawable) {
        int color;
        Drawable drawableMutate;
        int color2;
        Drawable drawableNewDrawable;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i2 = (int) (16.0f * getResources().getDisplayMetrics().density);
        int i3 = (int) (10.0f * getResources().getDisplayMetrics().density);
        int i4 = 0;
        for (Object obj : list) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a0.p();
                throw null;
            }
            a aVar = (a) obj;
            if (i4 > 0) {
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(new b(i2), length, spannableStringBuilder.length(), 33);
            }
            if (drawable != null) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawableMutate = drawableNewDrawable.mutate()) == null) {
                    drawableMutate = drawable.mutate();
                    drawableMutate.getClass();
                }
                drawableMutate.setBounds(0, 0, i3, i3);
                aVar.getClass();
                try {
                    String str = aVar.b;
                    if (str == null) {
                        str = "#666666";
                    }
                    color2 = Color.parseColor(str);
                } catch (Exception unused) {
                    color2 = Color.parseColor("#666666");
                }
                drawableMutate.setTint(color2);
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(new ImageSpan(drawableMutate, 2), length2, spannableStringBuilder.length(), 33);
            }
            spannableStringBuilder.append((CharSequence) " ");
            int length3 = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) aVar.f54582a);
            try {
                String str2 = aVar.b;
                if (str2 == null) {
                    str2 = "#666666";
                }
                color = Color.parseColor(str2);
            } catch (Exception unused2) {
                color = Color.parseColor("#666666");
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(color), length3, spannableStringBuilder.length(), 33);
            i4 = i5;
        }
        setText(spannableStringBuilder);
    }

    public final void setVm(d dVar) {
        j jVar;
        List list = dVar != null ? (List) dVar.f54591e.getF87262a() : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            setText("");
            return;
        }
        int i2 = (int) (12.0f * getResources().getDisplayMetrics().density);
        String strE = dVar.f54588a.e();
        String strB = (strE == null || (jVar = dVar.b) == null) ? null : j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022).b(i2, i2, strE);
        if (strB == null) {
            Drawable drawable = getContext().getDrawable(i.dls_generic_tick_12dp);
            drawable.getClass();
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setBounds(0, 0, i2, i2);
            D(list, drawableMutate);
            return;
        }
        Drawable drawable2 = getContext().getDrawable(i.dls_generic_tick_12dp);
        drawable2.getClass();
        Drawable drawableMutate2 = drawable2.mutate();
        drawableMutate2.setBounds(0, 0, i2, i2);
        D(list, drawableMutate2);
        in.swiggy.android.commonsui.glide.d dVarF0 = ((in.swiggy.android.commonsui.glide.d) ((e) com.bumptech.glide.c.d(getContext())).y().Y(strB)).f0(new in.swiggy.android.commonsui.glide.b().u(i2, i2));
        dVarF0.Q(new c(i2, this, list), null, dVarF0, f.f15609a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderWidgetSubtitleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    public /* synthetic */ HeaderWidgetSubtitleListView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
