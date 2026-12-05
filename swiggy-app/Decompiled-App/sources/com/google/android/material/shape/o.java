package com.google.android.material.shape;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k f22338m = new k(0.5f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.facebook.appevents.f f22339a = new l();
    public com.facebook.appevents.f b = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.facebook.appevents.f f22340c = new l();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.facebook.appevents.f f22341d = new l();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f22342e = new a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f22343f = new a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f22344g = new a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f22345h = new a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f22346i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f22347j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f22348k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f22349l;

    public o() {
        int i2 = 0;
        this.f22346i = new e(i2);
        this.f22347j = new e(i2);
        this.f22348k = new e(i2);
        this.f22349l = new e(i2);
    }

    public static m a(Context context, int i2, int i3, c cVar) {
        if (i3 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i2);
            i2 = i3;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, com.google.android.material.l.ShapeAppearance);
        try {
            int i4 = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.ShapeAppearance_cornerFamily, 0);
            int i5 = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.ShapeAppearance_cornerFamilyTopLeft, i4);
            int i6 = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.ShapeAppearance_cornerFamilyTopRight, i4);
            int i7 = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.ShapeAppearance_cornerFamilyBottomRight, i4);
            int i8 = typedArrayObtainStyledAttributes.getInt(com.google.android.material.l.ShapeAppearance_cornerFamilyBottomLeft, i4);
            c cVarC = c(typedArrayObtainStyledAttributes, com.google.android.material.l.ShapeAppearance_cornerSize, cVar);
            c cVarC2 = c(typedArrayObtainStyledAttributes, com.google.android.material.l.ShapeAppearance_cornerSizeTopLeft, cVarC);
            c cVarC3 = c(typedArrayObtainStyledAttributes, com.google.android.material.l.ShapeAppearance_cornerSizeTopRight, cVarC);
            c cVarC4 = c(typedArrayObtainStyledAttributes, com.google.android.material.l.ShapeAppearance_cornerSizeBottomRight, cVarC);
            c cVarC5 = c(typedArrayObtainStyledAttributes, com.google.android.material.l.ShapeAppearance_cornerSizeBottomLeft, cVarC);
            m mVar = new m();
            mVar.f22327a = com.facebook.appevents.internal.e.l(i5);
            mVar.f22330e = cVarC2;
            mVar.b = com.facebook.appevents.internal.e.l(i6);
            mVar.f22331f = cVarC3;
            mVar.f22328c = com.facebook.appevents.internal.e.l(i7);
            mVar.f22332g = cVarC4;
            mVar.f22329d = com.facebook.appevents.internal.e.l(i8);
            mVar.f22333h = cVarC5;
            return mVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static m b(Context context, AttributeSet attributeSet, int i2, int i3) {
        a aVar = new a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.l.MaterialShape, i2, i3);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.l.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i2, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        if (typedValuePeekValue != null) {
            int i3 = typedValuePeekValue.type;
            if (i3 == 5) {
                return new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i3 == 6) {
                return new k(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public final boolean d(RectF rectF) {
        boolean z = this.f22349l.getClass().equals(e.class) && this.f22347j.getClass().equals(e.class) && this.f22346i.getClass().equals(e.class) && this.f22348k.getClass().equals(e.class);
        float fA = this.f22342e.a(rectF);
        return z && ((this.f22343f.a(rectF) > fA ? 1 : (this.f22343f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f22345h.a(rectF) > fA ? 1 : (this.f22345h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f22344g.a(rectF) > fA ? 1 : (this.f22344g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof l) && (this.f22339a instanceof l) && (this.f22340c instanceof l) && (this.f22341d instanceof l));
    }

    public final m e() {
        m mVar = new m();
        mVar.f22327a = this.f22339a;
        mVar.b = this.b;
        mVar.f22328c = this.f22340c;
        mVar.f22329d = this.f22341d;
        mVar.f22330e = this.f22342e;
        mVar.f22331f = this.f22343f;
        mVar.f22332g = this.f22344g;
        mVar.f22333h = this.f22345h;
        mVar.f22334i = this.f22346i;
        mVar.f22335j = this.f22347j;
        mVar.f22336k = this.f22348k;
        mVar.f22337l = this.f22349l;
        return mVar;
    }

    public final o f(n nVar) {
        m mVarE = e();
        mVarE.f22330e = nVar.a(this.f22342e);
        mVarE.f22331f = nVar.a(this.f22343f);
        mVarE.f22333h = nVar.a(this.f22345h);
        mVarE.f22332g = nVar.a(this.f22344g);
        return mVarE.a();
    }
}
