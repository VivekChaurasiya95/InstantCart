package in.swiggy.android.menucommons.utils;

import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.menuitem.rating.c;
import in.swiggy.dls.componentkit.menuitem.rating.d;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Swiggy' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B-\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/menucommons/utils/AppTypeRatingConfig;", "", "", "ratingIcon", "", "useLocalRatingFont", "useLocalRatingCountFont", "Lin/swiggy/dls/componentkit/menuitem/rating/d;", "menuItemRatingConfig", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;ZZLin/swiggy/dls/componentkit/menuitem/rating/d;)V", "Ljava/lang/Integer;", "getRatingIcon", "()Ljava/lang/Integer;", "Z", "getUseLocalRatingFont", "()Z", "getUseLocalRatingCountFont", "Lin/swiggy/dls/componentkit/menuitem/rating/d;", "getMenuItemRatingConfig", "()Lin/swiggy/dls/componentkit/menuitem/rating/d;", "Companion", "in/swiggy/android/menucommons/utils/a", "Swiggy", "Toing", "menucommons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AppTypeRatingConfig {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ AppTypeRatingConfig[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final AppTypeRatingConfig Swiggy;
    public static final AppTypeRatingConfig Toing;
    private final d menuItemRatingConfig;
    private final Integer ratingIcon;
    private final boolean useLocalRatingCountFont;
    private final boolean useLocalRatingFont;

    private static final /* synthetic */ AppTypeRatingConfig[] $values() {
        return new AppTypeRatingConfig[]{Swiggy, Toing};
    }

    static {
        Integer numValueOf = Integer.valueOf(f.dls_ck_star);
        Integer numValueOf2 = Integer.valueOf(e.dls_ck_dimen_16dp);
        Integer numValueOf3 = Integer.valueOf(e.dls_ck_dimen_9dp);
        Integer numValueOf4 = Integer.valueOf(e.dls_ck_dimen_6dp);
        int i2 = e.dls_ck_dimen_2dp;
        Swiggy = new AppTypeRatingConfig("Swiggy", 0, numValueOf, false, false, new d(numValueOf2, numValueOf3, numValueOf4, new c(e.dls_ck_dimen_4dp, 0, i2, i2, 2), new c(e.dls_ck_dimen_0dp, 0, 0, 0, 14)));
        Toing = new AppTypeRatingConfig("Toing", 1, Integer.valueOf(f.dls_ck_star), false, false, null);
        AppTypeRatingConfig[] appTypeRatingConfigArr$values = $values();
        $VALUES = appTypeRatingConfigArr$values;
        $ENTRIES = kotlin.enums.b.a(appTypeRatingConfigArr$values);
        Companion = new a();
    }

    private AppTypeRatingConfig(String str, int i2, Integer num, boolean z, boolean z2, d dVar) {
        super(str, i2);
        this.ratingIcon = num;
        this.useLocalRatingFont = z;
        this.useLocalRatingCountFont = z2;
        this.menuItemRatingConfig = dVar;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static AppTypeRatingConfig valueOf(String str) {
        return (AppTypeRatingConfig) Enum.valueOf(AppTypeRatingConfig.class, str);
    }

    public static AppTypeRatingConfig[] values() {
        return (AppTypeRatingConfig[]) $VALUES.clone();
    }

    public final d getMenuItemRatingConfig() {
        return this.menuItemRatingConfig;
    }

    public final Integer getRatingIcon() {
        return this.ratingIcon;
    }

    public final boolean getUseLocalRatingCountFont() {
        return this.useLocalRatingCountFont;
    }

    public final boolean getUseLocalRatingFont() {
        return this.useLocalRatingFont;
    }
}
