package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class z implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f9425a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9426c;

    public z(Context context, a0 a0Var, XmlResourceParser xmlResourceParser) {
        this.b = -1;
        this.f9426c = 17;
        this.f9425a = a0Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.u.OnClick);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == androidx.constraintlayout.widget.u.OnClick_targetId) {
                this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
            } else if (index == androidx.constraintlayout.widget.u.OnClick_clickAction) {
                this.f9426c = typedArrayObtainStyledAttributes.getInt(index, this.f9426c);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(MotionLayout motionLayout, int i2, a0 a0Var) {
        int i3 = this.b;
        View viewFindViewById = motionLayout;
        if (i3 != -1) {
            viewFindViewById = motionLayout.findViewById(i3);
        }
        if (viewFindViewById == null) {
            Log.e("MotionScene", "OnClick could not find id " + i3);
            return;
        }
        int i4 = a0Var.f9248d;
        int i5 = a0Var.f9247c;
        if (i4 == -1) {
            viewFindViewById.setOnClickListener(this);
            return;
        }
        int i6 = this.f9426c;
        int i7 = i6 & 1;
        boolean z = false;
        boolean z2 = (i7 != 0 && i2 == i4) | (i7 != 0 && i2 == i4) | ((i6 & 256) != 0 && i2 == i4) | ((i6 & 16) != 0 && i2 == i5);
        if ((i6 & 4096) != 0 && i2 == i5) {
            z = true;
        }
        if (z2 || z) {
            viewFindViewById.setOnClickListener(this);
        }
    }

    public final void b(MotionLayout motionLayout) {
        int i2 = this.b;
        if (i2 == -1) {
            return;
        }
        View viewFindViewById = motionLayout.findViewById(i2);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(null);
            return;
        }
        Log.e("MotionScene", " (*)  could not find id " + i2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a0 a0Var = this.f9425a;
        b0 b0Var = a0Var.f9254j;
        MotionLayout motionLayout = b0Var.f9261a;
        if (motionLayout.f9242j) {
            if (a0Var.f9248d == -1) {
                int currentState = motionLayout.getCurrentState();
                if (currentState == -1) {
                    motionLayout.F(a0Var.f9247c);
                    return;
                }
                a0 a0Var2 = new a0(b0Var, a0Var);
                a0Var2.f9248d = currentState;
                a0Var2.f9247c = a0Var.f9247c;
                motionLayout.setTransition(a0Var2);
                motionLayout.E();
                return;
            }
            a0 a0Var3 = b0Var.f9262c;
            int i2 = this.f9426c;
            int i3 = i2 & 1;
            boolean z = false;
            boolean z2 = true;
            boolean z3 = (i3 == 0 && (i2 & 256) == 0) ? false : true;
            int i4 = i2 & 16;
            if (i4 == 0 && (i2 & 4096) == 0) {
                z2 = false;
            }
            if (z3 && z2) {
                if (a0Var3 != a0Var) {
                    motionLayout.setTransition(a0Var);
                }
                if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                    z2 = false;
                    z = z3;
                }
            } else {
                z = z3;
            }
            if (a0Var != a0Var3) {
                int i5 = a0Var.f9247c;
                int i6 = a0Var.f9248d;
                int i7 = motionLayout.f9238f;
                if (i6 == -1) {
                    if (i7 == i5) {
                        return;
                    }
                } else if (i7 != i6 && i7 != i5) {
                    return;
                }
            }
            if (z && i3 != 0) {
                motionLayout.setTransition(a0Var);
                motionLayout.E();
                return;
            }
            if (z2 && i4 != 0) {
                motionLayout.setTransition(a0Var);
                motionLayout.q(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            } else if (z && (i2 & 256) != 0) {
                motionLayout.setTransition(a0Var);
                motionLayout.setProgress(1.0f);
            } else {
                if (!z2 || (i2 & 4096) == 0) {
                    return;
                }
                motionLayout.setTransition(a0Var);
                motionLayout.setProgress(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        }
    }
}
