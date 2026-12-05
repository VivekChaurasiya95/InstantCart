package com.swiggy.android.dw.schema.model.v2.state;

import androidx.appcompat.widget.a1;
import com.swiggy.android.dw.schema.model.v2.h1;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f26103d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26104a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f26105c;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f26103d = new Lazy[]{null, LazyKt.lazy(lazyThreadSafetyMode, (Function0) new h1(8)), LazyKt.lazy(lazyThreadSafetyMode, (Function0) new h1(9))};
    }

    public c(int i2, String str, List list, Map map) {
        this.f26104a = (i2 & 1) == 0 ? "default" : str;
        if ((i2 & 2) == 0) {
            this.b = p0.c();
        } else {
            this.b = map;
        }
        if ((i2 & 4) == 0) {
            this.f26105c = EmptyList.f87280a;
        } else {
            this.f26105c = list;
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
        return Intrinsics.e(this.f26104a, cVar.f26104a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f26105c, cVar.f26105c);
    }

    public final int hashCode() {
        return this.f26105c.hashCode() + androidx.activity.a.d(this.b, this.f26104a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StateMachine(initialState=");
        sb.append(this.f26104a);
        sb.append(", states=");
        sb.append(this.b);
        sb.append(", transitions=");
        return a1.m(sb, this.f26105c, ")");
    }

    public c(String str, Map map, List list) {
        str.getClass();
        list.getClass();
        this.f26104a = str;
        this.b = map;
        this.f26105c = list;
    }
}
