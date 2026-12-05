package com.newrelic.agent.android.sessionReplay.viewMapper;

import android.annotation.SuppressLint;
import android.widget.EditText;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayEditTextThingy extends SessionReplayTextViewThingy implements SessionReplayViewThingyInterface {
    private final String hint;
    public boolean shouldRecordSubviews;
    private List<? extends SessionReplayViewThingyInterface> subviews;
    private final ViewDetails viewDetails;

    public SessionReplayEditTextThingy(ViewDetails viewDetails, EditText editText, AgentConfiguration agentConfiguration) {
        super(viewDetails, editText, agentConfiguration);
        this.subviews = new ArrayList();
        this.shouldRecordSubviews = false;
        this.viewDetails = viewDetails;
        String string = editText.getHint() != null ? editText.getHint().toString() : "";
        int inputType = editText.getInputType();
        SessionReplayConfiguration sessionReplayConfiguration = this.sessionReplayConfiguration;
        this.hint = getMaskedTextIfNeeded(editText, string, inputType != 0 ? sessionReplayConfiguration.isMaskUserInputText() : sessionReplayConfiguration.isMaskApplicationText());
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @SuppressLint({"DefaultLocale"})
    public String generateCssDescription() {
        return new StringBuilder(super.generateCssDescription()).toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        String str;
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayEditTextThingy)) {
            return Collections.EMPTY_LIST;
        }
        HashMap map = new HashMap();
        ViewDetails viewDetails = (ViewDetails) sessionReplayViewThingyInterface.getViewDetails();
        if (!this.viewDetails.frame.equals(viewDetails.frame)) {
            map.put("left", viewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.TOP, viewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.WIDTH, viewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.HEIGHT, viewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.LINE_HEIGHT, viewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        String str2 = this.viewDetails.backgroundColor;
        if (str2 == null || (str = viewDetails.backgroundColor) == null) {
            String str3 = viewDetails.backgroundColor;
            if (str3 != null) {
                map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, str3);
            }
        } else if (!str2.equals(str)) {
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, viewDetails.backgroundColor);
        }
        if (super.getTextColor() != null) {
            SessionReplayTextViewThingy sessionReplayTextViewThingy = (SessionReplayTextViewThingy) sessionReplayViewThingyInterface;
            if (sessionReplayTextViewThingy.getTextColor() != null) {
                String textColor = sessionReplayTextViewThingy.getTextColor();
                if (!super.getTextColor().equals(textColor)) {
                    map.put("color", textColor);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        if (!map.isEmpty()) {
            Attributes attributes = new Attributes(this.viewDetails.getCSSSelector());
            attributes.setMetadata(map);
            arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        }
        SessionReplayTextViewThingy sessionReplayTextViewThingy2 = (SessionReplayTextViewThingy) sessionReplayViewThingyInterface;
        if (!super.getLabelText().equals(sessionReplayTextViewThingy2.getLabelText())) {
            arrayList.add(new RRWebMutationData.TextRecord(this.textNodeId, sessionReplayTextViewThingy2.getLabelText()));
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        return super.generateInlineCss();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        RRWebTextNode rRWebTextNode = (!super.getLabelText().isEmpty() || this.hint.isEmpty()) ? new RRWebTextNode(super.getLabelText(), Boolean.FALSE, this.textNodeId) : new RRWebTextNode(this.hint, Boolean.FALSE, this.textNodeId);
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.setType(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        ArrayList arrayList = new ArrayList();
        arrayList.add(rRWebTextNode);
        return new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, arrayList);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<? extends SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        return (sessionReplayViewThingyInterface != null && (sessionReplayViewThingyInterface instanceof SessionReplayEditTextThingy) && hashCode() == sessionReplayViewThingyInterface.hashCode()) ? false : true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
        this.subviews = list;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public ViewDetails getViewDetails() {
        return this.viewDetails;
    }
}
