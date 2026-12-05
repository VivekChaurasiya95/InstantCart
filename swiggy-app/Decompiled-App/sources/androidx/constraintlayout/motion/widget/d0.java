package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 {
    public static final float[][] E = {new float[]{0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.5f}, new float[]{1.0f, 0.5f}};
    public static final float[][] F = {new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -1.0f}, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f}, new float[]{-1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, new float[]{1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, new float[]{-1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, new float[]{1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}};
    public final float A;
    public final float B;
    public final int C;
    public final int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9284a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f9292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9293k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9294l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9295m = false;
    public final float[] n = new float[2];
    public final int[] o = new int[2];
    public float p;
    public float q;
    public final MotionLayout r;
    public final float s;
    public final float t;
    public final boolean u;
    public final float v;
    public final int w;
    public final float x;
    public final float y;
    public final float z;

    public d0(Context context, MotionLayout motionLayout, XmlResourceParser xmlResourceParser) {
        this.f9284a = 0;
        this.b = 0;
        this.f9285c = 0;
        this.f9286d = -1;
        this.f9287e = -1;
        this.f9288f = -1;
        this.f9289g = 0.5f;
        this.f9290h = 0.5f;
        this.f9291i = -1;
        this.f9292j = false;
        this.f9293k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f9294l = 1.0f;
        this.s = 4.0f;
        this.t = 1.2f;
        this.u = true;
        this.v = 1.0f;
        this.w = 0;
        this.x = 10.0f;
        this.y = 10.0f;
        this.z = 1.0f;
        this.A = Float.NaN;
        this.B = Float.NaN;
        this.C = 0;
        this.D = 0;
        this.r = motionLayout;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.u.OnSwipe);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == androidx.constraintlayout.widget.u.OnSwipe_touchAnchorId) {
                this.f9286d = typedArrayObtainStyledAttributes.getResourceId(index, this.f9286d);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_touchAnchorSide) {
                int i3 = typedArrayObtainStyledAttributes.getInt(index, this.f9284a);
                this.f9284a = i3;
                float[] fArr = E[i3];
                this.f9290h = fArr[0];
                this.f9289g = fArr[1];
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_dragDirection) {
                int i4 = typedArrayObtainStyledAttributes.getInt(index, this.b);
                this.b = i4;
                if (i4 < 6) {
                    float[] fArr2 = F[i4];
                    this.f9293k = fArr2[0];
                    this.f9294l = fArr2[1];
                } else {
                    this.f9294l = Float.NaN;
                    this.f9293k = Float.NaN;
                    this.f9292j = true;
                }
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_maxVelocity) {
                this.s = typedArrayObtainStyledAttributes.getFloat(index, this.s);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_maxAcceleration) {
                this.t = typedArrayObtainStyledAttributes.getFloat(index, this.t);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_moveWhenScrollAtTop) {
                this.u = typedArrayObtainStyledAttributes.getBoolean(index, this.u);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_dragScale) {
                this.v = typedArrayObtainStyledAttributes.getFloat(index, this.v);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_dragThreshold) {
                this.x = typedArrayObtainStyledAttributes.getFloat(index, this.x);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_touchRegionId) {
                this.f9287e = typedArrayObtainStyledAttributes.getResourceId(index, this.f9287e);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_onTouchUp) {
                this.f9285c = typedArrayObtainStyledAttributes.getInt(index, this.f9285c);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_nestedScrollFlags) {
                this.w = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_limitBoundsTo) {
                this.f9288f = typedArrayObtainStyledAttributes.getResourceId(index, 0);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_rotationCenterId) {
                this.f9291i = typedArrayObtainStyledAttributes.getResourceId(index, this.f9291i);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_springDamping) {
                this.y = typedArrayObtainStyledAttributes.getFloat(index, this.y);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_springMass) {
                this.z = typedArrayObtainStyledAttributes.getFloat(index, this.z);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_springStiffness) {
                this.A = typedArrayObtainStyledAttributes.getFloat(index, this.A);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_springStopThreshold) {
                this.B = typedArrayObtainStyledAttributes.getFloat(index, this.B);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_springBoundary) {
                this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
            } else if (index == androidx.constraintlayout.widget.u.OnSwipe_autoCompleteMode) {
                this.D = typedArrayObtainStyledAttributes.getInt(index, this.D);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final RectF a(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i2 = this.f9288f;
        if (i2 == -1 || (viewFindViewById = viewGroup.findViewById(i2)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public final RectF b(ViewGroup viewGroup, RectF rectF) {
        View viewFindViewById;
        int i2 = this.f9287e;
        if (i2 == -1 || (viewFindViewById = viewGroup.findViewById(i2)) == null) {
            return null;
        }
        rectF.set(viewFindViewById.getLeft(), viewFindViewById.getTop(), viewFindViewById.getRight(), viewFindViewById.getBottom());
        return rectF;
    }

    public final void c(boolean z) {
        float[][] fArr = E;
        float[][] fArr2 = F;
        if (z) {
            fArr2[4] = fArr2[3];
            fArr2[5] = fArr2[2];
            fArr[5] = fArr[2];
            fArr[6] = fArr[1];
        } else {
            fArr2[4] = fArr2[2];
            fArr2[5] = fArr2[3];
            fArr[5] = fArr[1];
            fArr[6] = fArr[2];
        }
        float[] fArr3 = fArr[this.f9284a];
        this.f9290h = fArr3[0];
        this.f9289g = fArr3[1];
        int i2 = this.b;
        if (i2 >= 6) {
            return;
        }
        float[] fArr4 = fArr2[i2];
        this.f9293k = fArr4[0];
        this.f9294l = fArr4[1];
    }

    public final String toString() {
        if (Float.isNaN(this.f9293k)) {
            return "rotation";
        }
        return this.f9293k + " , " + this.f9294l;
    }
}
