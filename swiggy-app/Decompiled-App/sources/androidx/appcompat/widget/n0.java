package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends d2 implements o0 {
    public CharSequence B;
    public k0 C;
    public final Rect D;
    public int E;
    public final /* synthetic */ p0 F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(p0 p0Var, Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, 0);
        this.F = p0Var;
        this.D = new Rect();
        this.o = p0Var;
        this.x = true;
        this.y.setFocusable(true);
        this.p = new l0(this);
    }

    @Override // androidx.appcompat.widget.o0
    public final CharSequence e() {
        return this.B;
    }

    @Override // androidx.appcompat.widget.o0
    public final void g(CharSequence charSequence) {
        this.B = charSequence;
    }

    @Override // androidx.appcompat.widget.o0
    public final void i(int i2) {
        this.E = i2;
    }

    @Override // androidx.appcompat.widget.o0
    public final void j(int i2, int i3) {
        ViewTreeObserver viewTreeObserver;
        b0 b0Var = this.y;
        boolean zIsShowing = b0Var.isShowing();
        s();
        b0Var.setInputMethodMode(2);
        m();
        r1 r1Var = this.f648c;
        r1Var.setChoiceMode(1);
        r1Var.setTextDirection(i2);
        r1Var.setTextAlignment(i3);
        p0 p0Var = this.F;
        int selectedItemPosition = p0Var.getSelectedItemPosition();
        r1 r1Var2 = this.f648c;
        if (b0Var.isShowing() && r1Var2 != null) {
            r1Var2.setListSelectionHidden(false);
            r1Var2.setSelection(selectedItemPosition);
            if (r1Var2.getChoiceMode() != 0) {
                r1Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = p0Var.getViewTreeObserver()) == null) {
            return;
        }
        androidx.appcompat.view.menu.d dVar = new androidx.appcompat.view.menu.d(this, 3);
        viewTreeObserver.addOnGlobalLayoutListener(dVar);
        b0Var.setOnDismissListener(new m0(this, dVar));
    }

    @Override // androidx.appcompat.widget.d2, androidx.appcompat.widget.o0
    public final void l(ListAdapter listAdapter) {
        super.l(listAdapter);
        this.C = (k0) listAdapter;
    }

    public final void s() {
        int i2;
        b0 b0Var = this.y;
        Drawable background = b0Var.getBackground();
        p0 p0Var = this.F;
        Rect rect = p0Var.f776h;
        if (background != null) {
            background.getPadding(rect);
            boolean z = l3.f739a;
            i2 = p0Var.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i2 = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = p0Var.getPaddingLeft();
        int paddingRight = p0Var.getPaddingRight();
        int width = p0Var.getWidth();
        int i3 = p0Var.f775g;
        if (i3 == -2) {
            int iA = p0Var.a(this.C, b0Var.getBackground());
            int i4 = (p0Var.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i4) {
                iA = i4;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i3 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i3);
        }
        boolean z2 = l3.f739a;
        this.f651f = p0Var.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f650e) - this.E) + i2 : paddingLeft + this.E + i2;
    }
}
