package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11518d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(d1 d1Var, int i2) {
        super(d1Var);
        this.f11518d = i2;
    }

    @Override // androidx.recyclerview.widget.n0
    public final int d(View view) {
        int iO;
        int i2;
        int i3 = this.f11518d;
        Object obj = this.b;
        switch (i3) {
            case 0:
                e1 e1Var = (e1) view.getLayoutParams();
                ((d1) obj).getClass();
                iO = d1.O(view);
                i2 = ((ViewGroup.MarginLayoutParams) e1Var).rightMargin;
                break;
            default:
                e1 e1Var2 = (e1) view.getLayoutParams();
                ((d1) obj).getClass();
                iO = d1.K(view);
                i2 = ((ViewGroup.MarginLayoutParams) e1Var2).bottomMargin;
                break;
        }
        return iO + i2;
    }

    @Override // androidx.recyclerview.widget.n0
    public final int e(View view) {
        int iN;
        int i2;
        int i3 = this.f11518d;
        Object obj = this.b;
        switch (i3) {
            case 0:
                e1 e1Var = (e1) view.getLayoutParams();
                ((d1) obj).getClass();
                iN = d1.N(view) + ((ViewGroup.MarginLayoutParams) e1Var).leftMargin;
                i2 = ((ViewGroup.MarginLayoutParams) e1Var).rightMargin;
                break;
            default:
                e1 e1Var2 = (e1) view.getLayoutParams();
                ((d1) obj).getClass();
                iN = d1.M(view) + ((ViewGroup.MarginLayoutParams) e1Var2).topMargin;
                i2 = ((ViewGroup.MarginLayoutParams) e1Var2).bottomMargin;
                break;
        }
        return iN + i2;
    }

    @Override // androidx.recyclerview.widget.n0
    public final int f(View view) {
        int iM;
        int i2;
        int i3 = this.f11518d;
        Object obj = this.b;
        switch (i3) {
            case 0:
                e1 e1Var = (e1) view.getLayoutParams();
                ((d1) obj).getClass();
                iM = d1.M(view) + ((ViewGroup.MarginLayoutParams) e1Var).topMargin;
                i2 = ((ViewGroup.MarginLayoutParams) e1Var).bottomMargin;
                break;
            default:
                e1 e1Var2 = (e1) view.getLayoutParams();
                ((d1) obj).getClass();
                iM = d1.N(view) + ((ViewGroup.MarginLayoutParams) e1Var2).leftMargin;
                i2 = ((ViewGroup.MarginLayoutParams) e1Var2).rightMargin;
                break;
        }
        return iM + i2;
    }

    @Override // androidx.recyclerview.widget.n0
    public final int g(View view) {
        int iL;
        int i2;
        int i3 = this.f11518d;
        Object obj = this.b;
        switch (i3) {
            case 0:
                e1 e1Var = (e1) view.getLayoutParams();
                ((d1) obj).getClass();
                iL = d1.L(view);
                i2 = ((ViewGroup.MarginLayoutParams) e1Var).leftMargin;
                break;
            default:
                e1 e1Var2 = (e1) view.getLayoutParams();
                ((d1) obj).getClass();
                iL = d1.P(view);
                i2 = ((ViewGroup.MarginLayoutParams) e1Var2).topMargin;
                break;
        }
        return iL - i2;
    }

    @Override // androidx.recyclerview.widget.n0
    public final int h() {
        switch (this.f11518d) {
            case 0:
                return ((d1) this.b).n;
            default:
                return ((d1) this.b).o;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final int i() {
        int i2;
        int paddingRight;
        int i3 = this.f11518d;
        Object obj = this.b;
        switch (i3) {
            case 0:
                d1 d1Var = (d1) obj;
                i2 = d1Var.n;
                paddingRight = d1Var.getPaddingRight();
                break;
            default:
                d1 d1Var2 = (d1) obj;
                i2 = d1Var2.o;
                paddingRight = d1Var2.getPaddingBottom();
                break;
        }
        return i2 - paddingRight;
    }

    @Override // androidx.recyclerview.widget.n0
    public final int j() {
        switch (this.f11518d) {
            case 0:
                return ((d1) this.b).getPaddingRight();
            default:
                return ((d1) this.b).getPaddingBottom();
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final int k() {
        switch (this.f11518d) {
            case 0:
                return ((d1) this.b).f11429l;
            default:
                return ((d1) this.b).f11430m;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final int l() {
        switch (this.f11518d) {
            case 0:
                return ((d1) this.b).f11430m;
            default:
                return ((d1) this.b).f11429l;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final int m() {
        switch (this.f11518d) {
            case 0:
                return ((d1) this.b).getPaddingLeft();
            default:
                return ((d1) this.b).getPaddingTop();
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final int n() {
        int paddingLeft;
        int paddingRight;
        int i2 = this.f11518d;
        Object obj = this.b;
        switch (i2) {
            case 0:
                d1 d1Var = (d1) obj;
                paddingLeft = d1Var.n - d1Var.getPaddingLeft();
                paddingRight = d1Var.getPaddingRight();
                break;
            default:
                d1 d1Var2 = (d1) obj;
                paddingLeft = d1Var2.o - d1Var2.getPaddingTop();
                paddingRight = d1Var2.getPaddingBottom();
                break;
        }
        return paddingLeft - paddingRight;
    }

    @Override // androidx.recyclerview.widget.n0
    public final int p(View view) {
        int i2 = this.f11518d;
        Object obj = this.f11520c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Rect rect = (Rect) obj;
                ((d1) obj2).V(rect, view);
                return rect.right;
            default:
                Rect rect2 = (Rect) obj;
                ((d1) obj2).V(rect2, view);
                return rect2.bottom;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final int q(View view) {
        int i2 = this.f11518d;
        Object obj = this.f11520c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Rect rect = (Rect) obj;
                ((d1) obj2).V(rect, view);
                return rect.left;
            default:
                Rect rect2 = (Rect) obj;
                ((d1) obj2).V(rect2, view);
                return rect2.top;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final void r(int i2) {
        switch (this.f11518d) {
            case 0:
                ((d1) this.b).a0(i2);
                break;
            default:
                ((d1) this.b).b0(i2);
                break;
        }
    }
}
