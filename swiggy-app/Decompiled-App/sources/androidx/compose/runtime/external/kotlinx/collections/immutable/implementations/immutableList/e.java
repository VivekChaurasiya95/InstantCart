package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f6452a;

    public /* synthetic */ e(Object obj) {
        this.f6452a = obj;
    }

    public static e a(boolean z, int i2, int i3, int i4, int i5) {
        return new e(AccessibilityNodeInfo.CollectionItemInfo.obtain(i2, i3, i4, i5, false, z));
    }
}
