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
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ComposeBlockedViewThingy extends SessionReplayComposeViewThingy {
    public ComposeBlockedViewThingy(ComposeViewDetails composeViewDetails, t tVar, AgentConfiguration agentConfiguration) {
        super(composeViewDetails, tVar, agentConfiguration);
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String generateCssDescription() {
        return this.viewDetails.generateCssDescription() + " background-color: #000000;";
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof ComposeBlockedViewThingy)) {
            return Collections.EMPTY_LIST;
        }
        ComposeViewDetails composeViewDetails = ((ComposeBlockedViewThingy) sessionReplayViewThingyInterface).viewDetails;
        HashMap map = new HashMap();
        if (!this.viewDetails.frame.equals(composeViewDetails.frame)) {
            map.put("left", composeViewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.TOP, composeViewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.WIDTH, composeViewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.HEIGHT, composeViewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.dataNrMasked = in.swiggy.android.tejas.oldapi.models.order.t.TYPE_BLOCK;
        attributes.setMetadata(map);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        return this.viewDetails.generateInlineCSS() + " background-color: #000000;";
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.dataNrMasked = in.swiggy.android.tejas.oldapi.models.order.t.TYPE_BLOCK;
        return new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<? extends SessionReplayViewThingyInterface> getSubviews() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (sessionReplayViewThingyInterface == null || !(sessionReplayViewThingyInterface instanceof ComposeBlockedViewThingy)) {
            return true;
        }
        return !this.viewDetails.frame.equals(((ComposeBlockedViewThingy) sessionReplayViewThingyInterface).viewDetails.frame);
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return false;
    }
}
