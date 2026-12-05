package in.swiggy.android.mxn.usecase;

import android.content.Context;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.grid.model.footer.FooterEntity;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f60072a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f60073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f60074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f60075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f60076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f60077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f60078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f60079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f60080j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f60081k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f60082l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f60083m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableField p;

    public a(GridEntity gridEntity, j jVar, BusinessLine businessLine, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        CTA cta;
        CtaMetaInfo meta;
        String ctaBgColor;
        Padding padding;
        Padding padding2;
        Padding padding3;
        Padding padding4;
        CTA cta2;
        CtaMetaInfo meta2;
        String ctaBorderColor;
        CTA cta3;
        CtaMetaInfo meta3;
        CTA cta4;
        CTA cta5;
        CtaMetaInfo meta4;
        gridEntity.getClass();
        jVar.getClass();
        businessLine.getClass();
        kVar.getClass();
        cVar.getClass();
        this.f60072a = jVar;
        this.b = kVar;
        ObservableField observableField = new ObservableField("");
        this.f60073c = observableField;
        ObservableField observableField2 = new ObservableField("");
        this.f60074d = observableField2;
        ObservableField observableField3 = new ObservableField("");
        this.f60075e = observableField3;
        Boolean bool = Boolean.FALSE;
        ObservableField observableField4 = new ObservableField(bool);
        this.f60076f = observableField4;
        ObservableField observableField5 = new ObservableField(bool);
        this.f60077g = observableField5;
        ObservableField observableField6 = new ObservableField(bool);
        this.f60078h = observableField6;
        ObservableField observableField7 = new ObservableField("");
        this.f60079i = observableField7;
        ObservableField observableField8 = new ObservableField("");
        this.f60080j = observableField8;
        ObservableField observableField9 = new ObservableField();
        this.f60081k = observableField9;
        ObservableField observableField10 = new ObservableField();
        this.f60082l = observableField10;
        ObservableField observableField11 = new ObservableField(0);
        this.f60083m = observableField11;
        ObservableField observableField12 = new ObservableField(0);
        this.n = observableField12;
        ObservableField observableField13 = new ObservableField(0);
        this.o = observableField13;
        ObservableField observableField14 = new ObservableField(0);
        this.p = observableField14;
        FooterEntity footer = gridEntity.getData().getFooter();
        String ctaTextColor = null;
        List<String> leadingAssetIds = (footer == null || (cta5 = footer.getCta()) == null || (meta4 = cta5.getMeta()) == null) ? null : meta4.getLeadingAssetIds();
        String str = leadingAssetIds != null ? (String) CollectionsKt.W(0, leadingAssetIds) : null;
        String str2 = leadingAssetIds != null ? (String) CollectionsKt.W(1, leadingAssetIds) : null;
        String str3 = leadingAssetIds != null ? (String) CollectionsKt.W(2, leadingAssetIds) : null;
        String strA = str != null ? a(businessLine, str) : null;
        String strA2 = str2 != null ? a(businessLine, str2) : null;
        String strA3 = str3 != null ? a(businessLine, str3) : null;
        observableField.f(strA);
        observableField2.f(strA2);
        observableField3.f(strA3);
        observableField4.f(Boolean.valueOf(strA != null));
        observableField5.f(Boolean.valueOf(strA2 != null));
        observableField6.f(Boolean.valueOf(strA3 != null));
        FooterEntity footer2 = gridEntity.getData().getFooter();
        observableField7.f((footer2 == null || (cta4 = footer2.getCta()) == null) ? null : cta4.getText());
        FooterEntity footer3 = gridEntity.getData().getFooter();
        if (footer3 != null && (cta3 = footer3.getCta()) != null && (meta3 = cta3.getMeta()) != null) {
            ctaTextColor = meta3.getCtaTextColor();
        }
        observableField8.f(ctaTextColor);
        FooterEntity footer4 = gridEntity.getData().getFooter();
        if (footer4 != null && (cta2 = footer4.getCta()) != null && (meta2 = cta2.getMeta()) != null && (ctaBorderColor = meta2.getCtaBorderColor()) != null) {
            observableField10.f(ctaBorderColor);
        }
        FooterEntity footer5 = gridEntity.getData().getFooter();
        float right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float top = (footer5 == null || (padding4 = footer5.getPadding()) == null) ? 0.0f : padding4.getTop();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a;
        observableField11.f(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(top, context)));
        FooterEntity footer6 = gridEntity.getData().getFooter();
        observableField12.f(Integer.valueOf(com.google.android.play.core.appupdate.b.Q((footer6 == null || (padding3 = footer6.getPadding()) == null) ? 0.0f : padding3.getBottom(), context)));
        FooterEntity footer7 = gridEntity.getData().getFooter();
        observableField13.f(Integer.valueOf(com.google.android.play.core.appupdate.b.Q((footer7 == null || (padding2 = footer7.getPadding()) == null) ? 0.0f : padding2.getLeft(), context)));
        FooterEntity footer8 = gridEntity.getData().getFooter();
        if (footer8 != null && (padding = footer8.getPadding()) != null) {
            right = padding.getRight();
        }
        observableField14.f(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(right, context)));
        FooterEntity footer9 = gridEntity.getData().getFooter();
        if (footer9 == null || (cta = footer9.getCta()) == null || (meta = cta.getMeta()) == null || (ctaBgColor = meta.getCtaBgColor()) == null) {
            return;
        }
        observableField9.f(ctaBgColor);
    }

    public final String a(BusinessLine businessLine, String str) {
        in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(this.f60072a, businessLine, null, null, false, false, 1020);
        int i2 = g.dimen_28dp;
        k kVar = this.b;
        return aVarA.b(kVar.n(i2), kVar.n(g.dimen_28dp), str);
    }
}
