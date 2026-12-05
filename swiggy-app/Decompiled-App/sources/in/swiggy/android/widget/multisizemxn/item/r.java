package in.swiggy.android.widget.multisizemxn.item;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.listingkit.interfaces.v;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.home.model.multicreative.LottieBehaviour;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.SLAText;
import in.swiggy.android.widget.grid.dish.first.compose.j0;
import in.swiggy.android.widget.menu.header.compose.a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements in.swiggy.android.widget.multisizemxn.view.b, s, in.swiggy.android.listingkit.interfaces.f, in.swiggy.android.listingkit.interfaces.d, in.swiggy.android.mvvm.recyclerview.adapter.f {
    public final Lazy A;
    public final String B;
    public final Lazy C;
    public final String D;
    public final ObservableField E;
    public final Lazy F;
    public final p G;
    public final String H;
    public final String I;
    public final Uri J;
    public final long K;
    public final ObservableBoolean L;
    public final b M;
    public final String N;
    public final String O;
    public final int P;
    public final int Q;
    public final LinkedHashMap R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final j0 V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RemoteLottieItem f75980a;
    public final kotlin.jvm.functions.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f75981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f75985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f75986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SharedPreferences f75987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f75988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f75989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.multisizemxn.view.f f75990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final w f75991m;
    public final IFeatureFlags n;
    public final v o;
    public final in.swiggy.android.listingkit.handlers.c p;
    public final HashMap q;
    public final BusinessLine r;
    public final in.swiggy.android.commonsui.utils.dls.j s;
    public final int t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public boolean x;
    public final ObservableBoolean y;
    public boolean z;

    /* JADX WARN: Code duplicated, block: B:24:0x013f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0144  */
    /* JADX WARN: Code duplicated, block: B:31:0x0172  */
    /* JADX WARN: Code duplicated, block: B:34:0x0180  */
    /* JADX WARN: Code duplicated, block: B:37:0x0190  */
    /* JADX WARN: Code duplicated, block: B:38:0x0192  */
    /* JADX WARN: Code duplicated, block: B:41:0x019e  */
    /* JADX WARN: Code duplicated, block: B:42:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:46:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:49:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:53:0x01eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:55:0x01ef  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v4, types: [in.swiggy.android.widget.multisizemxn.item.p] */
    public r(RemoteLottieItem remoteLottieItem, kotlin.jvm.functions.d dVar, String str, String str2, int i2, String str3, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar2, LinkedHashMap linkedHashMap, in.swiggy.android.cappingsdk.b bVar3, in.swiggy.android.widget.multisizemxn.view.f fVar, w wVar, in.swiggy.android.commonsui.utils.p pVar, IFeatureFlags iFeatureFlags, v vVar, in.swiggy.android.listingkit.handlers.c cVar2, HashMap map, BusinessLine businessLine, in.swiggy.android.commonsui.utils.dls.j jVar, boolean z) {
        String strF;
        final int i3;
        String strB;
        CTA ctaAction;
        String link;
        Uri uriG;
        boolean z2;
        in.swiggy.android.analytics.newrelic.c cVar3;
        AccessibilityData accessibility;
        String altText;
        AccessibilityData accessibility2;
        String altTextCta;
        int i4;
        str3.getClass();
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        bVar2.getClass();
        bVar3.getClass();
        iFeatureFlags.getClass();
        jVar.getClass();
        this.f75980a = remoteLottieItem;
        this.b = dVar;
        this.f75981c = str;
        this.f75982d = i2;
        this.f75983e = str3;
        this.f75984f = aVar;
        this.f75985g = kVar;
        this.f75986h = bVar;
        this.f75987i = sharedPreferences;
        this.f75988j = linkedHashMap;
        this.f75989k = bVar3;
        this.f75990l = fVar;
        this.f75991m = wVar;
        this.n = iFeatureFlags;
        this.o = vVar;
        this.p = cVar2;
        this.q = map;
        this.r = businessLine;
        this.s = jVar;
        int i5 = (int) fVar.f76010a;
        this.t = i5;
        int i6 = (int) fVar.b;
        this.u = i6;
        boolean z3 = false;
        Object[] objArr = 0;
        final int i7 = 1;
        boolean z4 = remoteLottieItem.getLottieBehaviour() != LottieBehaviour.PLAY_ON_CLICK;
        this.v = z4;
        HashMap mapE = p0.e(new Pair("bannerId", remoteLottieItem.getId()), new Pair("widgetId", str));
        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_staggered_lottie_pause_on_partial_visibility"), true);
        this.w = zO;
        this.x = !z;
        if (zO) {
            z4 = z4 && z;
        }
        this.y = new ObservableBoolean(z4);
        final Object[] objArr2 = objArr == true ? 1 : 0;
        this.A = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = objArr2;
                r rVar = this.b;
                switch (i8) {
                    case 0:
                        return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                    case 1:
                        return Boolean.valueOf(rVar.f75991m.a());
                    case 2:
                        d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                        dVar2.c();
                        return dVar2;
                    case 3:
                        RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                        if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            rVar.z = false;
                            rVar.b(remoteLottieItem2.getCtaAction());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                        String str4 = rVar.f75983e;
                        Integer numValueOf = Integer.valueOf(rVar.f75982d);
                        String id = rVar.f75980a.getId();
                        String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id, strC);
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                        String str5 = rVar.f75983e;
                        int i9 = rVar.f75982d;
                        Integer numValueOf2 = Integer.valueOf(i9);
                        RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                        String id2 = remoteLottieItem3.getId();
                        String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC2.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id2, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i9));
                    default:
                        return new m(rVar, 1);
                }
            }
        });
        this.B = remoteLottieItem.getLottieUrl();
        this.C = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                r rVar = this.b;
                switch (i8) {
                    case 0:
                        return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                    case 1:
                        return Boolean.valueOf(rVar.f75991m.a());
                    case 2:
                        d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                        dVar2.c();
                        return dVar2;
                    case 3:
                        RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                        if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            rVar.z = false;
                            rVar.b(remoteLottieItem2.getCtaAction());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                        String str4 = rVar.f75983e;
                        Integer numValueOf = Integer.valueOf(rVar.f75982d);
                        String id = rVar.f75980a.getId();
                        String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id, strC);
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                        String str5 = rVar.f75983e;
                        int i9 = rVar.f75982d;
                        Integer numValueOf2 = Integer.valueOf(i9);
                        RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                        String id2 = remoteLottieItem3.getId();
                        String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC2.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id2, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i9));
                    default:
                        return new m(rVar, 1);
                }
            }
        });
        String fallbackImage = remoteLottieItem.getFallbackImage();
        if (fallbackImage != null) {
            strF = fallbackImage.length() > 0 ? in.swiggy.android.commons.utils.contextservice.c.f(cVar, i6, i5, fallbackImage, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE) : "";
            if (strF == null) {
            }
            this.D = strF;
            this.E = new ObservableField();
            i3 = 2;
            this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
                public final /* synthetic */ r b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i8 = i3;
                    r rVar = this.b;
                    switch (i8) {
                        case 0:
                            return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                        case 1:
                            return Boolean.valueOf(rVar.f75991m.a());
                        case 2:
                            d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                            dVar2.c();
                            return dVar2;
                        case 3:
                            RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                            if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                                rVar.z = false;
                                rVar.b(remoteLottieItem2.getCtaAction());
                            }
                            return Unit.f87273a;
                        case 4:
                            in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                            String str4 = rVar.f75983e;
                            Integer numValueOf = Integer.valueOf(rVar.f75982d);
                            String id = rVar.f75980a.getId();
                            String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                            strC.getClass();
                            return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id, strC);
                        case 5:
                            in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                            String str5 = rVar.f75983e;
                            int i9 = rVar.f75982d;
                            Integer numValueOf2 = Integer.valueOf(i9);
                            RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                            String id2 = remoteLottieItem3.getId();
                            String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                            strC2.getClass();
                            return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id2, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i9));
                        default:
                            return new m(rVar, 1);
                    }
                }
            });
            final int i8 = 3;
            this.G = new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
                public final /* synthetic */ r b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i9 = i8;
                    r rVar = this.b;
                    switch (i9) {
                        case 0:
                            return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                        case 1:
                            return Boolean.valueOf(rVar.f75991m.a());
                        case 2:
                            d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                            dVar2.c();
                            return dVar2;
                        case 3:
                            RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                            if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                                rVar.z = false;
                                rVar.b(remoteLottieItem2.getCtaAction());
                            }
                            return Unit.f87273a;
                        case 4:
                            in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                            String str4 = rVar.f75983e;
                            Integer numValueOf = Integer.valueOf(rVar.f75982d);
                            String id = rVar.f75980a.getId();
                            String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                            strC.getClass();
                            return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id, strC);
                        case 5:
                            in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                            String str5 = rVar.f75983e;
                            int i10 = rVar.f75982d;
                            Integer numValueOf2 = Integer.valueOf(i10);
                            RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                            String id2 = remoteLottieItem3.getId();
                            String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                            strC2.getClass();
                            return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id2, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i10));
                        default:
                            return new m(rVar, 1);
                    }
                }
            };
            strB = in.swiggy.android.commonsui.utils.p.b(pVar, remoteLottieItem.getThumbnail(), i6, i5, remoteLottieItem.getShouldShowThumbnail(), 112);
            this.H = strB;
            ctaAction = remoteLottieItem.getCtaAction();
            if (ctaAction != null) {
                link = ctaAction.getLink();
            } else {
                link = null;
            }
            String strQ = in.swiggy.android.restaurantlistingpage.repeatitems.e.q(String.valueOf(link), String.valueOf(i5), String.valueOf(i6));
            this.I = strQ;
            if (!com.facebook.appevents.j.O(iFeatureFlags.getValue("show_backup_asset_kill_switch"), z3) || StringsKt.T(strQ)) {
                uriG = Uri.parse("");
            } else {
                uriG = ((in.swiggy.android.commons.utils.contextservice.b) cVar).G(strQ);
            }
            this.J = uriG;
            String value = iFeatureFlags.getValue("backup_asset_timer");
            this.K = Long.parseLong(value == null ? "6000" : value);
            if (strB.length() > 0) {
                z2 = true;
            } else {
                z2 = z3;
            }
            this.L = new ObservableBoolean(z2);
            if (businessLine == BusinessLine.Instamart) {
                cVar3 = new in.swiggy.android.analytics.newrelic.c(bVar, "staggered_grid_lottie", str, str3, remoteLottieItem.getId());
            } else {
                cVar3 = null;
            }
            this.M = new b(bVar, iFeatureFlags, cVar3);
            accessibility = remoteLottieItem.getAccessibility();
            if (accessibility != null) {
                altText = accessibility.getAltText();
            } else {
                altText = null;
            }
            this.N = altText;
            accessibility2 = remoteLottieItem.getAccessibility();
            if (accessibility2 != null) {
                altTextCta = accessibility2.getAltTextCta();
            } else {
                altTextCta = null;
            }
            this.O = altTextCta;
            i4 = q.f75979a[remoteLottieItem.getRemoteLottieProperties().getRepeatMode().ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    androidx.work.impl.model.p.j();
                    throw null;
                }
                i3 = 1;
            }
            this.P = i3;
            String entityType = remoteLottieItem.getEntityType();
            boolean zIsFrequencyCappingEnabled = remoteLottieItem.isFrequencyCappingEnabled();
            String id = remoteLottieItem.getId();
            id.getClass();
            this.Q = remoteLottieItem.getRemoteLottieProperties().getRepeatCount();
            this.R = p0.i(new Pair("entity_type", entityType), new Pair("is_capping_enabled", Boolean.valueOf(zIsFrequencyCappingEnabled)), new Pair("entity_id", id), new Pair("page", str3), new Pair("collection_id", str));
            final int i9 = 4;
            this.S = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
                public final /* synthetic */ r b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i10 = i9;
                    r rVar = this.b;
                    switch (i10) {
                        case 0:
                            return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                        case 1:
                            return Boolean.valueOf(rVar.f75991m.a());
                        case 2:
                            d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                            dVar2.c();
                            return dVar2;
                        case 3:
                            RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                            if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                                rVar.z = false;
                                rVar.b(remoteLottieItem2.getCtaAction());
                            }
                            return Unit.f87273a;
                        case 4:
                            in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                            String str4 = rVar.f75983e;
                            Integer numValueOf = Integer.valueOf(rVar.f75982d);
                            String id2 = rVar.f75980a.getId();
                            String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                            strC.getClass();
                            return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id2, strC);
                        case 5:
                            in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                            String str5 = rVar.f75983e;
                            int i11 = rVar.f75982d;
                            Integer numValueOf2 = Integer.valueOf(i11);
                            RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                            String id3 = remoteLottieItem3.getId();
                            String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                            strC2.getClass();
                            return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id3, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i11));
                        default:
                            return new m(rVar, 1);
                    }
                }
            });
            final int i10 = 5;
            this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
                public final /* synthetic */ r b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i11 = i10;
                    r rVar = this.b;
                    switch (i11) {
                        case 0:
                            return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                        case 1:
                            return Boolean.valueOf(rVar.f75991m.a());
                        case 2:
                            d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                            dVar2.c();
                            return dVar2;
                        case 3:
                            RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                            if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                                rVar.z = false;
                                rVar.b(remoteLottieItem2.getCtaAction());
                            }
                            return Unit.f87273a;
                        case 4:
                            in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                            String str4 = rVar.f75983e;
                            Integer numValueOf = Integer.valueOf(rVar.f75982d);
                            String id2 = rVar.f75980a.getId();
                            String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                            strC.getClass();
                            return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id2, strC);
                        case 5:
                            in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                            String str5 = rVar.f75983e;
                            int i12 = rVar.f75982d;
                            Integer numValueOf2 = Integer.valueOf(i12);
                            RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                            String id3 = remoteLottieItem3.getId();
                            String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                            strC2.getClass();
                            return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id3, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i12));
                        default:
                            return new m(rVar, 1);
                    }
                }
            });
            final int i11 = 6;
            this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
                public final /* synthetic */ r b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i12 = i11;
                    r rVar = this.b;
                    switch (i12) {
                        case 0:
                            return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                        case 1:
                            return Boolean.valueOf(rVar.f75991m.a());
                        case 2:
                            d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                            dVar2.c();
                            return dVar2;
                        case 3:
                            RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                            if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                                rVar.z = false;
                                rVar.b(remoteLottieItem2.getCtaAction());
                            }
                            return Unit.f87273a;
                        case 4:
                            in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                            String str4 = rVar.f75983e;
                            Integer numValueOf = Integer.valueOf(rVar.f75982d);
                            String id2 = rVar.f75980a.getId();
                            String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                            strC.getClass();
                            return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id2, strC);
                        case 5:
                            in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                            String str5 = rVar.f75983e;
                            int i13 = rVar.f75982d;
                            Integer numValueOf2 = Integer.valueOf(i13);
                            RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                            String id3 = remoteLottieItem3.getId();
                            String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                            strC2.getClass();
                            return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id3, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i13));
                        default:
                            return new m(rVar, 1);
                    }
                }
            });
            this.V = new j0(this, 13);
        }
        z3 = false;
        strF = "";
        this.D = strF;
        this.E = new ObservableField();
        i3 = 2;
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i12 = i3;
                r rVar = this.b;
                switch (i12) {
                    case 0:
                        return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                    case 1:
                        return Boolean.valueOf(rVar.f75991m.a());
                    case 2:
                        d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                        dVar2.c();
                        return dVar2;
                    case 3:
                        RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                        if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            rVar.z = false;
                            rVar.b(remoteLottieItem2.getCtaAction());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                        String str4 = rVar.f75983e;
                        Integer numValueOf = Integer.valueOf(rVar.f75982d);
                        String id2 = rVar.f75980a.getId();
                        String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id2, strC);
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                        String str5 = rVar.f75983e;
                        int i13 = rVar.f75982d;
                        Integer numValueOf2 = Integer.valueOf(i13);
                        RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                        String id3 = remoteLottieItem3.getId();
                        String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC2.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id3, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i13));
                    default:
                        return new m(rVar, 1);
                }
            }
        });
        final int i12 = 3;
        this.G = new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i12;
                r rVar = this.b;
                switch (i13) {
                    case 0:
                        return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                    case 1:
                        return Boolean.valueOf(rVar.f75991m.a());
                    case 2:
                        d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                        dVar2.c();
                        return dVar2;
                    case 3:
                        RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                        if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            rVar.z = false;
                            rVar.b(remoteLottieItem2.getCtaAction());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                        String str4 = rVar.f75983e;
                        Integer numValueOf = Integer.valueOf(rVar.f75982d);
                        String id2 = rVar.f75980a.getId();
                        String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id2, strC);
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                        String str5 = rVar.f75983e;
                        int i14 = rVar.f75982d;
                        Integer numValueOf2 = Integer.valueOf(i14);
                        RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                        String id3 = remoteLottieItem3.getId();
                        String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC2.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id3, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i14));
                    default:
                        return new m(rVar, 1);
                }
            }
        };
        strB = in.swiggy.android.commonsui.utils.p.b(pVar, remoteLottieItem.getThumbnail(), i6, i5, remoteLottieItem.getShouldShowThumbnail(), 112);
        this.H = strB;
        ctaAction = remoteLottieItem.getCtaAction();
        if (ctaAction != null) {
            link = ctaAction.getLink();
        } else {
            link = null;
        }
        String strQ2 = in.swiggy.android.restaurantlistingpage.repeatitems.e.q(String.valueOf(link), String.valueOf(i5), String.valueOf(i6));
        this.I = strQ2;
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("show_backup_asset_kill_switch"), z3)) {
            uriG = Uri.parse("");
        } else {
            uriG = Uri.parse("");
        }
        this.J = uriG;
        String value2 = iFeatureFlags.getValue("backup_asset_timer");
        this.K = Long.parseLong(value2 == null ? "6000" : value2);
        if (strB.length() > 0) {
            z2 = true;
        } else {
            z2 = z3;
        }
        this.L = new ObservableBoolean(z2);
        if (businessLine == BusinessLine.Instamart) {
            cVar3 = new in.swiggy.android.analytics.newrelic.c(bVar, "staggered_grid_lottie", str, str3, remoteLottieItem.getId());
        } else {
            cVar3 = null;
        }
        this.M = new b(bVar, iFeatureFlags, cVar3);
        accessibility = remoteLottieItem.getAccessibility();
        if (accessibility != null) {
            altText = accessibility.getAltText();
        } else {
            altText = null;
        }
        this.N = altText;
        accessibility2 = remoteLottieItem.getAccessibility();
        if (accessibility2 != null) {
            altTextCta = accessibility2.getAltTextCta();
        } else {
            altTextCta = null;
        }
        this.O = altTextCta;
        i4 = q.f75979a[remoteLottieItem.getRemoteLottieProperties().getRepeatMode().ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                androidx.work.impl.model.p.j();
                throw null;
            }
            i3 = 1;
        }
        this.P = i3;
        String entityType2 = remoteLottieItem.getEntityType();
        boolean zIsFrequencyCappingEnabled2 = remoteLottieItem.isFrequencyCappingEnabled();
        String id2 = remoteLottieItem.getId();
        id2.getClass();
        this.Q = remoteLottieItem.getRemoteLottieProperties().getRepeatCount();
        this.R = p0.i(new Pair("entity_type", entityType2), new Pair("is_capping_enabled", Boolean.valueOf(zIsFrequencyCappingEnabled2)), new Pair("entity_id", id2), new Pair("page", str3), new Pair("collection_id", str));
        final int i13 = 4;
        this.S = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i13;
                r rVar = this.b;
                switch (i14) {
                    case 0:
                        return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                    case 1:
                        return Boolean.valueOf(rVar.f75991m.a());
                    case 2:
                        d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                        dVar2.c();
                        return dVar2;
                    case 3:
                        RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                        if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            rVar.z = false;
                            rVar.b(remoteLottieItem2.getCtaAction());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                        String str4 = rVar.f75983e;
                        Integer numValueOf = Integer.valueOf(rVar.f75982d);
                        String id3 = rVar.f75980a.getId();
                        String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id3, strC);
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                        String str5 = rVar.f75983e;
                        int i15 = rVar.f75982d;
                        Integer numValueOf2 = Integer.valueOf(i15);
                        RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                        String id4 = remoteLottieItem3.getId();
                        String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC2.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id4, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i15));
                    default:
                        return new m(rVar, 1);
                }
            }
        });
        final int i14 = 5;
        this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i15 = i14;
                r rVar = this.b;
                switch (i15) {
                    case 0:
                        return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                    case 1:
                        return Boolean.valueOf(rVar.f75991m.a());
                    case 2:
                        d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                        dVar2.c();
                        return dVar2;
                    case 3:
                        RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                        if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            rVar.z = false;
                            rVar.b(remoteLottieItem2.getCtaAction());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                        String str4 = rVar.f75983e;
                        Integer numValueOf = Integer.valueOf(rVar.f75982d);
                        String id3 = rVar.f75980a.getId();
                        String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id3, strC);
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                        String str5 = rVar.f75983e;
                        int i16 = rVar.f75982d;
                        Integer numValueOf2 = Integer.valueOf(i16);
                        RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                        String id4 = remoteLottieItem3.getId();
                        String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC2.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id4, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i16));
                    default:
                        return new m(rVar, 1);
                }
            }
        });
        final int i15 = 6;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.multisizemxn.item.p
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i16 = i15;
                r rVar = this.b;
                switch (i16) {
                    case 0:
                        return rVar.f75985g.f(rVar.r == BusinessLine.Instamart ? in.swiggy.android.widgets.multisizemxn.b.im_placeholder_transparent_grey_bg : com.bumptech.glide.d.Q());
                    case 1:
                        return Boolean.valueOf(rVar.f75991m.a());
                    case 2:
                        d dVar2 = new d(rVar.p, rVar.f75981c, rVar.f75985g, rVar.f75980a.getDynamicInfoV2(), null, null, new a0(rVar, 1), 97);
                        dVar2.c();
                        return dVar2;
                    case 3:
                        RemoteLottieItem remoteLottieItem2 = rVar.f75980a;
                        if (remoteLottieItem2.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK) {
                            rVar.z = false;
                            rVar.b(remoteLottieItem2.getCtaAction());
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.analytics.interfaces.a aVar2 = rVar.f75984f;
                        String str4 = rVar.f75983e;
                        Integer numValueOf = Integer.valueOf(rVar.f75982d);
                        String id3 = rVar.f75980a.getId();
                        String strC = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.b(aVar2, str4, numValueOf, "impression-image-card-item", id3, strC);
                    case 5:
                        in.swiggy.android.analytics.interfaces.a aVar3 = rVar.f75984f;
                        String str5 = rVar.f75983e;
                        int i17 = rVar.f75982d;
                        Integer numValueOf2 = Integer.valueOf(i17);
                        RemoteLottieItem remoteLottieItem3 = rVar.f75980a;
                        String id4 = remoteLottieItem3.getId();
                        String strC2 = kotlin.jvm.internal.m.t().c(rVar.R);
                        strC2.getClass();
                        return new in.swiggy.android.widget.multisizemxn.item.analytics.a(aVar3, str5, numValueOf2, "click-image-card-item", id4, strC2, "image_card", remoteLottieItem3.getId(), null, Integer.valueOf(i17));
                    default:
                        return new m(rVar, 1);
                }
            }
        });
        this.V = new j0(this, 13);
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final Haptic P2() {
        return Haptic.Weak;
    }

    @Override // in.swiggy.android.listingkit.interfaces.f
    public final void a(boolean z) {
        if (z) {
            RemoteLottieItem remoteLottieItem = this.f75980a;
            if (remoteLottieItem.getLottieBehaviour() == LottieBehaviour.PLAY_ON_CLICK && this.z) {
                b(remoteLottieItem.getCtaAction());
            }
        }
        boolean z2 = false;
        boolean z3 = this.w && this.x;
        if (z && this.v && !z3) {
            z2 = true;
        }
        this.y.f(z2);
        d dVar = (d) this.F.getF87262a();
        dVar.a();
        if (z) {
            dVar.c();
        }
    }

    public final void b(CTA cta) {
        ArrayList arrayListX;
        String type;
        String strN;
        Lazy lazy = this.T;
        in.swiggy.android.widget.multisizemxn.item.analytics.a aVar = (in.swiggy.android.widget.multisizemxn.item.analytics.a) lazy.getF87262a();
        LinkedHashMap linkedHashMap = this.f75988j;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        HashMap map = this.q;
        if (map != null) {
            linkedHashMap2.putAll(map);
        }
        aVar.Z0(linkedHashMap2);
        in.swiggy.android.widget.multisizemxn.item.analytics.a aVar2 = (in.swiggy.android.widget.multisizemxn.item.analytics.a) lazy.getF87262a();
        String str = this.f75981c;
        aVar2.p3(str, null, null, linkedHashMap);
        if (this.r == BusinessLine.Instamart) {
            HashMap map2 = new HashMap();
            map2.putAll(linkedHashMap);
            String str2 = this.f75983e;
            if (str2 != null) {
                map2.put("screenName", str2);
            }
            arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map2);
            map2.remove("storeId");
            arrayListX.add(map2);
        } else {
            arrayListX = null;
        }
        RemoteLottieItem remoteLottieItem = this.f75980a;
        if (cta != null && (type = cta.getType()) != null) {
            CTA ctaAction = remoteLottieItem.getCtaAction();
            if (ctaAction == null || (strN = ctaAction.getLink()) == null) {
                strN = "";
            }
            if (StringsKt.K(strN, "SWIGGY_ONE", false)) {
                strN = com.airbnb.lottie.compose.a.n(strN.concat(StringsKt.K(strN, "?", false) ? "&" : "?"), "source_widget_type=", str, "&source_banner_id=", remoteLottieItem.getId());
            }
            this.b.invoke(type, strN, null, arrayListX);
        }
        CappingMode cappingMode = CappingMode.CLICK;
        String id = remoteLottieItem.getId();
        String entityType = remoteLottieItem.getEntityType();
        this.f75989k.c(cappingMode, new in.swiggy.android.cappingsdk.a(id, entityType != null ? entityType : "", remoteLottieItem.getFrequencyCapping(), false));
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.f
    public final boolean g2() {
        return true;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String value;
        Lazy lazy = this.F;
        d dVar = (d) lazy.getF87262a();
        RemoteLottieItem remoteLottieItem = this.f75980a;
        List<DynamicInfoV2> dynamicInfoV2 = remoteLottieItem.getDynamicInfoV2();
        BusinessLine businessLine = BusinessLine.Invalid;
        dVar.getClass();
        this.f75988j.putAll(d.b(dynamicInfoV2, businessLine));
        d dVar2 = (d) lazy.getF87262a();
        List<DynamicInfoV2> dynamicInfoV3 = remoteLottieItem.getDynamicInfoV2();
        dVar2.getClass();
        dynamicInfoV3.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<DynamicInfoV2> arrayList = new ArrayList();
        for (Object obj : dynamicInfoV3) {
            if (((DynamicInfoV2) obj).getDynamicValue() instanceof DynamicValue.Value) {
                arrayList.add(obj);
            }
        }
        for (DynamicInfoV2 dynamicInfoV4 : arrayList) {
            String key = dynamicInfoV4.getKey();
            DynamicValue dynamicValue = dynamicInfoV4.getDynamicValue();
            DynamicValue.Value value2 = dynamicValue instanceof DynamicValue.Value ? (DynamicValue.Value) dynamicValue : null;
            if (value2 == null || (value = value2.getValue()) == null) {
                value = "";
            }
            linkedHashMap.put(key, value);
        }
        this.R.putAll(linkedHashMap);
        String fallbackImage = remoteLottieItem.getFallbackImage();
        if (fallbackImage == null || StringsKt.T(fallbackImage)) {
            in.swiggy.android.analytics.newrelic.d.b(this.f75986h, "staggered_grid_lottie", remoteLottieItem.getLottieUrl(), this.f75981c, this.f75983e, this.r.name(), remoteLottieItem.getId());
        }
    }

    @Override // in.swiggy.android.widget.multisizemxn.view.b
    public final in.swiggy.android.widget.multisizemxn.view.f k2() {
        return this.f75990l;
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() throws JSONException {
        Lazy lazy = this.S;
        boolean z = ((in.swiggy.android.widget.multisizemxn.item.analytics.b) lazy.getF87262a()).f55415c;
        RemoteLottieItem remoteLottieItem = this.f75980a;
        if (!z) {
            CappingMode cappingMode = CappingMode.VIEW;
            String id = remoteLottieItem.getId();
            String entityType = remoteLottieItem.getEntityType();
            if (entityType == null) {
                entityType = "";
            }
            this.f75989k.c(cappingMode, new in.swiggy.android.cappingsdk.a(id, entityType, remoteLottieItem.getFrequencyCapping(), false));
        }
        in.swiggy.android.widget.multisizemxn.item.analytics.b bVar = (in.swiggy.android.widget.multisizemxn.item.analytics.b) lazy.getF87262a();
        LinkedHashMap linkedHashMap = this.f75988j;
        bVar.m(linkedHashMap);
        if (remoteLottieItem.getSlaDetails() != null) {
            JSONObject jSONObject = new JSONObject();
            SLAText slaDetails = remoteLottieItem.getSlaDetails();
            jSONObject.put("SLA", slaDetails != null ? slaDetails.getFullSlaText() : null);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            in.swiggy.android.analytics.interfaces.a aVar = this.f75984f;
            aVar.a(aVar.s(this.f75983e, "impression-SLA-badge", "-", 9999, string, linkedHashMap));
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        RemoteLottieItem remoteLottieItem = this.f75980a;
        if (remoteLottieItem.getLottieBehaviour() != LottieBehaviour.PLAY_ON_CLICK) {
            b(remoteLottieItem.getCtaAction());
        } else {
            this.E.f(Boolean.TRUE);
            this.z = true;
        }
    }
}
