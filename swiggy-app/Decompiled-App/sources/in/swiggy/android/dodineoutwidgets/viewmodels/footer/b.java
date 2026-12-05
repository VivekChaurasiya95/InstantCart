package in.swiggy.android.dodineoutwidgets.viewmodels.footer;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.ctalist.CtaListEntity;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {
    public final Lazy A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f46765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f46766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f46767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f46768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f46769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.accounts.fragmentservices.impl.e f46770i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f46771j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f46772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f46773l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f46774m;
    public final ObservableInt n;
    public final ObservableBoolean o;
    public final ObservableBoolean p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;
    public String t;
    public String u;
    public CTA v;
    public CTA w;
    public CtaListEntity x;
    public HashMap y;
    public final Lazy z;

    public b(k kVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.listingkit.interfaces.k kVar2, j jVar, i iVar, in.swiggy.android.accounts.fragmentservices.impl.e eVar) {
        kVar.getClass();
        aVar.getClass();
        kVar2.getClass();
        jVar.getClass();
        iVar.getClass();
        this.f46765d = kVar;
        this.f46766e = aVar;
        this.f46767f = kVar2;
        this.f46768g = jVar;
        this.f46769h = iVar;
        this.f46770i = eVar;
        final int i2 = 0;
        this.f46772k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.footer.a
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
                        return j.a(bVar.f46768g, BusinessLine.Dineout, null, null, false, false, 1022);
                    case 1:
                        return i.b(bVar.f46769h, BucketKey$BucketKeyValue.PASSIVE, null, 2);
                    case 2:
                        return Integer.valueOf(bVar.f46765d.n(in.swiggy.android.dodineoutwidgets.b.dineout_rdp_footer_height));
                    default:
                        return Integer.valueOf(bVar.f46765d.n(g.dimen_20dp));
                }
            }
        });
        this.f46773l = new MutableLiveData();
        final int i3 = 1;
        this.f46774m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.footer.a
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
                        return j.a(bVar.f46768g, BusinessLine.Dineout, null, null, false, false, 1022);
                    case 1:
                        return i.b(bVar.f46769h, BucketKey$BucketKeyValue.PASSIVE, null, 2);
                    case 2:
                        return Integer.valueOf(bVar.f46765d.n(in.swiggy.android.dodineoutwidgets.b.dineout_rdp_footer_height));
                    default:
                        return Integer.valueOf(bVar.f46765d.n(g.dimen_20dp));
                }
            }
        });
        this.n = new ObservableInt(0);
        this.o = new ObservableBoolean(false);
        this.p = new ObservableBoolean(false);
        this.q = new ObservableField();
        this.r = new ObservableField();
        this.s = new ObservableField();
        this.t = "";
        this.u = "";
        final int i4 = 2;
        this.z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.footer.a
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
                        return j.a(bVar.f46768g, BusinessLine.Dineout, null, null, false, false, 1022);
                    case 1:
                        return i.b(bVar.f46769h, BucketKey$BucketKeyValue.PASSIVE, null, 2);
                    case 2:
                        return Integer.valueOf(bVar.f46765d.n(in.swiggy.android.dodineoutwidgets.b.dineout_rdp_footer_height));
                    default:
                        return Integer.valueOf(bVar.f46765d.n(g.dimen_20dp));
                }
            }
        });
        final int i5 = 3;
        this.A = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dodineoutwidgets.viewmodels.footer.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        return j.a(bVar.f46768g, BusinessLine.Dineout, null, null, false, false, 1022);
                    case 1:
                        return i.b(bVar.f46769h, BucketKey$BucketKeyValue.PASSIVE, null, 2);
                    case 2:
                        return Integer.valueOf(bVar.f46765d.n(in.swiggy.android.dodineoutwidgets.b.dineout_rdp_footer_height));
                    default:
                        return Integer.valueOf(bVar.f46765d.n(g.dimen_20dp));
                }
            }
        });
    }

    public static void S3(b bVar, CtaListEntity ctaListEntity, String str, String str2, in.swiggy.android.dodineoutwidgets.viewmodels.f fVar, String str3, String str4, int i2) {
        if ((i2 & 8) != 0) {
            fVar = null;
        }
        if ((i2 & 32) != 0) {
            str3 = "";
        }
        if ((i2 & 64) != 0) {
            str4 = "";
        }
        ObservableBoolean observableBoolean = bVar.p;
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        bVar.x = ctaListEntity;
        List<CTA> cta = ctaListEntity.getData().getCta();
        bVar.t = str;
        bVar.u = str2;
        bVar.y = null;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = bVar.f46770i;
        eVar.getClass();
        eVar.f29599d = str3;
        eVar.f29600e = str4;
        ObservableBoolean observableBoolean2 = bVar.o;
        observableBoolean2.f(!cta.isEmpty());
        bVar.n.f(observableBoolean2.b ? ((Number) bVar.z.getF87262a()).intValue() : 0);
        bVar.v = (CTA) CollectionsKt.W(0, cta);
        bVar.w = (CTA) CollectionsKt.W(1, cta);
        bVar.q.f(bVar.T3(bVar.v));
        bVar.r.f(bVar.T3(bVar.w));
        ObservableField observableField = bVar.s;
        if (fVar != null) {
            observableField.f(fVar.F0());
            observableBoolean.f(true);
        } else {
            observableField.f(null);
            observableBoolean.f(false);
        }
        eVar.P(ctaListEntity.getData().getAnalyticsData(), bVar.v, str, str2);
        eVar.P(null, bVar.w, str, str2);
    }

    public final void R3(CTA cta) {
        CtaListData data;
        String link;
        AnalyticsData analyticsData = null;
        String link2 = cta != null ? cta.getLink() : null;
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.f46766e).T();
        in.swiggy.android.listingkit.interfaces.k kVar = this.f46767f;
        if (zT) {
            if (Intrinsics.e(cta != null ? cta.getType() : null, "disabled")) {
                ToolTipInfoEntity tooltip = cta.getTooltip();
                this.f46773l.postValue(tooltip != null ? tooltip.getText() : null);
            } else if (link2 != null && link2.length() != 0) {
                in.swiggy.android.listingkit.interfaces.k.v(kVar, "deeplink", link2, null, 4);
            }
        } else {
            in.swiggy.android.listingkit.interfaces.k.v(kVar, "login", null, null, 6);
        }
        CTA cta2 = this.w;
        if (cta2 != null && (link = cta2.getLink()) != null && link.length() == 0) {
            in.swiggy.android.analytics.newrelic.b bVar = this.f46771j;
            if (bVar == null) {
                Intrinsics.l("newrelicUtils");
                throw null;
            }
            bVar.a("cta_exception", p0.i(new Pair("screenName", this.u), new Pair("event_book_cta", cta2)));
        }
        String str = this.t;
        String str2 = this.u;
        CtaListEntity ctaListEntity = this.x;
        if (ctaListEntity != null && (data = ctaListEntity.getData()) != null) {
            analyticsData = data.getAnalyticsData();
        }
        this.f46770i.O(cta, str, str2, analyticsData, this.y);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4  */
    public final f T3(CTA cta) {
        String str;
        ButtonType buttonType;
        String ctaImage;
        if (cta == null) {
            return null;
        }
        CtaMetaInfo meta = cta.getMeta();
        String lottieUrl = meta != null ? meta.getLottieUrl() : null;
        String str2 = lottieUrl == null ? "" : lottieUrl;
        boolean z = !StringsKt.T(str2);
        CtaMetaInfo meta2 = cta.getMeta();
        if (meta2 == null || (ctaImage = meta2.getCtaImage()) == null) {
            str = "";
        } else {
            h hVar = (h) this.f46772k.getF87262a();
            Lazy lazy = this.A;
            String strB = hVar.b(((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), ctaImage);
            if (strB == null) {
                str = "";
            } else {
                str = strB;
            }
        }
        int i2 = com.facebook.appevents.j.C(Boolean.valueOf(StringsKt.T(str))) ? 8388627 : 17;
        String type = cta.getType();
        if (type != null) {
            switch (type) {
                case "secondary":
                    buttonType = ButtonType.Secondary;
                    break;
                case "primary":
                    buttonType = ButtonType.Primary;
                    break;
                case "disabled":
                    buttonType = ButtonType.Tertiary;
                    break;
                case "positive":
                    buttonType = ButtonType.Positive;
                    break;
                default:
                    buttonType = ButtonType.Positive;
                    break;
            }
        } else {
            buttonType = ButtonType.Positive;
        }
        ButtonType buttonType2 = buttonType;
        String text = cta.getText();
        return new f(new in.swiggy.android.dls.button.c(buttonType2, text == null ? "" : text, cta.getSubText(), null, !Intrinsics.e(cta.getType(), "disabled"), cta.getStrikethroughText(), 128), str2, z, i2, str);
    }
}
