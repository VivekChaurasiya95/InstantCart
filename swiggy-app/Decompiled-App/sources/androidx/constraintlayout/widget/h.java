package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9465a;
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f9467d;

    public h(Context context, XmlResourceParser xmlResourceParser) {
        this.f9466c = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), u.State);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == u.State_android_id) {
                this.f9465a = typedArrayObtainStyledAttributes.getResourceId(index, this.f9465a);
            } else if (index == u.State_constraints) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f9466c);
                this.f9466c = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    q qVar = new q();
                    this.f9467d = qVar;
                    qVar.f(context, resourceId);
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
