package com.google.android.play.core.appupdate;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22668a;

    public m(int i2) {
        this.f22668a = i2;
    }

    public static m a(int i2) {
        return b(i2).a();
    }

    public static l b(int i2) {
        l lVar = new l();
        lVar.f22667a = i2;
        lVar.b = (byte) (((byte) (lVar.b | 1)) | 2);
        return lVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof m) && this.f22668a == ((m) obj).f22668a;
    }

    public final int hashCode() {
        return ((this.f22668a ^ 1000003) * 1000003) ^ 1237;
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f22668a, "AppUpdateOptions{appUpdateType=", ", allowAssetPackDeletion=false}");
    }
}
