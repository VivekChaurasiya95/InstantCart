package in.swiggy.android.widget.rig.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f77693a;

    static {
        int[] iArr = new int[RigThumbnailCollectionPosition.values().length];
        try {
            iArr[RigThumbnailCollectionPosition.ONLY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RigThumbnailCollectionPosition.FIRST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RigThumbnailCollectionPosition.DIRECT.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RigThumbnailCollectionPosition.UNRESOLVED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RigThumbnailCollectionPosition.MIDDLE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[RigThumbnailCollectionPosition.LAST.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f77693a = iArr;
    }
}
