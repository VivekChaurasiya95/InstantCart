package com.google.android.material.card;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import com.facebook.appevents.f;
import com.google.android.material.k;
import com.google.android.material.l;
import com.google.android.material.shape.d;
import com.google.android.material.shape.i;
import com.google.android.material.shape.m;
import com.google.android.material.shape.o;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final int[] s = {R.attr.state_checked};
    public static final double t = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCardView f22010a;
    public final Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f22011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f22012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f22015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f22016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f22017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f22018j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f22019k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public o f22020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f22021m;
    public RippleDrawable n;
    public LayerDrawable o;
    public i p;
    public boolean q;
    public boolean r;

    public c(MaterialCardView materialCardView, AttributeSet attributeSet, int i2) {
        int i3 = MaterialCardView.n;
        this.b = new Rect();
        this.q = false;
        this.f22010a = materialCardView;
        i iVar = new i(materialCardView.getContext(), attributeSet, i2, i3);
        this.f22011c = iVar;
        iVar.i(materialCardView.getContext());
        iVar.n(-12303292);
        m mVarE = iVar.f22313a.f22301a.e();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, l.CardView, i2, k.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(l.CardView_cardCornerRadius)) {
            mVarE.b(typedArrayObtainStyledAttributes.getDimension(l.CardView_cardCornerRadius, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        }
        this.f22012d = new i();
        f(mVarE.a());
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(f fVar, float f2) {
        if (fVar instanceof com.google.android.material.shape.l) {
            return (float) ((1.0d - t) * ((double) f2));
        }
        return fVar instanceof d ? f2 / 2.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final float a() {
        f fVar = this.f22020l.f22339a;
        i iVar = this.f22011c;
        return Math.max(Math.max(b(fVar, iVar.g()), b(this.f22020l.b, iVar.f22313a.f22301a.f22343f.a(iVar.f()))), Math.max(b(this.f22020l.f22340c, iVar.f22313a.f22301a.f22344g.a(iVar.f())), b(this.f22020l.f22341d, iVar.f22313a.f22301a.f22345h.a(iVar.f()))));
    }

    public final LayerDrawable c() {
        if (this.n == null) {
            int[] iArr = com.google.android.material.ripple.a.f22282a;
            this.p = new i(this.f22020l);
            this.n = new RippleDrawable(this.f22018j, null, this.p);
        }
        if (this.o == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable = this.f22017i;
            if (drawable != null) {
                stateListDrawable.addState(s, drawable);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.n, this.f22012d, stateListDrawable});
            this.o = layerDrawable;
            layerDrawable.setId(2, com.google.android.material.f.mtrl_card_checked_layer_id);
        }
        return this.o;
    }

    public final b d(Drawable drawable) {
        int iCeil;
        int i2;
        MaterialCardView materialCardView = this.f22010a;
        if (materialCardView.getUseCompatPadding()) {
            float maxCardElevation = materialCardView.getMaxCardElevation() * 1.5f;
            boolean zG = g();
            float fA = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            int iCeil2 = (int) Math.ceil(maxCardElevation + (zG ? a() : 0.0f));
            float maxCardElevation2 = materialCardView.getMaxCardElevation();
            if (g()) {
                fA = a();
            }
            iCeil = (int) Math.ceil(maxCardElevation2 + fA);
            i2 = iCeil2;
        } else {
            iCeil = 0;
            i2 = 0;
        }
        return new b(drawable, iCeil, i2, iCeil, i2);
    }

    public final void e(Drawable drawable) {
        this.f22017i = drawable;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f22017i = drawableMutate;
            drawableMutate.setTintList(this.f22019k);
        }
        if (this.o != null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            Drawable drawable2 = this.f22017i;
            if (drawable2 != null) {
                stateListDrawable.addState(s, drawable2);
            }
            this.o.setDrawableByLayerId(com.google.android.material.f.mtrl_card_checked_layer_id, stateListDrawable);
        }
    }

    public final void f(o oVar) {
        this.f22020l = oVar;
        i iVar = this.f22011c;
        iVar.setShapeAppearanceModel(oVar);
        iVar.v = !iVar.j();
        i iVar2 = this.f22012d;
        if (iVar2 != null) {
            iVar2.setShapeAppearanceModel(oVar);
        }
        i iVar3 = this.p;
        if (iVar3 != null) {
            iVar3.setShapeAppearanceModel(oVar);
        }
    }

    public final boolean g() {
        MaterialCardView materialCardView = this.f22010a;
        return materialCardView.getPreventCornerOverlap() && this.f22011c.j() && materialCardView.getUseCompatPadding();
    }

    public final void h() {
        MaterialCardView materialCardView = this.f22010a;
        boolean preventCornerOverlap = materialCardView.getPreventCornerOverlap();
        float cardViewRadius = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fA = ((!preventCornerOverlap || this.f22011c.j()) && !g()) ? 0.0f : a();
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - t) * ((double) materialCardView.getCardViewRadius()));
        }
        int i2 = (int) (fA - cardViewRadius);
        Rect rect = this.b;
        materialCardView.d(rect.left + i2, rect.top + i2, rect.right + i2, rect.bottom + i2);
    }

    public final void i() {
        boolean z = this.q;
        MaterialCardView materialCardView = this.f22010a;
        if (!z) {
            materialCardView.setBackgroundInternal(d(this.f22011c));
        }
        materialCardView.setForeground(d(this.f22016h));
    }
}
