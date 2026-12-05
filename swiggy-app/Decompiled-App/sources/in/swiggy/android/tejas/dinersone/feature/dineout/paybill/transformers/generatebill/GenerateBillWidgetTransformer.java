package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.generatebill;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.ButtonStyle;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FloatingProgressButton;
import com.swiggy.gandalf.widgets.v2.FloatingProgressButtonVariant;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.GenerateBillPendingStateConfig;
import com.swiggy.presentation.dinersone.v1.GenerateBillState;
import com.swiggy.presentation.dinersone.v1.GenerateBillStateRenderConfig;
import com.swiggy.presentation.dinersone.v1.GenerateBillStateRenderConfigDescription;
import com.swiggy.presentation.dinersone.v1.GenerateBillWidget;
import com.swiggy.presentation.dinersone.v1.PollingConfig;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingButton;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingButtonMeta;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingButtonStyle;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingProgressButtonData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingProgressButtonMode;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFloatingProgressStrokeConfig;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillFlowConfig;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillPollingConfig;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetState;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetStateConfig;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetStateDescription;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.o0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 >2\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001:\u0001>Ba\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0001\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0016\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u0016\u0010\u001aJ\u0013\u0010\u0016\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u0016\u0010\u001dJ\u0013\u0010\u0016\u001a\u00020\u001f*\u00020\u001eH\u0002¢\u0006\u0004\b\u0016\u0010 J\u0013\u0010\u0016\u001a\u00020\"*\u00020!H\u0002¢\u0006\u0004\b\u0016\u0010#J\u0013\u0010\u0016\u001a\u00020%*\u00020$H\u0002¢\u0006\u0004\b\u0016\u0010&J\u0013\u0010\u0016\u001a\u00020(*\u00020'H\u0002¢\u0006\u0004\b\u0016\u0010)J\u0013\u0010\u0016\u001a\u00020+*\u00020*H\u0002¢\u0006\u0004\b\u0016\u0010,J\u0015\u0010\u0016\u001a\u00020.*\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b\u0016\u0010/J\u0013\u00101\u001a\u00020.*\u000200H\u0002¢\u0006\u0004\b1\u00102J\u0015\u0010\u0016\u001a\u000204*\u0004\u0018\u000103H\u0002¢\u0006\u0004\b\u0016\u00105J\u0015\u0010\u0016\u001a\u000207*\u0004\u0018\u000106H\u0002¢\u0006\u0004\b\u0016\u00108J\u0019\u0010:\u001a\u0004\u0018\u00010\u00032\u0006\u00109\u001a\u00020\u0002H\u0016¢\u0006\u0004\b:\u0010;R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010<R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010=R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010<R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010<¨\u0006?"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/generatebill/GenerateBillWidgetTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillWidget;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetEntity;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "containerStyleV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "Lin/swiggy/android/tejas/commons/events/grid/model/BackgroundDetailsV2;", "backgroundDetailsV2Transformer", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "Lcom/swiggy/presentation/dinersone/v1/PollingConfig;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPollingConfig;", "toData", "(Lcom/swiggy/presentation/dinersone/v1/PollingConfig;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPollingConfig;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillPendingStateConfig;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPendingStateConfig;", "(Lcom/swiggy/presentation/dinersone/v1/GenerateBillPendingStateConfig;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPendingStateConfig;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillStateRenderConfig;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetStateConfig;", "(Lcom/swiggy/presentation/dinersone/v1/GenerateBillStateRenderConfig;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetStateConfig;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillStateRenderConfigDescription;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetStateDescription;", "(Lcom/swiggy/presentation/dinersone/v1/GenerateBillStateRenderConfigDescription;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetStateDescription;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonData;", "(Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonData;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressStrokeConfig;", "(Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$StrokeConfig;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressStrokeConfig;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$Button;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButton;", "(Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$Button;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButton;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$ButtonMeta;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonMeta;", "(Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButton$ButtonMeta;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonMeta;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetState;", "(Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetState;", "", "toGenerateBillWidgetState", "(Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetState;", "Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonMode;", "(Lcom/swiggy/gandalf/widgets/v2/FloatingProgressButtonVariant;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonMode;", "Lcom/swiggy/gandalf/widgets/v2/ButtonStyle;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonStyle;", "(Lcom/swiggy/gandalf/widgets/v2/ButtonStyle;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonStyle;", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/GenerateBillWidget;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GenerateBillWidgetTransformer implements c {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int DEFAULT_MAX_PROGRESS = 100;

    @Deprecated
    public static final int DEFAULT_STROKE_WIDTH = 4;

    @NotNull
    private final c analyticsTransformer;

    @NotNull
    private final c backgroundDetailsV2Transformer;

    @NotNull
    private final c containerStyleV2Transformer;

    @NotNull
    private final c ctaTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/generatebill/GenerateBillWidgetTransformer$Companion;", "", "<init>", "()V", "DEFAULT_STROKE_WIDTH", "", "DEFAULT_MAX_PROGRESS", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public GenerateBillWidgetTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull g gVar, @NotNull c cVar3, @NotNull c cVar4) {
        cVar.getClass();
        cVar2.getClass();
        gVar.getClass();
        cVar3.getClass();
        cVar4.getClass();
        this.containerStyleV2Transformer = cVar;
        this.backgroundDetailsV2Transformer = cVar2;
        this.textInfoV2Transformer = gVar;
        this.ctaTransformer = cVar3;
        this.analyticsTransformer = cVar4;
    }

    private final GenerateBillFloatingProgressButtonData toData(FloatingProgressButton floatingProgressButton) {
        FloatingProgressButton.StrokeConfig stroke_config = floatingProgressButton.getStroke_config();
        GenerateBillFloatingProgressStrokeConfig data = stroke_config != null ? toData(stroke_config) : null;
        c cVar = this.ctaTransformer;
        Cta cta = floatingProgressButton.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        g gVar = this.textInfoV2Transformer;
        TextInfo text = floatingProgressButton.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(text);
        float time = floatingProgressButton.getTime();
        int min_progress = floatingProgressButton.getMin_progress();
        Integer numValueOf = Integer.valueOf(floatingProgressButton.getMax_progress());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 100;
        String center_icon = floatingProgressButton.getCenter_icon();
        Integer numValueOf2 = Integer.valueOf(floatingProgressButton.getDiameter());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        FloatingProgressButton.Button button = floatingProgressButton.getButton();
        GenerateBillFloatingButton data2 = button != null ? toData(button) : null;
        c cVar2 = this.containerStyleV2Transformer;
        ContainerStyle container_style = floatingProgressButton.getContainer_style();
        if (container_style == null) {
            container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        ContainerStyleV2 containerStyleV2 = (ContainerStyleV2) cVar2.transform(container_style);
        GenerateBillFloatingProgressButtonMode data3 = toData(floatingProgressButton.getMode());
        c cVar3 = this.analyticsTransformer;
        Analytics analytics = floatingProgressButton.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new GenerateBillFloatingProgressButtonData(data, cta2, textInfoV2Transform, time, min_progress, iIntValue, center_icon, num, data2, containerStyleV2, data3, (AnalyticsData) cVar3.transform(analytics));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    /* JADX WARN: Code duplicated, block: B:12:0x001e A[RETURN] */
    private final GenerateBillWidgetState toGenerateBillWidgetState(String str) {
        for (GenerateBillWidgetState generateBillWidgetState : GenerateBillWidgetState.values()) {
            if (Intrinsics.e(generateBillWidgetState.getServerValue(), str)) {
                if (generateBillWidgetState == null) {
                    return GenerateBillWidgetState.Invalid;
                }
                return generateBillWidgetState;
            }
        }
        generateBillWidgetState = null;
        if (generateBillWidgetState == null) {
            return GenerateBillWidgetState.Invalid;
        }
        return generateBillWidgetState;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public GenerateBillWidgetEntity transform(@NotNull GenerateBillWidget t) {
        GenerateBillFlowConfig generateBillFlowConfig;
        t.getClass();
        if (Intrinsics.e(t, new GenerateBillWidget(null, null, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        String widget_id = t.getWidget_id();
        c cVar = this.containerStyleV2Transformer;
        ContainerStyle container_style = t.getContainer_style();
        if (container_style == null) {
            container_style = new ContainerStyle(0, 0, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        ContainerStyleV2 containerStyleV2 = (ContainerStyleV2) cVar.transform(container_style);
        c cVar2 = this.backgroundDetailsV2Transformer;
        BackgroundDetails background = t.getBackground();
        if (background == null) {
            background = new BackgroundDetails(null, null, null, null, null, null, null, false, null, null, null, null, 4095, null);
        }
        BackgroundDetailsV2 backgroundDetailsV2 = (BackgroundDetailsV2) cVar2.transform(background);
        com.swiggy.presentation.dinersone.v1.GenerateBillFlowConfig flow_config = t.getFlow_config();
        if (flow_config != null) {
            PollingConfig bill_polling_config = flow_config.getBill_polling_config();
            GenerateBillPollingConfig data = bill_polling_config != null ? toData(bill_polling_config) : null;
            GenerateBillPendingStateConfig pending_state_config = flow_config.getPending_state_config();
            generateBillFlowConfig = new GenerateBillFlowConfig(data, pending_state_config != null ? toData(pending_state_config) : null);
        } else {
            generateBillFlowConfig = null;
        }
        GenerateBillWidgetState data2 = toData(t.getCurrent_state());
        Map<String, GenerateBillStateRenderConfig> states = t.getStates();
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(states.size()));
        Iterator<T> it = states.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(toGenerateBillWidgetState((String) entry.getKey()), entry.getValue());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), toData((GenerateBillStateRenderConfig) entry2.getValue()));
        }
        return new GenerateBillWidgetEntity(new GenerateBillWidgetData(widget_id, containerStyleV2, backgroundDetailsV2, generateBillFlowConfig, data2, linkedHashMap2, false, 64, null), null, 2, null);
    }

    private final in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillPendingStateConfig toData(GenerateBillPendingStateConfig generateBillPendingStateConfig) {
        return new in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillPendingStateConfig(generateBillPendingStateConfig.getTaking_longer_state_after_seconds());
    }

    private final GenerateBillWidgetStateConfig toData(GenerateBillStateRenderConfig generateBillStateRenderConfig) {
        g gVar = this.textInfoV2Transformer;
        TextInfo title = generateBillStateRenderConfig.getTitle();
        if (title == null) {
            title = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(title);
        GenerateBillStateRenderConfigDescription description = generateBillStateRenderConfig.getDescription();
        GenerateBillWidgetStateDescription data = description != null ? toData(description) : null;
        FloatingProgressButton floating_progress_button = generateBillStateRenderConfig.getFloating_progress_button();
        GenerateBillFloatingProgressButtonData data2 = floating_progress_button != null ? toData(floating_progress_button) : null;
        c cVar = this.ctaTransformer;
        Cta navigation = generateBillStateRenderConfig.getNavigation();
        if (navigation == null) {
            navigation = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta = (CTA) cVar.transform(navigation);
        c cVar2 = this.analyticsTransformer;
        Analytics analytics = generateBillStateRenderConfig.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new GenerateBillWidgetStateConfig(textInfoV2Transform, data, data2, cta, (AnalyticsData) cVar2.transform(analytics));
    }

    private final GenerateBillWidgetStateDescription toData(GenerateBillStateRenderConfigDescription generateBillStateRenderConfigDescription) {
        String leading_icon = generateBillStateRenderConfigDescription.getLeading_icon();
        g gVar = this.textInfoV2Transformer;
        TextInfo text = generateBillStateRenderConfigDescription.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new GenerateBillWidgetStateDescription(leading_icon, gVar.transform(text));
    }

    private final GenerateBillPollingConfig toData(PollingConfig pollingConfig) {
        return new GenerateBillPollingConfig(pollingConfig.getExponential_backoff(), pollingConfig.getExponential_backoff_factor(), pollingConfig.getPolling_interval_seconds(), pollingConfig.getMax_attempts());
    }

    private final GenerateBillFloatingProgressStrokeConfig toData(FloatingProgressButton.StrokeConfig strokeConfig) {
        String stroke_default_color = strokeConfig.getStroke_default_color();
        String stroke_progress_color = strokeConfig.getStroke_progress_color();
        Integer numValueOf = Integer.valueOf(strokeConfig.getStroke_width());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        return new GenerateBillFloatingProgressStrokeConfig(stroke_default_color, stroke_progress_color, numValueOf != null ? numValueOf.intValue() : 4);
    }

    private final GenerateBillFloatingButton toData(FloatingProgressButton.Button button) {
        g gVar = this.textInfoV2Transformer;
        TextInfo text = button.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(text);
        Integer numValueOf = Integer.valueOf(button.getCorner_radius());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        FloatingProgressButton.ButtonMeta meta = button.getMeta();
        return new GenerateBillFloatingButton(textInfoV2Transform, numValueOf, meta != null ? toData(meta) : null);
    }

    private final GenerateBillFloatingButtonMeta toData(FloatingProgressButton.ButtonMeta buttonMeta) {
        String icon = buttonMeta.getIcon();
        Float fValueOf = Float.valueOf(buttonMeta.getDismiss_delay());
        if (fValueOf.floatValue() <= b.DEFAULT_ASPECT_RATIO) {
            fValueOf = null;
        }
        return new GenerateBillFloatingButtonMeta(icon, fValueOf, toData(buttonMeta.getStyle()));
    }

    private final GenerateBillWidgetState toData(GenerateBillState generateBillState) {
        if (Intrinsics.e(generateBillState, GenerateBillState.GENERATE_BILL_STATE_DEFAULT.INSTANCE)) {
            return GenerateBillWidgetState.Default;
        }
        if (Intrinsics.e(generateBillState, GenerateBillState.GENERATE_BILL_STATE_GENERATE.INSTANCE)) {
            return GenerateBillWidgetState.Generate;
        }
        if (Intrinsics.e(generateBillState, GenerateBillState.GENERATE_BILL_STATE_PENDING.INSTANCE)) {
            return GenerateBillWidgetState.Pending;
        }
        if (Intrinsics.e(generateBillState, GenerateBillState.GENERATE_BILL_STATE_TAKING_LONGER.INSTANCE)) {
            return GenerateBillWidgetState.TakingLonger;
        }
        if (Intrinsics.e(generateBillState, GenerateBillState.GENERATE_BILL_STATE_RETRY.INSTANCE)) {
            return GenerateBillWidgetState.Retry;
        }
        return Intrinsics.e(generateBillState, GenerateBillState.GENERATE_BILL_STATE_RECEIVED.INSTANCE) ? GenerateBillWidgetState.Received : GenerateBillWidgetState.Invalid;
    }

    private final GenerateBillFloatingProgressButtonMode toData(FloatingProgressButtonVariant floatingProgressButtonVariant) {
        if (Intrinsics.e(floatingProgressButtonVariant, FloatingProgressButtonVariant.FLOATING_PROGRESS_BUTTON_VARIANT_OUTSIDE.INSTANCE)) {
            return GenerateBillFloatingProgressButtonMode.Outside;
        }
        if (Intrinsics.e(floatingProgressButtonVariant, FloatingProgressButtonVariant.FLOATING_PROGRESS_BUTTON_VARIANT_INSIDE.INSTANCE)) {
            return GenerateBillFloatingProgressButtonMode.Inside;
        }
        return GenerateBillFloatingProgressButtonMode.Invalid;
    }

    private final GenerateBillFloatingButtonStyle toData(ButtonStyle buttonStyle) {
        if (Intrinsics.e(buttonStyle, ButtonStyle.BUTTON_STYLE_ICON.INSTANCE)) {
            return GenerateBillFloatingButtonStyle.Icon;
        }
        return Intrinsics.e(buttonStyle, ButtonStyle.BUTTON_STYLE_INVALID.INSTANCE) ? GenerateBillFloatingButtonStyle.Invalid : GenerateBillFloatingButtonStyle.Text;
    }
}
