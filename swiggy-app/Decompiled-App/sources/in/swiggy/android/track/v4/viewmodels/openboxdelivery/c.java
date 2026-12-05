package in.swiggy.android.track.v4.viewmodels.openboxdelivery;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.ui.view.f;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.openboxdelivery.models.StylizedText;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {
    public Drawable A;
    public Drawable B;
    public Drawable C;
    public final Lazy D;
    public final int E;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.openboxdelivery.models.b f67579d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f67581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f67582g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f67583h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67584i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67585j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f67586k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f67587l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f67588m;
    public final ObservableBoolean n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;
    public final ObservableBoolean t;
    public final HashMap u;
    public final AnalyticsData v;
    public boolean w;
    public Drawable x;
    public Drawable y;
    public Drawable z;

    public c(in.swiggy.android.tejas.feature.openboxdelivery.models.b bVar, String str, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, i iVar, j jVar, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.analytics.interfaces.a aVar2) {
        bVar.getClass();
        str.getClass();
        cVar.getClass();
        kVar.getClass();
        iVar.getClass();
        jVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f67579d = bVar;
        this.f67580e = cVar;
        this.f67581f = kVar;
        this.f67582g = iVar;
        this.f67583h = jVar;
        this.f67584i = aVar;
        this.f67585j = aVar2;
        this.f67586k = new ObservableField();
        this.f67587l = new ObservableBoolean(false);
        this.f67588m = new ObservableField();
        this.n = new ObservableBoolean(false);
        this.o = new ObservableField();
        this.p = new ObservableField();
        this.q = new ObservableField();
        this.r = new ObservableField(Boolean.FALSE);
        this.s = new ObservableField();
        this.t = new ObservableBoolean(false);
        this.u = p0.e(new Pair("widgetId", str));
        this.v = bVar.a();
        this.D = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 25));
        this.E = kVar.n(g.dimen_12dp);
    }

    public final void R3(StylizedText stylizedText, Function1 function1, Function1 function2) {
        String endImageId;
        String startImageId;
        String startImageId2 = stylizedText != null ? stylizedText.getStartImageId() : null;
        boolean z = true;
        boolean z2 = startImageId2 == null || startImageId2.length() == 0;
        String endImageId2 = stylizedText != null ? stylizedText.getEndImageId() : null;
        if (endImageId2 != null && endImageId2.length() != 0) {
            z = false;
        }
        if (z2 && z) {
            return;
        }
        in.swiggy.android.dls.imageloading.a aVar = (in.swiggy.android.dls.imageloading.a) this.D.getF87262a();
        h hVar = aVar.f45171a;
        in.swiggy.android.dls.imageloading.c cVar = aVar.b;
        int i2 = 21;
        int i3 = this.E;
        String str = "";
        if (!z2) {
            if (stylizedText == null || (startImageId = stylizedText.getStartImageId()) == null) {
                startImageId = "";
            }
            cVar.R(hVar.b(i3, i3, startImageId), new in.swiggy.android.web.intentChooser.a(i2, this, new in.swiggy.android.mvvm.lifecycle.b(3, function1)));
        }
        if (z) {
            return;
        }
        if (stylizedText != null && (endImageId = stylizedText.getEndImageId()) != null) {
            str = endImageId;
        }
        cVar.R(hVar.b(i3, i3, str), new in.swiggy.android.web.intentChooser.a(i2, this, new in.swiggy.android.mvvm.lifecycle.b(4, function2)));
    }

    public final void S3() {
        Drawable drawable = this.B;
        Drawable drawable2 = this.C;
        in.swiggy.android.tejas.feature.openboxdelivery.models.b bVar = this.f67579d;
        StylizedText stylizedTextE = bVar.e();
        e eVar = new e();
        int i2 = this.E;
        if (drawable != null) {
            drawable.setBounds(0, 0, i2, i2);
            eVar.d(new f(drawable, 1), null, 33);
            eVar.i(" ");
        }
        if (stylizedTextE != null) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f(eVar, stylizedTextE);
        }
        if (drawable2 != null) {
            eVar.i(" ");
            drawable2.setBounds(0, 0, i2, i2);
            eVar.d(new f(drawable2, 1), null, 33);
        }
        if (bVar.f() instanceof in.swiggy.android.tejas.feature.openboxdelivery.models.a.b) {
            eVar.f();
        }
        this.q.f(eVar);
    }

    public final void T3() {
        Drawable drawable = this.z;
        Drawable drawable2 = this.A;
        StylizedText stylizedTextH = this.f67579d.h();
        e eVar = new e();
        int i2 = this.E;
        if (drawable != null) {
            drawable.setBounds(0, 0, i2, i2);
            eVar.d(new f(drawable, 1), null, 33);
            eVar.i(" ");
        }
        if (stylizedTextH != null) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f(eVar, stylizedTextH);
        }
        if (drawable2 != null) {
            eVar.i(" ");
            drawable2.setBounds(0, 0, i2, i2);
            eVar.d(new f(drawable2, 1), null, 33);
        }
        this.p.f(eVar);
    }

    public final void U3() {
        Drawable drawable = this.x;
        Drawable drawable2 = this.y;
        StylizedText stylizedTextI = this.f67579d.i();
        e eVar = new e();
        int i2 = this.E;
        if (drawable != null) {
            drawable.setBounds(0, 0, i2, i2);
            eVar.d(new f(drawable, 1), null, 33);
            eVar.i(" ");
        }
        if (stylizedTextI != null) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f(eVar, stylizedTextI);
        }
        if (drawable2 != null) {
            eVar.i(" ");
            drawable2.setBounds(0, 0, i2, i2);
            eVar.d(new f(drawable2, 1), null, 33);
        }
        this.o.f(eVar);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x010d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.ArrayList] */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        StylizedText stylizedTextA;
        String screenName;
        String value;
        String strB0;
        String body;
        ?? C;
        in.swiggy.android.tejas.feature.openboxdelivery.models.b bVar = this.f67579d;
        String strB = bVar.b();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f67580e;
        HashMap map = this.u;
        this.f67586k.f(in.swiggy.android.commons.utils.contextservice.c.a(cVar, strB, map));
        String strB2 = bVar.b();
        final int i2 = 0;
        final int i3 = 1;
        this.f67587l.f(!(strB2 == null || strB2.length() == 0));
        int iN = this.f67581f.n(g.dimen_48dp);
        this.f67588m.f(in.swiggy.android.commons.utils.contextservice.c.f(this.f67580e, iN, iN, bVar.d(), null, map, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        String strD = bVar.d();
        this.n.f(!(strD == null || strD.length() == 0));
        StylizedText stylizedTextI = bVar.i();
        e eVar = new e();
        if (stylizedTextI != null) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f(eVar, stylizedTextI);
        }
        this.o.f(eVar);
        final int i4 = 4;
        final int i5 = 5;
        R3(bVar.i(), new Function1(this) { // from class: in.swiggy.android.track.v4.viewmodels.openboxdelivery.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i4;
                c cVar2 = this.b;
                Drawable drawable = (Drawable) obj;
                switch (i6) {
                    case 0:
                        drawable.getClass();
                        cVar2.B = drawable;
                        cVar2.S3();
                        break;
                    case 1:
                        drawable.getClass();
                        cVar2.C = drawable;
                        cVar2.S3();
                        break;
                    case 2:
                        drawable.getClass();
                        cVar2.z = drawable;
                        cVar2.T3();
                        break;
                    case 3:
                        drawable.getClass();
                        cVar2.A = drawable;
                        cVar2.T3();
                        break;
                    case 4:
                        drawable.getClass();
                        cVar2.x = drawable;
                        cVar2.U3();
                        break;
                    default:
                        drawable.getClass();
                        cVar2.y = drawable;
                        cVar2.U3();
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1(this) { // from class: in.swiggy.android.track.v4.viewmodels.openboxdelivery.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = i5;
                c cVar2 = this.b;
                Drawable drawable = (Drawable) obj;
                switch (i6) {
                    case 0:
                        drawable.getClass();
                        cVar2.B = drawable;
                        cVar2.S3();
                        break;
                    case 1:
                        drawable.getClass();
                        cVar2.C = drawable;
                        cVar2.S3();
                        break;
                    case 2:
                        drawable.getClass();
                        cVar2.z = drawable;
                        cVar2.T3();
                        break;
                    case 3:
                        drawable.getClass();
                        cVar2.A = drawable;
                        cVar2.T3();
                        break;
                    case 4:
                        drawable.getClass();
                        cVar2.x = drawable;
                        cVar2.U3();
                        break;
                    default:
                        drawable.getClass();
                        cVar2.y = drawable;
                        cVar2.U3();
                        break;
                }
                return Unit.f87273a;
            }
        });
        StylizedText stylizedTextH = bVar.h();
        e eVar2 = new e();
        if (stylizedTextH != null) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f(eVar2, stylizedTextH);
        }
        this.p.f(eVar2);
        final int i6 = 2;
        final int i7 = 3;
        R3(bVar.h(), new Function1(this) { // from class: in.swiggy.android.track.v4.viewmodels.openboxdelivery.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = i6;
                c cVar2 = this.b;
                Drawable drawable = (Drawable) obj;
                switch (i8) {
                    case 0:
                        drawable.getClass();
                        cVar2.B = drawable;
                        cVar2.S3();
                        break;
                    case 1:
                        drawable.getClass();
                        cVar2.C = drawable;
                        cVar2.S3();
                        break;
                    case 2:
                        drawable.getClass();
                        cVar2.z = drawable;
                        cVar2.T3();
                        break;
                    case 3:
                        drawable.getClass();
                        cVar2.A = drawable;
                        cVar2.T3();
                        break;
                    case 4:
                        drawable.getClass();
                        cVar2.x = drawable;
                        cVar2.U3();
                        break;
                    default:
                        drawable.getClass();
                        cVar2.y = drawable;
                        cVar2.U3();
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1(this) { // from class: in.swiggy.android.track.v4.viewmodels.openboxdelivery.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = i7;
                c cVar2 = this.b;
                Drawable drawable = (Drawable) obj;
                switch (i8) {
                    case 0:
                        drawable.getClass();
                        cVar2.B = drawable;
                        cVar2.S3();
                        break;
                    case 1:
                        drawable.getClass();
                        cVar2.C = drawable;
                        cVar2.S3();
                        break;
                    case 2:
                        drawable.getClass();
                        cVar2.z = drawable;
                        cVar2.T3();
                        break;
                    case 3:
                        drawable.getClass();
                        cVar2.A = drawable;
                        cVar2.T3();
                        break;
                    case 4:
                        drawable.getClass();
                        cVar2.x = drawable;
                        cVar2.U3();
                        break;
                    default:
                        drawable.getClass();
                        cVar2.y = drawable;
                        cVar2.U3();
                        break;
                }
                return Unit.f87273a;
            }
        });
        this.s.f("https://instamart-media-assets.swiggy.com/InstamartAssets/Open%20Box%20Delivery%20/obd-otp-bg_v2.png");
        StylizedText stylizedTextE = bVar.e();
        if (stylizedTextE != null) {
            StylizedText stylizedTextE2 = bVar.e();
            if (stylizedTextE2 == null || (body = stylizedTextE2.getBody()) == null) {
                strB0 = "";
            } else {
                int length = body.length();
                if (length == 0) {
                    C = EmptyList.f87280a;
                } else if (length != 1) {
                    C = new ArrayList(body.length());
                    for (int i8 = 0; i8 < body.length(); i8++) {
                        C.add(Character.valueOf(body.charAt(i8)));
                    }
                } else {
                    C = z.c(Character.valueOf(body.charAt(0)));
                }
                if (C != 0) {
                    strB0 = CollectionsKt.b0((Iterable) C, " ", null, null, null, 62);
                } else {
                    strB0 = "";
                }
            }
            stylizedTextA = StylizedText.a(stylizedTextE, strB0);
        } else {
            stylizedTextA = null;
        }
        e eVar3 = new e();
        if (stylizedTextA != null) {
            in.swiggy.android.restaurantlistingpage.repeatitems.e.f(eVar3, stylizedTextA);
        }
        if (bVar.f() instanceof in.swiggy.android.tejas.feature.openboxdelivery.models.a.b) {
            eVar3.f();
        }
        this.q.f(eVar3);
        StylizedText stylizedTextE3 = bVar.e();
        String body2 = stylizedTextE3 != null ? stylizedTextE3.getBody() : null;
        this.r.f(Boolean.valueOf(!(body2 == null || StringsKt.T(body2))));
        R3(bVar.e(), new Function1(this) { // from class: in.swiggy.android.track.v4.viewmodels.openboxdelivery.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i9 = i2;
                c cVar2 = this.b;
                Drawable drawable = (Drawable) obj;
                switch (i9) {
                    case 0:
                        drawable.getClass();
                        cVar2.B = drawable;
                        cVar2.S3();
                        break;
                    case 1:
                        drawable.getClass();
                        cVar2.C = drawable;
                        cVar2.S3();
                        break;
                    case 2:
                        drawable.getClass();
                        cVar2.z = drawable;
                        cVar2.T3();
                        break;
                    case 3:
                        drawable.getClass();
                        cVar2.A = drawable;
                        cVar2.T3();
                        break;
                    case 4:
                        drawable.getClass();
                        cVar2.x = drawable;
                        cVar2.U3();
                        break;
                    default:
                        drawable.getClass();
                        cVar2.y = drawable;
                        cVar2.U3();
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function1(this) { // from class: in.swiggy.android.track.v4.viewmodels.openboxdelivery.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i9 = i3;
                c cVar2 = this.b;
                Drawable drawable = (Drawable) obj;
                switch (i9) {
                    case 0:
                        drawable.getClass();
                        cVar2.B = drawable;
                        cVar2.S3();
                        break;
                    case 1:
                        drawable.getClass();
                        cVar2.C = drawable;
                        cVar2.S3();
                        break;
                    case 2:
                        drawable.getClass();
                        cVar2.z = drawable;
                        cVar2.T3();
                        break;
                    case 3:
                        drawable.getClass();
                        cVar2.A = drawable;
                        cVar2.T3();
                        break;
                    case 4:
                        drawable.getClass();
                        cVar2.x = drawable;
                        cVar2.U3();
                        break;
                    default:
                        drawable.getClass();
                        cVar2.y = drawable;
                        cVar2.U3();
                        break;
                }
                return Unit.f87273a;
            }
        });
        this.t.f(bVar.g());
        AnalyticsData analyticsData = this.v;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "im_track_v4";
        }
        String str = screenName;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "-";
        }
        String str2 = value;
        String context = analyticsData != null ? analyticsData.getContext() : null;
        this.f67585j.a(this.f67585j.s(str, "obd-otp-impression", str2, 9999, context == null ? "" : context, analyticsData != null ? analyticsData.getExtraData() : null));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.w = true;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        super.onCleared();
    }
}
