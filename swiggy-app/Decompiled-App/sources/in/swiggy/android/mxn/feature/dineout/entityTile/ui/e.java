package in.swiggy.android.mxn.feature.dineout.entityTile.ui;

import in.swiggy.dls.componentkit.rdpmasthead.datamodels.MastHeadEntityType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;

/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f58514a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[MastHeadEntityType.values().length];
        try {
            iArr[MastHeadEntityType.ENTITY_TYPE_EVENT_V2.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        f58514a = iArr;
        int[] iArr2 = new int[RatingAssetBracket.values().length];
        try {
            iArr2[RatingAssetBracket.GREY.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr2[RatingAssetBracket.ORANGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[RatingAssetBracket.GREEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[RatingAssetBracket.GREEN_2.ordinal()] = 4;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[RatingAssetBracket.EXPERIMENT_OFF.ordinal()] = 5;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[RatingAssetBracket.NEW.ordinal()] = 6;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}
