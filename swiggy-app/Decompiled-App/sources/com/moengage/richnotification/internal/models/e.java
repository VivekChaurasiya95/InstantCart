package com.moengage.richnotification.internal.models;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends io.ktor.client.plugins.api.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24825e;

    public e(io.ktor.client.plugins.api.c cVar, boolean z) {
        super((String) cVar.b, (i) cVar.f85983c, (ArrayList) cVar.f85984d);
        this.f24825e = z;
    }

    @Override // io.ktor.client.plugins.api.c
    public final String toString() {
        StringBuilder sb = new StringBuilder("CollapsedBannerTemplate(template=");
        sb.append(super.toString());
        sb.append(", isHeaderEnabled=");
        return androidx.camera.camera2.internal.l.x(sb, this.f24825e, ')');
    }
}
