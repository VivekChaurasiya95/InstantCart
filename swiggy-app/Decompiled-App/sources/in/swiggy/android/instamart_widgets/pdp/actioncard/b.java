package in.swiggy.android.instamart_widgets.pdp.actioncard;

import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.im.pdp.data.ActionCardEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.dls.componentkit.d;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f54742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f54743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f54744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.pdp.data.a f54745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f54746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f54747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.a f54748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f54749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f54750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f54751m;
    public in.swiggy.android.listingkit.interfaces.k n;
    public final Lazy o;
    public final Lazy p;

    public b(ActionCardEntity actionCardEntity, BusinessLine businessLine, String str, AnalyticsData analyticsData, Function0 function0, HashMap map) {
        String text;
        actionCardEntity.getClass();
        businessLine.getClass();
        str.getClass();
        this.f54742d = analyticsData;
        this.f54743e = function0;
        this.f54744f = map;
        in.swiggy.android.tejas.im.pdp.data.a data = actionCardEntity.getData();
        this.f54745g = data;
        String imageId = data.getImageId();
        String str2 = "";
        this.f54746h = new ObservableField(imageId == null ? "" : imageId);
        CTA cta = data.getCta();
        if (cta != null && (text = cta.getText()) != null) {
            str2 = text;
        }
        this.f54747i = new ObservableField(str2);
        final int i2 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.pdp.actioncard.a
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
                        HashMap map2 = bVar.f54744f;
                        return Boolean.valueOf((map2 != null ? (WidgetVariant) map2.get(q.a(in.swiggy.android.instamart_widgets.pdp.tabular.b.class)) : null) == WidgetVariant.VARIANT_PDP);
                    default:
                        return Integer.valueOf(((Boolean) bVar.o.getF87262a()).booleanValue() ? d.white : d.dls_ck_transparent);
                }
            }
        });
        final int i3 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.pdp.actioncard.a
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
                        HashMap map2 = bVar.f54744f;
                        return Boolean.valueOf((map2 != null ? (WidgetVariant) map2.get(q.a(in.swiggy.android.instamart_widgets.pdp.tabular.b.class)) : null) == WidgetVariant.VARIANT_PDP);
                    default:
                        return Integer.valueOf(((Boolean) bVar.o.getF87262a()).booleanValue() ? d.white : d.dls_ck_transparent);
                }
            }
        });
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f54750l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f54742d;
    }
}
