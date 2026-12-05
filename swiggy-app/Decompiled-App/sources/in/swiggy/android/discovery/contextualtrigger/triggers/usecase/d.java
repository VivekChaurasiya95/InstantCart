package in.swiggy.android.discovery.contextualtrigger.triggers.usecase;

import in.swiggy.android.tejas.commons.feature.home.model.CTType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f41773a;

    static {
        int[] iArr = new int[CTType.values().length];
        try {
            iArr[CTType.MenuVisits.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[CTType.TimeBased.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[CTType.Searches.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f41773a = iArr;
    }
}
