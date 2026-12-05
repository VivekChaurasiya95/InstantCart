package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.CarouselDescriptionInfo;
import in.swiggy.android.tejas.feature.timeline.model.CarouselInfo;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends z {
    public final /* synthetic */ in.swiggy.android.commonapp.navigator.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f41023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f41024e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dash.analytics.a f41025f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dash.timeline.k f41026g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f41027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f41028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f41029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f41030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f41031l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f41032m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableInt p;
    public Function0 q;
    public Function0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TimelineState timelineState, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar, Function1 function1, in.swiggy.android.dash.analytics.a aVar2, in.swiggy.android.dash.timeline.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar) {
        super("image_text_with_map_popover");
        timelineState.getClass();
        function1.getClass();
        aVar2.getClass();
        this.b = new in.swiggy.android.commonapp.navigator.d(4);
        this.f41022c = cVar;
        this.f41023d = aVar;
        this.f41024e = function1;
        this.f41025f = aVar2;
        this.f41026g = kVar;
        this.f41027h = dVar;
        this.f41028i = in.swiggy.android.dash.g.timeline_top_bg_corner;
        this.f41029j = new ObservableField();
        this.f41030k = new ObservableField();
        this.f41031l = new ObservableField();
        this.f41032m = new ObservableField();
        this.n = new ObservableField(8);
        this.o = new ObservableField();
        this.p = new ObservableInt();
        this.q = new in.swiggy.android.dash.timeline.list.viewModel.f(7);
        this.r = new in.swiggy.android.dash.timeline.list.viewModel.f(8);
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void b() {
        in.swiggy.android.dash.analytics.a aVar = this.f41025f;
        OrderInfo orderInfo = aVar.b;
        String str = aVar.f40760a;
        String str2 = aVar.f40761c;
        c(this.f41023d, orderInfo, "impression-image-card", str, str2);
        Integer num = (Integer) this.n.b;
        if (num != null && num.intValue() == 0) {
            c(this.f41023d, aVar.b, "impression-image-card-button", aVar.f40760a, str2);
        }
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return (this.f41030k.b == null && this.f41029j.b == null && this.f41032m.b == null) ? false : true;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(final TimelineState timelineState) {
        String id;
        CarouselInfo carouselInfo;
        CarouselInfo carouselInfo2;
        String bgColor;
        CarouselInfo carouselInfo3;
        List spans;
        CarouselInfo carouselInfo4;
        CarouselInfo carouselInfo5;
        Image image;
        timelineState.getClass();
        this.p.f(com.facebook.appevents.iap.t.C(this.f41022c));
        HashMap mapE = p0.e(new Pair("id", timelineState.getId()));
        MetaInfo meta = timelineState.getMeta();
        final int i2 = 0;
        String buttonText = null;
        if (meta == null || (carouselInfo5 = meta.getCarouselInfo()) == null || (image = carouselInfo5.getImage()) == null || (id = image.getId()) == null) {
            id = null;
        } else {
            Boolean boolValueOf = Boolean.valueOf(StringsKt.K(id, "https://", false));
            Boolean bool = Boolean.TRUE;
            if (!boolValueOf.equals(bool) && !Boolean.valueOf(StringsKt.K(id, "http://", false)).equals(bool)) {
                id = in.swiggy.android.commons.utils.contextservice.c.f(this.f41022c, -1, -1, id, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            }
        }
        this.f41029j.f(id);
        MetaInfo meta2 = timelineState.getMeta();
        CarouselDescriptionInfo descriptionInfo = (meta2 == null || (carouselInfo4 = meta2.getCarouselInfo()) == null) ? null : carouselInfo4.getDescriptionInfo();
        this.f41030k.f((descriptionInfo == null || (spans = descriptionInfo.getSpans()) == null) ? null : com.payu.crashlogger.e.y(spans, -16777216, this.f41027h));
        MetaInfo meta3 = timelineState.getMeta();
        this.f41031l.f((meta3 == null || (carouselInfo3 = meta3.getCarouselInfo()) == null) ? null : carouselInfo3.getSubtitle());
        MetaInfo meta4 = timelineState.getMeta();
        this.f41032m.f((meta4 == null || (carouselInfo2 = meta4.getCarouselInfo()) == null || (bgColor = carouselInfo2.getBgColor()) == null) ? null : Integer.valueOf(com.facebook.appevents.internal.e.Q(bgColor, 0)));
        MetaInfo meta5 = timelineState.getMeta();
        if (meta5 != null && (carouselInfo = meta5.getCarouselInfo()) != null) {
            buttonText = carouselInfo.getButtonText();
        }
        ObservableField observableField = this.o;
        observableField.f(buttonText);
        CharSequence charSequence = (CharSequence) observableField.b;
        if (charSequence != null && !StringsKt.T(charSequence)) {
            this.n.f(0);
        }
        this.q = new Function0(this) { // from class: in.swiggy.android.dash.timeline.list.viewModel.component.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                TimelineState timelineState2 = timelineState;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar = fVar.f41023d;
                        in.swiggy.android.dash.analytics.a aVar2 = fVar.f41025f;
                        OrderInfo orderInfo = aVar2.b;
                        String str = aVar2.f40760a;
                        String str2 = aVar2.f40761c;
                        aVar.getClass();
                        aVar.d(aVar.f(9999, fVar.a(orderInfo), "click-image-card-button", str, str2));
                        fVar.b.getClass();
                        ArrayList arrayListN = in.swiggy.android.commonapp.navigator.d.n(timelineState2);
                        in.swiggy.android.dash.timeline.k kVar = fVar.f41026g;
                        MetaInfo meta6 = timelineState2.getMeta();
                        kVar.d(arrayListN, meta6 != null ? meta6.getItemInfo() : null);
                        break;
                    default:
                        fVar.f41024e.invoke(timelineState2);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i3 = 1;
        this.r = new Function0(this) { // from class: in.swiggy.android.dash.timeline.list.viewModel.component.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                TimelineState timelineState2 = timelineState;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.analytics.interfaces.a aVar = fVar.f41023d;
                        in.swiggy.android.dash.analytics.a aVar2 = fVar.f41025f;
                        OrderInfo orderInfo = aVar2.b;
                        String str = aVar2.f40760a;
                        String str2 = aVar2.f40761c;
                        aVar.getClass();
                        aVar.d(aVar.f(9999, fVar.a(orderInfo), "click-image-card-button", str, str2));
                        fVar.b.getClass();
                        ArrayList arrayListN = in.swiggy.android.commonapp.navigator.d.n(timelineState2);
                        in.swiggy.android.dash.timeline.k kVar = fVar.f41026g;
                        MetaInfo meta6 = timelineState2.getMeta();
                        kVar.d(arrayListN, meta6 != null ? meta6.getItemInfo() : null);
                        break;
                    default:
                        fVar.f41024e.invoke(timelineState2);
                        break;
                }
                return Unit.f87273a;
            }
        };
    }
}
