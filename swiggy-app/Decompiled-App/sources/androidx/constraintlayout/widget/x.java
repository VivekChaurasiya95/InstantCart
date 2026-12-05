package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.Xml;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9547a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f9549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9550e;

    public x(Context context, XmlResourceParser xmlResourceParser) {
        this.f9547a = Float.NaN;
        this.b = Float.NaN;
        this.f9548c = Float.NaN;
        this.f9549d = Float.NaN;
        this.f9550e = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), u.Variant);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == u.Variant_constraints) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f9550e);
                this.f9550e = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                "layout".equals(resourceTypeName);
            } else if (index == u.Variant_region_heightLessThan) {
                this.f9549d = typedArrayObtainStyledAttributes.getDimension(index, this.f9549d);
            } else if (index == u.Variant_region_heightMoreThan) {
                this.b = typedArrayObtainStyledAttributes.getDimension(index, this.b);
            } else if (index == u.Variant_region_widthLessThan) {
                this.f9548c = typedArrayObtainStyledAttributes.getDimension(index, this.f9548c);
            } else if (index == u.Variant_region_widthMoreThan) {
                this.f9547a = typedArrayObtainStyledAttributes.getDimension(index, this.f9547a);
            } else {
                Log.v("ConstraintLayoutStates", "Unknown tag");
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
