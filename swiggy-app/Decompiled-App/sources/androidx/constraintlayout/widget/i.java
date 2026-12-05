package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9468a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f9472f;

    public i(Context context, XmlResourceParser xmlResourceParser) {
        this.f9468a = Float.NaN;
        this.b = Float.NaN;
        this.f9469c = Float.NaN;
        this.f9470d = Float.NaN;
        this.f9471e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), u.Variant);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == u.Variant_constraints) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f9471e);
                this.f9471e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    q qVar = new q();
                    this.f9472f = qVar;
                    qVar.f(context, resourceId);
                }
            } else if (index == u.Variant_region_heightLessThan) {
                this.f9470d = typedArrayObtainStyledAttributes.getDimension(index, this.f9470d);
            } else if (index == u.Variant_region_heightMoreThan) {
                this.b = typedArrayObtainStyledAttributes.getDimension(index, this.b);
            } else if (index == u.Variant_region_widthLessThan) {
                this.f9469c = typedArrayObtainStyledAttributes.getDimension(index, this.f9469c);
            } else if (index == u.Variant_region_widthMoreThan) {
                this.f9468a = typedArrayObtainStyledAttributes.getDimension(index, this.f9468a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean a(float f2, float f3) {
        float f4 = this.f9468a;
        if (!Float.isNaN(f4) && f2 < f4) {
            return false;
        }
        float f5 = this.b;
        if (!Float.isNaN(f5) && f3 < f5) {
            return false;
        }
        float f6 = this.f9469c;
        if (!Float.isNaN(f6) && f2 > f6) {
            return false;
        }
        float f7 = this.f9470d;
        return Float.isNaN(f7) || f3 <= f7;
    }
}
