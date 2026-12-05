package in.swiggy.dls.giftstore_component_kit.product_item.model;

import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.u;
import in.swiggy.android.dls.addbutton.v;
import in.swiggy.android.dls.addbutton.w;
import in.swiggy.android.dls.i;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'LARGE' uses external variables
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lin/swiggy/dls/giftstore_component_kit/product_item/model/ViewTypeConfig;", "", "Lin/swiggy/android/dls/addbutton/w;", "addButtonSize", "", "vegIcon", "nonVegIcon", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2Variant;", "buttonVariant", "<init>", "(Ljava/lang/String;ILin/swiggy/android/dls/addbutton/w;IILin/swiggy/android/dls/addbutton/AddItemButtonV2Variant;)V", "", "isSmallView", "()Z", "Lin/swiggy/android/dls/addbutton/w;", "getAddButtonSize", "()Lin/swiggy/android/dls/addbutton/w;", "I", "getVegIcon", "()I", "getNonVegIcon", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2Variant;", "getButtonVariant", "()Lin/swiggy/android/dls/addbutton/AddItemButtonV2Variant;", "LARGE", "Small", "giftstore_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ViewTypeConfig {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ ViewTypeConfig[] $VALUES;
    public static final ViewTypeConfig LARGE;
    public static final ViewTypeConfig Small;

    @NotNull
    private final w addButtonSize;

    @NotNull
    private final AddItemButtonV2Variant buttonVariant;
    private final int nonVegIcon;
    private final int vegIcon;

    private static final /* synthetic */ ViewTypeConfig[] $values() {
        return new ViewTypeConfig[]{LARGE, Small};
    }

    static {
        u uVar = u.f43985c;
        LARGE = new ViewTypeConfig("LARGE", 0, uVar, i.dls_ic_veg_12dp, i.dls_ic_non_veg_12dp, AddItemButtonV2Variant.DEFAULT);
        Small = new ViewTypeConfig("Small", 1, new v(uVar), i.dls_ic_veg_12dp, i.dls_ic_non_veg_12dp, AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT);
        ViewTypeConfig[] viewTypeConfigArr$values = $values();
        $VALUES = viewTypeConfigArr$values;
        $ENTRIES = kotlin.enums.b.a(viewTypeConfigArr$values);
    }

    private ViewTypeConfig(String str, int i2, w wVar, int i3, int i4, AddItemButtonV2Variant addItemButtonV2Variant) {
        super(str, i2);
        this.addButtonSize = wVar;
        this.vegIcon = i3;
        this.nonVegIcon = i4;
        this.buttonVariant = addItemButtonV2Variant;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static ViewTypeConfig valueOf(String str) {
        return (ViewTypeConfig) Enum.valueOf(ViewTypeConfig.class, str);
    }

    public static ViewTypeConfig[] values() {
        return (ViewTypeConfig[]) $VALUES.clone();
    }

    @NotNull
    public final w getAddButtonSize() {
        return this.addButtonSize;
    }

    @NotNull
    public final AddItemButtonV2Variant getButtonVariant() {
        return this.buttonVariant;
    }

    public final int getNonVegIcon() {
        return this.nonVegIcon;
    }

    public final int getVegIcon() {
        return this.vegIcon;
    }

    public final boolean isSmallView() {
        return this == Small;
    }
}
