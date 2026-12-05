package in.swiggy.android.dochatbot.factory;

import in.swiggy.android.tejas.feature.bot.SummaryType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f45522a;

    static {
        int[] iArr = new int[SummaryType.values().length];
        try {
            iArr[SummaryType.HEADER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SummaryType.FOOTER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f45522a = iArr;
    }
}
