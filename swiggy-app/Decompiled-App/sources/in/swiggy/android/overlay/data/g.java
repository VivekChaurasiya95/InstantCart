package in.swiggy.android.overlay.data;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OverlayType f61265a;
    public final OverlayRemovalState b;

    public g(OverlayType overlayType, OverlayRemovalState overlayRemovalState) {
        overlayType.getClass();
        overlayRemovalState.getClass();
        this.f61265a = overlayType;
        this.b = overlayRemovalState;
    }

    public final OverlayRemovalState a() {
        return this.b;
    }

    public final OverlayType b() {
        return this.f61265a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f61265a == gVar.f61265a && this.b == gVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f61265a.hashCode() * 31);
    }

    public final String toString() {
        return "RemoveOverlay(overlayType=" + this.f61265a + ", overlayRemovalState=" + this.b + ")";
    }

    public /* synthetic */ g(OverlayType overlayType) {
        this(overlayType, OverlayRemovalState.CURRENT_SCREEN);
    }
}
