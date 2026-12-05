package in.swiggy.android.perfkit.perfprofiling.network;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f61983a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[NetworkPerformanceManager$NetworkGeneration.values().length];
        try {
            iArr[NetworkPerformanceManager$NetworkGeneration.UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[NetworkPerformanceManager$NetworkGeneration.NETWORK_2G.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[NetworkPerformanceManager$NetworkGeneration.NETWORK_3G.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[NetworkPerformanceManager$NetworkGeneration.NETWORK_4G.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[NetworkPerformanceManager$NetworkGeneration.NETWORK_5G.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f61983a = iArr;
        int[] iArr2 = new int[NetworkPerformanceManager$NetworkType.values().length];
        try {
            iArr2[NetworkPerformanceManager$NetworkType.WIFI.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[NetworkPerformanceManager$NetworkType.CELLULAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}
