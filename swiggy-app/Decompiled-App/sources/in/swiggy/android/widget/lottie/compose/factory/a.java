package in.swiggy.android.widget.lottie.compose.factory;

import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.n;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.q;
import io.reactivex.d;
import io.reactivex.internal.operators.flowable.e0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f74772a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f74774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f74775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f74776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.service.a f74777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f74778h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f74779i;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(b2 b2Var, String str, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.cappingsdk.b bVar, in.swiggy.android.tejas.feature.home.grid.service.a aVar2, IFeatureFlags iFeatureFlags) {
        b2Var.getClass();
        str.getClass();
        aVar.getClass();
        bVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("grid_item_rive_use_swiggy_file_v2");
        this(b2Var, str, aVar, false, null, bVar, aVar2, j.O(value == null ? "true" : value, true), null);
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final boolean a(Object obj) {
        obj.getClass();
        return obj instanceof RemoteLottieEntity;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final o b(Object obj, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, q qVar) {
        obj.getClass();
        RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) obj;
        m mVar = qVar.f69942a;
        String str = mVar.f69926a.f69878c;
        if (StringsKt.T(str)) {
            str = this.b;
        }
        String str2 = str;
        GridEntity gridEntity = mVar.b;
        h hVar = mVar.f69926a;
        CardGrid data = gridEntity.getData();
        int rows = data.getLayout().getRows();
        int columns = data.getLayout().getColumns();
        String id = data.getId();
        return new in.swiggy.android.widget.lottie.compose.m(remoteLottieEntity, aVar, aVar2, this.f74772a, str2, this.f74773c, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(remoteLottieEntity.getData().getEntityType(), remoteLottieEntity.getData().isFrequencyCappingEnabled(), remoteLottieEntity.getData().getId(), str2, id)), id, qVar.b, rows, columns, data.getLayout().getItemOrdering(), mVar.f69927c, this.f74776f, hVar.f69886k, hVar.f69887l, this.f74774d, data.getWidgetItem() instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a ? this.f74775e : null, hVar.f69888m, hVar.f69884i, this.f74779i, mVar.f69932h, this.f74777g, this.f74778h);
    }

    public a(b2 b2Var, String str, in.swiggy.android.analytics.interfaces.a aVar, boolean z, Float f2, in.swiggy.android.cappingsdk.b bVar, in.swiggy.android.tejas.feature.home.grid.service.a aVar2, boolean z2, e0 e0Var) {
        b2Var.getClass();
        str.getClass();
        aVar.getClass();
        bVar.getClass();
        this.f74772a = b2Var;
        this.b = str;
        this.f74773c = aVar;
        this.f74774d = z;
        this.f74775e = f2;
        this.f74776f = bVar;
        this.f74777g = aVar2;
        this.f74778h = z2;
        this.f74779i = e0Var;
    }
}
