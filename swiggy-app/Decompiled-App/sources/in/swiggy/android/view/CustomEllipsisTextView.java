package in.swiggy.android.view;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import in.swiggy.android.dls.textview.DlsTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class CustomEllipsisTextView extends DlsTextView {
    public final String D;
    public int E;
    public SpannableString F;
    public CharSequence G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomEllipsisTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.D = "…";
        this.E = 3;
    }

    @NotNull
    public final String getCUSTOM_ELLIPSIS_DOT() {
        return this.D;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int length;
        super.onLayout(z, i2, i3, i4, i5);
        Layout layout = getLayout();
        if (layout != null) {
            int lineCount = layout.getLineCount();
            int i6 = this.E;
            if ((lineCount <= i6 || i6 <= 0) && layout.getHeight() <= (getMeasuredHeight() - getPaddingBottom()) - getPaddingTop()) {
                return;
            }
            if (this.F == null) {
                this.F = new SpannableString(this.D + ((Object) this.G));
            }
            CharSequence text = getText();
            CharSequence charSequenceSubSequence = text.subSequence(text.length(), text.length());
            int width = (layout.getWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            int lineCount2 = layout.getLineCount();
            int lineCount3 = 0;
            while (true) {
                if (lineCount3 >= lineCount2) {
                    lineCount3 = layout.getLineCount();
                    break;
                } else if (measuredHeight < layout.getLineBottom(lineCount3) - getLineSpacingExtra()) {
                    break;
                } else {
                    lineCount3++;
                }
            }
            if (lineCount3 <= 0) {
                setText(text);
                return;
            }
            int i7 = lineCount3 - 1;
            int lineWidth = (int) layout.getLineWidth(i7);
            int lineEnd = layout.getLineEnd(i7);
            int desiredWidth = ((int) (Layout.getDesiredWidth(charSequenceSubSequence, getPaint()) + Layout.getDesiredWidth(this.F, getPaint()))) + 1 + lineWidth;
            if (desiredWidth <= width) {
                setText(text.subSequence(0, lineEnd));
                append(this.F);
                append(charSequenceSubSequence);
                return;
            }
            int i8 = desiredWidth - width;
            CharSequence charSequenceSubSequence2 = text.subSequence(0, lineEnd);
            if (TextUtils.isEmpty(charSequenceSubSequence2)) {
                length = 0;
            } else {
                String string = charSequenceSubSequence2.toString();
                int iCodePointCount = string.codePointCount(0, charSequenceSubSequence2.length());
                int desiredWidth2 = 0;
                while (iCodePointCount > 0 && i8 > desiredWidth2) {
                    iCodePointCount--;
                    desiredWidth2 = (int) Layout.getDesiredWidth(charSequenceSubSequence2.subSequence(string.offsetByCodePoints(0, iCodePointCount), charSequenceSubSequence2.length()), getPaint());
                }
                length = charSequenceSubSequence2.length() - string.offsetByCodePoints(0, iCodePointCount);
            }
            setText(text.subSequence(0, lineEnd - length));
            append(this.F);
            append(charSequenceSubSequence);
        }
    }

    public final void setCountString(@NotNull CharSequence charSequence) {
        charSequence.getClass();
        this.G = charSequence;
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i2) {
        super.setMaxLines(i2);
        this.E = i2;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        requestLayout();
    }

    public /* synthetic */ CustomEllipsisTextView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
