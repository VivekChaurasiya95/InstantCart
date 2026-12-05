package com.moengage.core.config;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class g1 {

    @NotNull
    public static final f1 Companion = new f1();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final KSerializer[] f23941f = {null, null, new kotlinx.serialization.internal.e(z1.f88597a, 0), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23942a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f23943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final x0 f23944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f23945e;

    public /* synthetic */ g1(int i2, boolean z, boolean z2, List list, x0 x0Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, e1.f23933a.getDescriptor());
            throw null;
        }
        this.f23942a = z;
        this.b = z2;
        this.f23943c = list;
        this.f23944d = x0Var;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f23945e = linkedHashSet;
        linkedHashSet.addAll(CollectionsKt.I0(list));
        linkedHashSet.addAll(h1.f23946a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return this.f23942a == g1Var.f23942a && this.b == g1Var.b && Intrinsics.e(this.f23943c, g1Var.f23943c) && Intrinsics.e(this.f23944d, g1Var.f23944d);
    }

    public final int hashCode() {
        return this.f23944d.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.c(Boolean.hashCode(this.f23942a) * 31, 31, this.b), 31, this.f23943c);
    }

    public final String toString() {
        return "TrackingOptOutConfig(isCarrierTrackingEnabled=" + this.f23942a + ", isDeviceAttributeTrackingEnabled=" + this.b + ", optOutActivities=" + this.f23943c + ", screenNameTrackingConfig=" + this.f23944d + ')';
    }

    public g1(boolean z, boolean z2, List list, x0 x0Var) {
        list.getClass();
        this.f23942a = z;
        this.b = z2;
        this.f23943c = list;
        this.f23944d = x0Var;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f23945e = linkedHashSet;
        linkedHashSet.addAll(CollectionsKt.I0(list));
        linkedHashSet.addAll(h1.f23946a);
    }
}
