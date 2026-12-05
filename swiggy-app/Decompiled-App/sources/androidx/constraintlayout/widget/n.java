package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.google.firebase.sessions.settings.RemoteSettings;

/* JADX INFO: loaded from: classes3.dex */
public final class n {
    public static final SparseIntArray n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9507a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9517l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9518m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        n = sparseIntArray;
        sparseIntArray.append(u.Motion_motionPathRotate, 1);
        sparseIntArray.append(u.Motion_pathMotionArc, 2);
        sparseIntArray.append(u.Motion_transitionEasing, 3);
        sparseIntArray.append(u.Motion_drawPath, 4);
        sparseIntArray.append(u.Motion_animateRelativeTo, 5);
        sparseIntArray.append(u.Motion_animateCircleAngleTo, 6);
        sparseIntArray.append(u.Motion_motionStagger, 7);
        sparseIntArray.append(u.Motion_quantizeMotionSteps, 8);
        sparseIntArray.append(u.Motion_quantizeMotionPhase, 9);
        sparseIntArray.append(u.Motion_quantizeMotionInterpolator, 10);
    }

    public final void a(n nVar) {
        this.f9507a = nVar.f9507a;
        this.b = nVar.b;
        this.f9509d = nVar.f9509d;
        this.f9510e = nVar.f9510e;
        this.f9511f = nVar.f9511f;
        this.f9513h = nVar.f9513h;
        this.f9512g = nVar.f9512g;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.Motion);
        this.f9507a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            switch (n.get(index)) {
                case 1:
                    this.f9513h = typedArrayObtainStyledAttributes.getFloat(index, this.f9513h);
                    break;
                case 2:
                    this.f9510e = typedArrayObtainStyledAttributes.getInt(index, this.f9510e);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f9509d = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f9509d = androidx.constraintlayout.core.motion.utils.e.f9027d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.f9511f = typedArrayObtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.b = q.r(typedArrayObtainStyledAttributes, index, this.b);
                    break;
                case 6:
                    this.f9508c = typedArrayObtainStyledAttributes.getInteger(index, this.f9508c);
                    break;
                case 7:
                    this.f9512g = typedArrayObtainStyledAttributes.getFloat(index, this.f9512g);
                    break;
                case 8:
                    this.f9515j = typedArrayObtainStyledAttributes.getInteger(index, this.f9515j);
                    break;
                case 9:
                    this.f9514i = typedArrayObtainStyledAttributes.getFloat(index, this.f9514i);
                    break;
                case 10:
                    int i3 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i3 == 1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        this.f9518m = resourceId;
                        if (resourceId != -1) {
                            this.f9517l = -2;
                        }
                    } else if (i3 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f9516k = string;
                        if (string.indexOf(RemoteSettings.FORWARD_SLASH_STRING) > 0) {
                            this.f9518m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.f9517l = -2;
                        } else {
                            this.f9517l = -1;
                        }
                    } else {
                        this.f9517l = typedArrayObtainStyledAttributes.getInteger(index, this.f9518m);
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
