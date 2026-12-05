package com.swiggy.android.dw.state;

import androidx.appcompat.widget.a1;
import com.swiggy.android.dw.schema.model.v2.l;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f26333a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f26334c;

    public h(l lVar, String str, List list) {
        list.getClass();
        this.f26333a = lVar;
        this.b = str;
        this.f26334c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f26333a, hVar.f26333a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f26334c, hVar.f26334c);
    }

    public final int hashCode() {
        l lVar = this.f26333a;
        int iHashCode = (lVar == null ? 0 : lVar.hashCode()) * 31;
        String str = this.b;
        return this.f26334c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThemeResolutionResult(model=");
        sb.append(this.f26333a);
        sb.append(", activeTheme=");
        sb.append(this.b);
        sb.append(", diagnostics=");
        return a1.m(sb, this.f26334c, ")");
    }
}
