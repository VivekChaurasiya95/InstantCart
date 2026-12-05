package com.moengage.core.config;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KSerializer[] f23962c = {new kotlinx.serialization.internal.e(z1.f88597a, 0), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f23963a;
    public final boolean b;

    public o(int i2, List list, boolean z) {
        this.f23963a = (i2 & 1) == 0 ? t.f23973a : list;
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(CollectionsKt.I0(this.f23963a));
        linkedHashSet.addAll(p.f23967a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f23963a, oVar.f23963a) && this.b == oVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f23963a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InAppConfig(optOutActivities=");
        sb.append(this.f23963a);
        sb.append(", isShowInAppInNewActivityEnabled=");
        return androidx.camera.camera2.internal.l.x(sb, this.b, ')');
    }

    public o(List list, boolean z) {
        list.getClass();
        this.f23963a = list;
        this.b = z;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(CollectionsKt.I0(list));
        linkedHashSet.addAll(p.f23967a);
    }
}
