package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;

/* JADX INFO: loaded from: classes3.dex */
public class AlertController$RecycleListView extends ListView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f225a;
    public final int b;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.appcompat.j.RecycleListView);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(androidx.appcompat.j.RecycleListView_paddingBottomNoButtons, -1);
        this.f225a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(androidx.appcompat.j.RecycleListView_paddingTopNoTitle, -1);
    }

    public AlertController$RecycleListView(Context context) {
        this(context, null);
    }
}
