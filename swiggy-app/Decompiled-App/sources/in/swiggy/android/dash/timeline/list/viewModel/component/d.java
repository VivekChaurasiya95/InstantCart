package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableField;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.CarouselInfo;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends z {
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f41017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f41018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f41019e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(TimelineState timelineState, in.swiggy.android.commons.utils.contextservice.c cVar) {
        super("carousel_info");
        timelineState.getClass();
        this.b = cVar;
        this.f41017c = new ObservableField();
        this.f41018d = new ObservableField();
        this.f41019e = new ObservableField();
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return (this.f41017c.b == null && this.f41018d.b == null) ? false : true;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        String id;
        CarouselInfo carouselInfo;
        String bgColor;
        CarouselInfo carouselInfo2;
        CarouselInfo carouselInfo3;
        Image image;
        timelineState.getClass();
        HashMap mapE = p0.e(new Pair("id", timelineState.getId()));
        MetaInfo meta = timelineState.getMeta();
        Integer numValueOf = null;
        if (meta == null || (carouselInfo3 = meta.getCarouselInfo()) == null || (image = carouselInfo3.getImage()) == null || (id = image.getId()) == null) {
            id = null;
        } else {
            Boolean boolValueOf = Boolean.valueOf(StringsKt.K(id, "https://", false));
            Boolean bool = Boolean.TRUE;
            if (!boolValueOf.equals(bool) && !Boolean.valueOf(StringsKt.K(id, "http://", false)).equals(bool)) {
                id = in.swiggy.android.commons.utils.contextservice.c.f(this.b, -1, -1, id, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            }
        }
        this.f41017c.f(id);
        MetaInfo meta2 = timelineState.getMeta();
        this.f41018d.f((meta2 == null || (carouselInfo2 = meta2.getCarouselInfo()) == null) ? null : carouselInfo2.getDescription());
        MetaInfo meta3 = timelineState.getMeta();
        if (meta3 != null && (carouselInfo = meta3.getCarouselInfo()) != null && (bgColor = carouselInfo.getBgColor()) != null) {
            numValueOf = Integer.valueOf(com.facebook.appevents.internal.e.Q(bgColor, 0));
        }
        this.f41019e.f(numValueOf);
    }
}
