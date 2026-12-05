package in.swiggy.android.widget_item_floating_progress_button.factories;

import dagger.b;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.viewmodelfactoryutils.g;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f79383a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f79384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f79385d;

    public a(b bVar, k kVar, c cVar, String str) {
        bVar.getClass();
        kVar.getClass();
        cVar.getClass();
        str.getClass();
        this.f79383a = bVar;
        this.b = kVar;
        this.f79384c = cVar;
        this.f79385d = str;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.g
    public final in.swiggy.android.mvvm.base.a a(int i2, BusinessLine businessLine, ListingCardEntity listingCardEntity, HashMap map, HashMap map2, Function0 function0) {
        in.swiggy.android.tejas.feature.floatingprogressbutton.model.c cVar = (in.swiggy.android.tejas.feature.floatingprogressbutton.model.c) listingCardEntity;
        cVar.getClass();
        businessLine.getClass();
        in.swiggy.android.widget_item_floating_progress_button.b bVar = new in.swiggy.android.widget_item_floating_progress_button.b(cVar, this.f79385d, this.b, this.f79384c, businessLine);
        this.f79383a.injectMembers(bVar);
        return bVar;
    }
}
