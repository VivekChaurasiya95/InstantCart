package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.presentation.dinersone.v1.DealsInfo;
import com.swiggy.presentation.dinersone.v1.DineoutDeal;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BookingDataEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Deal;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/BookingDataTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DealsInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingDataEntity;", "Lcom/swiggy/presentation/dinersone/v1/DineoutDeal;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Deal;", "dealTransformer", "Lcom/swiggy/gandalf/widgets/v2/Header;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridHeaderData;", "headerTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DealsInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BookingDataEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BookingDataTransformer implements c {

    @NotNull
    private final c dealTransformer;

    @NotNull
    private final c headerTransformer;

    public BookingDataTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.dealTransformer = cVar;
        this.headerTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public BookingDataEntity transform(@NotNull DealsInfo t) {
        t.getClass();
        List<DineoutDeal> booked_deal_list = t.getBooked_deal_list();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = booked_deal_list.iterator();
        while (it.hasNext()) {
            Deal deal = (Deal) this.dealTransformer.transform((DineoutDeal) it.next());
            if (deal != null) {
                arrayList.add(deal);
            }
        }
        BookingData bookingData = new BookingData(arrayList);
        c cVar = this.headerTransformer;
        Header header_ = t.getHeader_();
        if (header_ == null) {
            header_ = new Header(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
        }
        return new BookingDataEntity(bookingData, (GridHeaderData) cVar.transform(header_));
    }
}
