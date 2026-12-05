package androidx.work;

import android.app.Notification;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f12825a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f12826c;

    public j(int i2, Notification notification, int i3) {
        this.f12825a = i2;
        this.f12826c = notification;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f12825a == jVar.f12825a && this.b == jVar.b) {
            return this.f12826c.equals(jVar.f12826c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12826c.hashCode() + (((this.f12825a * 31) + this.b) * 31);
    }

    public final String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f12825a + ", mForegroundServiceType=" + this.b + ", mNotification=" + this.f12826c + '}';
    }

    public j(Notification notification) {
        this(145, notification, 0);
    }
}
