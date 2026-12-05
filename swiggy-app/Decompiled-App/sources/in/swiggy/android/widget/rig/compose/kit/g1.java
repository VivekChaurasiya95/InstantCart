package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RigThumbnailCollectionPosition f77703a;

    public g1(RigThumbnailCollectionPosition rigThumbnailCollectionPosition) {
        rigThumbnailCollectionPosition.getClass();
        this.f77703a = rigThumbnailCollectionPosition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g1) && this.f77703a == ((g1) obj).f77703a;
    }

    public final int hashCode() {
        return this.f77703a.hashCode();
    }

    public final String toString() {
        return "RigThumbnailCollectionContext(position=" + this.f77703a + ")";
    }
}
