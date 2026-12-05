package androidx.camera.core.impl.utils;

import com.google.firebase.sessions.settings.RemoteSettings;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1626a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1627c;

    public o(int i2, long j2, long j3) {
        this.f1626a = 3;
        this.b = j2;
        this.f1627c = j3;
    }

    public String toString() {
        int i2 = this.f1626a;
        long j2 = this.f1627c;
        long j3 = this.b;
        switch (i2) {
            case 0:
                return j3 + RemoteSettings.FORWARD_SLASH_STRING + j2;
            case 1:
                StringBuilder sb = new StringBuilder("TimerProperties(duration=");
                sb.append(j3);
                sb.append(", expiry=");
                return androidx.activity.a.n(sb, j2, ')');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ o(long j2, long j3, int i2, byte b) {
        this.f1626a = i2;
        this.b = j2;
        this.f1627c = j3;
    }
}
