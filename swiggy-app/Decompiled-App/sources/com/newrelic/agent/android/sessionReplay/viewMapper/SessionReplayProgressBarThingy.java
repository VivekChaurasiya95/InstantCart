package com.newrelic.agent.android.sessionReplay.viewMapper;

import android.widget.ProgressBar;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayProgressBarThingy extends SessionReplayViewThingy {
    private final boolean isIndeterminate;
    private final int max;
    private final int progress;
    private final ViewDetails viewDetails;

    public SessionReplayProgressBarThingy(ViewDetails viewDetails, ProgressBar progressBar) {
        super(viewDetails);
        this.viewDetails = viewDetails;
        this.isIndeterminate = progressBar.isIndeterminate();
        this.progress = progressBar.getProgress();
        this.max = progressBar.getMax();
    }

    private Attributes buildAttributes() {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        if (!this.isIndeterminate) {
            attributes.value = String.valueOf(this.progress);
            attributes.max = String.valueOf(this.max);
        }
        return attributes;
    }

    private void generateProgressCss(StringBuilder sb) {
        sb.append("accent-color: #1a73e8; ");
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionReplayProgressBarThingy)) {
            return false;
        }
        SessionReplayProgressBarThingy sessionReplayProgressBarThingy = (SessionReplayProgressBarThingy) obj;
        return this.viewDetails.equals(sessionReplayProgressBarThingy.viewDetails) && this.progress == sessionReplayProgressBarThingy.progress && this.max == sessionReplayProgressBarThingy.max && this.isIndeterminate == sessionReplayProgressBarThingy.isIndeterminate;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i2) {
        RRWebElementNode rRWebElementNode = new RRWebElementNode(buildAttributes(), RRWebElementNode.TAG_TYPE_PROGRESS, this.viewDetails.viewId, new ArrayList());
        rRWebElementNode.attributes.metadata.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        return Collections.singletonList(new RRWebMutationData.AddRecord(i2, null, rRWebElementNode));
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        generateProgressCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayProgressBarThingy)) {
            return Collections.EMPTY_LIST;
        }
        SessionReplayProgressBarThingy sessionReplayProgressBarThingy = (SessionReplayProgressBarThingy) sessionReplayViewThingyInterface;
        List<MutationRecord> listGenerateDifferences = super.generateDifferences(sessionReplayViewThingyInterface);
        boolean z = (this.progress == sessionReplayProgressBarThingy.progress && this.max == sessionReplayProgressBarThingy.max && this.isIndeterminate == sessionReplayProgressBarThingy.isIndeterminate) ? false : true;
        if ((listGenerateDifferences == null || listGenerateDifferences.isEmpty()) && !z) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        if (listGenerateDifferences != null) {
            arrayList.addAll(listGenerateDifferences);
        }
        if (z) {
            arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, sessionReplayProgressBarThingy.buildAttributes()));
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(" ");
        generateProgressCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(buildAttributes(), RRWebElementNode.TAG_TYPE_PROGRESS, this.viewDetails.viewId, new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        return ((sessionReplayViewThingyInterface instanceof SessionReplayProgressBarThingy) && hashCode() == sessionReplayViewThingyInterface.hashCode()) ? false : true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int hashCode() {
        return Objects.hash(this.viewDetails, Integer.valueOf(this.progress), Integer.valueOf(this.max), Boolean.valueOf(this.isIndeterminate));
    }
}
