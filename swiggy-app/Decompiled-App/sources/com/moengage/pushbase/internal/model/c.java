package com.moengage.pushbase.internal.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24697a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24698c;

    public c(int i2, boolean z, boolean z2) {
        z = (i2 & 1) != 0 ? false : z;
        z2 = (i2 & 2) != 0 ? false : z2;
        boolean z3 = (i2 & 4) != 0;
        this.f24697a = z;
        this.b = z2;
        this.f24698c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f24697a == cVar.f24697a && this.b == cVar.b && this.f24698c == cVar.f24698c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24698c) + w.c(Boolean.hashCode(this.f24697a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RichPushTemplateState(hasCustomCollapsedTemplate=");
        sb.append(this.f24697a);
        sb.append(", hasCustomExpandedTemplate=");
        sb.append(this.b);
        sb.append(", shouldReRenderBackupTemplate=");
        return l.x(sb, this.f24698c, ')');
    }
}
