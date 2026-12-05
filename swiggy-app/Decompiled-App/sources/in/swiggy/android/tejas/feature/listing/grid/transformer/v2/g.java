package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.Header;
import in.swiggy.android.tejas.commons.listing.grid.model.CollapseConfig;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {
    public static CollapseConfig a(Header.CollapseConfig collapseConfig) {
        collapseConfig.getClass();
        if (collapseConfig.equals(new Header.CollapseConfig(false, false, null, null, null, 31, null))) {
            return null;
        }
        return new CollapseConfig(collapseConfig.getEnabled(), collapseConfig.getIs_collapsed(), collapseConfig.getCollapse_icon());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((Header.CollapseConfig) obj);
    }
}
