package androidx.vectordrawable.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class p extends g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PorterDuff.Mode f12211j = PorterDuff.Mode.SRC_IN;
    public n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f12212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorFilter f12213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f12215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f12216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Matrix f12217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f12218i;

    public p(n nVar) {
        this.f12215f = true;
        this.f12216g = new float[9];
        this.f12217h = new Matrix();
        this.f12218i = new Rect();
        this.b = nVar;
        this.f12212c = a(nVar.f12200c, nVar.f12201d);
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f12164a;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f12218i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f12213d;
        if (colorFilter == null) {
            colorFilter = this.f12212c;
        }
        Matrix matrix = this.f12217h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f12216g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fAbs4 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(Barcode.FORMAT_PDF417, iWidth);
        int iMin2 = Math.min(Barcode.FORMAT_PDF417, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && androidx.transition.h.C(this) == 1) {
            canvas.translate(rect.width(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        this.b.b(iMin, iMin2);
        boolean z = this.f12215f;
        n nVar = this.b;
        if (!z) {
            nVar.g(iMin, iMin2);
        } else if (!nVar.a()) {
            this.b.g(iMin, iMin2);
            this.b.f();
        }
        this.b.c(canvas, colorFilter, rect);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f12164a;
        return drawable != null ? drawable.getAlpha() : this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f12164a;
        return drawable != null ? drawable.getColorFilter() : this.f12213d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f12164a != null) {
            return new o(this.f12164a.getConstantState());
        }
        this.b.f12199a = getChangingConfigurations();
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f12164a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.b.b.f12194i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f12164a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.b.b.f12193h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        n nVar = this.b;
        nVar.b = new m();
        TypedArray typedArrayM0 = com.bumptech.glide.d.m0(resources, theme, attributeSet, a.f12149a);
        n nVar2 = this.b;
        m mVar = nVar2.b;
        int i2 = com.bumptech.glide.d.Y(xmlPullParser, "tintMode") ? typedArrayM0.getInt(6, -1) : -1;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i2 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i2 != 5) {
            if (i2 != 9) {
                switch (i2) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        nVar2.f12201d = mode;
        ColorStateList colorStateListN = com.bumptech.glide.d.N(typedArrayM0, xmlPullParser, theme);
        if (colorStateListN != null) {
            nVar2.f12200c = colorStateListN;
        }
        boolean z = nVar2.f12202e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayM0.getBoolean(5, z);
        }
        nVar2.f12202e = z;
        float f2 = mVar.f12195j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f2 = typedArrayM0.getFloat(7, f2);
        }
        mVar.f12195j = f2;
        float f3 = mVar.f12196k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f3 = typedArrayM0.getFloat(8, f3);
        }
        mVar.f12196k = f3;
        if (mVar.f12195j <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            throw new XmlPullParserException(typedArrayM0.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            throw new XmlPullParserException(typedArrayM0.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        mVar.f12193h = typedArrayM0.getDimension(3, mVar.f12193h);
        int i3 = 2;
        float dimension = typedArrayM0.getDimension(2, mVar.f12194i);
        mVar.f12194i = dimension;
        if (mVar.f12193h <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            throw new XmlPullParserException(typedArrayM0.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            throw new XmlPullParserException(typedArrayM0.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = mVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayM0.getFloat(4, alpha);
        }
        mVar.setAlpha(alpha);
        String string = typedArrayM0.getString(0);
        if (string != null) {
            mVar.f12198m = string;
            mVar.o.put(string, mVar);
        }
        typedArrayM0.recycle();
        nVar.f12199a = getChangingConfigurations();
        int i4 = 1;
        nVar.f12208k = true;
        n nVar3 = this.b;
        m mVar2 = nVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        j jVar = mVar2.f12192g;
        androidx.collection.g gVar = mVar2.o;
        arrayDeque.push(jVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == i3) {
                String name = xmlPullParser.getName();
                j jVar2 = (j) arrayDeque.peek();
                if ("path".equals(name)) {
                    i iVar = new i();
                    iVar.c(resources, xmlPullParser, attributeSet, theme);
                    jVar2.b.add(iVar);
                    if (iVar.getPathName() != null) {
                        gVar.put(iVar.getPathName(), iVar);
                    }
                    nVar3.f12199a = nVar3.f12199a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    h hVar = new h();
                    hVar.c(resources, xmlPullParser, attributeSet, theme);
                    jVar2.b.add(hVar);
                    if (hVar.getPathName() != null) {
                        gVar.put(hVar.getPathName(), hVar);
                    }
                    nVar3.f12199a = nVar3.f12199a;
                } else if ("group".equals(name)) {
                    j jVar3 = new j();
                    jVar3.c(resources, xmlPullParser, attributeSet, theme);
                    jVar2.b.add(jVar3);
                    arrayDeque.push(jVar3);
                    if (jVar3.getGroupName() != null) {
                        gVar.put(jVar3.getGroupName(), jVar3);
                    }
                    nVar3.f12199a = nVar3.f12199a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
            i4 = 1;
            i3 = 2;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.f12212c = a(nVar.f12200c, nVar.f12201d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f12164a;
        return drawable != null ? drawable.isAutoMirrored() : this.b.f12202e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        n nVar = this.b;
        if (nVar == null) {
            return false;
        }
        if (nVar.d()) {
            return true;
        }
        ColorStateList colorStateList = this.b.f12200c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f12214e && super.mutate() == this) {
            this.b = new n(this.b);
            this.f12214e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        n nVar = this.b;
        ColorStateList colorStateList = nVar.f12200c;
        if (colorStateList == null || (mode = nVar.f12201d) == null) {
            z = false;
        } else {
            this.f12212c = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        if (!nVar.d() || !nVar.e(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else if (this.b.b.getRootAlpha() != i2) {
            this.b.b.setRootAlpha(i2);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.b.f12202e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f12213d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i2) {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.setTint(i2);
        } else {
            setTintList(ColorStateList.valueOf(i2));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        n nVar = this.b;
        if (nVar.f12200c != colorStateList) {
            nVar.f12200c = colorStateList;
            this.f12212c = a(colorStateList, nVar.f12201d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        n nVar = this.b;
        if (nVar.f12201d != mode) {
            nVar.f12201d = mode;
            this.f12212c = a(nVar.f12200c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f12164a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public p() {
        this.f12215f = true;
        this.f12216g = new float[9];
        this.f12217h = new Matrix();
        this.f12218i = new Rect();
        this.b = new n();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f12164a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
