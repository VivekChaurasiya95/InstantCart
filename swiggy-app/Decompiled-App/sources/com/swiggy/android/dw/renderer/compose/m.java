package com.swiggy.android.dw.renderer.compose;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f25517a;
    public final androidx.compose.ui.geometry.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.geometry.c f25518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f25519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f25520e;

    public m(List list, androidx.compose.ui.geometry.c cVar, androidx.compose.ui.geometry.c cVar2, boolean z, float f2) {
        list.getClass();
        cVar2.getClass();
        this.f25517a = list;
        this.b = cVar;
        this.f25518c = cVar2;
        this.f25519d = z;
        this.f25520e = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f25517a, mVar.f25517a) && this.b.equals(mVar.b) && Intrinsics.e(this.f25518c, mVar.f25518c) && this.f25519d == mVar.f25519d && Float.compare(this.f25520e, mVar.f25520e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f25520e) + w.c((this.f25518c.hashCode() + ((this.b.hashCode() + (this.f25517a.hashCode() * 31)) * 31)) * 31, 31, this.f25519d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WidgetGeometry(path=");
        sb.append(this.f25517a);
        sb.append(", rect=");
        sb.append(this.b);
        sb.append(", clippedRect=");
        sb.append(this.f25518c);
        sb.append(", visible=");
        sb.append(this.f25519d);
        sb.append(", density=");
        return androidx.activity.a.h(this.f25520e, ")", sb);
    }
}
