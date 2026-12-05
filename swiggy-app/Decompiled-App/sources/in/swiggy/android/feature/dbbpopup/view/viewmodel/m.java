package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.MetaInfo;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import in.swiggy.android.tejas.feature.listing.removefilter.model.HighlightedTextType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class m implements in.swiggy.android.mvvm.base.a {
    public final in.swiggy.android.dls.bottomhalfcards.c A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f48465a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.feature.dbbpopup.datamodel.i f48466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.functions.c f48467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f48468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f48469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f48470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f48471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f48472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableArrayList f48473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f48474k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f48475l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f48476m;
    public final ObservableInt n;
    public final ObservableInt o;
    public final ObservableInt p;
    public final ObservableInt q;
    public final ObservableInt r;
    public final ObservableInt s;
    public final String t;
    public final in.swiggy.android.dls.imageloading.h u;
    public final in.swiggy.android.dls.imageloading.g v;
    public final ObservableInt w;
    public final ObservableFloat x;
    public final ObservableFloat y;
    public final in.swiggy.android.feature.dbbpopup.view.adapter.e z;

    public m(Context context, int i2, in.swiggy.android.feature.dbbpopup.datamodel.i iVar, kotlin.jvm.functions.c cVar, Function0 function0) {
        int i3;
        String link;
        String text;
        String string;
        context.getClass();
        iVar.getClass();
        function0.getClass();
        this.f48465a = context;
        this.b = i2;
        this.f48466c = iVar;
        this.f48467d = cVar;
        ObservableInt observableInt = new ObservableInt();
        this.f48468e = observableInt;
        ObservableInt observableInt2 = new ObservableInt();
        this.f48469f = observableInt2;
        this.f48470g = new ObservableField();
        this.f48471h = new ObservableField();
        this.f48472i = new ObservableField();
        this.f48473j = new ObservableArrayList();
        this.f48474k = new ObservableField();
        this.f48475l = new ObservableField();
        this.f48476m = new ObservableInt(0);
        this.n = new ObservableInt(0);
        this.o = new ObservableInt(0);
        this.p = new ObservableInt(8);
        this.q = new ObservableInt(8);
        this.r = new ObservableInt(8);
        this.s = new ObservableInt(8);
        in.swiggy.android.dls.imageloading.e eVar = iVar.f48332a;
        this.t = eVar.f45173a;
        this.u = eVar.b;
        this.v = eVar.f45174c;
        this.w = new ObservableInt(8);
        this.x = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.y = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.z = new in.swiggy.android.feature.dbbpopup.view.adapter.e(context, new OfferBundlesItemViewModel$longPressHandler$1(0, this, m.class, "onLongPress", "onLongPress()V", 0), new OfferBundlesItemViewModel$longPressHandler$2(0, this, m.class, "onLongPressRelease", "onLongPressRelease()V", 0));
        this.A = new in.swiggy.android.dls.bottomhalfcards.c(2, function0, this);
        BannerType bannerType = iVar.f48338h;
        if (bannerType == null) {
            i3 = -1;
        } else {
            try {
                i3 = l.f48464a[bannerType.ordinal()];
            } catch (Exception unused) {
                this.w.f(8);
            }
        }
        int dimension = (int) (i3 == 1 ? context.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_64dp) : context.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_32dp));
        observableInt.f(dimension);
        observableInt2.f(dimension);
        ObservableInt observableInt3 = this.p;
        try {
            in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar = this.f48466c.b;
            if (StringsKt.T(gVar.a())) {
                observableInt3.f(8);
            } else {
                ObservableField observableField = this.f48470g;
                try {
                    string = Html.fromHtml(gVar.a(), 0).toString();
                } catch (Exception unused2) {
                    string = null;
                }
                observableField.f(string == null ? "" : string);
                observableInt3.f(0);
                this.f48476m.f(Color.parseColor(gVar.b().a()));
            }
        } catch (Exception unused3) {
            observableInt3.f(8);
        }
        ObservableInt observableInt4 = this.q;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar2 = this.f48466c.f48333c;
        if (gVar2 != null) {
            try {
                a(gVar2.a(), gVar2.b());
            } catch (Exception unused4) {
                observableInt4.f(8);
            }
        } else {
            observableInt4.f(8);
        }
        ObservableInt observableInt5 = this.r;
        List list = this.f48466c.f48335e;
        if (list.isEmpty()) {
            observableInt5.f(8);
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f48473j.add(new n((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) it.next()));
            }
            observableInt5.f(0);
        }
        CTAInfo cTAInfo = this.f48466c.f48334d;
        ObservableInt observableInt6 = this.s;
        try {
            if (cTAInfo != null) {
                MetaInfo metaInfo = cTAInfo.getMetaInfo();
                String ctaTextColor = metaInfo != null ? metaInfo.getCtaTextColor() : null;
                MetaInfo metaInfo2 = cTAInfo.getMetaInfo();
                String ctaBgColor = metaInfo2 != null ? metaInfo2.getCtaBgColor() : null;
                if (ctaBgColor == null || (link = cTAInfo.getLink()) == null || StringsKt.T(link) || (text = cTAInfo.getText()) == null || StringsKt.T(text)) {
                    observableInt6.f(8);
                } else {
                    this.f48474k.f(cTAInfo.getText());
                    this.o.f(Color.parseColor(ctaTextColor));
                    this.n.f(Color.parseColor(ctaBgColor));
                    observableInt6.f(0);
                }
            } else {
                observableInt6.f(8);
            }
        } catch (Exception unused5) {
            observableInt6.f(8);
        }
        StringBuilder sb = new StringBuilder();
        String str = (String) this.f48470g.b;
        if (str != null) {
            sb.append(str);
            sb.append(" ");
        }
        String str2 = (String) this.f48472i.b;
        if (str2 != null) {
            sb.append(str2);
            sb.append(" ");
        }
        this.f48475l.f(sb.toString());
        this.w.f(this.t.length() <= 0 ? 8 : 0);
        ObservableFloat observableFloat = this.y;
        ObservableFloat observableFloat2 = this.x;
        Context context2 = this.f48465a;
        try {
            float dimension2 = context2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_40dp);
            float dimension3 = context2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_12dp);
            float dimension4 = context2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            if (this.w.b == 0) {
                observableFloat2.f(dimension3);
            } else {
                observableFloat2.f(dimension2);
            }
            if (this.p.b == 0) {
                observableFloat.f(dimension4);
            } else {
                observableFloat.f(dimension3);
            }
        } catch (Exception unused6) {
            observableFloat2.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
    }

    public final void a(String str, in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h hVar) {
        boolean zT = StringsKt.T(str);
        ObservableInt observableInt = this.q;
        if (zT) {
            observableInt.f(8);
            return;
        }
        int color = Color.parseColor(hVar.a());
        int iArgb = Color.argb(115, Color.red(color), Color.green(color), Color.blue(color));
        in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
        HighlightedTextType highlightedTextType = HighlightedTextType.Strikethrough;
        gVar.getClass();
        ArrayList arrayListB = in.swiggy.android.tejas.utils.g.b(str, "<s>", "</s>", highlightedTextType);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayListB.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar2 = (in.swiggy.android.tejas.feature.listing.removefilter.model.h) next;
            int length = spannableStringBuilder.length();
            if (hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.g) {
                spannableStringBuilder.append((CharSequence) ((in.swiggy.android.tejas.feature.listing.removefilter.model.g) hVar2).a());
                spannableStringBuilder.setSpan(new ForegroundColorSpan(iArgb), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new StrikethroughSpan(), length, spannableStringBuilder.length(), 33);
            } else {
                sb.append(hVar2.a());
                spannableStringBuilder.append((CharSequence) hVar2.a());
                spannableStringBuilder.setSpan(new ForegroundColorSpan(color), length, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new androidx.compose.ui.text.android.style.l(androidx.core.content.res.m.a(this.f48465a, in.swiggy.android.dls.j.gilroy_black), 2), length, spannableStringBuilder.length(), 33);
            }
        }
        this.f48472i.f(sb.toString());
        this.f48471h.f(spannableStringBuilder);
        observableInt.f(0);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
