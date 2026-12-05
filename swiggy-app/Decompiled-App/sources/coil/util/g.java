package coil.util;

import android.widget.ImageView;
import coil.decode.DataSource;
import coil.size.Scale;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f13421a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[DataSource.values().length];
        iArr[DataSource.MEMORY_CACHE.ordinal()] = 1;
        iArr[DataSource.MEMORY.ordinal()] = 2;
        iArr[DataSource.DISK.ordinal()] = 3;
        iArr[DataSource.NETWORK.ordinal()] = 4;
        int[] iArr2 = new int[ImageView.ScaleType.values().length];
        iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
        iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
        iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
        iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
        f13421a = iArr2;
        int[] iArr3 = new int[Scale.values().length];
        iArr3[Scale.FILL.ordinal()] = 1;
        iArr3[Scale.FIT.ordinal()] = 2;
        b = iArr3;
    }
}
