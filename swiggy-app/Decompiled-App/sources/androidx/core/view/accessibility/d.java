package androidx.core.view.accessibility;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9881a;

    public /* synthetic */ d(Object obj) {
        this.f9881a = obj;
    }

    public static d a(int i2, int i3, int i4) {
        return new d(AccessibilityNodeInfo.CollectionInfo.obtain(i2, i3, false, i4));
    }
}
