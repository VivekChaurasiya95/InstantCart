package in.swiggy.android.instamart_widgets.inlinebanner.usecase;

import com.google.firebase.messaging.Constants;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerWidgetType;
import in.swiggy.android.utils.k;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f54650a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IMProductWithAnalytics f54651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InlineBannerWidgetType f54652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f54653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final GridHeaderData f54654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f54655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f54656h;

    public b(in.swiggy.android.tejas.im.inlinebanner.data.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        HeaderStripInlineBannerUseCase$1 headerStripInlineBannerUseCase$1 = new HeaderStripInlineBannerUseCase$1(1, in.swiggy.android.instamart_widgets.inlinebanner.b.f54630h, in.swiggy.android.instamart_widgets.inlinebanner.a.class, Constants.MessagePayloadKeys.FROM, "from(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;)Lin/swiggy/android/instamart_widgets/inlinebanner/InlineBannerAnchorData;", 0);
        aVar.getClass();
        cVar.getClass();
        this.f54650a = cVar;
        this.b = headerStripInlineBannerUseCase$1;
        List headerItems = aVar.getHeaderItems();
        this.f54651c = headerItems != null ? (IMProductWithAnalytics) CollectionsKt.firstOrNull(headerItems) : null;
        this.f54652d = InlineBannerWidgetType.HEADER_STRIP;
        final int i2 = 0;
        this.f54653e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.usecase.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        IMProductWithAnalytics iMProductWithAnalytics = bVar.f54651c;
                        if (iMProductWithAnalytics != null) {
                            return (in.swiggy.android.instamart_widgets.inlinebanner.b) bVar.b.invoke(iMProductWithAnalytics);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = bVar.f54650a;
                        return new CornerRadius(k.d(8.0f, cVar2), k.d(8.0f, cVar2), k.d(12.0f, cVar2), k.d(12.0f, cVar2));
                    default:
                        IMProductWithAnalytics iMProductWithAnalytics2 = bVar.f54651c;
                        if (iMProductWithAnalytics2 != null) {
                            return iMProductWithAnalytics2.getAnalyticsData();
                        }
                        return null;
                }
            }
        });
        this.f54654f = aVar.getHeader();
        final int i3 = 1;
        this.f54655g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.usecase.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        IMProductWithAnalytics iMProductWithAnalytics = bVar.f54651c;
                        if (iMProductWithAnalytics != null) {
                            return (in.swiggy.android.instamart_widgets.inlinebanner.b) bVar.b.invoke(iMProductWithAnalytics);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = bVar.f54650a;
                        return new CornerRadius(k.d(8.0f, cVar2), k.d(8.0f, cVar2), k.d(12.0f, cVar2), k.d(12.0f, cVar2));
                    default:
                        IMProductWithAnalytics iMProductWithAnalytics2 = bVar.f54651c;
                        if (iMProductWithAnalytics2 != null) {
                            return iMProductWithAnalytics2.getAnalyticsData();
                        }
                        return null;
                }
            }
        });
        final int i4 = 2;
        this.f54656h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.inlinebanner.usecase.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        IMProductWithAnalytics iMProductWithAnalytics = bVar.f54651c;
                        if (iMProductWithAnalytics != null) {
                            return (in.swiggy.android.instamart_widgets.inlinebanner.b) bVar.b.invoke(iMProductWithAnalytics);
                        }
                        return null;
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = bVar.f54650a;
                        return new CornerRadius(k.d(8.0f, cVar2), k.d(8.0f, cVar2), k.d(12.0f, cVar2), k.d(12.0f, cVar2));
                    default:
                        IMProductWithAnalytics iMProductWithAnalytics2 = bVar.f54651c;
                        if (iMProductWithAnalytics2 != null) {
                            return iMProductWithAnalytics2.getAnalyticsData();
                        }
                        return null;
                }
            }
        });
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final AnalyticsData l() {
        return (AnalyticsData) this.f54656h.getF87262a();
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final in.swiggy.android.instamart_widgets.inlinebanner.b m() {
        return (in.swiggy.android.instamart_widgets.inlinebanner.b) this.f54653e.getF87262a();
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final InlineBannerWidgetType n() {
        return this.f54652d;
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final CornerRadius o() {
        return (CornerRadius) this.f54655g.getF87262a();
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final GridHeaderData p() {
        return this.f54654f;
    }

    @Override // in.swiggy.android.instamart_widgets.inlinebanner.usecase.c
    public final f q() {
        return null;
    }
}
