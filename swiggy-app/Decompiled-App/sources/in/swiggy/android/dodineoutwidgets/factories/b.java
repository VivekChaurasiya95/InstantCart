package in.swiggy.android.dodineoutwidgets.factories;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.viewmodelfactoryutils.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46554a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f46555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f46556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f46557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.viewModels.services.c f46559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f46560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.web.intentChooser.a f46561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f46562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f46563k;

    public b(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.mxn.feature.dineout.viewModels.services.c cVar2, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.web.intentChooser.a aVar3, String str, d0 d0Var) {
        cVar.getClass();
        kVar.getClass();
        jVar.getClass();
        iVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        cVar2.getClass();
        kVar2.getClass();
        str.getClass();
        d0Var.getClass();
        this.f46554a = cVar;
        this.b = kVar;
        this.f46555c = jVar;
        this.f46556d = iVar;
        this.f46557e = aVar;
        this.f46558f = aVar2;
        this.f46559g = cVar2;
        this.f46560h = kVar2;
        this.f46561i = aVar3;
        this.f46562j = str;
        this.f46563k = d0Var;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.g
    public final /* bridge */ /* synthetic */ in.swiggy.android.mvvm.base.a a(int i2, BusinessLine businessLine, ListingCardEntity listingCardEntity, HashMap map, HashMap map2, Function0 function0) {
        return b((DineoutRestaurantBigTileEntity) listingCardEntity, i2, businessLine);
    }

    public final in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b b(DineoutRestaurantBigTileEntity dineoutRestaurantBigTileEntity, int i2, BusinessLine businessLine) {
        dineoutRestaurantBigTileEntity.getClass();
        businessLine.getClass();
        return new in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b(dineoutRestaurantBigTileEntity, this.f46554a, this.b, this.f46555c, this.f46556d, this.f46557e, this.f46558f, this.f46559g, this.f46560h, this.f46561i, this.f46562j, i2, this.f46563k);
    }
}
