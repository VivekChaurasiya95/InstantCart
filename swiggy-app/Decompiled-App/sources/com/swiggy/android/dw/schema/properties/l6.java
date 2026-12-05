package com.swiggy.android.dw.schema.properties;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l6 {

    @NotNull
    public static final k6 Companion = new k6();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy[] f26215e = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(19)), null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26216a;
    public final Typography b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f26217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f26218d;

    public /* synthetic */ l6(int i2, String str, Typography typography, boolean z, boolean z2) {
        this.f26216a = (i2 & 1) == 0 ? "#000000" : str;
        if ((i2 & 2) == 0) {
            this.b = Typography.BODY1_REGULAR;
        } else {
            this.b = typography;
        }
        if ((i2 & 4) == 0) {
            this.f26217c = false;
        } else {
            this.f26217c = z;
        }
        if ((i2 & 8) == 0) {
            this.f26218d = false;
        } else {
            this.f26218d = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l6)) {
            return false;
        }
        l6 l6Var = (l6) obj;
        return Intrinsics.e(this.f26216a, l6Var.f26216a) && this.b == l6Var.b && this.f26217c == l6Var.f26217c && this.f26218d == l6Var.f26218d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f26218d) + defpackage.w.c((this.b.hashCode() + (this.f26216a.hashCode() * 31)) * 31, 31, this.f26217c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextHighlightStyle(color=");
        sb.append(this.f26216a);
        sb.append(", typography=");
        sb.append(this.b);
        sb.append(", isStrikeThrough=");
        return com.appsflyer.internal.k.k(sb, this.f26217c, ", isUnderlined=", this.f26218d, ")");
    }
}
