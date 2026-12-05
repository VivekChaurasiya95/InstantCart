package in.swiggy.android.customisationsheets.sheets.ui;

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
import androidx.camera.core.impl.utils.p;
import androidx.compose.ui.text.android.style.l;
import androidx.databinding.i;
import in.swiggy.android.commons.utils.h0;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.ArrayList;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class DlsCustomEllipsisTextView extends DlsTextView implements View.OnClickListener {
    public final String D;
    public int E;
    public SpannableString F;
    public CharSequence G;
    public c H;
    public d I;
    public int J;
    public final int K;
    public boolean L;
    public String M;
    public boolean N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCustomEllipsisTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        context.getClass();
        this.D = "…more";
        this.J = -1;
        this.K = -1;
        this.M = "";
        setOnClickListener(this);
        setIncludeFontPadding(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public final int D(int i2, CharSequence charSequence) {
        ?? arrayList;
        if (TextUtils.isEmpty(charSequence)) {
            return 0;
        }
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(charSequence);
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) spannableStringBuilderValueOf.getSpans(0, spannableStringBuilderValueOf.length(), CharacterStyle.class);
        if (characterStyleArr == null || characterStyleArr.length == 0) {
            arrayList = EmptyList.f87280a;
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
                    h0Var2.getClass();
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

    public final int getNumberOfLines() {
        return this.J;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.G == null || getMaxLines() == Integer.MAX_VALUE) {
            return;
        }
        setExpansionMode(0);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        Layout layout = getLayout();
        if (layout != null) {
            setNumberOfLines(layout.getLineCount());
            if (getMaxLines() > 0 && layout.getLineCount() >= getMaxLines()) {
                int paddingBottom = getPaddingBottom() + getPaddingTop() + layout.getLineBottom(Math.min(getMaxLines() - 1, layout.getLineCount() - 1));
                if (getMeasuredHeight() < paddingBottom) {
                    setMeasuredDimension(getMeasuredWidth(), paddingBottom);
                }
            }
            if (!this.N ? layout.getLineCount() <= getMaxLines() || getMaxLines() <= 0 : layout.getLineCount() <= getMaxLines() - 1 || getMaxLines() <= 0) {
                if (layout.getHeight() <= ((getMeasuredHeight() - getPaddingBottom()) - getPaddingTop()) + ((layout.getLineCount() != getMaxLines() || getMaxLines() <= 0) ? 0 : (int) getPaint().descent())) {
                    d dVar = this.I;
                    if (dVar != null) {
                        dVar.e(!Intrinsics.e(getText().toString(), String.valueOf(this.G)));
                        return;
                    }
                    return;
                }
            }
            if (this.F == null) {
                if (this.N) {
                    Context context = getContext();
                    context.getClass();
                    this.F = new SpannableString(p.D(context, true));
                } else if (this.L && !StringsKt.T(this.M)) {
                    Context context2 = getContext();
                    context2.getClass();
                    this.F = new SpannableString(p.C(context2, this.M, true));
                } else if (this.L) {
                    Context context3 = getContext();
                    context3.getClass();
                    this.F = new SpannableString(p.C(context3, "", true));
                } else {
                    String str = this.D;
                    SpannableString spannableString = new SpannableString(str);
                    this.F = spannableString;
                    Context context4 = getContext();
                    context4.getClass();
                    spannableString.setSpan(new l(in.swiggy.android.commonsui.view.fonts.d.b.e(context4, Font.Medium)), 0, str.length(), 0);
                    SpannableString spannableString2 = this.F;
                    if (spannableString2 != null) {
                        int i4 = this.K;
                        spannableString2.setSpan(new ForegroundColorSpan(i4 != -1 ? getContext().getColor(i4) : getCurrentTextColor()), 0, str.length(), 0);
                    }
                }
            }
            CharSequence text = getText();
            CharSequence charSequenceSubSequence = text.subSequence(text.length(), text.length());
            int width = (layout.getWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            int lineCount = layout.getLineCount();
            int lineCount2 = 0;
            while (true) {
                if (lineCount2 >= lineCount) {
                    lineCount2 = layout.getLineCount();
                    break;
                } else if (measuredHeight < layout.getLineBottom(lineCount2) - getLineSpacingExtra()) {
                    break;
                } else {
                    lineCount2++;
                }
            }
            if (lineCount2 <= 0) {
                setText(text);
                d dVar2 = this.I;
                if (dVar2 != null) {
                    dVar2.e(false);
                    return;
                }
                return;
            }
            if (this.N) {
                int i5 = lineCount2 - 2;
                int lineWidth = (int) layout.getLineWidth(i5);
                int lineEnd = layout.getLineEnd(i5);
                int desiredWidth = ((int) (Layout.getDesiredWidth(charSequenceSubSequence, getPaint()) + Layout.getDesiredWidth(this.F, getPaint()))) + 1 + lineWidth;
                if (desiredWidth > width) {
                    setText(x.t(x.t(x.t(text.subSequence(0, lineEnd - D(desiredWidth - width, text.subSequence(0, lineEnd))).toString(), "\n", "", false), "\r", "", false), "…    ", "", false));
                    append(this.F);
                    append(charSequenceSubSequence);
                } else {
                    setText(x.t(x.t(x.t(text.subSequence(0, lineEnd).toString(), "\n", "", false), "\r", "", false), "…    ", "", false));
                    append(this.F);
                    append(charSequenceSubSequence);
                }
                d dVar3 = this.I;
                if (dVar3 != null) {
                    dVar3.e(true);
                    return;
                }
                return;
            }
            int i6 = lineCount2 - 1;
            int lineWidth2 = (int) layout.getLineWidth(i6);
            int lineEnd2 = layout.getLineEnd(i6);
            int desiredWidth2 = ((int) (Layout.getDesiredWidth(charSequenceSubSequence, getPaint()) + Layout.getDesiredWidth(this.F, getPaint()))) + 1 + lineWidth2;
            if (desiredWidth2 > width) {
                setText(text.subSequence(0, lineEnd2 - D(desiredWidth2 - width, text.subSequence(0, lineEnd2))));
                append(this.F);
                append(charSequenceSubSequence);
            } else {
                setText(text.subSequence(0, lineEnd2));
                append(this.F);
                append(charSequenceSubSequence);
            }
            d dVar4 = this.I;
            if (dVar4 != null) {
                dVar4.e(true);
            }
        }
    }

    public final void setCustomEllipsisText(@NotNull String str) {
        str.getClass();
        this.M = str;
    }

    public final void setExpandMoreClickListener(@NotNull c cVar) {
        cVar.getClass();
        this.H = cVar;
    }

    public final void setExpansionMode(int i2) {
        if (i2 != 0) {
            SpannableString spannableString = this.F;
            if (spannableString == null || StringsKt.T(spannableString)) {
                return;
            }
            setMaxLines(this.E);
            return;
        }
        setMaxLines(Integer.MAX_VALUE);
        setText(this.G);
        c cVar = this.H;
        if (cVar != null) {
            cVar.b();
        }
    }

    public final void setExpansionModeChangeListener(@NotNull i iVar) {
        iVar.getClass();
    }

    public final void setIsNewUI(boolean z) {
        this.L = z;
    }

    public final void setIsNextLineMore(boolean z) {
        this.N = z;
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i2) {
        super.setMaxLines(i2);
        this.E = i2;
    }

    public final void setMoreStatusListener(@NotNull d dVar) {
        dVar.getClass();
        this.I = dVar;
    }

    public final void setNumberOfLines(int i2) {
        this.J = i2;
    }

    public final void setOriginalText(String str) {
        this.G = str;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        requestLayout();
    }

    public final void setOriginalText(SpannableString spannableString) {
        this.G = spannableString;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsCustomEllipsisTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DlsCustomEllipsisTextView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DlsCustomEllipsisTextView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
