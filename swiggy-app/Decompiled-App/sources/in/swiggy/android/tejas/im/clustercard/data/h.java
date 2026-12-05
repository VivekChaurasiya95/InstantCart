package in.swiggy.android.tejas.im.clustercard.data;

import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends ListingCardEntity {

    @NotNull
    private final g content;
    private final BottomBarItemThemeConfig themeConfig;

    public h(g gVar, BottomBarItemThemeConfig bottomBarItemThemeConfig) {
        super(null, null, false, null, 15, null);
        this.content = gVar;
        this.themeConfig = bottomBarItemThemeConfig;
    }

    public final g a() {
        return this.content;
    }

    public final BottomBarItemThemeConfig b() {
        return this.themeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.content, hVar.content) && Intrinsics.e(this.themeConfig, hVar.themeConfig);
    }

    @Override // in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity
    public final Object getData() {
        return this.content;
    }

    public final int hashCode() {
        int iHashCode = this.content.hashCode() * 31;
        BottomBarItemThemeConfig bottomBarItemThemeConfig = this.themeConfig;
        return iHashCode + (bottomBarItemThemeConfig == null ? 0 : bottomBarItemThemeConfig.hashCode());
    }

    public final String toString() {
        return "ClusterCardItem(content=" + this.content + ", themeConfig=" + this.themeConfig + ")";
    }
}
