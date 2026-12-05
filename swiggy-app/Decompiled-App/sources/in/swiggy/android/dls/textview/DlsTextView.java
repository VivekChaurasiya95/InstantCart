package in.swiggy.android.dls.textview;

import android.R;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatTextView;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class DlsTextView extends AppCompatTextView {
    public static final int[] C = {R.attr.fontFamily};
    public int A;
    public SparseArray B;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f45198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ThemeType f45199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Resources.Theme[] f45200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.bumptech.glide.d f45201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public kotlin.jvm.internal.m f45202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f45203m;
    public ValueAnimator n;
    public u o;
    public int[] p;
    public float[] q;
    public int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public int w;
    public TextStyleV2 x;
    public ThemeType y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        TextStyle textStyle = TextStyle.BODY1_REGULAR;
        int iOrdinal = textStyle.ordinal();
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        this.f45198h = textColor.ordinal();
        this.f45199i = ThemeType.DEFAULT;
        this.f45201k = new c(textColor);
        this.f45202l = new d(textStyle);
        this.f45203m = LazyKt.lazy(new in.swiggy.android.commons.utils.q(28));
        this.w = -1;
        this.z = -1;
        this.t = getPaddingTop();
        this.u = getPaddingBottom();
        setIncludeFontPadding(false);
        addOnAttachStateChangeListener(new androidx.compose.ui.graphics.f(this, 1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, in.swiggy.android.dls.r.DlsTextView, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        int i2 = typedArrayObtainStyledAttributes.getInt(in.swiggy.android.dls.r.DlsTextView_dlsTextColor, this.f45198h);
        TextColor.Companion.getClass();
        setTextColor(TextColor.VALUES[i2]);
        int i3 = typedArrayObtainStyledAttributes.getInt(in.swiggy.android.dls.r.DlsTextView_dlsTextStyle, -1);
        int i4 = typedArrayObtainStyledAttributes.getInt(in.swiggy.android.dls.r.DlsTextView_dlsTextStyleV2, -1);
        if (i4 != -1) {
            TextStyleV2.Companion.getClass();
            setTextStyleV2(TextStyleV2.VALUES[i4]);
        } else if (i3 != -1) {
            TextStyle.Companion.getClass();
            setTextStyle(TextStyle.VALUES[i3]);
        } else {
            TextStyle.Companion.getClass();
            setTextStyle(TextStyle.VALUES[iOrdinal]);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private final ArgbEvaluator getArgbEvaluator() {
        return (ArgbEvaluator) this.f45203m.getF87262a();
    }

    public static void q(DlsTextView dlsTextView, ValueAnimator valueAnimator) {
        super.setTextColor(((Integer) com.appsflyer.internal.k.f(valueAnimator)).intValue());
    }

    public final void A(TextColor textColor, long j2) {
        textColor.getClass();
        u();
        this.f45201k = new c(textColor);
        this.f45198h = textColor.ordinal();
        v();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(getArgbEvaluator(), Integer.valueOf(getCurrentTextColor()), Integer.valueOf(y(textColor.getColorAttr())));
        valueAnimatorOfObject.setDuration(j2);
        valueAnimatorOfObject.addUpdateListener(new in.swiggy.android.discovery.category.e(2, this));
        valueAnimatorOfObject.start();
        this.n = valueAnimatorOfObject;
    }

    public final void B(TextColor textColor, TextColor textColor2, float f2) {
        textColor.getClass();
        textColor2.getClass();
        u();
        this.f45201k = new c(textColor2);
        this.f45198h = textColor2.ordinal();
        v();
        Object objEvaluate = getArgbEvaluator().evaluate(f2, Integer.valueOf(y(textColor.getColorAttr())), Integer.valueOf(y(textColor2.getColorAttr())));
        objEvaluate.getClass();
        super.setTextColor(((Integer) objEvaluate).intValue());
    }

    public final void C(ThemeType themeType) {
        themeType.getClass();
        if (this.f45199i == themeType) {
            return;
        }
        u();
        this.f45199i = themeType;
        this.w = -1;
        kotlin.jvm.internal.m mVar = this.f45202l;
        if (mVar instanceof d) {
            TextStyle textStyle = ((d) mVar).q;
            t(com.facebook.appevents.c.I0(textStyle));
            setAllCaps(com.facebook.appevents.c.A(textStyle));
        } else {
            if (!(mVar instanceof e)) {
                androidx.work.impl.model.p.j();
                return;
            }
            TextStyleV2 textStyleV2 = ((e) mVar).q;
            t(textStyleV2);
            textStyleV2.getClass();
            int i2 = w.b[textStyleV2.ordinal()];
            boolean z = true;
            if (i2 != 1 && i2 != 2 && i2 != 3) {
                z = false;
            }
            setAllCaps(z);
        }
        x();
        if (this.o == null && this.p == null) {
            return;
        }
        s();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 == this.r && i3 == this.s) {
            return;
        }
        this.r = i2;
        this.s = i3;
        s();
    }

    public final void r(TextColor textColor, TextColor textColor2) {
        super.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{R.attr.state_enabled}}, new int[]{y(textColor2.getColorAttr()), y(textColor.getColorAttr())}));
    }

    public final void s() {
        float[] fArrB;
        int[] iArr;
        int[] iArr2 = this.p;
        u uVar = this.o;
        if ((iArr2 == null && uVar == null) || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        float compoundPaddingLeft = getCompoundPaddingLeft();
        float compoundPaddingTop = getCompoundPaddingTop();
        float width = (getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
        float height = (getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom();
        if (iArr2 != null) {
            float[] fArr = this.q;
            if (fArr == null) {
                int length = iArr2.length;
                float[] fArr2 = new float[length];
                for (int i2 = 0; i2 < length; i2++) {
                    fArr2[i2] = iArr2.length <= 1 ? 0.0f : i2 / (iArr2.length - 1);
                }
                fArr = fArr2;
            }
            iArr = iArr2;
            fArrB = fArr;
        } else {
            if (uVar == null) {
                return;
            }
            TextGradient textGradientA = uVar.a();
            ThemeType themeType = this.f45199i;
            Context context = getContext();
            context.getClass();
            i iVarE = in.swiggy.android.utils.toolargetool.d.E(context, textGradientA, themeType);
            int[] iArrA = iVarE.a();
            fArrB = iVarE.b();
            iArr = iArrA;
        }
        j jVarA = k.a(width, height, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, compoundPaddingLeft, compoundPaddingTop);
        getPaint().setShader(new LinearGradient(jVarA.c(), jVarA.d(), jVarA.a(), jVarA.b(), iArr, fArrB, Shader.TileMode.CLAMP));
        invalidate();
    }

    public final void setGradientDataModel(u uVar) {
        if (u()) {
            x();
        }
        this.p = null;
        this.q = null;
        this.o = uVar;
        if (uVar != null) {
            s();
        } else {
            v();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
        if (!this.v) {
            this.t = i3;
            this.u = i5;
            this.x = null;
            this.y = null;
            this.z = -1;
        }
        super.setPadding(i2, i3, i4, i5);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, int i2) {
        context.getClass();
        this.A = 0;
        this.x = null;
        this.y = null;
        this.z = -1;
        super.setTextAppearance(context, i2);
    }

    public final void setTextColor(@NotNull TextColor textColor) {
        textColor.getClass();
        u();
        this.f45201k = new c(textColor);
        this.f45198h = textColor.ordinal();
        v();
        super.setTextColor(y(textColor.getColorAttr()));
    }

    @kotlin.d
    public final void setTextStyle(@NotNull TextStyle textStyle) {
        textStyle.getClass();
        TextStyleV2 textStyleV2I0 = com.facebook.appevents.c.I0(textStyle);
        if (u()) {
            x();
        }
        this.f45202l = new d(textStyle);
        t(textStyleV2I0);
        setAllCaps(com.facebook.appevents.c.A(textStyle));
    }

    public final void setTextStyleV2(@NotNull TextStyleV2 textStyleV2) {
        textStyleV2.getClass();
        if (u()) {
            x();
        }
        this.f45202l = new e(textStyleV2);
        t(textStyleV2);
        int i2 = w.b[textStyleV2.ordinal()];
        boolean z = true;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            z = false;
        }
        setAllCaps(z);
    }

    public final void t(TextStyleV2 textStyleV2) {
        Typeface typefaceA;
        Typeface typeface;
        int iIndexOfKey;
        int iQ = this.w;
        if (iQ == -1) {
            Context context = getContext();
            context.getClass();
            iQ = com.facebook.appevents.cloudbridge.c.q(context, w());
            this.w = iQ;
        }
        if (this.x == textStyleV2 && this.y == this.f45199i && this.z == iQ) {
            return;
        }
        double multiplier = textStyleV2.getMultiplier().getMultiplier();
        int iO = kotlin.jvm.internal.m.O(w(), textStyleV2.getFontStyleAttr());
        if (this.A != iO) {
            SparseArray sparseArray = this.B;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(iO)) < 0) {
                TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(iO, C);
                typedArrayObtainStyledAttributes.getClass();
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                if (resourceId != 0) {
                    try {
                        typefaceA = androidx.core.content.res.m.a(getContext(), resourceId);
                    } catch (Resources.NotFoundException unused) {
                    }
                } else {
                    String string = typedArrayObtainStyledAttributes.getString(0);
                    typefaceA = string != null ? Typeface.create(string, 0) : null;
                }
                typedArrayObtainStyledAttributes.recycle();
                if (typefaceA == null) {
                    typeface = null;
                } else {
                    if (sparseArray == null) {
                        sparseArray = new SparseArray(4);
                        this.B = sparseArray;
                    }
                    sparseArray.put(iO, typefaceA);
                    typeface = typefaceA;
                }
            } else {
                typeface = (Typeface) sparseArray.valueAt(iIndexOfKey);
            }
            if (typeface != null) {
                setTypeface(typeface);
            } else {
                setTextAppearance(iO);
            }
            this.A = iO;
        }
        double d2 = ((double) iQ) * multiplier;
        float fApplyDimension = TypedValue.applyDimension(1, (float) (((double) textStyleV2.getLineHeightMultiplier()) * d2), getContext().getResources().getDisplayMetrics());
        float f2 = (float) d2;
        if (f2 < 16.0f) {
            getPaint().setSubpixelText(false);
            getPaint().setAntiAlias(true);
            getPaint().setLinearText(true);
        } else {
            getPaint().setSubpixelText(true);
            getPaint().setAntiAlias(true);
            getPaint().setLinearText(false);
        }
        setTextSize(1, f2);
        int iB = kotlin.math.c.b(fApplyDimension) - (getPaint().getFontMetricsInt().descent - getPaint().getFontMetricsInt().ascent);
        if (iB < 0) {
            iB = 0;
        }
        setLineSpacing(iB, 1.0f);
        int iApplyDimension = textStyleV2.getFirstBaselineToTopHeightDelta() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : (int) TypedValue.applyDimension(1, textStyleV2.getFirstBaselineToTopHeightDelta(), getContext().getResources().getDisplayMetrics());
        int iApplyDimension2 = textStyleV2.getLastBaselineToBottomHeightDelta() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 0 : (int) TypedValue.applyDimension(1, textStyleV2.getLastBaselineToBottomHeightDelta(), getContext().getResources().getDisplayMetrics());
        int i2 = this.t + iApplyDimension;
        int i3 = this.u + iApplyDimension2;
        if (getPaddingTop() != i2 || getPaddingBottom() != i3) {
            this.v = true;
            try {
                setPaddingRelative(getPaddingStart(), i2, getPaddingEnd(), i3);
                this.v = false;
            } catch (Throwable th) {
                this.v = false;
                throw th;
            }
        }
        Resources resources = getResources();
        resources.getClass();
        setLetterSpacing(com.facebook.appevents.cloudbridge.c.v(textStyleV2, resources));
        this.x = textStyleV2;
        this.y = this.f45199i;
        this.z = iQ;
    }

    public final boolean u() {
        ValueAnimator valueAnimator = this.n;
        boolean z = valueAnimator != null;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.n = null;
        return z;
    }

    public final void v() {
        if (this.o == null && this.p == null && getPaint().getShader() == null) {
            return;
        }
        this.o = null;
        this.p = null;
        this.q = null;
        getPaint().setShader(null);
        invalidate();
    }

    public final Resources.Theme w() {
        if (this.f45199i == ThemeType.DEFAULT) {
            Resources.Theme theme = getContext().getTheme();
            theme.getClass();
            return theme;
        }
        Resources.Theme[] themeArr = this.f45200j;
        if (themeArr == null) {
            themeArr = new Resources.Theme[ThemeType.getEntries().size()];
            this.f45200j = themeArr;
        }
        int iOrdinal = this.f45199i.ordinal();
        Resources.Theme theme2 = themeArr[iOrdinal];
        if (theme2 != null) {
            return theme2;
        }
        Resources.Theme theme3 = new ContextThemeWrapper(getContext(), kotlin.jvm.internal.u.j0(this.f45199i)).getTheme();
        themeArr[iOrdinal] = theme3;
        theme3.getClass();
        return theme3;
    }

    public final void x() {
        com.bumptech.glide.d dVar = this.f45201k;
        if (dVar instanceof c) {
            super.setTextColor(y(((c) dVar).f45208k.getColorAttr()));
        } else if (!(dVar instanceof b)) {
            androidx.work.impl.model.p.j();
        } else {
            b bVar = (b) dVar;
            r(bVar.K0(), bVar.J0());
        }
    }

    public final int y(int i2) {
        int iO = kotlin.jvm.internal.m.O(w(), i2);
        if (iO != 0) {
            return getContext().getColor(iO);
        }
        Context context = getContext();
        context.getClass();
        return kotlin.jvm.internal.m.R(i2, context, w());
    }

    public final void z(TextColor textColor, TextColor textColor2) {
        textColor.getClass();
        textColor2.getClass();
        u();
        this.f45201k = new b(textColor, textColor2);
        this.f45198h = textColor.ordinal();
        v();
        r(textColor, textColor2);
    }

    @Override // android.widget.TextView
    @kotlin.d
    public void setTextAppearance(int i2) {
        this.A = 0;
        this.x = null;
        this.y = null;
        this.z = -1;
        super.setTextAppearance(i2);
    }

    @Override // android.widget.TextView
    @kotlin.d
    public /* synthetic */ void setTextColor(int i2) {
        super.setTextColor(i2);
    }

    @Override // android.widget.TextView
    @kotlin.d
    public /* synthetic */ void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    public /* synthetic */ DlsTextView(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DlsTextView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }
}
