package in.swiggy.dls.componentkit.util;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class DlsWordEllipsisTextView extends DlsTextView {
    public boolean D;
    public int E;
    public CharSequence F;
    public SpannableString G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final androidx.compose.ui.text.platform.g K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsWordEllipsisTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.D = true;
        setClickable(true);
        setFocusable(true);
        setBreakStrategy(0);
        setHyphenationFrequency(0);
        setEllipsize(null);
        this.K = new androidx.compose.ui.text.platform.g(this, 2);
    }

    public final boolean getPersistExpansion() {
        return this.D;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        Layout layout;
        int i4;
        super.onMeasure(i2, i3);
        if (this.H || this.I || this.J || this.F == null || this.E <= 0 || getMaxLines() == Integer.MAX_VALUE || (layout = getLayout()) == null || (i4 = this.E - 1) >= layout.getLineCount()) {
            return;
        }
        int lineEnd = layout.getLineEnd(i4);
        CharSequence charSequence = this.F;
        if (lineEnd >= (charSequence != null ? charSequence.length() : 0)) {
            return;
        }
        this.H = true;
        CharSequence charSequence2 = this.F;
        if (charSequence2 != null) {
            SpannableString spannableString = this.G;
            if (spannableString == null) {
                spannableString = new SpannableString("…more");
                spannableString.setSpan(new StyleSpan(1), 1, 5, 33);
                spannableString.setSpan(this.K, 1, 5, 33);
                this.G = spannableString;
            }
            float width = layout.getWidth();
            int i5 = this.E - 1;
            int lineVisibleEnd = layout.getLineVisibleEnd(i5);
            float desiredWidth = Layout.getDesiredWidth(spannableString, getPaint()) + layout.getLineWidth(i5);
            if (desiredWidth > width) {
                String string = charSequence2.toString();
                float f2 = desiredWidth - width;
                int i6 = lineVisibleEnd;
                while (i6 > 0 && getPaint().measureText(string, i6, lineVisibleEnd) < f2) {
                    i6--;
                }
                lineVisibleEnd = i6;
            }
            int length = charSequence2.length();
            if (lineVisibleEnd > length) {
                lineVisibleEnd = length;
            }
            if (lineVisibleEnd < charSequence2.length() && !Character.isWhitespace(charSequence2.charAt(lineVisibleEnd))) {
                int i7 = lineVisibleEnd;
                while (i7 > 0 && !Character.isWhitespace(charSequence2.charAt(i7 - 1))) {
                    i7--;
                }
                while (i7 > 0 && Character.isWhitespace(charSequence2.charAt(i7 - 1))) {
                    i7--;
                }
                if (i7 > 0) {
                    lineVisibleEnd = i7;
                }
            }
            if (lineVisibleEnd < 0) {
                lineVisibleEnd = 0;
            }
            if (lineVisibleEnd > 0) {
                this.I = true;
                setText(new SpannableStringBuilder(StringsKt.w0(charSequence2.subSequence(0, lineVisibleEnd).toString()).toString()).append((CharSequence) spannableString), TextView.BufferType.SPANNABLE);
            }
        }
        this.H = false;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action;
        motionEvent.getClass();
        CharSequence text = getText();
        Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
        if (this.I && spanned != null && ((action = motionEvent.getAction()) == 0 || action == 1)) {
            int x = (int) ((motionEvent.getX() - getTotalPaddingLeft()) + getScrollX());
            int y = (int) ((motionEvent.getY() - getTotalPaddingTop()) + getScrollY());
            Layout layout = getLayout();
            if (layout == null) {
                return super.onTouchEvent(motionEvent);
            }
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y), x);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            clickableSpanArr.getClass();
            if (clickableSpanArr.length != 0) {
                if (action == 1) {
                    clickableSpanArr[0].onClick(this);
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i2) {
        super.setMaxLines(i2);
        if (this.E == 0) {
            this.E = i2;
        }
    }

    public final void setOriginalText(CharSequence charSequence) {
        int i2;
        if (!this.D) {
            CharSequence charSequence2 = this.F;
            if (!Intrinsics.e(charSequence2 != null ? charSequence2.toString() : null, charSequence != null ? charSequence.toString() : null)) {
                this.J = false;
            }
        }
        this.F = charSequence;
        this.I = false;
        if (this.J || (i2 = this.E) <= 0) {
            return;
        }
        setMaxLines(i2);
    }

    public final void setPersistExpansion(boolean z) {
        this.D = z;
    }

    public final void setPlainEllipsisText(CharSequence charSequence) {
        setEllipsize(TextUtils.TruncateAt.END);
        setOriginalText(null);
        setText(charSequence);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DlsWordEllipsisTextView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DlsWordEllipsisTextView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
