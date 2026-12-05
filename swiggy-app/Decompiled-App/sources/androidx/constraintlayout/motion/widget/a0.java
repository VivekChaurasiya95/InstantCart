package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.SparseArray;
import android.util.Xml;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9246a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f9253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b0 f9254j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f9255k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d0 f9256l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f9257m;
    public final int n;
    public final boolean o;
    public int p;
    public final int q;
    public final int r;

    public a0(b0 b0Var, Context context, XmlResourceParser xmlResourceParser) {
        this.f9246a = -1;
        this.b = false;
        this.f9247c = -1;
        this.f9248d = -1;
        this.f9249e = 0;
        this.f9250f = null;
        this.f9251g = -1;
        this.f9252h = in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST;
        this.f9253i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f9255k = new ArrayList();
        this.f9256l = null;
        this.f9257m = new ArrayList();
        this.n = 0;
        this.o = false;
        this.p = -1;
        this.r = 0;
        int i2 = b0Var.f9269j;
        SparseArray sparseArray = b0Var.f9266g;
        this.f9252h = i2;
        this.q = b0Var.f9270k;
        this.f9254j = b0Var;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.u.Transition);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == androidx.constraintlayout.widget.u.Transition_constraintSetEnd) {
                this.f9247c = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                String resourceTypeName = context.getResources().getResourceTypeName(this.f9247c);
                if ("layout".equals(resourceTypeName)) {
                    androidx.constraintlayout.widget.q qVar = new androidx.constraintlayout.widget.q();
                    qVar.p(context, this.f9247c);
                    sparseArray.append(this.f9247c, qVar);
                } else if ("xml".equals(resourceTypeName)) {
                    this.f9247c = b0Var.i(context, this.f9247c);
                }
            } else if (index == androidx.constraintlayout.widget.u.Transition_constraintSetStart) {
                this.f9248d = typedArrayObtainStyledAttributes.getResourceId(index, this.f9248d);
                String resourceTypeName2 = context.getResources().getResourceTypeName(this.f9248d);
                if ("layout".equals(resourceTypeName2)) {
                    androidx.constraintlayout.widget.q qVar2 = new androidx.constraintlayout.widget.q();
                    qVar2.p(context, this.f9248d);
                    sparseArray.append(this.f9248d, qVar2);
                } else if ("xml".equals(resourceTypeName2)) {
                    this.f9248d = b0Var.i(context, this.f9248d);
                }
            } else if (index == androidx.constraintlayout.widget.u.Transition_motionInterpolator) {
                int i4 = typedArrayObtainStyledAttributes.peekValue(index).type;
                if (i4 == 1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    this.f9251g = resourceId;
                    if (resourceId != -1) {
                        this.f9249e = -2;
                    }
                } else if (i4 == 3) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f9250f = string;
                    if (string != null) {
                        if (string.indexOf(RemoteSettings.FORWARD_SLASH_STRING) > 0) {
                            this.f9251g = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f9249e = -2;
                        } else {
                            this.f9249e = -1;
                        }
                    }
                } else {
                    this.f9249e = typedArrayObtainStyledAttributes.getInteger(index, this.f9249e);
                }
            } else if (index == androidx.constraintlayout.widget.u.Transition_duration) {
                int i5 = typedArrayObtainStyledAttributes.getInt(index, this.f9252h);
                this.f9252h = i5;
                if (i5 < 8) {
                    this.f9252h = 8;
                }
            } else if (index == androidx.constraintlayout.widget.u.Transition_staggered) {
                this.f9253i = typedArrayObtainStyledAttributes.getFloat(index, this.f9253i);
            } else if (index == androidx.constraintlayout.widget.u.Transition_autoTransition) {
                this.n = typedArrayObtainStyledAttributes.getInteger(index, this.n);
            } else if (index == androidx.constraintlayout.widget.u.Transition_android_id) {
                this.f9246a = typedArrayObtainStyledAttributes.getResourceId(index, this.f9246a);
            } else if (index == androidx.constraintlayout.widget.u.Transition_transitionDisable) {
                this.o = typedArrayObtainStyledAttributes.getBoolean(index, this.o);
            } else if (index == androidx.constraintlayout.widget.u.Transition_pathMotionArc) {
                this.p = typedArrayObtainStyledAttributes.getInteger(index, -1);
            } else if (index == androidx.constraintlayout.widget.u.Transition_layoutDuringTransition) {
                this.q = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == androidx.constraintlayout.widget.u.Transition_transitionFlags) {
                this.r = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        if (this.f9248d == -1) {
            this.b = true;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public a0(b0 b0Var, int i2, int i3) {
        this.f9246a = -1;
        this.b = false;
        this.f9247c = -1;
        this.f9248d = -1;
        this.f9249e = 0;
        this.f9250f = null;
        this.f9251g = -1;
        this.f9252h = in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST;
        this.f9253i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f9255k = new ArrayList();
        this.f9256l = null;
        this.f9257m = new ArrayList();
        this.n = 0;
        this.o = false;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.f9246a = -1;
        this.f9254j = b0Var;
        this.f9248d = i2;
        this.f9247c = i3;
        this.f9252h = b0Var.f9269j;
        this.q = b0Var.f9270k;
    }

    public a0(b0 b0Var, a0 a0Var) {
        this.f9246a = -1;
        this.b = false;
        this.f9247c = -1;
        this.f9248d = -1;
        this.f9249e = 0;
        this.f9250f = null;
        this.f9251g = -1;
        this.f9252h = in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST;
        this.f9253i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f9255k = new ArrayList();
        this.f9256l = null;
        this.f9257m = new ArrayList();
        this.n = 0;
        this.o = false;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.f9254j = b0Var;
        this.f9252h = b0Var.f9269j;
        if (a0Var != null) {
            this.p = a0Var.p;
            this.f9249e = a0Var.f9249e;
            this.f9250f = a0Var.f9250f;
            this.f9251g = a0Var.f9251g;
            this.f9252h = a0Var.f9252h;
            this.f9255k = a0Var.f9255k;
            this.f9253i = a0Var.f9253i;
            this.q = a0Var.q;
        }
    }
}
