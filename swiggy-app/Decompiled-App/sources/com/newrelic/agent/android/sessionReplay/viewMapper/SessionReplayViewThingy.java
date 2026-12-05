package com.newrelic.agent.android.sessionReplay.viewMapper;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayViewThingy implements SessionReplayViewThingyInterface {
    private List<? extends SessionReplayViewThingyInterface> subviews = new ArrayList();
    ViewDetails viewDetails;

    public SessionReplayViewThingy(ViewDetails viewDetails) {
        this.viewDetails = viewDetails;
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
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayViewThingy)) {
            return Collections.EMPTY_LIST;
        }
        HashMap map = new HashMap();
        ViewDetails viewDetails = (ViewDetails) sessionReplayViewThingyInterface.getViewDetails();
        if (!this.viewDetails.frame.equals(viewDetails.frame)) {
            map.put("left", viewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.TOP, viewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.WIDTH, viewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.HEIGHT, viewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        if (!this.viewDetails.backgroundColor.equals(viewDetails.backgroundColor)) {
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, viewDetails.backgroundColor);
        }
        if (map.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        Attributes attributes = new Attributes(this.viewDetails.getCSSSelector());
        attributes.setMetadata(map);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        return this.viewDetails.generateInlineCSS();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCSSSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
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
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        return (sessionReplayViewThingyInterface != null && (sessionReplayViewThingyInterface instanceof SessionReplayViewThingy) && hashCode() == sessionReplayViewThingyInterface.hashCode()) ? false : true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
        this.subviews = list;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public ViewDetails getViewDetails() {
        return this.viewDetails;
    }
}
