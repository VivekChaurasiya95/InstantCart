package com.moengage.core.internal.model.network.data;

import com.google.android.gms.common.api.internal.e0;
import defpackage.w;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f24411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MapBuilder f24412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n f24413i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f24414j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.moengage.core.internal.model.reports.b f24415k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(e0 e0Var, MapBuilder mapBuilder, n nVar, boolean z, com.moengage.core.internal.model.reports.b bVar) {
        super(e0Var, bVar.f24456a);
        e0Var.getClass();
        this.f24411g = e0Var;
        this.f24412h = mapBuilder;
        this.f24413i = nVar;
        this.f24414j = z;
        this.f24415k = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f24411g, oVar.f24411g) && Intrinsics.e(this.f24412h, oVar.f24412h) && Intrinsics.e(this.f24413i, oVar.f24413i) && this.f24414j == oVar.f24414j && Intrinsics.e(this.f24415k, oVar.f24415k);
    }

    public final int hashCode() {
        return this.f24415k.hashCode() + w.c((this.f24413i.hashCode() + ((this.f24412h.hashCode() + (this.f24411g.hashCode() * 31)) * 31)) * 31, 31, this.f24414j);
    }

    public final String toString() {
        return "ReportAddRequest(baseRequest=" + this.f24411g + ", headers=" + this.f24412h + ", reportAddPayload=" + this.f24413i + ", shouldSendRequestToTestServer=" + this.f24414j + ", reportAddMeta=" + this.f24415k + ')';
    }
}
