package com.mixpanel.android.sessionreplay.models;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KSerializer[] f23685c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23686a;
    public final Map b;

    static {
        z1 z1Var = z1.f88597a;
        f23685c = new KSerializer[]{null, new r0(z1Var, z1Var)};
    }

    public /* synthetic */ m(Map map, int i2, int i3) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, k.f23684a.getDescriptor());
            throw null;
        }
        this.f23686a = i3;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f23686a == mVar.f23686a && Intrinsics.e(this.b, mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f23686a) * 31);
    }

    public final String toString() {
        return "Attribute(id=" + this.f23686a + ", attributes=" + this.b + ")";
    }

    public m(Map map) {
        map.getClass();
        this.f23686a = 28;
        this.b = map;
    }
}
