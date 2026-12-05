package in.swiggy.android.compose.screen.host;

/* JADX INFO: loaded from: classes5.dex */
public final class og {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35351a;
    public final String b;

    public og(String str, String str2) {
        this.f35351a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof og)) {
            return false;
        }
        og ogVar = (og) obj;
        return this.f35351a.equals(ogVar.f35351a) && this.b.equals(ogVar.b);
    }

    public final int hashCode() {
        return defpackage.w.b(((this.f35351a.hashCode() * 31) + 305833410) * 31, 961, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("MenuVoiceSearchAnalyticsEvent(screenName=", this.f35351a, ", objectName=click-voice-search-mic, objectValue=", this.b, ", position=, context=)");
    }
}
