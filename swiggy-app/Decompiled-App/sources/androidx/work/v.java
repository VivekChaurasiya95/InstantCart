package androidx.work;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends com.facebook.appevents.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f12908d;

    public v(Throwable th) {
        this.f12908d = th;
    }

    public final String toString() {
        return "FAILURE (" + this.f12908d.getMessage() + ")";
    }
}
