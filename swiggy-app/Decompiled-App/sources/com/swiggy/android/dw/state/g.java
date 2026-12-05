package com.swiggy.android.dw.state;

import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f26331a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SystemTheme f26332c;

    public g(j jVar, String str, SystemTheme systemTheme) {
        jVar.getClass();
        this.f26331a = jVar;
        this.b = str;
        this.f26332c = systemTheme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f26331a, gVar.f26331a) && Intrinsics.e(this.b, gVar.b) && this.f26332c == gVar.f26332c;
    }

    public final int hashCode() {
        int iHashCode = this.f26331a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SystemTheme systemTheme = this.f26332c;
        return iHashCode2 + (systemTheme != null ? systemTheme.hashCode() : 0);
    }

    public final String toString() {
        return "ThemeRenderInput(state=" + this.f26331a + ", explicitTheme=" + this.b + ", systemTheme=" + this.f26332c + ")";
    }
}
