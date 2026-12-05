package com.newrelic.agent.android.sessionReplay.viewMapper;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.semantics.j;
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
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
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
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u001f2\b\u0010\u0012\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0017H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010,\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u0014\u0010-\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeSliderThingy;", "Lcom/newrelic/agent/android/sessionReplay/compose/SessionReplayComposeViewThingy;", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/InputCapable;", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "viewDetails", "Landroidx/compose/ui/semantics/t;", "semanticsNode", "Lcom/newrelic/agent/android/AgentConfiguration;", "agentConfiguration", "<init>", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Landroidx/compose/ui/semantics/t;Lcom/newrelic/agent/android/AgentConfiguration;)V", "Lcom/newrelic/agent/android/sessionReplay/models/Attributes;", "buildAttributes", "()Lcom/newrelic/agent/android/sessionReplay/models/Attributes;", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "generateRRWebNode", "()Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;", "other", "", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "generateDifferences", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Ljava/util/List;", "", "parentId", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "generateAdditionNodes", "(I)Ljava/util/List;", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebInputData;", "generateInputData", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebInputData;", "", "hasChanged", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "", "currentValue", "F", "minValue", "maxValue", "steps", "I", "", "stepSize", "Ljava/lang/String;", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComposeSliderThingy extends SessionReplayComposeViewThingy implements InputCapable {
    public static final int $stable = 8;
    private final float currentValue;
    private final float maxValue;
    private final float minValue;

    @NotNull
    private final String stepSize;
    private final int steps;

    @NotNull
    private final ComposeViewDetails viewDetails;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeSliderThingy(@NotNull ComposeViewDetails composeViewDetails, @NotNull t tVar, @NotNull AgentConfiguration agentConfiguration) {
        super(composeViewDetails, tVar, agentConfiguration);
        composeViewDetails.getClass();
        tVar.getClass();
        agentConfiguration.getClass();
        this.viewDetails = composeViewDetails;
        j jVar = (j) o.e(tVar.k(), w.f8256c);
        float f2 = b.DEFAULT_ASPECT_RATIO;
        this.currentValue = jVar != null ? jVar.f8226a : 0.0f;
        this.minValue = jVar != null ? jVar.b.f87485a : f2;
        this.maxValue = jVar != null ? jVar.b.b : 100.0f;
        this.steps = 0;
        this.stepSize = "any";
    }

    private final Attributes buildAttributes() {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = "range";
        attributes.inputType = "range";
        attributes.value = String.valueOf(this.currentValue);
        attributes.min = String.valueOf(this.minValue);
        attributes.max = String.valueOf(this.maxValue);
        attributes.step = this.stepSize;
        return attributes;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComposeSliderThingy)) {
            return false;
        }
        ComposeSliderThingy composeSliderThingy = (ComposeSliderThingy) other;
        return Intrinsics.e(this.viewDetails, composeSliderThingy.viewDetails) && this.currentValue == composeSliderThingy.currentValue && this.minValue == composeSliderThingy.minValue && this.maxValue == composeSliderThingy.maxValue && this.steps == composeSliderThingy.steps;
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        RRWebElementNode rRWebElementNode = new RRWebElementNode(buildAttributes(), RRWebElementNode.TAG_TYPE_INPUT, this.viewDetails.viewId, new ArrayList());
        Map<String, String> map = rRWebElementNode.attributes.metadata;
        map.getClass();
        map.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        return z.c(new RRWebMutationData.AddRecord(parentId, null, rRWebElementNode));
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(@NotNull SessionReplayViewThingyInterface other) {
        other.getClass();
        if (!(other instanceof ComposeSliderThingy)) {
            return EmptyList.f87280a;
        }
        List<MutationRecord> listGenerateDifferences = super.generateDifferences(other);
        ComposeSliderThingy composeSliderThingy = (ComposeSliderThingy) other;
        boolean z = (this.currentValue == composeSliderThingy.currentValue && this.minValue == composeSliderThingy.minValue && this.maxValue == composeSliderThingy.maxValue && this.steps == composeSliderThingy.steps) ? false : true;
        List<MutationRecord> list = listGenerateDifferences;
        if ((list == null || list.isEmpty()) && !z) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList((listGenerateDifferences != null ? listGenerateDifferences.size() : 0) + 1);
        if (listGenerateDifferences != null) {
            arrayList.addAll(listGenerateDifferences);
        }
        if (z) {
            arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, composeSliderThingy.buildAttributes()));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.InputCapable
    public RRWebInputData generateInputData(@NotNull SessionReplayViewThingyInterface other) {
        other.getClass();
        if (!(other instanceof ComposeSliderThingy)) {
            return null;
        }
        float f2 = this.currentValue;
        float f3 = ((ComposeSliderThingy) other).currentValue;
        if (f2 == f3) {
            return null;
        }
        return new RRWebInputData(this.viewDetails.viewId, String.valueOf(f3), false);
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(buildAttributes(), RRWebElementNode.TAG_TYPE_INPUT, this.viewDetails.viewId, new ArrayList());
    }

    @Override // com.newrelic.agent.android.sessionReplay.compose.SessionReplayComposeViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface other) {
        if (other == null || !(other instanceof ComposeSliderThingy)) {
            return true;
        }
        return !equals(other);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int hashCode() {
        return a1.c(this.maxValue, a1.c(this.minValue, a1.c(this.currentValue, this.viewDetails.hashCode() * 31, 31), 31), 31) + this.steps;
    }
}
