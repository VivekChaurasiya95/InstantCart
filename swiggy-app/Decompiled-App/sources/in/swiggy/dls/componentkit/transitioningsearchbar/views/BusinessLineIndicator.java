package in.swiggy.dls.componentkit.transitioningsearchbar.views;

import android.animation.ArgbEvaluator;
import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.util.AttributeSet;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.dls.componentkit.e;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lin/swiggy/dls/componentkit/transitioningsearchbar/views/BusinessLineIndicator;", "Lin/swiggy/android/dls/textview/DlsTextView;", "", "Lin/swiggy/dls/componentkit/transitioningsearchbar/datamodel/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/transitioningsearchbar/datamodel/b;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/transitioningsearchbar/datamodel/b;)V", "", "value", "E", "F", "getTransitionProgress", "()F", "setTransitionProgress", "(F)V", "transitionProgress", "", "I", "Ljava/lang/Integer;", "getIndicatorBackground", "()Ljava/lang/Integer;", "setIndicatorBackground", "(Ljava/lang/Integer;)V", "indicatorBackground", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BusinessLineIndicator extends DlsTextView {
    public in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.b D;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public float transitionProgress;
    public final ArgbEvaluator F;
    public final IntEvaluator G;
    public final FloatEvaluator H;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public Integer indicatorBackground;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BusinessLineIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.F = new ArgbEvaluator();
        this.G = new IntEvaluator();
        this.H = new FloatEvaluator();
        this.J = getResources().getDimensionPixelSize(e.dls_ck_dimen_6dp);
        this.K = getResources().getDimensionPixelSize(e.dls_ck_dimen_13dp);
        this.L = getResources().getDimensionPixelSize(e.dls_ck_dimen_12dp);
        this.M = getResources().getDimensionPixelSize(e.dls_ck_dimen_4dp);
        this.N = getResources().getDimensionPixelSize(e.dls_ck_dimen_24dp);
        this.O = getResources().getDimensionPixelSize(e.dls_ck_dimen_20dp);
        int dimensionPixelSize = getResources().getDimensionPixelSize(e.dls_ck_dimen_13dp);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(e.dls_ck_dimen_4dp);
        setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
        setTextStyle(TextStyle.BODY3_BOLD);
    }

    public final void D() {
        in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.b bVar = this.D;
        if (bVar == null) {
            return;
        }
        String str = bVar.b;
        setTextStyle(TextStyle.BODY2_BOLD);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) bVar.f82208a);
        if (str.length() == 0) {
            setText(spannableStringBuilder);
            return;
        }
        spannableStringBuilder.append((CharSequence) "\n");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        int length2 = spannableStringBuilder.length();
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(11, true), length, length2, 33);
        spannableStringBuilder.setSpan(new TypefaceSpan("gilroy_medium"), length, length2, 33);
        spannableStringBuilder.setSpan(new StyleSpan(0), length, length2, 33);
        setText(spannableStringBuilder);
    }

    public final void E(float f2) {
        in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.b bVar = this.D;
        if (bVar == null) {
            return;
        }
        boolean z = bVar.f82213g;
        if (getBackground() == null) {
            setBackground(new GradientDrawable());
        }
        Drawable background = getBackground();
        background.getClass();
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        Integer numValueOf = Integer.valueOf(bVar.f82212f);
        Integer num = this.indicatorBackground;
        Object objEvaluate = this.F.evaluate(f2, numValueOf, Integer.valueOf(num != null ? num.intValue() : -16777216));
        objEvaluate.getClass();
        gradientDrawable.setColor(((Integer) objEvaluate).intValue());
        Integer numValueOf2 = Integer.valueOf(this.J);
        Integer numValueOf3 = Integer.valueOf(this.K);
        IntEvaluator intEvaluator = this.G;
        Integer numEvaluate = intEvaluator.evaluate(f2, numValueOf2, numValueOf3);
        Integer numEvaluate2 = intEvaluator.evaluate(f2, Integer.valueOf(this.L), Integer.valueOf(this.M));
        Float fEvaluate = this.H.evaluate(f2, (Number) Integer.valueOf(this.N), (Number) Integer.valueOf(this.O));
        fEvaluate.getClass();
        gradientDrawable.setCornerRadius(fEvaluate.floatValue());
        numEvaluate.getClass();
        int iIntValue = numEvaluate.intValue();
        numEvaluate2.getClass();
        setPadding(iIntValue, numEvaluate2.intValue(), numEvaluate.intValue(), numEvaluate2.intValue());
        B(bVar.f82210d, TextColor.COLOR_BACKGROUND_PRIMARY, f2);
        if (f2 == 1.0f || f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            setAccessibilityDelegate(new a(f2, this));
        }
        String str = bVar.f82208a;
        String strQ = z ? l.q(" ", str, " ", bVar.b, " ") : w.D(" ", str, " ");
        float f3 = z ? 0.3f : 0.01f;
        if (f2 > f3 && !strQ.equals(getText())) {
            setMaxLines(1);
            setText(strQ);
            setTextStyle(TextStyle.BODY3_BOLD);
            invalidate();
            return;
        }
        if (f2 >= f3 || !strQ.equals(getText())) {
            return;
        }
        D();
        setMaxLines(2);
        invalidate();
    }

    public final Integer getIndicatorBackground() {
        return this.indicatorBackground;
    }

    public final float getTransitionProgress() {
        return this.transitionProgress;
    }

    public void setDataModel(@NotNull in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.b model) {
        model.getClass();
        this.D = model;
        D();
        setMaxLines(2);
        setTextAlignment(4);
        Context context = getContext();
        context.getClass();
        this.indicatorBackground = Integer.valueOf(in.swiggy.android.feature.logout.a.g0(context, model.f82209c));
        E(this.transitionProgress);
    }

    public final void setIndicatorBackground(Integer num) {
        this.indicatorBackground = num;
    }

    public final void setTransitionProgress(float f2) {
        float f3 = this.transitionProgress;
        if (f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f2 == 1.0f) {
            return;
        }
        if (f3 == 1.0f && f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        this.transitionProgress = f2;
        E(f2);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.b m418getDataModel() {
        return this.D;
    }
}
