package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.view.x0;
import com.google.android.material.shape.i;
import com.google.android.material.shape.o;
import com.google.android.material.shape.z;
import java.util.WeakHashMap;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f21986a;
    public o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f21993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f21994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f21995k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f21996l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public i f21997m;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q;
    public RippleDrawable r;
    public int s;

    public c(MaterialButton materialButton, o oVar) {
        this.f21986a = materialButton;
        this.b = oVar;
    }

    public final z a() {
        RippleDrawable rippleDrawable = this.r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        int numberOfLayers = this.r.getNumberOfLayers();
        RippleDrawable rippleDrawable2 = this.r;
        return numberOfLayers > 2 ? (z) rippleDrawable2.getDrawable(2) : (z) rippleDrawable2.getDrawable(1);
    }

    public final i b(boolean z) {
        RippleDrawable rippleDrawable = this.r;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (i) ((LayerDrawable) ((InsetDrawable) this.r.getDrawable(0)).getDrawable()).getDrawable(!z ? 1 : 0);
    }

    public final void c(o oVar) {
        this.b = oVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(oVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(oVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(oVar);
        }
    }

    public final void d(int i2, int i3) {
        WeakHashMap weakHashMap = x0.f10008a;
        MaterialButton materialButton = this.f21986a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i4 = this.f21989e;
        int i5 = this.f21990f;
        this.f21990f = i3;
        this.f21989e = i2;
        if (!this.o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i2) - i4, paddingEnd, (paddingBottom + i3) - i5);
    }

    public final void e() {
        i iVar = new i(this.b);
        MaterialButton materialButton = this.f21986a;
        iVar.i(materialButton.getContext());
        iVar.setTintList(this.f21994j);
        PorterDuff.Mode mode = this.f21993i;
        if (mode != null) {
            iVar.setTintMode(mode);
        }
        float f2 = this.f21992h;
        ColorStateList colorStateList = this.f21995k;
        iVar.f22313a.f22309j = f2;
        iVar.invalidateSelf();
        iVar.q(colorStateList);
        i iVar2 = new i(this.b);
        iVar2.setTint(0);
        float f3 = this.f21992h;
        int iY = this.n ? u.y(materialButton, com.google.android.material.b.colorSurface) : 0;
        iVar2.f22313a.f22309j = f3;
        iVar2.invalidateSelf();
        iVar2.q(ColorStateList.valueOf(iY));
        i iVar3 = new i(this.b);
        this.f21997m = iVar3;
        iVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(com.google.android.material.ripple.a.a(this.f21996l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{iVar2, iVar}), this.f21987c, this.f21989e, this.f21988d, this.f21990f), this.f21997m);
        this.r = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        i iVarB = b(false);
        if (iVarB != null) {
            iVarB.k(this.s);
        }
    }

    public final void f() {
        i iVarB = b(false);
        i iVarB2 = b(true);
        if (iVarB != null) {
            float f2 = this.f21992h;
            ColorStateList colorStateList = this.f21995k;
            iVarB.f22313a.f22309j = f2;
            iVarB.invalidateSelf();
            iVarB.q(colorStateList);
            if (iVarB2 != null) {
                float f3 = this.f21992h;
                int iY = this.n ? u.y(this.f21986a, com.google.android.material.b.colorSurface) : 0;
                iVarB2.f22313a.f22309j = f3;
                iVarB2.invalidateSelf();
                iVarB2.q(ColorStateList.valueOf(iY));
            }
        }
    }
}
