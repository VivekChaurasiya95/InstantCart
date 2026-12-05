package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dash.tracking.TrackingFragment;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.oldapi.models.listing.LongDistanceData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d implements in.swiggy.android.dash.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dash.tracking.cards.a f41224a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f41225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f41226d;

    public d(Card card, in.swiggy.android.dash.tracking.cards.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, int i2, SharedPreferences sharedPreferences) {
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        this.f41224a = aVar;
        this.b = aVar2;
        this.f41225c = i2;
        this.f41226d = sharedPreferences;
    }

    public abstract Card a();

    public final void b() {
        String id = a().getId();
        if (id != null) {
            com.google.android.play.core.appupdate.b.u0(id, new c(this, id, 1));
        }
        String id2 = a().getId();
        int i2 = this.f41225c;
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        aVar.d(aVar.t("track", "click-track-card", id2, i2));
    }

    public void c() {
        CTA cta;
        String link;
        CTA cta2;
        String link2;
        String type;
        CTA cta3 = a().getCta();
        String strO = (cta3 == null || (type = cta3.getType()) == null) ? null : o6.o(type);
        if (strO != null) {
            int iHashCode = strO.hashCode();
            in.swiggy.android.dash.tracking.cards.a aVar = this.f41224a;
            if (iHashCode != -892481938) {
                if (iHashCode != 629233382) {
                    if (iHashCode == 1224126798 && strO.equals(CTA.Type.CTA_TYPE_WEB_LINK) && (cta2 = a().getCta()) != null && (link2 = cta2.getLink()) != null) {
                        aVar.b(link2);
                    }
                } else if (strO.equals("deeplink") && (cta = a().getCta()) != null && (link = cta.getLink()) != null) {
                    aVar.getClass();
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(link));
                    aVar.f41214a.startActivity(intent);
                }
            } else if (strO.equals("static")) {
                CTA cta4 = a().getCta();
                if (Intrinsics.e(cta4 != null ? cta4.getLink() : null, LongDistanceData.ITEM_LINK_REFERRAL)) {
                    TrackingFragment trackingFragment = aVar.f41214a;
                    Context context = trackingFragment.getContext();
                    Intent intent2 = new Intent();
                    intent2.setAction("in.swiggy.android.ACTION_REFERRAL");
                    intent2.setPackage(context != null ? context.getPackageName() : null);
                    intent2.putExtra("is_for_share", true);
                    trackingFragment.startActivity(intent2);
                }
            }
        }
        b();
    }

    public final void d(String str) {
        if (str != null) {
            com.google.android.play.core.appupdate.b.u0(str, new c(this, str, 0));
        }
    }
}
