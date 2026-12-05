package in.swiggy.android.dash.timeline.list.viewModel;

import androidx.databinding.ObservableField;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.ImageInfo;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends b {
    public in.swiggy.android.dash.timeline.k D;
    public final ObservableField E;
    public final ObservableField F;
    public final in.swiggy.android.compose.cartcrouton.f G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(TimelineState timelineState, in.swiggy.android.dash.timeline.g gVar) {
        super(timelineState, gVar);
        timelineState.getClass();
        this.E = new ObservableField();
        this.F = new ObservableField();
        this.G = new in.swiggy.android.compose.cartcrouton.f(this, 23);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.b
    public final void d(in.swiggy.android.composer.feature.referral.ui.pop.a aVar) {
        MetaInfo meta;
        ItemInfo itemInfo;
        List itemList;
        MetaInfo meta2;
        ImageInfo imageInfo;
        List images;
        Image image;
        super.d(aVar);
        TimelineState timelineState = this.x;
        HashMap mapE = p0.e(new Pair("id", timelineState != null ? timelineState.getId() : null));
        TimelineState timelineState2 = this.x;
        int size = 0;
        String id = (timelineState2 == null || (meta2 = timelineState2.getMeta()) == null || (imageInfo = meta2.getImageInfo()) == null || (images = imageInfo.getImages()) == null || (image = (Image) com.facebook.appevents.j.K(0, images)) == null) ? null : image.getId();
        String strF = id == null ? "" : id;
        Boolean boolValueOf = id != null ? Boolean.valueOf(StringsKt.K(id, "https://", false)) : null;
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.e(boolValueOf, bool)) {
            if (!Intrinsics.e(id != null ? Boolean.valueOf(StringsKt.K(id, "http://", false)) : null, bool)) {
                strF = in.swiggy.android.commons.utils.contextservice.c.f(a(), -1, -1, strF, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            }
        }
        this.E.f(strF);
        in.swiggy.android.mvvm.services.k kVarC = c();
        int i2 = in.swiggy.android.dash.k.custom_order_item_count;
        TimelineState timelineState3 = this.x;
        if (timelineState3 != null && (meta = timelineState3.getMeta()) != null && (itemInfo = meta.getItemInfo()) != null && (itemList = itemInfo.getItemList()) != null) {
            size = itemList.size();
        }
        this.F.f(kVarC.j(i2, size));
    }
}
