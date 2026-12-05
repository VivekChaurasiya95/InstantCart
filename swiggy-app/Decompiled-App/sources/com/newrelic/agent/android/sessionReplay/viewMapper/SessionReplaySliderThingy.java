package com.newrelic.agent.android.sessionReplay.viewMapper;

import android.view.View;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplaySliderThingy extends SessionReplayViewThingy {
    private final float value;
    private final float valueFrom;
    private final float valueTo;
    private final ViewDetails viewDetails;

    public SessionReplaySliderThingy(ViewDetails viewDetails, View view) {
        super(viewDetails);
        this.viewDetails = viewDetails;
        this.value = getFloatViaReflection(view, "getValue", b.DEFAULT_ASPECT_RATIO);
        this.valueFrom = getFloatViaReflection(view, "getValueFrom", b.DEFAULT_ASPECT_RATIO);
        this.valueTo = getFloatViaReflection(view, "getValueTo", 100.0f);
    }

    private Attributes buildAttributes() {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = "range";
        attributes.inputType = "range";
        attributes.value = String.valueOf((int) this.value);
        attributes.min = String.valueOf((int) this.valueFrom);
        attributes.max = String.valueOf((int) this.valueTo);
        attributes.step = "any";
        return attributes;
    }

    private static float getFloatViaReflection(View view, String str, float f2) {
        try {
            Object objInvoke = view.getClass().getMethod(str, null).invoke(view, null);
            if (objInvoke instanceof Float) {
                return ((Float) objInvoke).floatValue();
            }
        } catch (Exception unused) {
        }
        return f2;
    }

    public static boolean isSlider(View view) {
        for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if ("com.google.android.material.slider.c".equals(superclass.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionReplaySliderThingy)) {
            return false;
        }
        SessionReplaySliderThingy sessionReplaySliderThingy = (SessionReplaySliderThingy) obj;
        return this.viewDetails.equals(sessionReplaySliderThingy.viewDetails) && this.value == sessionReplaySliderThingy.value && this.valueFrom == sessionReplaySliderThingy.valueFrom && this.valueTo == sessionReplaySliderThingy.valueTo;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i2) {
        RRWebElementNode rRWebElementNode = new RRWebElementNode(buildAttributes(), RRWebElementNode.TAG_TYPE_INPUT, this.viewDetails.viewId, new ArrayList());
        rRWebElementNode.attributes.metadata.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        return Collections.singletonList(new RRWebMutationData.AddRecord(i2, null, rRWebElementNode));
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplaySliderThingy)) {
            return Collections.EMPTY_LIST;
        }
        SessionReplaySliderThingy sessionReplaySliderThingy = (SessionReplaySliderThingy) sessionReplayViewThingyInterface;
        List<MutationRecord> listGenerateDifferences = super.generateDifferences(sessionReplayViewThingyInterface);
        boolean z = (this.value == sessionReplaySliderThingy.value && this.valueFrom == sessionReplaySliderThingy.valueFrom && this.valueTo == sessionReplaySliderThingy.valueTo) ? false : true;
        if ((listGenerateDifferences == null || listGenerateDifferences.isEmpty()) && !z) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        if (listGenerateDifferences != null) {
            arrayList.addAll(listGenerateDifferences);
        }
        if (z) {
            arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, sessionReplaySliderThingy.buildAttributes()));
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(buildAttributes(), RRWebElementNode.TAG_TYPE_INPUT, this.viewDetails.viewId, new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        return (sessionReplayViewThingyInterface != null && (sessionReplayViewThingyInterface instanceof SessionReplaySliderThingy) && hashCode() == sessionReplayViewThingyInterface.hashCode()) ? false : true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int hashCode() {
        return Objects.hash(this.viewDetails, Float.valueOf(this.value), Float.valueOf(this.valueFrom), Float.valueOf(this.valueTo));
    }
}
