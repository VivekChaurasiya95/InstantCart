package androidx.customview.widget;

import android.graphics.Rect;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f10086a = new Rect();
    public final Rect b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.core.internal.utils.a f10088d;

    public c(boolean z, com.moengage.core.internal.utils.a aVar) {
        this.f10087c = z;
        this.f10088d = aVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f10088d.getClass();
        Rect rect = this.f10086a;
        ((androidx.core.view.accessibility.e) obj).g(rect);
        Rect rect2 = this.b;
        ((androidx.core.view.accessibility.e) obj2).g(rect2);
        int i2 = rect.top;
        int i3 = rect2.top;
        if (i2 < i3) {
            return -1;
        }
        if (i2 > i3) {
            return 1;
        }
        int i4 = rect.left;
        int i5 = rect2.left;
        boolean z = this.f10087c;
        if (i4 < i5) {
            return z ? 1 : -1;
        }
        if (i4 > i5) {
            return z ? -1 : 1;
        }
        int i6 = rect.bottom;
        int i7 = rect2.bottom;
        if (i6 < i7) {
            return -1;
        }
        if (i6 > i7) {
            return 1;
        }
        int i8 = rect.right;
        int i9 = rect2.right;
        if (i8 < i9) {
            return z ? 1 : -1;
        }
        if (i8 > i9) {
            return z ? -1 : 1;
        }
        return 0;
    }
}
