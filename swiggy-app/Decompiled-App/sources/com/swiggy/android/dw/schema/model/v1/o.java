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
public final class o {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f25934d = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new com.swiggy.android.dw.renderer.compose.n(24))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25935a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f1 f25936c;

    public /* synthetic */ o(int i2, String str, String str2, f1 f1Var) {
        if (4 != (i2 & 4)) {
            a2.b(i2, 4, m.f25931a.getDescriptor());
            throw null;
        }
        this.f25935a = (i2 & 1) == 0 ? "root" : str;
        if ((i2 & 2) == 0) {
            this.b = "0.0.2";
        } else {
            this.b = str2;
        }
        this.f25936c = f1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f25935a, oVar.f25935a) && Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f25936c, oVar.f25936c);
    }

    public final int hashCode() {
        return this.f25936c.hashCode() + defpackage.w.b(this.f25935a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DynamicWidgetDataModel(id=", this.f25935a, ", version=", this.b, ", child=");
        sbW.append(this.f25936c);
        sbW.append(")");
        return sbW.toString();
    }
}
