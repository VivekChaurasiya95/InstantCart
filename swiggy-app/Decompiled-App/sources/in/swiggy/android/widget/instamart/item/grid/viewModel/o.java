package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeMediaCardItem;
import in.swiggy.android.tejas.commons.listing.grid.model.CompositeMediaState;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends q {
    public final int n;
    public final int o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(final CompositeMediaCardItem compositeMediaCardItem, String str, in.swiggy.android.widget.instamart.grid.viewModel.section.b bVar, in.swiggy.android.analytics.interfaces.a aVar, String str2, Map map, in.swiggy.android.widget.instamart.item.kit.b bVar2, Function0 function0, int i2, int i3, CornerRadius cornerRadius, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        super(compositeMediaCardItem, str, bVar, aVar, str2, cornerRadius, map, bVar2, function0, aVar2);
        str.getClass();
        aVar.getClass();
        str2.getClass();
        this.n = i2;
        this.o = i3;
        final int i4 = 0;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                CompositeMediaCardItem compositeMediaCardItem2 = compositeMediaCardItem;
                o oVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = oVar.f74277j.b;
                        int i6 = oVar.o;
                        int i7 = oVar.n;
                        CompositeMediaState defaultState = compositeMediaCardItem2.getDefaultState();
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar, i6, i7, defaultState != null ? defaultState.getAssetId() : null, BusinessLine.Instamart, 48);
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = oVar.f74277j.b;
                        int i8 = oVar.o;
                        int i9 = oVar.n;
                        CompositeMediaState toggledState = compositeMediaCardItem2.getToggledState();
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, i8, i9, toggledState != null ? toggledState.getAssetId() : null, BusinessLine.Instamart, 48);
                }
            }
        });
        final int i5 = 1;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                CompositeMediaCardItem compositeMediaCardItem2 = compositeMediaCardItem;
                o oVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commons.utils.contextservice.c cVar = oVar.f74277j.b;
                        int i7 = oVar.o;
                        int i8 = oVar.n;
                        CompositeMediaState defaultState = compositeMediaCardItem2.getDefaultState();
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar, i7, i8, defaultState != null ? defaultState.getAssetId() : null, BusinessLine.Instamart, 48);
                    default:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = oVar.f74277j.b;
                        int i9 = oVar.o;
                        int i10 = oVar.n;
                        CompositeMediaState toggledState = compositeMediaCardItem2.getToggledState();
                        return in.swiggy.android.commons.utils.contextservice.c.l(cVar2, i9, i10, toggledState != null ? toggledState.getAssetId() : null, BusinessLine.Instamart, 48);
                }
            }
        });
        this.r = LazyKt.lazy(new m(this, 1));
    }
}
