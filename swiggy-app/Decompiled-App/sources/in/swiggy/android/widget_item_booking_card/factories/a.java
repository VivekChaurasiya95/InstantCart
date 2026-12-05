package in.swiggy.android.widget_item_booking_card.factories;

import dagger.b;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mxn.feature.container.f;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Deal;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.viewmodelfactoryutils.g;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget_item_textbanner.d;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79291a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f79292c;

    public a(b bVar, String str, int i2) {
        this.f79291a = i2;
        switch (i2) {
            case 1:
                bVar.getClass();
                str.getClass();
                this.b = bVar;
                this.f79292c = str;
                break;
            case 2:
                bVar.getClass();
                str.getClass();
                this.b = bVar;
                this.f79292c = str;
                break;
            default:
                bVar.getClass();
                str.getClass();
                this.b = bVar;
                this.f79292c = str;
                break;
        }
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.g
    public final in.swiggy.android.mvvm.base.a a(int i2, BusinessLine businessLine, ListingCardEntity listingCardEntity, HashMap map, HashMap map2, Function0 function0) {
        int i3 = this.f79291a;
        b bVar = this.b;
        switch (i3) {
            case 0:
                BookingDataEntity bookingDataEntity = (BookingDataEntity) listingCardEntity;
                bookingDataEntity.getClass();
                businessLine.getClass();
                Deal deal = (Deal) CollectionsKt.firstOrNull(bookingDataEntity.getData().getBookedDeals());
                if (deal == null) {
                    return null;
                }
                in.swiggy.android.widget_item_booking_card.a aVar = new in.swiggy.android.widget_item_booking_card.a(i2, businessLine, deal, bookingDataEntity.getHeaderEntity(), this.f79292c);
                bVar.injectMembers(aVar);
                return aVar;
            case 1:
                in.swiggy.android.tejas.feature.container.model.a aVar2 = (in.swiggy.android.tejas.feature.container.model.a) listingCardEntity;
                aVar2.getClass();
                businessLine.getClass();
                boolean z = (map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.container.model.a.class)) : null) == WidgetVariant.VARIANT_CONTAINER_SRP;
                f fVar = new f(aVar2, this.f79292c, businessLine);
                bVar.injectMembers(fVar);
                fVar.f58454k = z;
                return fVar;
            default:
                TextBannerEntity textBannerEntity = (TextBannerEntity) listingCardEntity;
                textBannerEntity.getClass();
                businessLine.getClass();
                d dVar = new d(textBannerEntity, i2, this.f79292c, businessLine, false);
                bVar.injectMembers(dVar);
                return dVar;
        }
    }
}
