package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f22495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f22496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f22497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f22498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f22499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f22501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f22502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public StateListDrawable f22503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.material.shape.i f22504m;
    public AccessibilityManager n;
    public ValueAnimator o;
    public ValueAnimator p;

    public n(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f22495d = new j(this, 0);
        int i2 = 1;
        this.f22496e = new a(this, i2);
        this.f22497f = new k(this, textInputLayout);
        this.f22498g = new b(this, i2);
        this.f22499h = new c(this, i2);
        this.f22500i = false;
        this.f22501j = false;
        this.f22502k = Long.MAX_VALUE;
    }

    public static void d(n nVar, AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - nVar.f22502k;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            nVar.f22500i = false;
        }
        if (nVar.f22500i) {
            nVar.f22500i = false;
            return;
        }
        nVar.g(!nVar.f22501j);
        if (!nVar.f22501j) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    public static boolean f(EditText editText) {
        return editText.getKeyListener() != null;
    }

    @Override // com.google.android.material.textfield.o
    public final void a() {
        Context context = this.b;
        float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(com.google.android.material.d.mtrl_shape_corner_size_small_component);
        float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(com.google.android.material.d.mtrl_exposed_dropdown_menu_popup_elevation);
        int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(com.google.android.material.d.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        com.google.android.material.shape.i iVarE = e(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        com.google.android.material.shape.i iVarE2 = e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f22504m = iVarE;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f22503l = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, iVarE);
        this.f22503l.addState(new int[0], iVarE2);
        Drawable drawableQ = com.bumptech.glide.e.q(context, com.google.android.material.e.mtrl_dropdown_arrow);
        TextInputLayout textInputLayout = this.f22505a;
        textInputLayout.setEndIconDrawable(drawableQ);
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(com.google.android.material.j.exposed_dropdown_menu_content_description));
        textInputLayout.setEndIconOnClickListener(new d(this, 1));
        textInputLayout.addOnEditTextAttachedListener(this.f22498g);
        textInputLayout.addOnEndIconChangedListener(this.f22499h);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        LinearInterpolator linearInterpolator = com.google.android.material.animation.a.f21828a;
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat.setDuration(67L);
        valueAnimatorOfFloat.addUpdateListener(new w(this, 1));
        this.p = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        valueAnimatorOfFloat2.setInterpolator(linearInterpolator);
        valueAnimatorOfFloat2.setDuration(50L);
        valueAnimatorOfFloat2.addUpdateListener(new w(this, 1));
        this.o = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new androidx.appcompat.widget.c(this, 6));
        this.n = (AccessibilityManager) context.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.o
    public final boolean b(int i2) {
        return i2 != 0;
    }

    public final com.google.android.material.shape.i e(float f2, float f3, float f4, int i2) {
        com.google.android.material.shape.l lVar = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar2 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar3 = new com.google.android.material.shape.l();
        com.google.android.material.shape.l lVar4 = new com.google.android.material.shape.l();
        int i3 = 0;
        com.google.android.material.shape.e eVar = new com.google.android.material.shape.e(i3);
        com.google.android.material.shape.e eVar2 = new com.google.android.material.shape.e(i3);
        com.google.android.material.shape.e eVar3 = new com.google.android.material.shape.e(i3);
        com.google.android.material.shape.e eVar4 = new com.google.android.material.shape.e(i3);
        com.google.android.material.shape.a aVar = new com.google.android.material.shape.a(f2);
        com.google.android.material.shape.a aVar2 = new com.google.android.material.shape.a(f2);
        com.google.android.material.shape.a aVar3 = new com.google.android.material.shape.a(f3);
        com.google.android.material.shape.a aVar4 = new com.google.android.material.shape.a(f3);
        com.google.android.material.shape.o oVar = new com.google.android.material.shape.o();
        oVar.f22339a = lVar;
        oVar.b = lVar2;
        oVar.f22340c = lVar3;
        oVar.f22341d = lVar4;
        oVar.f22342e = aVar;
        oVar.f22343f = aVar2;
        oVar.f22344g = aVar4;
        oVar.f22345h = aVar3;
        oVar.f22346i = eVar;
        oVar.f22347j = eVar2;
        oVar.f22348k = eVar3;
        oVar.f22349l = eVar4;
        Paint paint = com.google.android.material.shape.i.w;
        int i4 = com.google.android.material.b.colorSurface;
        String simpleName = com.google.android.material.shape.i.class.getSimpleName();
        Context context = this.b;
        int iU = com.facebook.appevents.cloudbridge.c.U(context, i4, simpleName);
        com.google.android.material.shape.i iVar = new com.google.android.material.shape.i();
        iVar.i(context);
        iVar.l(ColorStateList.valueOf(iU));
        iVar.k(f4);
        iVar.setShapeAppearanceModel(oVar);
        com.google.android.material.shape.h hVar = iVar.f22313a;
        if (hVar.f22306g == null) {
            hVar.f22306g = new Rect();
        }
        iVar.f22313a.f22306g.set(0, i2, 0, i2);
        iVar.invalidateSelf();
        return iVar;
    }

    public final void g(boolean z) {
        if (this.f22501j != z) {
            this.f22501j = z;
            this.p.cancel();
            this.o.start();
        }
    }
}
