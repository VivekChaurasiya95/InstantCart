package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.AccessInfo;
import com.swiggy.presentation.dinersone.v1.ScanBox;
import com.swiggy.presentation.dinersone.v1.ScanWidget;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.ScanBoxEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.ScanWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget.ScanWidgetEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B5\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/ScanWidgetTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/ScanWidget;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanWidgetEntity;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/ScanBoxTransformer;", "scanBoxTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/AccessInfoTransformer;", "accessInfoTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/ScanBoxTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/AccessInfoTransformer;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/ScanWidget;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanWidgetEntity;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/ScanBoxTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/billinput/AccessInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScanWidgetTransformer implements c {

    @NotNull
    private final AccessInfoTransformer accessInfoTransformer;

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final ScanBoxTransformer scanBoxTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public ScanWidgetTransformer(@NotNull g gVar, @NotNull ScanBoxTransformer scanBoxTransformer, @NotNull AccessInfoTransformer accessInfoTransformer, @NotNull c cVar) {
        gVar.getClass();
        scanBoxTransformer.getClass();
        accessInfoTransformer.getClass();
        cVar.getClass();
        this.textInfoV2Transformer = gVar;
        this.scanBoxTransformer = scanBoxTransformer;
        this.accessInfoTransformer = accessInfoTransformer;
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ScanWidgetEntity transform(@NotNull ScanWidget t) {
        t.getClass();
        if (Intrinsics.e(t, new ScanWidget(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        g gVar = this.textInfoV2Transformer;
        TextInfo text = t.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(text);
        g gVar2 = this.textInfoV2Transformer;
        TextInfo subtext = t.getSubtext();
        if (subtext == null) {
            subtext = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(subtext);
        ScanBoxTransformer scanBoxTransformer = this.scanBoxTransformer;
        ScanBox scan_box = t.getScan_box();
        if (scan_box == null) {
            scan_box = new ScanBox(null, null, null, null, 15, null);
        }
        ScanBoxEntity scanBoxEntityTransform = scanBoxTransformer.transform(scan_box);
        AccessInfoTransformer accessInfoTransformer = this.accessInfoTransformer;
        AccessInfo error_state = t.getError_state();
        if (error_state == null) {
            error_state = new AccessInfo(null, null, null, null, 15, null);
        }
        ScanWidgetData scanWidgetData = new ScanWidgetData(textInfoV2Transform, textInfoV2Transform2, scanBoxEntityTransform, accessInfoTransformer.transform(error_state));
        c cVar = this.analyticsTransformer;
        Analytics analytics = t.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new ScanWidgetEntity(scanWidgetData, (AnalyticsData) cVar.transform(analytics));
    }
}
