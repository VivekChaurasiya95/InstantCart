package in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboEntity;", "Lin/swiggy/android/tejas/commons/feature/listing/ListingCardEntity;", "Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboItem;", "data", "section", "", "<init>", "(Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboItem;Ljava/lang/String;)V", "getData", "()Lin/swiggy/android/tejas/commons/feature/menu/virtualcombos/model/MenuComboItem;", "getSection", "()Ljava/lang/String;", "setSection", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MenuComboEntity extends ListingCardEntity<MenuComboItem> {

    @NotNull
    private final MenuComboItem data;

    @NotNull
    private String section;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComboEntity(@NotNull MenuComboItem menuComboItem, @NotNull String str) {
        super(null, null, false, null, 15, null);
        menuComboItem.getClass();
        str.getClass();
        this.data = menuComboItem;
        this.section = str;
    }

    public static /* synthetic */ MenuComboEntity copy$default(MenuComboEntity menuComboEntity, MenuComboItem menuComboItem, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            menuComboItem = menuComboEntity.data;
        }
        if ((i2 & 2) != 0) {
            str = menuComboEntity.section;
        }
        return menuComboEntity.copy(menuComboItem, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MenuComboItem getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSection() {
        return this.section;
    }

    @NotNull
    public final MenuComboEntity copy(@NotNull MenuComboItem data, @NotNull String section) {
        data.getClass();
        section.getClass();
        return new MenuComboEntity(data, section);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuComboEntity)) {
            return false;
        }
        MenuComboEntity menuComboEntity = (MenuComboEntity) other;
        return Intrinsics.e(this.data, menuComboEntity.data) && Intrinsics.e(this.section, menuComboEntity.section);
    }

    @NotNull
    public final String getSection() {
        return this.section;
    }

    public int hashCode() {
        return this.section.hashCode() + (this.data.hashCode() * 31);
    }

    public final void setSection(@NotNull String str) {
        str.getClass();
        this.section = str;
    }

    @NotNull
    public String toString() {
        return "MenuComboEntity(data=" + this.data + ", section=" + this.section + ")";
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    @NotNull
    public MenuComboItem getData() {
        return this.data;
    }

    public /* synthetic */ MenuComboEntity(MenuComboItem menuComboItem, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(menuComboItem, (i2 & 2) != 0 ? "" : str);
    }
}
