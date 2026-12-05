package com.moengage.richnotification.internal.models;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends com.google.common.base.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24823c;

    public c(String str) {
        super("", 1);
        this.f24823c = str;
    }

    @Override // com.google.common.base.k
    public final String toString() {
        StringBuilder sb = new StringBuilder("ChronometerStyle(textColor=");
        sb.append(this.f24823c);
        sb.append(", style=");
        return androidx.camera.camera2.internal.l.t(sb, super.toString(), ')');
    }
}
