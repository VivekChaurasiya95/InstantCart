package in.swiggy.android.crosspollination.feature.bottommediasheet;

import android.content.SharedPreferences;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.composer.feature.referral.ui.n;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.CrossButton;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f39135a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f39136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f39137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function2 f39138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.crosspollination.usecase.c f39139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0 f39140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a f39141h;

    public e(b bVar, SharedPreferences sharedPreferences, dagger.a aVar, dagger.a aVar2, Function2 function2, in.swiggy.android.tejas.feature.crosspollination.usecase.c cVar, d0 d0Var, in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar3) {
        sharedPreferences.getClass();
        cVar.getClass();
        d0Var.getClass();
        this.f39135a = bVar;
        this.b = sharedPreferences;
        this.f39136c = aVar;
        this.f39137d = aVar2;
        this.f39138e = function2;
        this.f39139f = cVar;
        this.f39140g = d0Var;
        this.f39141h = aVar3;
    }

    public final in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a a(in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar) {
        aVar.getClass();
        String entityId = aVar.g().getEntityId();
        CrossButton crossButtonE = aVar.e();
        float fC = aVar.c();
        MediaCreativeType creativeType = aVar.d().getCreativeType();
        n nVar = new n(7, this, aVar);
        d dVar = new d(this, aVar, aVar);
        String assetId = aVar.d().getAssetId();
        Object obj = this.f39136c.get();
        obj.getClass();
        in.swiggy.android.commonsui.utils.dls.a aVarB = j.b((j) obj, false, null, null, false, false, 511);
        Object obj2 = this.f39137d.get();
        obj2.getClass();
        return new in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a(entityId, crossButtonE, fC, creativeType, nVar, dVar, new in.swiggy.android.dls.imageloading.e(assetId, aVarB, i.c((i) obj2, 0, false, null, false, 31)), new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(aVar, this));
    }
}
