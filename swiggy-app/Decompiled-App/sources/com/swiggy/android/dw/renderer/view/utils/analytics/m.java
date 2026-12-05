package com.swiggy.android.dw.renderer.view.utils.analytics;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25806a;
    public final WeakReference b;

    public m(String str, WeakReference weakReference) {
        this.f25806a = str;
        this.b = weakReference;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f25806a, mVar.f25806a) && this.b.equals(mVar.b);
    }

    public final int hashCode() {
        String str = this.f25806a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "ViewAnchorEvent(widgetId=" + this.f25806a + ", anchorViewRef=" + this.b + ")";
    }
}
