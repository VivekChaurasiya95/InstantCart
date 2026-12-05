package androidx.vectordrawable.graphics.drawable;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f12175a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f12176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f12177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12182i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Matrix f12183j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f12184k;

    public j(j jVar, androidx.collection.g gVar) {
        l hVar;
        this.f12175a = new Matrix();
        this.b = new ArrayList();
        this.f12176c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12177d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12178e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12179f = 1.0f;
        this.f12180g = 1.0f;
        this.f12181h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12182i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Matrix matrix = new Matrix();
        this.f12183j = matrix;
        this.f12184k = null;
        this.f12176c = jVar.f12176c;
        this.f12177d = jVar.f12177d;
        this.f12178e = jVar.f12178e;
        this.f12179f = jVar.f12179f;
        this.f12180g = jVar.f12180g;
        this.f12181h = jVar.f12181h;
        this.f12182i = jVar.f12182i;
        String str = jVar.f12184k;
        this.f12184k = str;
        if (str != null) {
            gVar.put(str, this);
        }
        matrix.set(jVar.f12183j);
        ArrayList arrayList = jVar.b;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = arrayList.get(i2);
            if (obj instanceof j) {
                this.b.add(new j((j) obj, gVar));
            } else {
                if (obj instanceof i) {
                    i iVar = (i) obj;
                    i iVar2 = new i(iVar);
                    iVar2.f12166e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    iVar2.f12168g = 1.0f;
                    iVar2.f12169h = 1.0f;
                    iVar2.f12170i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    iVar2.f12171j = 1.0f;
                    iVar2.f12172k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    iVar2.f12173l = Paint.Cap.BUTT;
                    iVar2.f12174m = Paint.Join.MITER;
                    iVar2.n = 4.0f;
                    iVar2.f12165d = iVar.f12165d;
                    iVar2.f12166e = iVar.f12166e;
                    iVar2.f12168g = iVar.f12168g;
                    iVar2.f12167f = iVar.f12167f;
                    iVar2.f12186c = iVar.f12186c;
                    iVar2.f12169h = iVar.f12169h;
                    iVar2.f12170i = iVar.f12170i;
                    iVar2.f12171j = iVar.f12171j;
                    iVar2.f12172k = iVar.f12172k;
                    iVar2.f12173l = iVar.f12173l;
                    iVar2.f12174m = iVar.f12174m;
                    iVar2.n = iVar.n;
                    hVar = iVar2;
                } else {
                    if (!(obj instanceof h)) {
                        defpackage.e.f("Unknown object in the tree!");
                        throw null;
                    }
                    hVar = new h((h) obj);
                }
                this.b.add(hVar);
                Object obj2 = hVar.b;
                if (obj2 != null) {
                    gVar.put(obj2, hVar);
                }
            }
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.k
    public final boolean a() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return false;
            }
            if (((k) arrayList.get(i2)).a()) {
                return true;
            }
            i2++;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.k
    public final boolean b(int[] iArr) {
        int i2 = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return zB;
            }
            zB |= ((k) arrayList.get(i2)).b(iArr);
            i2++;
        }
    }

    public final void c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray typedArrayM0 = com.bumptech.glide.d.m0(resources, theme, attributeSet, a.b);
        float f2 = this.f12176c;
        if (com.bumptech.glide.d.Y(xmlPullParser, "rotation")) {
            f2 = typedArrayM0.getFloat(5, f2);
        }
        this.f12176c = f2;
        this.f12177d = typedArrayM0.getFloat(1, this.f12177d);
        this.f12178e = typedArrayM0.getFloat(2, this.f12178e);
        float f3 = this.f12179f;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
            f3 = typedArrayM0.getFloat(3, f3);
        }
        this.f12179f = f3;
        float f4 = this.f12180g;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
            f4 = typedArrayM0.getFloat(4, f4);
        }
        this.f12180g = f4;
        float f5 = this.f12181h;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
            f5 = typedArrayM0.getFloat(6, f5);
        }
        this.f12181h = f5;
        float f6 = this.f12182i;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
            f6 = typedArrayM0.getFloat(7, f6);
        }
        this.f12182i = f6;
        String string = typedArrayM0.getString(0);
        if (string != null) {
            this.f12184k = string;
        }
        d();
        typedArrayM0.recycle();
    }

    public final void d() {
        Matrix matrix = this.f12183j;
        matrix.reset();
        matrix.postTranslate(-this.f12177d, -this.f12178e);
        matrix.postScale(this.f12179f, this.f12180g);
        matrix.postRotate(this.f12176c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        matrix.postTranslate(this.f12181h + this.f12177d, this.f12182i + this.f12178e);
    }

    public String getGroupName() {
        return this.f12184k;
    }

    public Matrix getLocalMatrix() {
        return this.f12183j;
    }

    public float getPivotX() {
        return this.f12177d;
    }

    public float getPivotY() {
        return this.f12178e;
    }

    public float getRotation() {
        return this.f12176c;
    }

    public float getScaleX() {
        return this.f12179f;
    }

    public float getScaleY() {
        return this.f12180g;
    }

    public float getTranslateX() {
        return this.f12181h;
    }

    public float getTranslateY() {
        return this.f12182i;
    }

    public void setPivotX(float f2) {
        if (f2 != this.f12177d) {
            this.f12177d = f2;
            d();
        }
    }

    public void setPivotY(float f2) {
        if (f2 != this.f12178e) {
            this.f12178e = f2;
            d();
        }
    }

    public void setRotation(float f2) {
        if (f2 != this.f12176c) {
            this.f12176c = f2;
            d();
        }
    }

    public void setScaleX(float f2) {
        if (f2 != this.f12179f) {
            this.f12179f = f2;
            d();
        }
    }

    public void setScaleY(float f2) {
        if (f2 != this.f12180g) {
            this.f12180g = f2;
            d();
        }
    }

    public void setTranslateX(float f2) {
        if (f2 != this.f12181h) {
            this.f12181h = f2;
            d();
        }
    }

    public void setTranslateY(float f2) {
        if (f2 != this.f12182i) {
            this.f12182i = f2;
            d();
        }
    }

    public j() {
        this.f12175a = new Matrix();
        this.b = new ArrayList();
        this.f12176c = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12177d = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12178e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12179f = 1.0f;
        this.f12180g = 1.0f;
        this.f12181h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12182i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f12183j = new Matrix();
        this.f12184k = null;
    }
}
