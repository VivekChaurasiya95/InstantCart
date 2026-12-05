package in.swiggy.android.widget.instamart.item.grid.viewModel;

import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeMediaCardItem;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeMediaState;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends q {
    public final int n;
    public final int o;
    public final in.swiggy.android.widget.instamart.item.dependencies.a p;
    public boolean q;
    public boolean r;
    public final String s;
    public final String t;
    public final ObservableField u;
    public final Lazy v;
    public final s w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(CompositeMediaCardItem compositeMediaCardItem, String str, in.swiggy.android.widget.instamart.grid.viewModel.section.b bVar, in.swiggy.android.analytics.interfaces.a aVar, String str2, Map map, in.swiggy.android.widget.instamart.item.kit.b bVar2, Function0 function0, int i2, int i3, CornerRadius cornerRadius, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        String assetId;
        String assetId2;
        super(compositeMediaCardItem, str, bVar, aVar, str2, cornerRadius, map, bVar2, function0, aVar2);
        str.getClass();
        aVar.getClass();
        str2.getClass();
        this.n = i2;
        this.o = i3;
        this.p = aVar2;
        CompositeMediaState defaultState = compositeMediaCardItem.getDefaultState();
        String str3 = "";
        this.s = (defaultState == null || (assetId2 = defaultState.getAssetId()) == null) ? "" : assetId2;
        CompositeMediaState toggledState = compositeMediaCardItem.getToggledState();
        if (toggledState != null && (assetId = toggledState.getAssetId()) != null) {
            str3 = assetId;
        }
        this.t = str3;
        this.u = new ObservableField();
        this.v = LazyKt.lazy(new r(this, 0));
        this.w = new s(this, 0);
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        this.u.f(Boolean.valueOf(this.p.o.a()));
    }
}
