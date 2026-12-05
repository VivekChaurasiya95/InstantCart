package androidx.core.app;

import android.app.Notification;
import android.os.Parcel;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9680a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Notification f9681c;

    public w0(String str, int i2, Notification notification) {
        this.f9680a = str;
        this.b = i2;
        this.f9681c = notification;
    }

    public final void a(android.support.v4.app.c cVar) {
        String str = this.f9680a;
        int i2 = this.b;
        android.support.v4.app.a aVar = (android.support.v4.app.a) cVar;
        aVar.getClass();
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(android.support.v4.app.c.a0);
            parcelObtain.writeString(str);
            parcelObtain.writeInt(i2);
            parcelObtain.writeString(null);
            Notification notification = this.f9681c;
            if (notification != null) {
                parcelObtain.writeInt(1);
                notification.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            aVar.f77a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f9680a);
        sb.append(", id:");
        return androidx.camera.camera2.internal.l.r(sb, this.b, ", tag:null]");
    }
}
