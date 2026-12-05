package com.mixpanel.android.sessionreplay.sensitive_views;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f23728a;
    public final boolean b;

    public b(View view, boolean z) {
        view.getClass();
        this.f23728a = view;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f23728a, bVar.f23728a) && this.b == bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f23728a.hashCode() * 31);
    }

    public final String toString() {
        return "ViewContext(view=" + this.f23728a + ", isInsideSafeContainer=" + this.b + ")";
    }
}
