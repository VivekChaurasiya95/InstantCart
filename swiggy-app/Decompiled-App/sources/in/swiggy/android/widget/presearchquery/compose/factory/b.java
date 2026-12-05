package in.swiggy.android.widget.presearchquery.compose.factory;

import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryPresentation;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryWidgetKind;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f76179a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[PreSearchQueryPresentation.values().length];
        try {
            iArr[PreSearchQueryPresentation.V1.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PreSearchQueryPresentation.V2.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f76179a = iArr;
        int[] iArr2 = new int[PreSearchQueryWidgetKind.values().length];
        try {
            iArr2[PreSearchQueryWidgetKind.IDEAS_FOR_YOU.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[PreSearchQueryWidgetKind.RECENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[PreSearchQueryWidgetKind.TRENDING.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[PreSearchQueryWidgetKind.FREQUENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        b = iArr2;
    }
}
