package in.swiggy.android.commonsui.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f32299a;

    public b(String str) {
        str.getClass();
        this.f32299a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f32299a, ((b) obj).f32299a);
    }

    public final int hashCode() {
        return this.f32299a.hashCode();
    }

    public final String toString() {
        return w.D("ImAddressSelectorTheme(textColor=", this.f32299a, ")");
    }
}
