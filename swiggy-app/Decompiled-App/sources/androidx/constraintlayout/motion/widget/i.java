package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9332e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9333f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9334g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9335h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9336i = Float.NaN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9337j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9338k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9339l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9340m = 0;

    @Override // androidx.constraintlayout.motion.widget.b
    public final void a(HashMap map) {
        throw null;
    }

    @Override // androidx.constraintlayout.motion.widget.b
    /* JADX INFO: renamed from: b */
    public final b clone() {
        i iVar = new i();
        super.c(this);
        iVar.f9333f = this.f9333f;
        iVar.f9334g = this.f9334g;
        iVar.f9335h = this.f9335h;
        iVar.f9336i = this.f9336i;
        iVar.f9337j = Float.NaN;
        iVar.f9338k = this.f9338k;
        iVar.f9339l = this.f9339l;
        return iVar;
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.u.KeyPosition);
        SparseIntArray sparseIntArray = h.f9331a;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = h.f9331a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (MotionLayout.C1) {
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                        this.b = resourceId;
                        if (resourceId == -1) {
                            this.f9259c = typedArrayObtainStyledAttributes.getString(index);
                        }
                    } else if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f9259c = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                    }
                    break;
                case 2:
                    this.f9258a = typedArrayObtainStyledAttributes.getInt(index, this.f9258a);
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        this.f9333f = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        this.f9333f = androidx.constraintlayout.core.motion.utils.e.f9027d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    this.f9332e = typedArrayObtainStyledAttributes.getInteger(index, this.f9332e);
                    break;
                case 5:
                    this.f9335h = typedArrayObtainStyledAttributes.getInt(index, this.f9335h);
                    break;
                case 6:
                    this.f9338k = typedArrayObtainStyledAttributes.getFloat(index, this.f9338k);
                    break;
                case 7:
                    this.f9339l = typedArrayObtainStyledAttributes.getFloat(index, this.f9339l);
                    break;
                case 8:
                    float f2 = typedArrayObtainStyledAttributes.getFloat(index, this.f9337j);
                    this.f9336i = f2;
                    this.f9337j = f2;
                    break;
                case 9:
                    this.f9340m = typedArrayObtainStyledAttributes.getInt(index, this.f9340m);
                    break;
                case 10:
                    this.f9334g = typedArrayObtainStyledAttributes.getInt(index, this.f9334g);
                    break;
                case 11:
                    this.f9336i = typedArrayObtainStyledAttributes.getFloat(index, this.f9336i);
                    break;
                case 12:
                    this.f9337j = typedArrayObtainStyledAttributes.getFloat(index, this.f9337j);
                    break;
                default:
                    Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray2.get(index));
                    break;
            }
        }
        if (this.f9258a == -1) {
            Log.e("KeyPosition", "no frame position");
        }
    }

    @Override // androidx.constraintlayout.motion.widget.b
    public final void d(HashSet hashSet) {
    }
}
