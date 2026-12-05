package com.swiggy.android.dw.schema.properties;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r5 extends s5 {

    @NotNull
    public static final q5 Companion = new q5();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f26247d = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new l3(15))};
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f26248c;

    public /* synthetic */ r5(int i2, String str, Map map) {
        if (1 != (i2 & 1)) {
            kotlinx.serialization.internal.a2.b(i2, 1, p5.f26238a.getDescriptor());
            throw null;
        }
        this.b = str;
        if ((i2 & 2) == 0) {
            this.f26248c = null;
        } else {
            this.f26248c = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r5)) {
            return false;
        }
        r5 r5Var = (r5) obj;
        return Intrinsics.e(this.b, r5Var.b) && Intrinsics.e(this.f26248c, r5Var.f26248c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Map map = this.f26248c;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        return "Provider(assetId=" + this.b + ", svgMetaInfo=" + this.f26248c + ")";
    }

    public r5(String str, Map map) {
        this.b = str;
        this.f26248c = map;
    }
}
