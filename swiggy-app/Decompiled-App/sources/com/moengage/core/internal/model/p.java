package com.moengage.core.internal.model;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class p {

    @NotNull
    public static final o Companion = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24427a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24428c;

    public /* synthetic */ p(int i2, String str, String str2, boolean z) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, n.f24356a.getDescriptor());
            throw null;
        }
        this.f24427a = str;
        this.b = str2;
        this.f24428c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f24427a, pVar.f24427a) && Intrinsics.e(this.b, pVar.b) && this.f24428c == pVar.f24428c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24428c) + defpackage.w.b(this.f24427a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ModuleInfo(name=");
        sb.append(this.f24427a);
        sb.append(", version=");
        sb.append(this.b);
        sb.append(", isNestedModule=");
        return androidx.camera.camera2.internal.l.x(sb, this.f24428c, ')');
    }

    public p(String str, String str2, boolean z) {
        str2.getClass();
        this.f24427a = str;
        this.b = str2;
        this.f24428c = z;
    }
}
