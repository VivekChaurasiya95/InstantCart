package in.swiggy.android.imOverlay.multivariant.viewmodel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {
    public final ObservableBoolean A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f52583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f52584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f52585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f52586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f52587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f52588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f52589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f52590k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52591l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f52592m;
    public final Function0 n;
    public final HashMap o;
    public dagger.a p;
    public dagger.a q;
    public dagger.a r;
    public AnalyticsData s;
    public String t;
    public String u;
    public String v;
    public final ObservableField w;
    public final ObservableField x;
    public final ObservableField y;
    public final ObservableField z;

    public c(int i2, int i3, float f2, String str, boolean z, TextStyleV2 textStyleV2, int i4, in.swiggy.android.listingkit.interfaces.k kVar, in.swiggy.android.analytics.interfaces.a aVar, n nVar, Function0 function0, HashMap map) {
        str.getClass();
        textStyleV2.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f52583d = i2;
        this.f52584e = i3;
        this.f52585f = f2;
        this.f52586g = str;
        this.f52587h = z;
        this.f52588i = textStyleV2;
        this.f52589j = i4;
        this.f52590k = kVar;
        this.f52591l = aVar;
        this.f52592m = nVar;
        this.n = function0;
        this.o = map;
        this.w = new ObservableField("");
        this.x = new ObservableField("");
        this.y = new ObservableField("");
        this.z = new ObservableField("");
        this.A = new ObservableBoolean();
        final int i5 = 0;
        this.B = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                c cVar = this.b;
                switch (i6) {
                    case 0:
                        dagger.a aVar2 = cVar.q;
                        if (aVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        return in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) obj, BusinessLine.Instamart, Integer.valueOf(cVar.f52583d), Integer.valueOf(cVar.f52584e), false, false, 1010);
                    case 1:
                        dagger.a aVar3 = cVar.r;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj2, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    default:
                        dagger.a aVar4 = cVar.p;
                        if (aVar4 == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                }
            }
        });
        final int i6 = 1;
        this.C = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                c cVar = this.b;
                switch (i7) {
                    case 0:
                        dagger.a aVar2 = cVar.q;
                        if (aVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        return in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) obj, BusinessLine.Instamart, Integer.valueOf(cVar.f52583d), Integer.valueOf(cVar.f52584e), false, false, 1010);
                    case 1:
                        dagger.a aVar3 = cVar.r;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj2, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    default:
                        dagger.a aVar4 = cVar.p;
                        if (aVar4 == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                }
            }
        });
        final int i7 = 2;
        this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                c cVar = this.b;
                switch (i8) {
                    case 0:
                        dagger.a aVar2 = cVar.q;
                        if (aVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        return in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) obj, BusinessLine.Instamart, Integer.valueOf(cVar.f52583d), Integer.valueOf(cVar.f52584e), false, false, 1010);
                    case 1:
                        dagger.a aVar3 = cVar.r;
                        if (aVar3 == null) {
                            Intrinsics.l("dlsImageLoader");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        return in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj2, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26);
                    default:
                        dagger.a aVar4 = cVar.p;
                        if (aVar4 == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                        if (in.swiggy.android.instamart.utils.b.f54186a == null) {
                            in.swiggy.android.instamart.utils.b.f54186a = new in.swiggy.android.instamart.utils.e(sharedPreferences);
                        }
                        return in.swiggy.android.instamart.utils.b.f54186a;
                }
            }
        });
    }

    public final void R3(EventType eventType, String str) {
        String screenName;
        String value;
        Map<String, String> extraData;
        eventType.getClass();
        HashMap map = new HashMap();
        AnalyticsData analyticsData = this.s;
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            map.putAll(extraData);
        }
        in.swiggy.android.widget.instamart.item.kit.a.d(map, this.o, BusinessLine.Instamart, 1, 1, 1, 1, this.n);
        AnalyticsData analyticsData2 = this.s;
        if (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) {
            screenName = "-";
        }
        AnalyticsData analyticsData3 = this.s;
        if (analyticsData3 == null || (value = analyticsData3.getValue()) == null) {
            value = "-";
        }
        AnalyticsData analyticsData4 = this.s;
        in.swiggy.android.analytics.gtm.c cVarS = this.f52591l.s(screenName, str, value, 9999, analyticsData4 != null ? analyticsData4.getContext() : null, map);
        int i2 = b.f52582a[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f52591l;
        if (i2 == 1) {
            aVar.a(cVarS);
        } else if (i2 == 2) {
            aVar.d(cVarS);
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    public final void S3(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, AnalyticsData analyticsData) {
        String impressionObjectName;
        this.t = str;
        this.u = str2;
        this.v = str3;
        if (str4 == null) {
            str4 = "";
        }
        this.w.f(str4);
        this.x.f(str5);
        if (str6 == null) {
            str6 = "";
        }
        this.y.f(str6);
        if (str7 == null) {
            str7 = "";
        }
        this.z.f(str7);
        this.s = analyticsData;
        this.A.f(z);
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            return;
        }
        R3(EventType.IMPRESSION, impressionObjectName);
    }
}
