package in.swiggy.android.menupage.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.h;
import in.swiggy.android.menupage.databinding.p;
import in.swiggy.android.menupage.databinding.v;
import in.swiggy.android.menupage.j;
import in.swiggy.android.mvvm.viewmodels.k;

/* JADX INFO: loaded from: classes6.dex */
public final class CartFabV4 extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f56796a;
    public v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k f56797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f56798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f56799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.databinding.b f56800f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartFabV4(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        this.f56800f = new androidx.databinding.b(this, 28);
        b(context);
    }

    public final void a(boolean z) {
        if (z != this.f56798d) {
            removeAllViews();
            if (z) {
                this.f56796a = null;
                this.b = (v) h.d(LayoutInflater.from(getContext()), j.layout_multi_cart_crouton, this, true, null);
                this.f56798d = true;
            } else {
                this.b = null;
                this.f56796a = (p) h.d(LayoutInflater.from(getContext()), j.layout_cart_crouton_v4, this, true, null);
                this.f56798d = false;
            }
        }
        p pVar = this.f56796a;
        if (pVar != null) {
            pVar.Z(this.f56797c);
        }
        v vVar = this.b;
        if (vVar != null) {
            vVar.Z(this.f56797c);
        }
        p pVar2 = this.f56796a;
        if (pVar2 != null) {
            pVar2.j();
        }
        v vVar2 = this.b;
        if (vVar2 != null) {
            vVar2.j();
        }
    }

    public final void b(Context context) {
        context.getClass();
        if (isInEditMode()) {
            LayoutInflater.from(getContext()).inflate(j.layout_cart_crouton_v4, (ViewGroup) this, true);
            return;
        }
        this.b = null;
        this.f56796a = (p) h.d(LayoutInflater.from(getContext()), j.layout_cart_crouton_v4, this, true, null);
        this.f56798d = false;
    }

    public final p getMViewDataBindingV4() {
        return this.f56796a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ObservableBoolean observableBoolean;
        super.onAttachedToWindow();
        if (this.f56799e) {
            return;
        }
        k kVar = this.f56797c;
        if (kVar != null && (observableBoolean = kVar.H) != null) {
            observableBoolean.z(this.f56800f);
        }
        this.f56799e = this.f56797c != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ObservableBoolean observableBoolean;
        if (this.f56799e) {
            k kVar = this.f56797c;
            if (kVar != null && (observableBoolean = kVar.H) != null) {
                observableBoolean.y3(this.f56800f);
            }
            this.f56799e = false;
        }
        super.onDetachedFromWindow();
    }

    public final void setMViewDataBindingV4(p pVar) {
        this.f56796a = pVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartFabV4(Context context) {
        super(context);
        context.getClass();
        this.f56800f = new androidx.databinding.b(this, 28);
        b(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartFabV4(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        attributeSet.getClass();
        this.f56800f = new androidx.databinding.b(this, 28);
        b(context);
    }
}
