package com.moengage.richnotification.internal.models;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends androidx.browser.customtabs.d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f24826g;

    public f(androidx.browser.customtabs.d dVar, boolean z) {
        super((String) dVar.f896c, (i) dVar.f897d, (List) dVar.f898e, (List) dVar.f899f, dVar.b);
        this.f24826g = z;
    }

    @Override // androidx.browser.customtabs.d
    public final String toString() {
        StringBuilder sb = new StringBuilder("ExpandedBannerTemplate(template=");
        sb.append(super.toString());
        sb.append(", isHeaderEnabled=");
        return androidx.camera.camera2.internal.l.x(sb, this.f24826g, ')');
    }
}
