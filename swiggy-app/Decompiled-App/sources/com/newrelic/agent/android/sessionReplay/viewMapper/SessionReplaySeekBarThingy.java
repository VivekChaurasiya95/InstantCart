package com.newrelic.agent.android.sessionReplay.viewMapper;

import android.os.Build;
import android.widget.AbsSeekBar;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.InputCapable;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebInputData;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplaySeekBarThingy extends SessionReplayViewThingy implements InputCapable {
    private final int currentValue;
    private final int maxValue;
    private final int minValue;
    private final ViewDetails viewDetails;

    public SessionReplaySeekBarThingy(ViewDetails viewDetails, AbsSeekBar absSeekBar) {
        super(viewDetails);
        this.viewDetails = viewDetails;
        this.currentValue = absSeekBar.getProgress();
        this.minValue = Build.VERSION.SDK_INT >= 26 ? absSeekBar.getMin() : 0;
        this.maxValue = absSeekBar.getMax();
    }

    private Attributes buildAttributes() {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = "range";
        attributes.inputType = "range";
        attributes.value = String.valueOf(this.currentValue);
        attributes.min = String.valueOf(this.minValue);
        attributes.max = String.valueOf(this.maxValue);
        attributes.step = "any";
        return attributes;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionReplaySeekBarThingy)) {
            return false;
        }
        SessionReplaySeekBarThingy sessionReplaySeekBarThingy = (SessionReplaySeekBarThingy) obj;
        return this.viewDetails.equals(sessionReplaySeekBarThingy.viewDetails) && this.currentValue == sessionReplaySeekBarThingy.currentValue && this.minValue == sessionReplaySeekBarThingy.minValue && this.maxValue == sessionReplaySeekBarThingy.maxValue;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i2) {
        RRWebElementNode rRWebElementNode = new RRWebElementNode(buildAttributes(), RRWebElementNode.TAG_TYPE_INPUT, this.viewDetails.viewId, new ArrayList());
        rRWebElementNode.attributes.metadata.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        return Collections.singletonList(new RRWebMutationData.AddRecord(i2, null, rRWebElementNode));
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplaySeekBarThingy)) {
            return Collections.EMPTY_LIST;
        }
        SessionReplaySeekBarThingy sessionReplaySeekBarThingy = (SessionReplaySeekBarThingy) sessionReplayViewThingyInterface;
        List<MutationRecord> listGenerateDifferences = super.generateDifferences(sessionReplayViewThingyInterface);
        boolean z = (this.currentValue == sessionReplaySeekBarThingy.currentValue && this.minValue == sessionReplaySeekBarThingy.minValue && this.maxValue == sessionReplaySeekBarThingy.maxValue) ? false : true;
        if ((listGenerateDifferences == null || listGenerateDifferences.isEmpty()) && !z) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        if (listGenerateDifferences != null) {
            arrayList.addAll(listGenerateDifferences);
        }
        if (z) {
            arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, sessionReplaySeekBarThingy.buildAttributes()));
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.InputCapable
    public RRWebInputData generateInputData(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplaySeekBarThingy)) {
            return null;
        }
        int i2 = this.currentValue;
        int i3 = ((SessionReplaySeekBarThingy) sessionReplayViewThingyInterface).currentValue;
        if (i2 == i3) {
            return null;
        }
        return new RRWebInputData(this.viewDetails.viewId, String.valueOf(i3), false);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(buildAttributes(), RRWebElementNode.TAG_TYPE_INPUT, this.viewDetails.viewId, new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        return (sessionReplayViewThingyInterface != null && (sessionReplayViewThingyInterface instanceof SessionReplaySeekBarThingy) && hashCode() == sessionReplayViewThingyInterface.hashCode()) ? false : true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int hashCode() {
        return Objects.hash(this.viewDetails, Integer.valueOf(this.currentValue), Integer.valueOf(this.minValue), Integer.valueOf(this.maxValue));
    }
}
