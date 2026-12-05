package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.core.widgets.h;
import androidx.constraintlayout.core.widgets.k;
import androidx.constraintlayout.core.widgets.n;
import androidx.constraintlayout.widget.l;
import androidx.constraintlayout.widget.r;
import androidx.constraintlayout.widget.u;
import androidx.constraintlayout.widget.y;

/* JADX INFO: loaded from: classes3.dex */
public class Flow extends y {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h f9199j;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.y, androidx.constraintlayout.widget.b
    public final void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        this.f9199j = new h();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == u.ConstraintLayout_Layout_android_orientation) {
                    this.f9199j.Z0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == u.ConstraintLayout_Layout_android_padding) {
                    h hVar = this.f9199j;
                    int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    hVar.w0 = dimensionPixelSize;
                    hVar.x0 = dimensionPixelSize;
                    hVar.y0 = dimensionPixelSize;
                    hVar.z0 = dimensionPixelSize;
                } else if (index == u.ConstraintLayout_Layout_android_paddingStart) {
                    h hVar2 = this.f9199j;
                    int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                    hVar2.y0 = dimensionPixelSize2;
                    hVar2.A0 = dimensionPixelSize2;
                    hVar2.B0 = dimensionPixelSize2;
                } else if (index == u.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f9199j.z0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == u.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f9199j.A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == u.ConstraintLayout_Layout_android_paddingTop) {
                    this.f9199j.w0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == u.ConstraintLayout_Layout_android_paddingRight) {
                    this.f9199j.B0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == u.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f9199j.x0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == u.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f9199j.X0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == u.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f9199j.H0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == u.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f9199j.I0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == u.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f9199j.J0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == u.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f9199j.L0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == u.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f9199j.K0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == u.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f9199j.M0 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == u.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f9199j.N0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == u.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f9199j.P0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == u.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f9199j.R0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == u.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f9199j.Q0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == u.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f9199j.S0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == u.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f9199j.O0 = typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                } else if (index == u.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f9199j.V0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == u.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f9199j.W0 = typedArrayObtainStyledAttributes.getInt(index, 2);
                } else if (index == u.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f9199j.T0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == u.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f9199j.U0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                } else if (index == u.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f9199j.Y0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f9440d = this.f9199j;
        m();
    }

    @Override // androidx.constraintlayout.widget.b
    public final void j(l lVar, k kVar, r rVar, SparseArray sparseArray) {
        super.j(lVar, kVar, rVar, sparseArray);
        if (kVar instanceof h) {
            h hVar = (h) kVar;
            int i2 = rVar.V;
            if (i2 != -1) {
                hVar.Z0 = i2;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.b
    public final void k(e eVar, boolean z) {
        h hVar = this.f9199j;
        int i2 = hVar.y0;
        if (i2 > 0 || hVar.z0 > 0) {
            if (z) {
                hVar.A0 = hVar.z0;
                hVar.B0 = i2;
            } else {
                hVar.A0 = i2;
                hVar.B0 = hVar.z0;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.y
    public final void n(n nVar, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (nVar == null) {
            setMeasuredDimension(0, 0);
        } else {
            nVar.Y(mode, size, mode2, size2);
            setMeasuredDimension(nVar.D0, nVar.E0);
        }
    }

    @Override // androidx.constraintlayout.widget.b, android.view.View
    public final void onMeasure(int i2, int i3) {
        n(this.f9199j, i2, i3);
    }

    public void setFirstHorizontalBias(float f2) {
        this.f9199j.P0 = f2;
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i2) {
        this.f9199j.J0 = i2;
        requestLayout();
    }

    public void setFirstVerticalBias(float f2) {
        this.f9199j.Q0 = f2;
        requestLayout();
    }

    public void setFirstVerticalStyle(int i2) {
        this.f9199j.K0 = i2;
        requestLayout();
    }

    public void setHorizontalAlign(int i2) {
        this.f9199j.V0 = i2;
        requestLayout();
    }

    public void setHorizontalBias(float f2) {
        this.f9199j.N0 = f2;
        requestLayout();
    }

    public void setHorizontalGap(int i2) {
        this.f9199j.T0 = i2;
        requestLayout();
    }

    public void setHorizontalStyle(int i2) {
        this.f9199j.H0 = i2;
        requestLayout();
    }

    public void setLastHorizontalBias(float f2) {
        this.f9199j.R0 = f2;
        requestLayout();
    }

    public void setLastHorizontalStyle(int i2) {
        this.f9199j.L0 = i2;
        requestLayout();
    }

    public void setLastVerticalBias(float f2) {
        this.f9199j.S0 = f2;
        requestLayout();
    }

    public void setLastVerticalStyle(int i2) {
        this.f9199j.M0 = i2;
        requestLayout();
    }

    public void setMaxElementsWrap(int i2) {
        this.f9199j.Y0 = i2;
        requestLayout();
    }

    public void setOrientation(int i2) {
        this.f9199j.Z0 = i2;
        requestLayout();
    }

    public void setPadding(int i2) {
        h hVar = this.f9199j;
        hVar.w0 = i2;
        hVar.x0 = i2;
        hVar.y0 = i2;
        hVar.z0 = i2;
        requestLayout();
    }

    public void setPaddingBottom(int i2) {
        this.f9199j.x0 = i2;
        requestLayout();
    }

    public void setPaddingLeft(int i2) {
        this.f9199j.A0 = i2;
        requestLayout();
    }

    public void setPaddingRight(int i2) {
        this.f9199j.B0 = i2;
        requestLayout();
    }

    public void setPaddingTop(int i2) {
        this.f9199j.w0 = i2;
        requestLayout();
    }

    public void setVerticalAlign(int i2) {
        this.f9199j.W0 = i2;
        requestLayout();
    }

    public void setVerticalBias(float f2) {
        this.f9199j.O0 = f2;
        requestLayout();
    }

    public void setVerticalGap(int i2) {
        this.f9199j.U0 = i2;
        requestLayout();
    }

    public void setVerticalStyle(int i2) {
        this.f9199j.I0 = i2;
        requestLayout();
    }

    public void setWrapMode(int i2) {
        this.f9199j.X0 = i2;
        requestLayout();
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }
}
