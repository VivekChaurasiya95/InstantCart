package com.newrelic.agent.android.sessionReplay.viewMapper;

import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.h;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeViewDetails;
import com.newrelic.agent.android.sessionReplay.internal.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.InputCapable;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebInputData;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020'2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020'2\b\u0010\u001a\u001a\u0004\u0018\u00010*H\u0096\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u001fH\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0014\u00100\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101¨\u00063"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeEditTextThingy;", "Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeTextViewThingy;", "Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/InputCapable;", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "viewDetails", "Landroidx/compose/ui/semantics/t;", "semanticsNode", "Lcom/newrelic/agent/android/AgentConfiguration;", "agentConfiguration", "<init>", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Landroidx/compose/ui/semantics/t;Lcom/newrelic/agent/android/AgentConfiguration;)V", "node", "", "extractEditableText", "(Landroidx/compose/ui/semantics/t;)Ljava/lang/String;", "extractRegularText", "getCurrentDisplayText", "()Ljava/lang/String;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/newrelic/agent/android/sessionReplay/models/RRWebTextNode;", "createTextNode", "(Ljava/lang/String;)Lcom/newrelic/agent/android/sessionReplay/models/RRWebTextNode;", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "generateRRWebNode", "()Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "other", "", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "generateDifferences", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Ljava/util/List;", "", "parentId", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "generateAdditionNodes", "(I)Ljava/util/List;", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebInputData;", "generateInputData", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebInputData;", "", "hasChanged", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "editableText", "Ljava/lang/String;", "hintText", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComposeEditTextThingy extends ComposeTextViewThingy implements SessionReplayViewThingyInterface, InputCapable {
    public static final int $stable = 8;

    @NotNull
    private final String editableText;

    @NotNull
    private final String hintText;

    @NotNull
    private final ComposeViewDetails viewDetails;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposeEditTextThingy(@NotNull ComposeViewDetails composeViewDetails, @NotNull t tVar, @NotNull AgentConfiguration agentConfiguration) {
        super(composeViewDetails, tVar, agentConfiguration);
        composeViewDetails.getClass();
        tVar.getClass();
        agentConfiguration.getClass();
        this.viewDetails = composeViewDetails;
        String strExtractEditableText = extractEditableText(tVar);
        this.editableText = strExtractEditableText;
        this.hintText = strExtractEditableText.length() == 0 ? extractRegularText(tVar) : "";
    }

    private final RRWebTextNode createTextNode(String text) {
        return new RRWebTextNode(text, Boolean.FALSE, NewRelicIdGenerator.generateId());
    }

    private final String extractEditableText(t node) {
        h hVar = (h) o.e(node.k(), w.G);
        if (hVar == null) {
            return "";
        }
        return getMaskedTextIfNeeded(node, hVar.b, getSessionReplayConfiguration().isMaskUserInputText());
    }

    private final String extractRegularText(t node) {
        List list;
        n nVarK = node.k();
        a0 a0Var = w.C;
        return (!nVarK.f8241a.c(a0Var) || (list = (List) o.e(node.k(), a0Var)) == null || list.isEmpty()) ? "" : getMaskedTextIfNeeded(node, CollectionsKt.b0(list, " ", null, null, null, 62), getSessionReplayConfiguration().isMaskApplicationText());
    }

    private final String getCurrentDisplayText() {
        String str = this.editableText;
        return str.length() == 0 ? this.hintText : str;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ComposeEditTextThingy)) {
            return false;
        }
        ComposeEditTextThingy composeEditTextThingy = (ComposeEditTextThingy) other;
        return Intrinsics.e(this.viewDetails, composeEditTextThingy.viewDetails) && Intrinsics.e(this.editableText, composeEditTextThingy.editableText) && Intrinsics.e(this.hintText, composeEditTextThingy.hintText);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT;
        String currentDisplayText = getCurrentDisplayText();
        if (this.editableText.length() == 0 && this.hintText.length() > 0) {
            Map<String, String> map = attributes.metadata;
            map.getClass();
            map.put(ComposeSessionReplayConstants.CSS.PLACEHOLDER, this.hintText);
        }
        RRWebElementNode rRWebElementNode = new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
        Map<String, String> map2 = rRWebElementNode.attributes.metadata;
        map2.getClass();
        map2.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        return kotlin.collections.a0.j(new RRWebMutationData.AddRecord(parentId, null, rRWebElementNode), new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, createTextNode(currentDisplayText)));
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(@NotNull SessionReplayViewThingyInterface other) {
        other.getClass();
        if (!(other instanceof ComposeEditTextThingy)) {
            return EmptyList.f87280a;
        }
        String currentDisplayText = getCurrentDisplayText();
        ComposeEditTextThingy composeEditTextThingy = (ComposeEditTextThingy) other;
        String currentDisplayText2 = composeEditTextThingy.getCurrentDisplayText();
        boolean z = this.editableText.length() > 0;
        boolean z2 = composeEditTextThingy.editableText.length() > 0;
        List<MutationRecord> listGenerateDifferences = super.generateDifferences(other);
        boolean zE = Intrinsics.e(currentDisplayText, currentDisplayText2);
        boolean z3 = z != z2;
        List<MutationRecord> list = listGenerateDifferences;
        if ((list == null || list.isEmpty()) && zE && !z3) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList((listGenerateDifferences != null ? listGenerateDifferences.size() : 0) + 2);
        if (listGenerateDifferences != null) {
            arrayList.addAll(listGenerateDifferences);
        }
        if (!zE) {
            arrayList.add(new RRWebMutationData.TextRecord(this.viewDetails.viewId, currentDisplayText2));
        }
        if (z3) {
            Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
            Map<String, String> map = attributes.metadata;
            if (z2) {
                map.getClass();
                map.put(ComposeSessionReplayConstants.CSS.PLACEHOLDER, "");
            } else {
                map.getClass();
                map.put(ComposeSessionReplayConstants.CSS.PLACEHOLDER, composeEditTextThingy.hintText);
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
        if (!(other instanceof ComposeEditTextThingy)) {
            return null;
        }
        String currentDisplayText = ((ComposeEditTextThingy) other).getCurrentDisplayText();
        if (Intrinsics.e(getCurrentDisplayText(), currentDisplayText)) {
            return null;
        }
        return new RRWebInputData(this.viewDetails.viewId, currentDisplayText, false);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public RRWebElementNode generateRRWebNode() {
        RRWebTextNode rRWebTextNodeCreateTextNode = createTextNode(getCurrentDisplayText());
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.type = ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT;
        return new RRWebElementNode(attributes, RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, kotlin.collections.a0.e(rRWebTextNodeCreateTextNode));
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.ComposeTextViewThingy, com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface other) {
        if (other == null || !(other instanceof ComposeEditTextThingy)) {
            return true;
        }
        return !equals(other);
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int hashCode() {
        return this.hintText.hashCode() + defpackage.w.b(this.viewDetails.hashCode() * 31, 31, this.editableText);
    }
}
