package androidx.compose.animation.graphics.vector.compat;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2754a;

    static {
        int[] iArr = new int[ValueType.values().length];
        try {
            iArr[ValueType.Float.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ValueType.Int.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ValueType.Color.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ValueType.Path.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f2754a = iArr;
    }
}
