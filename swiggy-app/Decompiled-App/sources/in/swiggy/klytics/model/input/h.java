package in.swiggy.klytics.model.input;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84633a;

    public h(String str) {
        this.f84633a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f84633a.equals(((h) obj).f84633a);
    }

    public final int hashCode() {
        return this.f84633a.hashCode();
    }

    public final String toString() {
        return l.t(new StringBuilder("UserData(userId="), this.f84633a, ')');
    }
}
