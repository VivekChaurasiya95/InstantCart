package in.swiggy.android.tejas.feature.trackv4;

import com.swiggy.gandalf.widgets.v2.IMCrossSellDummyWidget;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        IMCrossSellDummyWidget iMCrossSellDummyWidget = (IMCrossSellDummyWidget) obj;
        iMCrossSellDummyWidget.getClass();
        return new b(new a(iMCrossSellDummyWidget.getLatitude(), iMCrossSellDummyWidget.getLongitude(), iMCrossSellDummyWidget.getDelivery_address_id()));
    }
}
