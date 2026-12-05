package com.moengage.pushamp.internal.model;

import androidx.camera.camera2.internal.l;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KSerializer[] f24643c = {new kotlinx.serialization.internal.e(b.f24638a, 0), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f24644a;
    public final boolean b;

    public j(int i2, List list, boolean z) {
        this.f24644a = (i2 & 1) == 0 ? EmptyList.f87280a : list;
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
    }

    public final List a() {
        return this.f24644a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f24644a, jVar.f24644a) && this.b == jVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f24644a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PushAmpSyncResponse(messagesInfo=");
        sb.append(this.f24644a);
        sb.append(", isAppOpen=");
        return l.x(sb, this.b, ')');
    }
}
