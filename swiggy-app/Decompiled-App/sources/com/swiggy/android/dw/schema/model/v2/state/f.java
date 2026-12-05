package com.swiggy.android.dw.schema.model.v2.state;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26107a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f26108c;

    public /* synthetic */ f(int i2, String str, String str2, i iVar) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, d.f26106a.getDescriptor());
            throw null;
        }
        this.f26107a = str;
        this.b = str2;
        this.f26108c = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f26107a, fVar.f26107a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f26108c, fVar.f26108c);
    }

    public final int hashCode() {
        String str = this.f26107a;
        return this.f26108c.hashCode() + w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StateTransition(fromState=", this.f26107a, ", toState=", this.b, ", trigger=");
        sbW.append(this.f26108c);
        sbW.append(")");
        return sbW.toString();
    }
}
