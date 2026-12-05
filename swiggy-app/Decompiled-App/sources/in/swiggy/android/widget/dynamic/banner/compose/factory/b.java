package in.swiggy.android.widget.dynamic.banner.compose.factory;

import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.tejas.commons.feature.home.model.eatapp.DynamicBannerEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.n;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f71092a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f71093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b2 f71094d;

    public b(in.swiggy.android.analytics.interfaces.a aVar, j jVar, i iVar, b2 b2Var) {
        aVar.getClass();
        jVar.getClass();
        iVar.getClass();
        b2Var.getClass();
        this.f71092a = aVar;
        this.b = jVar;
        this.f71093c = iVar;
        this.f71094d = b2Var;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final boolean a(Object obj) {
        obj.getClass();
        return obj instanceof DynamicBannerEntity;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final o b(Object obj, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, q qVar) {
        obj.getClass();
        DynamicBannerEntity dynamicBannerEntity = (DynamicBannerEntity) obj;
        m mVar = qVar.f69942a;
        GridEntity gridEntity = mVar.b;
        RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        StringBuilder sbR = androidx.activity.a.r(qVar.b, "dynamic_banner_", gridEntity.getWidgetId(), "_", "_");
        sbR.append(requestId);
        return new a(dynamicBannerEntity, aVar, aVar2, sbR.toString(), this.f71092a, this.b, this.f71093c, this.f71094d, mVar.f69926a.f69887l);
    }
}
