package com.moengage.core.internal.model.data;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class j {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final KSerializer[] f24264f = {null, new kotlinx.serialization.internal.e(e0.f24247a, 0), null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24265a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f24266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f24267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f24268e;

    public /* synthetic */ j(int i2, int i3, List list, g gVar, d dVar, s sVar) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, h.f24263a.getDescriptor());
            throw null;
        }
        this.f24265a = i3;
        this.b = list;
        this.f24266c = gVar;
        if ((i2 & 8) == 0) {
            this.f24267d = null;
        } else {
            this.f24267d = dVar;
        }
        if ((i2 & 16) == 0) {
            this.f24268e = null;
        } else {
            this.f24268e = sVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f24265a == jVar.f24265a && Intrinsics.e(this.b, jVar.b) && Intrinsics.e(this.f24266c, jVar.f24266c) && Intrinsics.e(this.f24267d, jVar.f24267d) && Intrinsics.e(this.f24268e, jVar.f24268e);
    }

    public final int hashCode() {
        int iHashCode = (this.f24266c.hashCode() + androidx.camera.camera2.internal.l.d(Integer.hashCode(this.f24265a) * 31, 31, this.b)) * 31;
        d dVar = this.f24267d;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        s sVar = this.f24268e;
        return iHashCode2 + (sVar != null ? sVar.hashCode() : 0);
    }

    public final String toString() {
        return "BatchPayload(viewsCount=" + this.f24265a + ", viewsInfo=" + this.b + ", meta=" + this.f24266c + ", identifiers=" + this.f24267d + ", device=" + this.f24268e + ')';
    }

    public j(int i2, ArrayList arrayList, g gVar, d dVar, s sVar) {
        this.f24265a = i2;
        this.b = arrayList;
        this.f24266c = gVar;
        this.f24267d = dVar;
        this.f24268e = sVar;
    }
}
