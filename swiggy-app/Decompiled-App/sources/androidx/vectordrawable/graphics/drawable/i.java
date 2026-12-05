package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.compose.runtime.snapshots.x;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f12165d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public x f12167f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12166e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12168g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12169h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12170i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12171j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12172k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint.Cap f12173l = Paint.Cap.BUTT;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint.Join f12174m = Paint.Join.MITER;
    public float n = 4.0f;

    @Override // androidx.vectordrawable.graphics.drawable.k
    public final boolean a() {
        return this.f12167f.d() || this.f12165d.d();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // androidx.vectordrawable.graphics.drawable.k
    public final boolean b(int[] iArr) {
        boolean z;
        x xVar = this.f12167f;
        boolean z2 = true;
        if (xVar.d()) {
            ColorStateList colorStateList = (ColorStateList) xVar.f6789c;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != xVar.f6788a) {
                xVar.f6788a = colorForState;
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        x xVar2 = this.f12165d;
        if (xVar2.d()) {
            ColorStateList colorStateList2 = (ColorStateList) xVar2.f6789c;
            int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
            if (colorForState2 != xVar2.f6788a) {
                xVar2.f6788a = colorForState2;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        return z | z2;
    }

    public final void c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray typedArrayM0 = com.bumptech.glide.d.m0(resources, theme, attributeSet, a.f12150c);
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
            String string = typedArrayM0.getString(0);
            if (string != null) {
                this.b = string;
            }
            String string2 = typedArrayM0.getString(2);
            if (string2 != null) {
                this.f12185a = androidx.transition.o.p(string2);
            }
            this.f12167f = com.bumptech.glide.d.O(typedArrayM0, xmlPullParser, theme, "fillColor", 1);
            float f2 = this.f12169h;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                f2 = typedArrayM0.getFloat(12, f2);
            }
            this.f12169h = f2;
            int i2 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayM0.getInt(8, -1) : -1;
            Paint.Cap cap = this.f12173l;
            if (i2 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i2 == 1) {
                cap = Paint.Cap.ROUND;
            } else if (i2 == 2) {
                cap = Paint.Cap.SQUARE;
            }
            this.f12173l = cap;
            int i3 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayM0.getInt(9, -1) : -1;
            Paint.Join join = this.f12174m;
            if (i3 == 0) {
                join = Paint.Join.MITER;
            } else if (i3 == 1) {
                join = Paint.Join.ROUND;
            } else if (i3 == 2) {
                join = Paint.Join.BEVEL;
            }
            this.f12174m = join;
            float f3 = this.n;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                f3 = typedArrayM0.getFloat(10, f3);
            }
            this.n = f3;
            this.f12165d = com.bumptech.glide.d.O(typedArrayM0, xmlPullParser, theme, "strokeColor", 3);
            float f4 = this.f12168g;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                f4 = typedArrayM0.getFloat(11, f4);
            }
            this.f12168g = f4;
            float f5 = this.f12166e;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                f5 = typedArrayM0.getFloat(4, f5);
            }
            this.f12166e = f5;
            float f6 = this.f12171j;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                f6 = typedArrayM0.getFloat(6, f6);
            }
            this.f12171j = f6;
            float f7 = this.f12172k;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                f7 = typedArrayM0.getFloat(7, f7);
            }
            this.f12172k = f7;
            float f8 = this.f12170i;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                f8 = typedArrayM0.getFloat(5, f8);
            }
            this.f12170i = f8;
            int i4 = this.f12186c;
            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                i4 = typedArrayM0.getInt(13, i4);
            }
            this.f12186c = i4;
        }
        typedArrayM0.recycle();
    }

    public float getFillAlpha() {
        return this.f12169h;
    }

    public int getFillColor() {
        return this.f12167f.f6788a;
    }

    public float getStrokeAlpha() {
        return this.f12168g;
    }

    public int getStrokeColor() {
        return this.f12165d.f6788a;
    }

    public float getStrokeWidth() {
        return this.f12166e;
    }

    public float getTrimPathEnd() {
        return this.f12171j;
    }

    public float getTrimPathOffset() {
        return this.f12172k;
    }

    public float getTrimPathStart() {
        return this.f12170i;
    }

    public void setFillAlpha(float f2) {
        this.f12169h = f2;
    }

    public void setFillColor(int i2) {
        this.f12167f.f6788a = i2;
    }

    public void setStrokeAlpha(float f2) {
        this.f12168g = f2;
    }

    public void setStrokeColor(int i2) {
        this.f12165d.f6788a = i2;
    }

    public void setStrokeWidth(float f2) {
        this.f12166e = f2;
    }

    public void setTrimPathEnd(float f2) {
        this.f12171j = f2;
    }

    public void setTrimPathOffset(float f2) {
        this.f12172k = f2;
    }

    public void setTrimPathStart(float f2) {
        this.f12170i = f2;
    }
}
