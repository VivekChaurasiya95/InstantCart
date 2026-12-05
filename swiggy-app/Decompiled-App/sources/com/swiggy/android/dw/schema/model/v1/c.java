package com.swiggy.android.dw.schema.model.v1;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c extends x {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f25855d = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.renderer.compose.n(13)), null};
    public final f1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f25856c;

    public /* synthetic */ c(int i2, f1 f1Var, f fVar) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, a.f25842a.getDescriptor());
            throw null;
        }
        this.b = f1Var;
        if ((i2 & 2) == 0) {
            this.f25856c = new f();
        } else {
            this.f25856c = fVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f25856c, cVar.f25856c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25856c.b) + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "BoxChild(child=" + this.b + ", properties=" + this.f25856c + ")";
    }
}
