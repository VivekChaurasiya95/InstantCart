package androidx.compose.ui.contentcapture;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.auth.api.signin.internal.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6909a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ContentCaptureEventType f6910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f6911d;

    public e(int i2, long j2, ContentCaptureEventType contentCaptureEventType, h hVar) {
        this.f6909a = i2;
        this.b = j2;
        this.f6910c = contentCaptureEventType;
        this.f6911d = hVar;
    }

    public final int a() {
        return this.f6909a;
    }

    public final h b() {
        return this.f6911d;
    }

    public final ContentCaptureEventType c() {
        return this.f6910c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f6909a == eVar.f6909a && this.b == eVar.b && this.f6910c == eVar.f6910c && Intrinsics.e(this.f6911d, eVar.f6911d);
    }

    public final int hashCode() {
        int iHashCode = (this.f6910c.hashCode() + l.c(Integer.hashCode(this.f6909a) * 31, 31, this.b)) * 31;
        h hVar = this.f6911d;
        return iHashCode + (hVar == null ? 0 : hVar.hashCode());
    }

    public final String toString() {
        return "ContentCaptureEvent(id=" + this.f6909a + ", timestamp=" + this.b + ", type=" + this.f6910c + ", structureCompat=" + this.f6911d + ')';
    }
}
