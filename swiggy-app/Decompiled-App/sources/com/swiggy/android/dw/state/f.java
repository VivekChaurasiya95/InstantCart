package com.swiggy.android.dw.state;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThemeIssueKind f26329a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26330c;

    public f(ThemeIssueKind themeIssueKind, String str, String str2) {
        themeIssueKind.getClass();
        str.getClass();
        this.f26329a = themeIssueKind;
        this.b = str;
        this.f26330c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f26329a == fVar.f26329a && Intrinsics.e(this.b, fVar.b) && this.f26330c.equals(fVar.f26330c);
    }

    public final int hashCode() {
        return this.f26330c.hashCode() + w.b(this.f26329a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThemeDiagnostic(kind=");
        sb.append(this.f26329a);
        sb.append(", path=");
        sb.append(this.b);
        sb.append(", message=");
        return l.v(sb, this.f26330c, ")");
    }
}
