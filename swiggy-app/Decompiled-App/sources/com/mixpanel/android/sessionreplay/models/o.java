package com.mixpanel.android.sessionreplay.models;

import com.newrelic.agent.android.util.Constants;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o extends c0 {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final KSerializer[] f23687h;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f23688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f23689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f23690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f23691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f23692g;

    static {
        z1 z1Var = z1.f88597a;
        f23687h = new KSerializer[]{null, new kotlinx.serialization.internal.e(z1Var, 0), new kotlinx.serialization.internal.e(k.f23684a, 0), new kotlinx.serialization.internal.e(z1Var, 0), new kotlinx.serialization.internal.e(z1Var, 0), null};
    }

    public /* synthetic */ o(int i2, int i3, List list, List list2, List list3, List list4, String str) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, j.f23680a.getDescriptor());
            throw null;
        }
        this.b = i3;
        this.f23688c = list;
        this.f23689d = list2;
        this.f23690e = list3;
        this.f23691f = list4;
        if ((i2 & 32) == 0) {
            this.f23692g = Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES;
        } else {
            this.f23692g = str;
        }
    }

    @Override // com.mixpanel.android.sessionreplay.models.c0
    public final String a() {
        return this.f23692g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.b == oVar.b && Intrinsics.e(this.f23688c, oVar.f23688c) && Intrinsics.e(this.f23689d, oVar.f23689d) && Intrinsics.e(this.f23690e, oVar.f23690e) && Intrinsics.e(this.f23691f, oVar.f23691f) && Intrinsics.e(this.f23692g, oVar.f23692g);
    }

    public final int hashCode() {
        return this.f23692g.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(Integer.hashCode(this.b) * 31, 31, this.f23688c), 31, this.f23689d), 31, this.f23690e), 31, this.f23691f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AttributesData(source=");
        sb.append(this.b);
        sb.append(", texts=");
        sb.append(this.f23688c);
        sb.append(", attributes=");
        com.google.android.gms.internal.ads.a.y(sb, this.f23689d, ", removes=", this.f23690e, ", adds=");
        sb.append(this.f23691f);
        sb.append(", discriminator=");
        sb.append(this.f23692g);
        sb.append(")");
        return sb.toString();
    }

    public o(EmptyList emptyList, List list, EmptyList emptyList2, EmptyList emptyList3) {
        emptyList.getClass();
        list.getClass();
        emptyList2.getClass();
        emptyList3.getClass();
        this.b = 0;
        this.f23688c = emptyList;
        this.f23689d = list;
        this.f23690e = emptyList2;
        this.f23691f = emptyList3;
        this.f23692g = Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES;
    }
}
