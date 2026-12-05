package in.swiggy.android.tejas.commons.feature.dineout.pagesection.model;

import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/pagesection/model/NavSection;", "", "tabEntity", "Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;", "<init>", "(Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;)V", "getTabEntity", "()Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NavSection {

    @NotNull
    private final TabEntity tabEntity;

    public NavSection(@NotNull TabEntity tabEntity) {
        tabEntity.getClass();
        this.tabEntity = tabEntity;
    }

    public static /* synthetic */ NavSection copy$default(NavSection navSection, TabEntity tabEntity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            tabEntity = navSection.tabEntity;
        }
        return navSection.copy(tabEntity);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TabEntity getTabEntity() {
        return this.tabEntity;
    }

    @NotNull
    public final NavSection copy(@NotNull TabEntity tabEntity) {
        tabEntity.getClass();
        return new NavSection(tabEntity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NavSection) && Intrinsics.e(this.tabEntity, ((NavSection) other).tabEntity);
    }

    @NotNull
    public final TabEntity getTabEntity() {
        return this.tabEntity;
    }

    public int hashCode() {
        return this.tabEntity.hashCode();
    }

    @NotNull
    public String toString() {
        return "NavSection(tabEntity=" + this.tabEntity + ")";
    }
}
