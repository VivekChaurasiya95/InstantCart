package androidx.room;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f11675a;

    static {
        int[] iArr = new int[RoomDatabase$JournalMode.values().length];
        try {
            iArr[RoomDatabase$JournalMode.TRUNCATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RoomDatabase$JournalMode.WRITE_AHEAD_LOGGING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f11675a = iArr;
    }
}
