package com.swiggy.android.dw.schema.properties;

import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class a4 {

    @NotNull
    public static final z3 Companion = new z3();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy[] f26130c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f26131a;
    public final List b;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f26130c = new Lazy[]{LazyKt.lazy(lazyThreadSafetyMode, (Function0) new l3(2)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new l3(3))};
    }

    public /* synthetic */ a4(int i2, List list, List list2) {
        if ((i2 & 1) == 0) {
            this.f26131a = null;
        } else {
            this.f26131a = list;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a4)) {
            return false;
        }
        a4 a4Var = (a4) obj;
        return Intrinsics.e(this.f26131a, a4Var.f26131a) && Intrinsics.e(this.b, a4Var.b);
    }

    public final int hashCode() {
        List list = this.f26131a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "LottieDynamicDataDelegates(dynamicTextDataList=" + this.f26131a + ", dynamicImageDataList=" + this.b + ")";
    }

    public a4(ArrayList arrayList, ArrayList arrayList2) {
        this.f26131a = arrayList;
        this.b = arrayList2;
    }
}
