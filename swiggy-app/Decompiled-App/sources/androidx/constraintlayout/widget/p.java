package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final SparseIntArray o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9523a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f9524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9527f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9528g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9529h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9530i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f9531j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9532k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9533l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9534m;
    public float n;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        o = sparseIntArray;
        sparseIntArray.append(u.Transform_android_rotation, 1);
        sparseIntArray.append(u.Transform_android_rotationX, 2);
        sparseIntArray.append(u.Transform_android_rotationY, 3);
        sparseIntArray.append(u.Transform_android_scaleX, 4);
        sparseIntArray.append(u.Transform_android_scaleY, 5);
        sparseIntArray.append(u.Transform_android_transformPivotX, 6);
        sparseIntArray.append(u.Transform_android_transformPivotY, 7);
        sparseIntArray.append(u.Transform_android_translationX, 8);
        sparseIntArray.append(u.Transform_android_translationY, 9);
        sparseIntArray.append(u.Transform_android_translationZ, 10);
        sparseIntArray.append(u.Transform_android_elevation, 11);
        sparseIntArray.append(u.Transform_transformPivotTarget, 12);
    }

    public final void a(p pVar) {
        this.f9523a = pVar.f9523a;
        this.b = pVar.b;
        this.f9524c = pVar.f9524c;
        this.f9525d = pVar.f9525d;
        this.f9526e = pVar.f9526e;
        this.f9527f = pVar.f9527f;
        this.f9528g = pVar.f9528g;
        this.f9529h = pVar.f9529h;
        this.f9530i = pVar.f9530i;
        this.f9531j = pVar.f9531j;
        this.f9532k = pVar.f9532k;
        this.f9533l = pVar.f9533l;
        this.f9534m = pVar.f9534m;
        this.n = pVar.n;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.Transform);
        this.f9523a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            switch (o.get(index)) {
                case 1:
                    this.b = typedArrayObtainStyledAttributes.getFloat(index, this.b);
                    break;
                case 2:
                    this.f9524c = typedArrayObtainStyledAttributes.getFloat(index, this.f9524c);
                    break;
                case 3:
                    this.f9525d = typedArrayObtainStyledAttributes.getFloat(index, this.f9525d);
                    break;
                case 4:
                    this.f9526e = typedArrayObtainStyledAttributes.getFloat(index, this.f9526e);
                    break;
                case 5:
                    this.f9527f = typedArrayObtainStyledAttributes.getFloat(index, this.f9527f);
                    break;
                case 6:
                    this.f9528g = typedArrayObtainStyledAttributes.getDimension(index, this.f9528g);
                    break;
                case 7:
                    this.f9529h = typedArrayObtainStyledAttributes.getDimension(index, this.f9529h);
                    break;
                case 8:
                    this.f9531j = typedArrayObtainStyledAttributes.getDimension(index, this.f9531j);
                    break;
                case 9:
                    this.f9532k = typedArrayObtainStyledAttributes.getDimension(index, this.f9532k);
                    break;
                case 10:
                    this.f9533l = typedArrayObtainStyledAttributes.getDimension(index, this.f9533l);
                    break;
                case 11:
                    this.f9534m = true;
                    this.n = typedArrayObtainStyledAttributes.getDimension(index, this.n);
                    break;
                case 12:
                    this.f9530i = q.r(typedArrayObtainStyledAttributes, index, this.f9530i);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
