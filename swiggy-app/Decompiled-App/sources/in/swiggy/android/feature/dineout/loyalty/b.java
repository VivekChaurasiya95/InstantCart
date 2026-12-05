package in.swiggy.android.feature.dineout.loyalty;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.navigation.j4;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48529a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f48529a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String link;
        List info;
        RemoteLottieEntity remoteLottieEntity;
        RemoteLottieItem data;
        CTA ctaAction;
        int i2 = this.f48529a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                return dVar.f48531a.s();
            case 1:
                in.swiggy.android.tejas.feature.home.model.pageconfig.a aVar = dVar.f48541l;
                if (aVar != null) {
                    in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVarC = aVar.c();
                    if (aVarC == null || (info = aVarC.getInfo()) == null || (remoteLottieEntity = (RemoteLottieEntity) CollectionsKt.W(0, info)) == null || (data = remoteLottieEntity.getData()) == null || (ctaAction = data.getCtaAction()) == null || (link = ctaAction.getLink()) == null || link.length() <= 0) {
                        link = null;
                    }
                    p.d(dVar.f48532c, link, null, 6);
                    in.swiggy.android.tejas.feature.home.model.pageconfig.a aVar2 = dVar.f48541l;
                    dVar.d(aVar2 != null ? aVar2.c() : null, true);
                }
                return Unit.f87273a;
            case 2:
                dVar.r = true;
                return Unit.f87273a;
            default:
                dVar.f48539j.postValue(new l(j4.f57308a));
                return Unit.f87273a;
        }
    }
}
