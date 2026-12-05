package com.moengage.richnotification.internal.models;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends com.google.common.base.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24829c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str) {
        super(str, 1);
        str.getClass();
        this.f24829c = str;
    }

    @Override // com.google.common.base.k
    public final String b() {
        return this.f24829c;
    }

    @Override // com.google.common.base.k
    public final String toString() {
        return androidx.camera.camera2.internal.l.v(new StringBuilder("LayoutStyle(backgroundColor='"), this.f24829c, "')");
    }
}
