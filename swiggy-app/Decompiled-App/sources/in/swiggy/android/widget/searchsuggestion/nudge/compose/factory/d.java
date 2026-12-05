package in.swiggy.android.widget.searchsuggestion.nudge.compose.factory;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78281a;
    public final String b;

    public d(String str, String str2) {
        this.f78281a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f78281a.equals(dVar.f78281a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f78281a.hashCode() * 31);
    }

    public final String toString() {
        return l.q("SearchSuggestionNudgeLottieConfig(instamartUrl=", this.f78281a, ", dineoutUrl=", this.b, ")");
    }
}
