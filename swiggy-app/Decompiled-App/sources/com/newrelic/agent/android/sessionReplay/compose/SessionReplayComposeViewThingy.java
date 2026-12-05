package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.semantics.t;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayComposeViewThingy implements SessionReplayViewThingyInterface {
    private final AgentConfiguration agentConfiguration;
    private List<? extends SessionReplayViewThingyInterface> subviews = new ArrayList();
    ComposeViewDetails viewDetails;

    public SessionReplayComposeViewThingy(ComposeViewDetails composeViewDetails, t tVar, AgentConfiguration agentConfiguration) {
        this.viewDetails = composeViewDetails;
        this.agentConfiguration = agentConfiguration;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i2) {
        RRWebElementNode rRWebElementNodeGenerateRRWebNode = generateRRWebNode();
        rRWebElementNodeGenerateRRWebNode.attributes.metadata.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        RRWebMutationData.AddRecord addRecord = new RRWebMutationData.AddRecord(i2, null, rRWebElementNodeGenerateRRWebNode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(addRecord);
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String generateCssDescription() {
        return this.viewDetails.generateCssDescription();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        String str;
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayComposeViewThingy)) {
            return Collections.EMPTY_LIST;
        }
        ComposeViewDetails composeViewDetails = ((SessionReplayComposeViewThingy) sessionReplayViewThingyInterface).viewDetails;
        if (this.viewDetails.equals(composeViewDetails)) {
            return new ArrayList();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(8);
        if (!this.viewDetails.frame.equals(composeViewDetails.frame)) {
            linkedHashMap.put("left", composeViewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            linkedHashMap.put(ComposeSessionReplayConstants.CSS.TOP, composeViewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            linkedHashMap.put(ComposeSessionReplayConstants.CSS.WIDTH, composeViewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            linkedHashMap.put(ComposeSessionReplayConstants.CSS.HEIGHT, composeViewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        if (!Objects.equals(this.viewDetails.backgroundColor, composeViewDetails.backgroundColor) && (str = composeViewDetails.backgroundColor) != null) {
            linkedHashMap.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, str);
        }
        if (this.viewDetails.isHidden() != composeViewDetails.isHidden()) {
            linkedHashMap.put("visibility", composeViewDetails.isHidden() ? "hidden" : "visible");
        }
        if (linkedHashMap.isEmpty()) {
            return new ArrayList();
        }
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.setMetadata(linkedHashMap);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        return this.viewDetails.generateInlineCSS();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
    }

    public AgentConfiguration getAgentConfiguration() {
        return this.agentConfiguration;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String getCssSelector() {
        return this.viewDetails.getCssSelector();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<? extends SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public Object getViewDetails() {
        return this.viewDetails;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (sessionReplayViewThingyInterface == null || !(sessionReplayViewThingyInterface instanceof SessionReplayComposeViewThingy)) {
            return true;
        }
        return !this.viewDetails.equals(((SessionReplayComposeViewThingy) sessionReplayViewThingyInterface).viewDetails);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
        this.subviews = list;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return true;
    }
}
