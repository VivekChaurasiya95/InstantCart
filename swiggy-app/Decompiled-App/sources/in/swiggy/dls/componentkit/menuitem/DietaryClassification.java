package in.swiggy.dls.componentkit.menuitem;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NONE' uses external variables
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
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/DietaryClassification;", "", "mediumIcon", "", "smallIcon", "<init>", "(Ljava/lang/String;III)V", "getMediumIcon", "()I", "getSmallIcon$dls_component_kit", MenuItem.VEG, "VEG_WHITE_BG", "NON_VEG", "NON_VEG_WHITE_BG", "VEGAN", MenuItem.EGG, "NONE", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DietaryClassification {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ DietaryClassification[] $VALUES;
    public static final DietaryClassification NONE;
    private final int mediumIcon;
    private final int smallIcon;
    public static final DietaryClassification VEG = new DietaryClassification(MenuItem.VEG, 0, in.swiggy.android.dls.i.dls_ic_veg_16dp, in.swiggy.android.dls.i.dls_ic_veg_12dp);
    public static final DietaryClassification VEG_WHITE_BG = new DietaryClassification("VEG_WHITE_BG", 1, in.swiggy.dls.componentkit.f.dls_ck_veg_white_16, in.swiggy.dls.componentkit.f.dls_ck_veg_white_12);
    public static final DietaryClassification NON_VEG = new DietaryClassification("NON_VEG", 2, in.swiggy.android.dls.i.dls_ic_non_veg_16dp, in.swiggy.android.dls.i.dls_ic_non_veg_12dp);
    public static final DietaryClassification NON_VEG_WHITE_BG = new DietaryClassification("NON_VEG_WHITE_BG", 3, in.swiggy.dls.componentkit.f.dls_ck_non_veg_white_16, in.swiggy.dls.componentkit.f.dls_ck_non_veg_white_12);
    public static final DietaryClassification VEGAN = new DietaryClassification("VEGAN", 4, in.swiggy.android.dls.i.dls_ic_vegan_16dp, in.swiggy.android.dls.i.dls_ic_vegan_12dp);
    public static final DietaryClassification EGG = new DietaryClassification(MenuItem.EGG, 5, in.swiggy.android.dls.i.dls_ic_egg_16dp, in.swiggy.android.dls.i.dls_ic_egg_12dp);

    private static final /* synthetic */ DietaryClassification[] $values() {
        return new DietaryClassification[]{VEG, VEG_WHITE_BG, NON_VEG, NON_VEG_WHITE_BG, VEGAN, EGG, NONE};
    }

    static {
        int i2 = in.swiggy.dls.componentkit.f.dls_ck_ic_dietary_none;
        NONE = new DietaryClassification("NONE", 6, i2, i2);
        DietaryClassification[] dietaryClassificationArr$values = $values();
        $VALUES = dietaryClassificationArr$values;
        $ENTRIES = kotlin.enums.b.a(dietaryClassificationArr$values);
    }

    private DietaryClassification(String str, int i2, int i3, int i4) {
        super(str, i2);
        this.mediumIcon = i3;
        this.smallIcon = i4;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static DietaryClassification valueOf(String str) {
        return (DietaryClassification) Enum.valueOf(DietaryClassification.class, str);
    }

    public static DietaryClassification[] values() {
        return (DietaryClassification[]) $VALUES.clone();
    }

    public final int getMediumIcon() {
        return this.mediumIcon;
    }

    /* JADX INFO: renamed from: getSmallIcon$dls_component_kit, reason: from getter */
    public final int getSmallIcon() {
        return this.smallIcon;
    }
}
