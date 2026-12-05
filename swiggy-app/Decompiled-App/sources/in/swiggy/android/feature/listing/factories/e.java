package in.swiggy.android.feature.listing.factories;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.feature.listing.removefilter.model.RemoveFilterType;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f49506a;
    public static final /* synthetic */ int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f49507c;

    static {
        int[] iArr = new int[RemoveFilterType.values().length];
        try {
            iArr[RemoveFilterType.FILTER_TYPE_WIDGETIZATION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RemoveFilterType.FILTER_TYPE_DEFAULT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f49506a = iArr;
        int[] iArr2 = new int[WidgetType.values().length];
        try {
            iArr2[WidgetType.WIDGET_TYPE_QUICKS.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        b = iArr2;
        int[] iArr3 = new int[BusinessLine.values().length];
        try {
            iArr3[BusinessLine.Dineout.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr3[BusinessLine.Events.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        f49507c = iArr3;
    }
}
