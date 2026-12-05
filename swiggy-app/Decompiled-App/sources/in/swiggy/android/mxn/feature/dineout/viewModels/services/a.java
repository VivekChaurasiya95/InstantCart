package in.swiggy.android.mxn.feature.dineout.viewModels.services;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f58717a;

    public /* synthetic */ a(c cVar) {
        this.f58717a = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.commons.feature.dineout.favourite.a aVar = (in.swiggy.android.tejas.commons.feature.dineout.favourite.a) obj;
        aVar.getClass();
        c cVar = this.f58717a;
        n.w(cVar.f58720c, null, null, new DineoutFavouriteService$favApi$1$1(cVar, aVar, null), 3);
        return Unit.f87273a;
    }
}
