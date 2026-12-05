package in.swiggy.android.tejas.im.configs;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends d {
    private final in.swiggy.android.instamart_base.store.data.h discountInfo;
    private final in.swiggy.android.instamart_base.store.f featureFlagsConfig;
    private final Boolean isContextualDiscoveryWidgetShown;
    private final int layoutId;
    private final String metaInfo;
    private final l printCta;
    private final String rawPageConfigJson;
    private final Boolean showAiSearchResults;
    private final Boolean showImLauncherDialog;

    @NotNull
    private final List<in.swiggy.android.instamart_base.store.l> storeConfig;
    private final in.swiggy.android.instamart_base.store.p tertiaryCartConstraints;
    private final p themeConfig;

    @NotNull
    private final List<r> userPassDetails;
    private final String widgetPaginationState;

    public i(int i2, ArrayList arrayList, in.swiggy.android.instamart_base.store.data.h hVar, Boolean bool, String str, Boolean bool2, Boolean bool3, in.swiggy.android.instamart_base.store.p pVar, in.swiggy.android.instamart_base.store.f fVar, l lVar, String str2, p pVar2, String str3, ArrayList arrayList2) {
        super(0);
        this.layoutId = i2;
        this.storeConfig = arrayList;
        this.discountInfo = hVar;
        this.showImLauncherDialog = bool;
        this.metaInfo = str;
        this.showAiSearchResults = bool2;
        this.isContextualDiscoveryWidgetShown = bool3;
        this.tertiaryCartConstraints = pVar;
        this.featureFlagsConfig = fVar;
        this.printCta = lVar;
        this.rawPageConfigJson = str2;
        this.themeConfig = pVar2;
        this.widgetPaginationState = str3;
        this.userPassDetails = arrayList2;
    }

    public final in.swiggy.android.instamart_base.store.data.h b() {
        return this.discountInfo;
    }

    public final in.swiggy.android.instamart_base.store.f c() {
        return this.featureFlagsConfig;
    }

    public final int d() {
        return this.layoutId;
    }

    public final String e() {
        return this.metaInfo;
    }

    public final l f() {
        return this.printCta;
    }

    public final String g() {
        return this.rawPageConfigJson;
    }

    public final Boolean h() {
        return this.showAiSearchResults;
    }

    public final Boolean i() {
        return this.showImLauncherDialog;
    }

    public final List j() {
        return this.storeConfig;
    }

    public final in.swiggy.android.instamart_base.store.p k() {
        return this.tertiaryCartConstraints;
    }

    public final p l() {
        return this.themeConfig;
    }

    public final List m() {
        return this.userPassDetails;
    }

    public final String n() {
        return this.widgetPaginationState;
    }

    public final Boolean o() {
        return this.isContextualDiscoveryWidgetShown;
    }
}
