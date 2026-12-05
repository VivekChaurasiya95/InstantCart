package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.ImageInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends z {
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f41044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f41045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f41046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f41047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f41048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f41049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function0 f41050i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TimelineState timelineState, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, Function1 function1) {
        super("image_with_map_popover");
        timelineState.getClass();
        function1.getClass();
        this.b = cVar;
        this.f41044c = kVar;
        this.f41045d = function1;
        this.f41046e = new ObservableField();
        this.f41047f = new ObservableInt();
        this.f41048g = in.swiggy.android.dash.g.timeline_top_bg_corner;
        this.f41049h = new ObservableInt();
        this.f41050i = new in.swiggy.android.dash.timeline.list.viewModel.f(10);
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return this.f41046e.b != null;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        ImageInfo imageInfo;
        List images;
        Image image;
        timelineState.getClass();
        this.f41049h.f(com.facebook.appevents.iap.t.C(this.b));
        HashMap mapE = p0.e(new Pair("id", timelineState.getId()));
        int i2 = in.swiggy.android.dash.e.purple_image_pop_over_bg;
        in.swiggy.android.mvvm.services.k kVar = this.f41044c;
        int iA = kVar.a(i2);
        ObservableInt observableInt = this.f41047f;
        observableInt.f(iA);
        MetaInfo meta = timelineState.getMeta();
        if (meta != null && (imageInfo = meta.getImageInfo()) != null && (images = imageInfo.getImages()) != null && (image = (Image) CollectionsKt.firstOrNull(images)) != null) {
            String id = image.getId();
            if (id != null) {
                Boolean boolValueOf = Boolean.valueOf(StringsKt.K(id, "https://", false));
                Boolean bool = Boolean.TRUE;
                if (!boolValueOf.equals(bool) && !Boolean.valueOf(StringsKt.K(id, "http://", false)).equals(bool)) {
                    id = in.swiggy.android.commons.utils.contextservice.c.f(this.b, -1, -1, id, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                }
                this.f41046e.f(id);
            }
            observableInt.f(in.swiggy.android.instamart_widgets.di.b.V(image.getBgColor(), kVar.a(in.swiggy.android.dash.e.purple_image_pop_over_bg)));
        }
        this.f41050i = new in.swiggy.android.composer.feature.referral.ui.n(27, this, timelineState);
    }
}
