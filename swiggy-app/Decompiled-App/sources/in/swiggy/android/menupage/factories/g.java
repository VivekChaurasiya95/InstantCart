package in.swiggy.android.menupage.factories;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.menuv2.viewmodel.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.x;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements in.swiggy.android.viewmodelfactoryutils.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56270a;
    public final dagger.b b;

    public g(dagger.b bVar, int i2) {
        this.f56270a = i2;
        switch (i2) {
            case 1:
                bVar.getClass();
                this.b = bVar;
                break;
            default:
                bVar.getClass();
                this.b = bVar;
                break;
        }
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        switch (this.f56270a) {
            case 0:
                return x.U(new kotlin.reflect.c[]{q.a(in.swiggy.android.tejas.feature.menu.header.model.d.class), q.a(in.swiggy.android.tejas.feature.menu.nestedCategory.model.c.class)});
            default:
                return x0.b(q.a(in.swiggy.android.tejas.feature.listing.pageheader.model.a.class));
        }
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        in.swiggy.android.menu.category.h hVar;
        int i3 = this.f56270a;
        dagger.b bVar = this.b;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        switch (i3) {
            case 0:
                if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.d) {
                    hVar = new in.swiggy.android.menu.category.h(((in.swiggy.android.tejas.feature.menu.header.model.d) listingCardEntity).a(), null, false, false, null, null, null, 510);
                    bVar.injectMembers(hVar);
                } else {
                    if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.c)) {
                        return null;
                    }
                    hVar = new in.swiggy.android.menu.category.h(new in.swiggy.android.tejas.feature.menu.header.model.c(((in.swiggy.android.tejas.feature.menu.nestedCategory.model.c) listingCardEntity).a().f(), null, 0, false, null, null, 1022), null, false, false, null, null, null, 510);
                    bVar.injectMembers(hVar);
                }
                return hVar;
            default:
                if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.pageheader.model.a)) {
                    return null;
                }
                k kVar = new k((in.swiggy.android.tejas.feature.listing.pageheader.model.a) listingCardEntity);
                bVar.injectMembers(kVar);
                return kVar;
        }
    }
}
