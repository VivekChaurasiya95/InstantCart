package com.newrelic.agent.android.sessionReplay.viewMapper;

import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.Switch;
import android.widget.ToggleButton;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.internal.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.InputCapable;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebInputData;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayCompoundButtonThingy extends SessionReplayTextViewThingy implements InputCapable {
    private final int inputNodeId;
    private final boolean isChecked;
    private final boolean isRadioButton;
    private final boolean isToggle;
    private final int textNodeId;
    private final ViewDetails viewDetails;

    public SessionReplayCompoundButtonThingy(ViewDetails viewDetails, CompoundButton compoundButton, AgentConfiguration agentConfiguration) {
        super(viewDetails, compoundButton, agentConfiguration);
        this.viewDetails = viewDetails;
        this.isChecked = compoundButton.isChecked();
        this.isRadioButton = compoundButton instanceof RadioButton;
        this.isToggle = (compoundButton instanceof Switch) || (compoundButton instanceof ToggleButton) || compoundButton.getClass().getName().contains("Switch");
        this.inputNodeId = getStableNodeId(compoundButton, "NewRelicSessionReplayInputNodeId");
        this.textNodeId = getStableNodeId(compoundButton, "NewRelicSessionReplayTextNodeId");
    }

    private static int getStableNodeId(CompoundButton compoundButton, String str) {
        int iHashCode = str.hashCode();
        Integer numValueOf = (Integer) compoundButton.getTag(iHashCode);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(NewRelicIdGenerator.generateId());
            compoundButton.setTag(iHashCode, numValueOf);
        }
        return numValueOf.intValue();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionReplayCompoundButtonThingy)) {
            return false;
        }
        SessionReplayCompoundButtonThingy sessionReplayCompoundButtonThingy = (SessionReplayCompoundButtonThingy) obj;
        return this.viewDetails.equals(sessionReplayCompoundButtonThingy.viewDetails) && this.isChecked == sessionReplayCompoundButtonThingy.isChecked && this.isToggle == sessionReplayCompoundButtonThingy.isToggle;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i2) {
        String str = this.isRadioButton ? "radio" : "checkbox";
        Attributes attributes = new Attributes("");
        if (this.isChecked) {
            attributes.checked = Boolean.TRUE;
        }
        if (this.isToggle) {
            attributes.dataNrType = "toggle";
        } else {
            attributes.type = str;
            attributes.inputType = str;
        }
        RRWebElementNode rRWebElementNode = new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_INPUT, this.inputNodeId, new ArrayList());
        RRWebTextNode rRWebTextNode = new RRWebTextNode(getLabelText(), Boolean.FALSE, this.textNodeId);
        Attributes attributes2 = new Attributes(this.viewDetails.getCssSelector());
        ArrayList arrayList = new ArrayList();
        arrayList.add(rRWebElementNode);
        arrayList.add(rRWebTextNode);
        RRWebElementNode rRWebElementNode2 = new RRWebElementNode(attributes2, RRWebElementNode.TAG_TYPE_LABEL, this.viewDetails.viewId, arrayList);
        rRWebElementNode2.attributes.metadata.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new RRWebMutationData.AddRecord(i2, null, rRWebElementNode2));
        arrayList2.add(new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, rRWebElementNode));
        arrayList2.add(new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, rRWebTextNode));
        return arrayList2;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayCompoundButtonThingy)) {
            return Collections.EMPTY_LIST;
        }
        SessionReplayCompoundButtonThingy sessionReplayCompoundButtonThingy = (SessionReplayCompoundButtonThingy) sessionReplayViewThingyInterface;
        List<MutationRecord> listGenerateDifferences = super.generateDifferences(sessionReplayViewThingyInterface);
        boolean z = this.isChecked != sessionReplayCompoundButtonThingy.isChecked;
        if ((listGenerateDifferences == null || listGenerateDifferences.isEmpty()) && !z) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        if (listGenerateDifferences != null) {
            arrayList.addAll(listGenerateDifferences);
        }
        if (z) {
            Attributes attributes = new Attributes("");
            if (sessionReplayCompoundButtonThingy.isChecked) {
                attributes.checked = Boolean.TRUE;
            }
            if (this.isToggle) {
                attributes.dataNrType = "toggle";
            } else {
                String str = this.isRadioButton ? "radio" : "checkbox";
                attributes.type = str;
                attributes.inputType = str;
            }
            arrayList.add(new RRWebMutationData.AttributeRecord(this.inputNodeId, attributes));
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.InputCapable
    public RRWebInputData generateInputData(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayCompoundButtonThingy)) {
            return null;
        }
        boolean z = this.isChecked;
        boolean z2 = ((SessionReplayCompoundButtonThingy) sessionReplayViewThingyInterface).isChecked;
        if (z == z2) {
            return null;
        }
        return new RRWebInputData(this.inputNodeId, "", z2);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        Attributes attributes = new Attributes("");
        if (this.isChecked) {
            attributes.checked = Boolean.TRUE;
        }
        if (this.isToggle) {
            attributes.dataNrType = "toggle";
        } else {
            String str = this.isRadioButton ? "radio" : "checkbox";
            attributes.type = str;
            attributes.inputType = str;
        }
        RRWebElementNode rRWebElementNode = new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_INPUT, this.inputNodeId, new ArrayList());
        RRWebTextNode rRWebTextNode = new RRWebTextNode(getLabelText(), Boolean.FALSE, this.textNodeId);
        Attributes attributes2 = new Attributes(this.viewDetails.getCssSelector());
        ArrayList arrayList = new ArrayList();
        arrayList.add(rRWebElementNode);
        arrayList.add(rRWebTextNode);
        return new RRWebElementNode(attributes2, RRWebElementNode.TAG_TYPE_LABEL, this.viewDetails.viewId, arrayList);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        return ((sessionReplayViewThingyInterface instanceof SessionReplayCompoundButtonThingy) && hashCode() == sessionReplayViewThingyInterface.hashCode()) ? false : true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int hashCode() {
        return (((super.hashCode() * 31) + (this.isChecked ? 1 : 0)) * 31) + (this.isToggle ? 1 : 0);
    }
}
