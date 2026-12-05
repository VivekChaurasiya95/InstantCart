package in.swiggy.android.dash.timeline.list.viewModel;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.feature.timeline.model.CarouselInfo;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends b {
    public final ObservableInt D;
    public final ObservableField E;
    public final ObservableField F;

    public o(TimelineState timelineState, in.swiggy.android.dash.tracking.j jVar) {
        super(timelineState, jVar);
        this.D = new ObservableInt();
        this.E = new ObservableField();
        this.F = new ObservableField();
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.b
    public final void d(in.swiggy.android.composer.feature.referral.ui.pop.a aVar) {
        MetaInfo meta;
        CarouselInfo carouselInfo;
        Image image;
        MetaInfo meta2;
        CarouselInfo carouselInfo2;
        MetaInfo meta3;
        CarouselInfo carouselInfo3;
        super.d(aVar);
        TimelineState timelineState = this.x;
        HashMap mapE = p0.e(new Pair("id", timelineState != null ? timelineState.getId() : null));
        TimelineState timelineState2 = this.x;
        this.E.f((timelineState2 == null || (meta3 = timelineState2.getMeta()) == null || (carouselInfo3 = meta3.getCarouselInfo()) == null) ? null : carouselInfo3.getDescription());
        TimelineState timelineState3 = this.x;
        this.D.f(in.swiggy.android.instamart_widgets.di.b.V((timelineState3 == null || (meta2 = timelineState3.getMeta()) == null || (carouselInfo2 = meta2.getCarouselInfo()) == null) ? null : carouselInfo2.getBgColor(), c().a(in.swiggy.android.commonsui.ui.f.blackGrape60)));
        TimelineState timelineState4 = this.x;
        String id = (timelineState4 == null || (meta = timelineState4.getMeta()) == null || (carouselInfo = meta.getCarouselInfo()) == null || (image = carouselInfo.getImage()) == null) ? null : image.getId();
        String strA = id == null ? "" : id;
        Boolean boolValueOf = id != null ? Boolean.valueOf(StringsKt.K(id, "https://", false)) : null;
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.e(boolValueOf, bool)) {
            if (!Intrinsics.e(id != null ? Boolean.valueOf(StringsKt.K(id, "http://", false)) : null, bool)) {
                strA = in.swiggy.android.commons.utils.contextservice.c.a(a(), strA, mapE);
            }
        }
        this.F.f(strA);
    }
}
