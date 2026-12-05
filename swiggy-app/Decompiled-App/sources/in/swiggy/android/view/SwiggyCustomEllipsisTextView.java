package in.swiggy.android.view;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import in.swiggy.android.commons.utils.h0;
import in.swiggy.android.commonsui.view.fonts.Font;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes7.dex */
public class SwiggyCustomEllipsisTextView extends SwiggyTextView implements View.OnClickListener {
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public final String u;
    public int v;
    public SpannableString w;
    public String x;
    public int y;
    public androidx.databinding.i z;

    public SwiggyCustomEllipsisTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.u = "…more";
        this.x = null;
        this.y = 1;
        this.A = -1;
        this.B = -1;
        this.C = false;
        this.D = false;
        setOnClickListener(this);
    }

    public int getExpansionMode() {
        return this.y;
    }

    public int getNumberOfLines() {
        return this.A;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.x == null || this.v == Integer.MAX_VALUE) {
            return;
        }
        setExpansionMode(0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        Layout layout = getLayout();
        if (layout != null) {
            setNumberOfLines(layout.getLineCount());
            if (this.D) {
                int lineCount = layout.getLineCount();
                int i6 = this.v;
                if (lineCount <= i6 - 1 || i6 <= 0) {
                    if (layout.getHeight() <= (getMeasuredHeight() - getPaddingBottom()) - getPaddingTop()) {
                        return;
                    }
                }
            } else {
                int lineCount2 = layout.getLineCount();
                int i7 = this.v;
                if (lineCount2 <= i7 || i7 <= 0) {
                    if (layout.getHeight() <= (getMeasuredHeight() - getPaddingBottom()) - getPaddingTop()) {
                        return;
                    }
                }
            }
            if (this.w == null) {
                if (this.D) {
                    this.w = new SpannableString(androidx.camera.core.impl.utils.p.D(getContext(), false));
                } else if (this.C) {
                    this.w = new SpannableString(androidx.camera.core.impl.utils.p.C(getContext(), "", false));
                } else {
                    String str = this.u;
                    SpannableString spannableString = new SpannableString(str);
                    this.w = spannableString;
                    spannableString.setSpan(new androidx.compose.ui.text.android.style.l(in.swiggy.android.commonsui.view.fonts.d.b.e(getContext(), Font.Medium), 2), 0, str.length(), 0);
                    this.w.setSpan(new ForegroundColorSpan(this.B != -1 ? getContext().getColor(this.B) : getCurrentTextColor()), 0, str.length(), 0);
                }
            }
            CharSequence text = getText();
            CharSequence charSequenceSubSequence = text.subSequence(text.length(), text.length());
            int width = (layout.getWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            int lineCount3 = 0;
            while (true) {
                if (lineCount3 >= layout.getLineCount()) {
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
            if (this.D) {
                int i8 = lineCount3 - 2;
                int lineWidth = (int) layout.getLineWidth(i8);
                int lineEnd = layout.getLineEnd(i8);
                int desiredWidth = ((int) (Layout.getDesiredWidth(charSequenceSubSequence, getPaint()) + Layout.getDesiredWidth(this.w, getPaint()))) + 1 + lineWidth;
                if (desiredWidth > width) {
                    setText(text.subSequence(0, lineEnd - r(desiredWidth - width, text.subSequence(0, lineEnd))).toString().replace("\n", "").replace("\r", "").replace("…    ", ""));
                    append(this.w);
                    append(charSequenceSubSequence);
                    return;
                } else {
                    setText(text.subSequence(0, lineEnd).toString().replace("\n", "").replace("\r", "").replace("…    ", ""));
                    append(this.w);
                    append(charSequenceSubSequence);
                    return;
                }
            }
            int i9 = lineCount3 - 1;
            int lineWidth2 = (int) layout.getLineWidth(i9);
            int lineEnd2 = layout.getLineEnd(i9);
            int desiredWidth2 = ((int) (Layout.getDesiredWidth(charSequenceSubSequence, getPaint()) + Layout.getDesiredWidth(this.w, getPaint()))) + 1 + lineWidth2;
            if (desiredWidth2 > width) {
                setText(text.subSequence(0, lineEnd2 - r(desiredWidth2 - width, text.subSequence(0, lineEnd2))));
                append(this.w);
                append(charSequenceSubSequence);
            } else {
                setText(text.subSequence(0, lineEnd2));
                append(this.w);
                append(charSequenceSubSequence);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public final int r(int i2, CharSequence charSequence) {
        ?? arrayList;
        if (TextUtils.isEmpty(charSequence)) {
            return 0;
        }
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(charSequence);
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannableStringBuilderValueOf.getSpans(0, spannableStringBuilderValueOf.length(), CharacterStyle.class);
        if (characterStyleArr == null || characterStyleArr.length == 0) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (CharacterStyle characterStyle : characterStyleArr) {
                arrayList.add(new h0(Integer.valueOf(spannableStringBuilderValueOf.getSpanStart(characterStyle)), Integer.valueOf(spannableStringBuilderValueOf.getSpanEnd(characterStyle))));
            }
        }
        String string = charSequence.toString();
        charSequence.length();
        int iCodePointCount = string.codePointCount(0, charSequence.length());
        int desiredWidth = 0;
        while (iCodePointCount > 0 && i2 > desiredWidth) {
            iCodePointCount--;
            int iOffsetByCodePoints = string.offsetByCodePoints(0, iCodePointCount);
            h0 h0Var = null;
            if (arrayList != 0 && !arrayList.isEmpty()) {
                for (h0 h0Var2 : arrayList) {
                    Integer numValueOf = Integer.valueOf(iOffsetByCodePoints);
                    boolean z = numValueOf.compareTo(h0Var2.f31978a) >= 0;
                    boolean z2 = numValueOf.compareTo(h0Var2.b) < 0;
                    if (z && z2) {
                        h0Var = h0Var2;
                        break;
                    }
                }
            }
            if (h0Var != null) {
                iOffsetByCodePoints = h0Var.f31978a.intValue();
                iCodePointCount = string.codePointCount(0, iOffsetByCodePoints);
            }
            desiredWidth = (int) Layout.getDesiredWidth(charSequence.subSequence(iOffsetByCodePoints, charSequence.length()), getPaint());
        }
        return charSequence.length() - string.offsetByCodePoints(0, iCodePointCount);
    }

    public void setExpandMoreClickListener(k kVar) {
    }

    public void setExpansionMode(int i2) {
        this.y = i2;
        if (i2 == 0) {
            setMaxLines(Integer.MAX_VALUE);
            setText(this.x);
            androidx.databinding.i iVar = this.z;
            if (iVar != null) {
                iVar.b();
            }
        }
    }

    public void setExpansionModeChangeListener(androidx.databinding.i iVar) {
        this.z = iVar;
    }

    public void setFontColor(int i2) {
        this.B = i2;
    }

    public void setIsNewUI(boolean z) {
        this.C = z;
    }

    public void setIsNextLineMore(boolean z) {
        this.D = z;
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i2) {
        super.setMaxLines(i2);
        this.v = i2;
    }

    public void setNumberOfLines(int i2) {
        this.A = i2;
        androidx.databinding.i iVar = this.z;
        if (iVar != null) {
            iVar.b();
        }
    }

    public void setOriginalText(String str) {
        this.x = str;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        requestLayout();
    }

    public SwiggyCustomEllipsisTextView(Context context) {
        this(context, null);
        setOnClickListener(this);
    }

    public SwiggyCustomEllipsisTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.u = "…more";
        this.x = null;
        this.y = 1;
        this.A = -1;
        this.B = -1;
        this.C = false;
        this.D = false;
        setOnClickListener(this);
    }
}
