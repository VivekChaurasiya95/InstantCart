package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dash.tracking.TrackingFragment;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.SmallCard;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SmallCard f41262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f41263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f41264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f41265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f41266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f41267j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(SmallCard smallCard, in.swiggy.android.dash.tracking.cards.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar2, int i2, SharedPreferences sharedPreferences, in.swiggy.android.dash.tracking.j jVar) {
        super(smallCard, aVar, aVar2, i2, sharedPreferences);
        aVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        jVar.getClass();
        this.f41262e = smallCard;
        this.f41263f = jVar;
        CTA cta = smallCard.getCta();
        this.f41264g = com.google.android.play.core.appupdate.b.v0(cta != null ? cta.getTitle() : null);
        String bgImage = smallCard.getBgImage();
        this.f41265h = bgImage != null ? com.google.android.play.core.appupdate.b.v0(bgImage) : false;
        HashMap mapE = p0.e(new Pair("id", smallCard.getId()));
        String icon = smallCard.getIcon();
        this.f41266i = icon != null ? in.swiggy.android.commons.utils.contextservice.c.a(cVar, icon, mapE) : null;
        String image = smallCard.getImage();
        this.f41267j = image != null ? in.swiggy.android.commons.utils.contextservice.c.a(cVar, image, mapE) : null;
        d(smallCard.getId());
    }

    @Override // in.swiggy.android.dash.tracking.cards.viewmodels.d
    public final Card a() {
        return this.f41262e;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0119  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // in.swiggy.android.dash.tracking.cards.viewmodels.d
    public final void c() {
        String string;
        CTA cta;
        String link;
        String type;
        SmallCard smallCard = this.f41262e;
        CTA cta2 = smallCard.getCta();
        String strO = (cta2 == null || (type = cta2.getType()) == null) ? null : o6.o(type);
        if (strO != null) {
            int iHashCode = strO.hashCode();
            in.swiggy.android.dash.tracking.cards.a aVar = this.f41224a;
            switch (iHashCode) {
                case -1862491859:
                    if (strO.equals(CTA.Type.CTA_TYPE_SWIGGY_RENEWAL)) {
                        aVar.a();
                    }
                    break;
                case -892481938:
                    if (strO.equals("static")) {
                        CTA cta3 = smallCard.getCta();
                        String link2 = cta3 != null ? cta3.getLink() : null;
                        boolean zE = Intrinsics.e(link2, "RateApp");
                        Function1 function1 = this.f41263f;
                        if (zE) {
                            in.swiggy.android.differentialapps.b bVar = aVar.f41215c;
                            TrackingFragment trackingFragment = aVar.f41214a;
                            try {
                                bVar.getClass();
                                trackingFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=in.swiggy.android")));
                            } catch (Exception unused) {
                                bVar.getClass();
                                trackingFragment.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=in.swiggy.android")));
                            }
                            function1.invoke(this);
                        } else if (Intrinsics.e(link2, "NPS")) {
                            SharedPreferences sharedPreferences = aVar.b;
                            TrackingFragment trackingFragment2 = aVar.f41214a;
                            Context context = trackingFragment2.getF30397e();
                            String string2 = context != null ? context.getString(in.swiggy.android.dash.l.nps_redirect_url) : null;
                            if (com.bumptech.glide.d.e0(sharedPreferences.getString("android_cta_hyperlink", ""))) {
                                string = sharedPreferences.getString("android_cta_hyperlink", "");
                            } else {
                                Context context2 = trackingFragment2.getF30397e();
                                string = context2 != null ? context2.getString(in.swiggy.android.dash.l.nps_redirect_url) : null;
                            }
                            Context context3 = trackingFragment2.getF30397e();
                            Intent intent = new Intent();
                            intent.setAction("in.swiggy.android.ACTION_LAUNCH_WEB");
                            intent.setPackage(context3 != null ? context3.getPackageName() : null);
                            intent.putExtra("WebviewActivity.launchedFrom", "track");
                            intent.putExtra("WebviewActivity.callerName", "NPS");
                            if (com.bumptech.glide.d.e0(string)) {
                                intent.putExtra("WebviewActivity.loadUrl", string);
                            }
                            if (com.bumptech.glide.d.e0(string2)) {
                                intent.putExtra("WebviewActivity.endUrl", string2);
                            }
                            trackingFragment2.startActivity(intent);
                            function1.invoke(this);
                        }
                    }
                    break;
                case -103329168:
                    if (strO.equals("swiggy_super")) {
                        aVar.a();
                    }
                    break;
                case 1224126798:
                    if (strO.equals(CTA.Type.CTA_TYPE_WEB_LINK) && (cta = smallCard.getCta()) != null && (link = cta.getLink()) != null) {
                        aVar.b(link);
                    }
                    break;
            }
        }
        b();
    }
}
