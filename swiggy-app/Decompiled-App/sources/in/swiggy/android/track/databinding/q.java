package in.swiggy.android.track.databinding;

import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66270a;
    public in.swiggy.android.track.v4.viewmodels.immersiveads.m b;

    public /* synthetic */ q(int i2) {
        this.f66270a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strF;
        String context;
        String link;
        switch (this.f66270a) {
            case 0:
                this.b.n();
                break;
            case 1:
                in.swiggy.android.track.v4.viewmodels.immersiveads.m mVar = this.b;
                ObservableField observableField = mVar.E;
                Boolean bool = (Boolean) observableField.b;
                Boolean bool2 = Boolean.TRUE;
                boolean zE = Intrinsics.e(bool, bool2);
                observableField.f(Boolean.valueOf(!zE));
                ObservableField observableField2 = mVar.F;
                if (zE) {
                    observableField2.f(Integer.valueOf(in.swiggy.android.track.i.ic_unmute));
                } else {
                    observableField2.f(Integer.valueOf(in.swiggy.android.track.i.ic_mute));
                }
                in.swiggy.android.mndutils.n nVar = mVar.t;
                AnalyticsData analytics = mVar.o.getAnalytics();
                int i2 = mVar.p;
                Boolean bool3 = (Boolean) observableField.b;
                int i3 = mVar.r;
                String str = mVar.s;
                nVar.getClass();
                str.getClass();
                if (analytics == null || (context = analytics.getContext()) == null) {
                    strF = null;
                } else {
                    strF = in.swiggy.android.feature.egregiouscart.d.f(context, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, Intrinsics.e(bool3, bool2) ? "mute" : "unmute");
                }
                in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) nVar.b;
                aVar.d(aVar.s(analytics != null ? analytics.getScreenName() : null, "click-immersive-banner", analytics != null ? analytics.getValue() : null, i2, strF, nVar.q(str, i3, CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO, analytics != null ? analytics.getExtraData() : null)));
                break;
            case 2:
                in.swiggy.android.track.v4.viewmodels.immersiveads.m mVar2 = this.b;
                CTA cta = mVar2.o.getCta();
                if (cta == null || (link = cta.getLink()) == null) {
                    link = "";
                }
                mVar2.e(link);
                break;
            case 3:
                this.b.n();
                break;
            default:
                this.b.n();
                break;
        }
        return null;
    }
}
