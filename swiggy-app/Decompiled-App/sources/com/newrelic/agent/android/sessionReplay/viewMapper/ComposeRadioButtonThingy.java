package com.newrelic.agent.android.sessionReplay.viewMapper;

import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.w;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeViewDetails;
import com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.InputCapable;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebInputData;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u001c2\b\u0010\u000f\u001a\u0004\u0018\u00010\u001fH\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0014\u0010%\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeRadioButtonThingy;", "Lcom/newrelic/agent/android/sessionReplay/compose/SessionReplayComposeViewThingy;", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/InputCapable;", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "viewDetails", "Landroidx/compose/ui/semantics/t;", "semanticsNode", "Lcom/newrelic/agent/android/AgentConfiguration;", "agentConfiguration", "<init>", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Landroidx/compose/ui/semantics/t;Lcom/newrelic/agent/android/AgentConfiguration;)V", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "generateRRWebNode", "()Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;", "other", "", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "generateDifferences", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Ljava/util/List;", "", "parentId", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "generateAdditionNodes", "(I)Ljava/util/List;", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebInputData;", "generateInputData", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebInputData;", "", "hasChanged", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "isChecked", "Z", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComposeRadioButtonThingy extends SessionReplayComposeViewThingy implements InputCapable {
    public static final int $stable = 8;
    private final boolean isChecked;

    @NotNull
    private final ComposeViewDetails viewDetails;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeRadioButtonThingy(@NotNull ComposeViewDetails composeViewDetails, @NotNull t tVar, @NotNull AgentConfiguration agentConfiguration) {
        super(composeViewDetails, tVar, agentConfiguration);
        composeViewDetails.getClass();
        tVar.getClass();
        agentConfiguration.getClass();
        this.viewDetails = composeViewDetails;
        Boolean bool = (Boolean) o.e(tVar.k(), w.J);
        this.isChecked = bool != null ? bool.booleanValue() : false;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComposeRadioButtonThingy)) {
            return false;
        }
        ComposeRadioButtonThingy composeRadioButtonThingy = (ComposeRadioButtonThingy) other;
        return Intrinsics.e(this.viewDetails, composeRadioButtonThingy.viewDetails) && this.isChecked == composeRadioButtonThingy.isChecked;
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = "radio";
        attributes.inputType = "radio";
        if (this.isChecked) {
            attributes.checked = Boolean.TRUE;
        }
        RRWebElementNode rRWebElementNode = new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_INPUT, this.viewDetails.viewId, new ArrayList());
        Map<String, String> map = rRWebElementNode.attributes.metadata;
        map.getClass();
        map.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        return z.c(new RRWebMutationData.AddRecord(parentId, null, rRWebElementNode));
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(@NotNull SessionReplayViewThingyInterface other) {
        other.getClass();
        if (!(other instanceof ComposeRadioButtonThingy)) {
            return EmptyList.f87280a;
        }
        List<MutationRecord> listGenerateDifferences = super.generateDifferences(other);
        ComposeRadioButtonThingy composeRadioButtonThingy = (ComposeRadioButtonThingy) other;
        boolean z = this.isChecked != composeRadioButtonThingy.isChecked;
        List<MutationRecord> list = listGenerateDifferences;
        if ((list == null || list.isEmpty()) && !z) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList((listGenerateDifferences != null ? listGenerateDifferences.size() : 0) + 1);
        if (listGenerateDifferences != null) {
            arrayList.addAll(listGenerateDifferences);
        }
        if (z) {
            Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
            attributes.type = "radio";
            attributes.inputType = "radio";
            if (composeRadioButtonThingy.isChecked) {
                attributes.checked = Boolean.TRUE;
            }
            arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.InputCapable
    public RRWebInputData generateInputData(@NotNull SessionReplayViewThingyInterface other) {
        other.getClass();
        if (!(other instanceof ComposeRadioButtonThingy)) {
            return null;
        }
        boolean z = this.isChecked;
        boolean z2 = ((ComposeRadioButtonThingy) other).isChecked;
        if (z == z2) {
            return null;
        }
        return new RRWebInputData(this.viewDetails.viewId, "", z2);
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public RRWebElementNode generateRRWebNode() {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = "radio";
        attributes.inputType = "radio";
        if (this.isChecked) {
            attributes.checked = Boolean.TRUE;
        }
        return new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_INPUT, this.viewDetails.viewId, new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface other) {
        if (other == null || !(other instanceof ComposeRadioButtonThingy)) {
            return true;
        }
        return !equals(other);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int hashCode() {
        return Boolean.hashCode(this.isChecked) + (this.viewDetails.hashCode() * 31);
    }
}
