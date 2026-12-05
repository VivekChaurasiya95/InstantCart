package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableField;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.CarouselInfo;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends z {
    public final /* synthetic */ in.swiggy.android.commonapp.navigator.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f41034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f41035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dash.analytics.a f41036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dash.timeline.k f41037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f41038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f41039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f41040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f41041k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f41042l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f41043m;
    public Function0 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(TimelineState timelineState, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, Function1 function1, in.swiggy.android.dash.analytics.a aVar2, in.swiggy.android.dash.timeline.k kVar) {
        super("image_title_subtitle_overlay");
        timelineState.getClass();
        function1.getClass();
        aVar2.getClass();
        this.b = new in.swiggy.android.commonapp.navigator.d(4);
        this.f41033c = cVar;
        this.f41034d = aVar;
        this.f41035e = function1;
        this.f41036f = aVar2;
        this.f41037g = kVar;
        this.f41038h = new ObservableField();
        this.f41039i = new ObservableField();
        this.f41040j = new ObservableField();
        this.f41041k = new ObservableField();
        this.f41042l = new ObservableField(8);
        this.f41043m = new ObservableField();
        this.n = new in.swiggy.android.dash.timeline.list.viewModel.f(9);
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void b() {
        in.swiggy.android.dash.analytics.a aVar = this.f41036f;
        OrderInfo orderInfo = aVar.b;
        String str = aVar.f40760a;
        String str2 = aVar.f40761c;
        c(this.f41034d, orderInfo, "impression-image-card", str, str2);
        Integer num = (Integer) this.f41042l.b;
        if (num != null && num.intValue() == 0) {
            c(this.f41034d, aVar.b, "impression-image-card-button", aVar.f40760a, str2);
        }
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return (this.f41039i.b == null && this.f41038h.b == null && this.f41041k.b == null) ? false : true;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        String id;
        CarouselInfo carouselInfo;
        CarouselInfo carouselInfo2;
        String bgColor;
        CarouselInfo carouselInfo3;
        CarouselInfo carouselInfo4;
        CarouselInfo carouselInfo5;
        Image image;
        timelineState.getClass();
        HashMap mapE = p0.e(new Pair("id", timelineState.getId()));
        MetaInfo meta = timelineState.getMeta();
        String buttonText = null;
        if (meta == null || (carouselInfo5 = meta.getCarouselInfo()) == null || (image = carouselInfo5.getImage()) == null || (id = image.getId()) == null) {
            id = null;
        } else {
            Boolean boolValueOf = Boolean.valueOf(StringsKt.K(id, "https://", false));
            Boolean bool = Boolean.TRUE;
            if (!boolValueOf.equals(bool) && !Boolean.valueOf(StringsKt.K(id, "http://", false)).equals(bool)) {
                id = in.swiggy.android.commons.utils.contextservice.c.f(this.f41033c, -1, -1, id, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            }
        }
        this.f41038h.f(id);
        MetaInfo meta2 = timelineState.getMeta();
        this.f41039i.f((meta2 == null || (carouselInfo4 = meta2.getCarouselInfo()) == null) ? null : carouselInfo4.getDescription());
        MetaInfo meta3 = timelineState.getMeta();
        this.f41040j.f((meta3 == null || (carouselInfo3 = meta3.getCarouselInfo()) == null) ? null : carouselInfo3.getSubtitle());
        MetaInfo meta4 = timelineState.getMeta();
        this.f41041k.f((meta4 == null || (carouselInfo2 = meta4.getCarouselInfo()) == null || (bgColor = carouselInfo2.getBgColor()) == null) ? null : Integer.valueOf(com.facebook.appevents.internal.e.Q(bgColor, 0)));
        MetaInfo meta5 = timelineState.getMeta();
        if (meta5 != null && (carouselInfo = meta5.getCarouselInfo()) != null) {
            buttonText = carouselInfo.getButtonText();
        }
        ObservableField observableField = this.f41043m;
        observableField.f(buttonText);
        CharSequence charSequence = (CharSequence) observableField.b;
        if (charSequence != null && !StringsKt.T(charSequence)) {
            this.f41042l.f(0);
        }
        this.n = new in.swiggy.android.composer.feature.referral.ui.n(26, this, timelineState);
    }
}
