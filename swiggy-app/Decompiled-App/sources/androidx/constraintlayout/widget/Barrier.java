package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public class Barrier extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9428i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.a f9429j;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.f9429j.x0;
    }

    public int getMargin() {
        return this.f9429j.y0;
    }

    public int getType() {
        return this.f9427h;
    }

    @Override // androidx.constraintlayout.widget.b
    public final void i(AttributeSet attributeSet) {
        super.i(attributeSet);
        this.f9429j = new androidx.constraintlayout.core.widgets.a();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == u.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == u.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f9429j.x0 = typedArrayObtainStyledAttributes.getBoolean(index, true);
                } else if (index == u.ConstraintLayout_Layout_barrierMargin) {
                    this.f9429j.y0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f9440d = this.f9429j;
        m();
    }

    @Override // androidx.constraintlayout.widget.b
    public final void j(l lVar, androidx.constraintlayout.core.widgets.k kVar, r rVar, SparseArray sparseArray) {
        super.j(lVar, kVar, rVar, sparseArray);
        m mVar = lVar.f9491e;
        if (kVar instanceof androidx.constraintlayout.core.widgets.a) {
            androidx.constraintlayout.core.widgets.a aVar = (androidx.constraintlayout.core.widgets.a) kVar;
            n(aVar, mVar.g0, ((androidx.constraintlayout.core.widgets.f) kVar.V).z0);
            aVar.x0 = mVar.o0;
            aVar.y0 = mVar.h0;
        }
    }

    @Override // androidx.constraintlayout.widget.b
    public final void k(androidx.constraintlayout.core.widgets.e eVar, boolean z) {
        n(eVar, this.f9427h, z);
    }

    public final void n(androidx.constraintlayout.core.widgets.e eVar, int i2, boolean z) {
        this.f9428i = i2;
        int i3 = this.f9427h;
        if (z) {
            if (i3 == 5) {
                this.f9428i = 1;
            } else if (i3 == 6) {
                this.f9428i = 0;
            }
        } else if (i3 == 5) {
            this.f9428i = 0;
        } else if (i3 == 6) {
            this.f9428i = 1;
        }
        if (eVar instanceof androidx.constraintlayout.core.widgets.a) {
            ((androidx.constraintlayout.core.widgets.a) eVar).w0 = this.f9428i;
        }
    }

    public void setAllowsGoneWidget(boolean z) {
        this.f9429j.x0 = z;
    }

    public void setDpMargin(int i2) {
        this.f9429j.y0 = (int) ((i2 * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setMargin(int i2) {
        this.f9429j.y0 = i2;
    }

    public void setType(int i2) {
        this.f9427h = i2;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        super.setVisibility(8);
    }
}
