package in.swiggy.android.widget.dish.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BadgePosition f70773a;
    public final boolean b;

    public g(BadgePosition badgePosition, boolean z) {
        badgePosition.getClass();
        this.f70773a = badgePosition;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f70773a == gVar.f70773a && this.b == gVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f70773a.hashCode() * 31);
    }

    public final String toString() {
        return "BadgePositionCandidate(remote=" + this.f70773a + ", isOneCol=" + this.b + ")";
    }
}
