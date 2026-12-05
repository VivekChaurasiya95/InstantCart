package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22667a;
    public byte b;

    public final m a() {
        if (this.b == 3) {
            return new m(this.f22667a);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.b & 1) == 0) {
            sb.append(" appUpdateType");
        }
        if ((this.b & 2) == 0) {
            sb.append(" allowAssetPackDeletion");
        }
        defpackage.e.f("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
