package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9519a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f9521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9522e;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.PropertySet);
        this.f9519a = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == u.PropertySet_android_alpha) {
                this.f9521d = typedArrayObtainStyledAttributes.getFloat(index, this.f9521d);
            } else if (index == u.PropertySet_android_visibility) {
                int i3 = typedArrayObtainStyledAttributes.getInt(index, this.b);
                this.b = i3;
                this.b = q.f9535h[i3];
            } else if (index == u.PropertySet_visibilityMode) {
                this.f9520c = typedArrayObtainStyledAttributes.getInt(index, this.f9520c);
            } else if (index == u.PropertySet_motionProgress) {
                this.f9522e = typedArrayObtainStyledAttributes.getFloat(index, this.f9522e);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
