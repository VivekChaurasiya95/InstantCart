package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.cardview.c;
import androidx.cardview.d;
import in.swiggy.android.nux.loginlimit.h;
import in.swiggy.android.widget.compact.item.compose.factory.j;

/* JADX INFO: loaded from: classes3.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f2036f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2037a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f2038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f2040e;

    public CardView(Context context, AttributeSet attributeSet, int i2) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i2);
        Rect rect = new Rect();
        this.f2038c = rect;
        this.f2039d = new Rect();
        j jVar = new j(this);
        this.f2040e = jVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.CardView, i2, c.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(d.CardView_cardBackgroundColor)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(d.CardView_cardBackgroundColor);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f2036f);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(androidx.cardview.b.cardview_light_background) : getResources().getColor(androidx.cardview.b.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(d.CardView_cardCornerRadius, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(d.CardView_cardElevation, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(d.CardView_cardMaxElevation, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f2037a = typedArrayObtainStyledAttributes.getBoolean(d.CardView_cardUseCompatPadding, false);
        this.b = typedArrayObtainStyledAttributes.getBoolean(d.CardView_cardPreventCornerOverlap, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.CardView_contentPadding, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.CardView_contentPaddingLeft, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.CardView_contentPaddingTop, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.CardView_contentPaddingRight, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(d.CardView_contentPaddingBottom, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(d.CardView_android_minWidth, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(d.CardView_android_minHeight, 0);
        typedArrayObtainStyledAttributes.recycle();
        a aVar = new a(colorStateListValueOf, dimension);
        jVar.b = aVar;
        setBackgroundDrawable(aVar);
        setClipToOutline(true);
        setElevation(dimension2);
        h.S(jVar, dimension3);
    }

    public void b(int i2, int i3, int i4, int i5) {
        this.f2038c.set(i2, i3, i4, i5);
        h.c0(this.f2040e);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return ((a) this.f2040e.b).f2047h;
    }

    public float getCardElevation() {
        return ((CardView) this.f2040e.f69688c).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f2038c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f2038c.left;
    }

    public int getContentPaddingRight() {
        return this.f2038c.right;
    }

    public int getContentPaddingTop() {
        return this.f2038c.top;
    }

    public float getMaxCardElevation() {
        return ((a) this.f2040e.b).f2044e;
    }

    public boolean getPreventCornerOverlap() {
        return this.b;
    }

    public float getRadius() {
        return ((a) this.f2040e.b).f2041a;
    }

    public boolean getUseCompatPadding() {
        return this.f2037a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    public void setCardBackgroundColor(int i2) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
        a aVar = (a) this.f2040e.b;
        if (colorStateListValueOf == null) {
            aVar.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        aVar.f2047h = colorStateListValueOf;
        aVar.b.setColor(colorStateListValueOf.getColorForState(aVar.getState(), aVar.f2047h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public void setCardElevation(float f2) {
        ((CardView) this.f2040e.f69688c).setElevation(f2);
    }

    public void setMaxCardElevation(float f2) {
        h.S(this.f2040e, f2);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i2) {
        super.setMinimumHeight(i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i2) {
        super.setMinimumWidth(i2);
    }

    @Override // android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i2, int i3, int i4, int i5) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.b) {
            this.b = z;
            j jVar = this.f2040e;
            h.S(jVar, ((a) jVar.b).f2044e);
        }
    }

    public void setRadius(float f2) {
        a aVar = (a) this.f2040e.b;
        if (f2 == aVar.f2041a) {
            return;
        }
        aVar.f2041a = f2;
        aVar.b(null);
        aVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f2037a != z) {
            this.f2037a = z;
            j jVar = this.f2040e;
            h.S(jVar, ((a) jVar.b).f2044e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        a aVar = (a) this.f2040e.b;
        if (colorStateList == null) {
            aVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        aVar.f2047h = colorStateList;
        aVar.b.setColor(colorStateList.getColorForState(aVar.getState(), aVar.f2047h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.cardview.a.cardViewStyle);
    }

    public CardView(Context context) {
        this(context, null);
    }
}
