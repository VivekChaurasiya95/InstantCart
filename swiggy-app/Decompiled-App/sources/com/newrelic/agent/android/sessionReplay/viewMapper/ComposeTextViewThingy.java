package com.newrelic.agent.android.sessionReplay.viewMapper;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.semantics.a;
import androidx.compose.ui.semantics.m;
import androidx.compose.ui.semantics.n;
import androidx.compose.ui.semantics.o;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.w;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.font.i;
import androidx.compose.ui.text.font.p;
import androidx.compose.ui.text.h;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.x0;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayLocalConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposePrivacyUtils;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.compose.ComposeViewDetails;
import com.newrelic.agent.android.sessionReplay.internal.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001:\u0001cB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001c\u001a\u00020\u001b2\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010\"\u001a\u00020\u001b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0010H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0016¢\u0006\u0004\b+\u0010*J\u000f\u0010,\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010*J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010\u001e2\u0006\u00100\u001a\u00020\u0001H\u0016¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\b\u0012\u0004\u0012\u0002060\u001e2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u000204H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000204H\u0016¢\u0006\u0004\b;\u0010:J\u0019\u0010<\u001a\u00020\u00102\b\u00100\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b<\u0010=J'\u0010@\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u0010H\u0004¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0010¢\u0006\u0004\bB\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010ER\"\u0010'\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010F\u001a\u0004\bG\u0010(\"\u0004\bH\u0010IR\u0014\u0010J\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010O\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010KR\u0014\u0010P\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010KR\u0014\u0010Q\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010KR\u0014\u0010R\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010KR\u0014\u0010S\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010KR\u0014\u0010T\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010FR\u001a\u0010V\u001a\u00020U8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010[\u001a\u00020Z8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001b\u0010b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010*¨\u0006d"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeTextViewThingy;", "Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "viewDetails", "Landroidx/compose/ui/semantics/t;", "semanticsNode", "Lcom/newrelic/agent/android/AgentConfiguration;", "agentConfiguration", "<init>", "(Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;Landroidx/compose/ui/semantics/t;Lcom/newrelic/agent/android/AgentConfiguration;)V", "Landroidx/compose/ui/text/w0;", "layoutInput", "", "extractTextFromSemantics", "(Landroidx/compose/ui/text/w0;)Ljava/lang/String;", "node", "", "shouldMaskComposeText", "(Landroidx/compose/ui/semantics/t;)Z", "Landroidx/compose/ui/text/b1;", "textStyle", "Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeTextViewThingy$TextStyling;", "extractTextStyling", "(Landroidx/compose/ui/text/b1;)Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeTextViewThingy$TextStyling;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "cssBuilder", "", "generateTextCss", "(Ljava/lang/StringBuilder;)V", "", "getSubviews", "()Ljava/util/List;", "subviews", "setSubviews", "(Ljava/util/List;)V", "", "getViewDetails", "()Ljava/lang/Object;", "shouldRecordSubviews", "()Z", "getCssSelector", "()Ljava/lang/String;", "generateCssDescription", "generateInlineCss", "Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "generateRRWebNode", "()Lcom/newrelic/agent/android/sessionReplay/models/RRWebElementNode;", "other", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/MutationRecord;", "generateDifferences", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Ljava/util/List;", "", "parentId", "Lcom/newrelic/agent/android/sessionReplay/models/IncrementalEvent/RRWebMutationData$AddRecord;", "generateAdditionNodes", "(I)Ljava/util/List;", "getViewId", "()I", "getParentViewId", "hasChanged", "(Lcom/newrelic/agent/android/sessionReplay/viewMapper/SessionReplayViewThingyInterface;)Z", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "shouldMask", "getMaskedTextIfNeeded", "(Landroidx/compose/ui/semantics/t;Ljava/lang/String;Z)Ljava/lang/String;", "isEditableText", "Lcom/newrelic/agent/android/sessionReplay/compose/ComposeViewDetails;", "Landroidx/compose/ui/semantics/t;", "Ljava/util/List;", "Z", "getShouldRecordSubviews", "setShouldRecordSubviews", "(Z)V", "labelText", "Ljava/lang/String;", "", "fontSize", "F", "fontFamily", "textColor", "textAlign", "fontWeight", "fontStyle", "isSingleLine", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "sessionReplayConfiguration", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "getSessionReplayConfiguration", "()Lcom/newrelic/agent/android/sessionReplay/SessionReplayConfiguration;", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayLocalConfiguration;", "sessionReplayLocalConfiguration", "Lcom/newrelic/agent/android/sessionReplay/SessionReplayLocalConfiguration;", "getSessionReplayLocalConfiguration", "()Lcom/newrelic/agent/android/sessionReplay/SessionReplayLocalConfiguration;", "formattedFontSize$delegate", "Lkotlin/Lazy;", "getFormattedFontSize", "formattedFontSize", "TextStyling", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class ComposeTextViewThingy implements SessionReplayViewThingyInterface {
    public static final int $stable = 8;

    @NotNull
    private final String fontFamily;
    private final float fontSize;

    @NotNull
    private final String fontStyle;

    @NotNull
    private final String fontWeight;

    /* JADX INFO: renamed from: formattedFontSize$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy formattedFontSize;
    private final boolean isSingleLine;

    @NotNull
    private final String labelText;

    @NotNull
    private final t semanticsNode;

    @NotNull
    private final SessionReplayConfiguration sessionReplayConfiguration;

    @NotNull
    private final SessionReplayLocalConfiguration sessionReplayLocalConfiguration;
    private boolean shouldRecordSubviews;

    @NotNull
    private List<? extends SessionReplayViewThingyInterface> subviews;

    @NotNull
    private final String textAlign;

    @NotNull
    private final String textColor;

    @NotNull
    private final ComposeViewDetails viewDetails;

    public ComposeTextViewThingy(@NotNull ComposeViewDetails composeViewDetails, @NotNull t tVar, @NotNull AgentConfiguration agentConfiguration) {
        Function1 function1;
        composeViewDetails.getClass();
        tVar.getClass();
        agentConfiguration.getClass();
        this.viewDetails = composeViewDetails;
        this.semanticsNode = tVar;
        this.subviews = EmptyList.f87280a;
        SessionReplayConfiguration sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        sessionReplayConfiguration.getClass();
        this.sessionReplayConfiguration = sessionReplayConfiguration;
        SessionReplayLocalConfiguration sessionReplayLocalConfiguration = agentConfiguration.getSessionReplayLocalConfiguration();
        sessionReplayLocalConfiguration.getClass();
        this.sessionReplayLocalConfiguration = sessionReplayLocalConfiguration;
        ArrayList arrayList = new ArrayList();
        a aVar = (a) o.e(tVar.k(), m.f8229a);
        if (aVar != null && (function1 = (Function1) aVar.b) != null) {
        }
        x0 x0Var = (x0) CollectionsKt.firstOrNull(arrayList);
        w0 w0Var = x0Var != null ? x0Var.f8700a : null;
        b1 b1Var = w0Var != null ? w0Var.b : null;
        this.labelText = getMaskedTextIfNeeded(tVar, extractTextFromSemantics(w0Var), shouldMaskComposeText(tVar));
        this.isSingleLine = (x0Var != null ? x0Var.b.f8697f : 1) <= 1;
        TextStyling textStylingExtractTextStyling = extractTextStyling(b1Var);
        this.fontSize = textStylingExtractTextStyling.getFontSize();
        this.fontFamily = textStylingExtractTextStyling.getFontFamily();
        this.textColor = textStylingExtractTextStyling.getTextColor();
        this.textAlign = textStylingExtractTextStyling.getTextAlign();
        this.fontStyle = textStylingExtractTextStyling.getFontStyle();
        this.fontWeight = textStylingExtractTextStyling.getFontWeight();
        this.formattedFontSize = LazyKt.lazy(new Function0<String>() { // from class: com.newrelic.agent.android.sessionReplay.viewMapper.ComposeTextViewThingy$formattedFontSize$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return String.format(Locale.US, ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Arrays.copyOf(new Object[]{Float.valueOf(this.this$0.fontSize)}, 1));
            }
        });
    }

    private final String extractTextFromSemantics(w0 layoutInput) {
        h hVar;
        String str = (layoutInput == null || (hVar = layoutInput.f8684a) == null) ? null : hVar.b;
        return str == null ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00e3  */
    private final TextStyling extractTextStyling(b1 textStyle) {
        String str;
        String str2;
        String str3;
        p pVar;
        float fC = 14.0f;
        if (textStyle != null) {
            long j2 = textStyle.f8379a.b;
            long jB = androidx.compose.ui.unit.o.b(j2);
            if (androidx.compose.ui.unit.p.a(jB, 4294967296L)) {
                fC = androidx.compose.ui.unit.o.c(j2);
            } else if (androidx.compose.ui.unit.p.a(jB, 8589934592L)) {
                fC = androidx.compose.ui.unit.o.c(j2) * 16.0f;
            }
        }
        float f2 = fC;
        String str4 = "left";
        if (textStyle != null) {
            int i2 = textStyle.b.f8384a;
            if (i2 == 3) {
                str4 = ComposeSessionReplayConstants.CSS.CENTER;
            } else if (i2 == 6 || i2 == 2) {
                str4 = ComposeSessionReplayConstants.CSS.RIGHT;
            }
        }
        String str5 = str4;
        String strSubstring = ComposeSessionReplayConstants.Defaults.DEFAULT_TEXT_COLOR;
        if (textStyle != null) {
            long jC = textStyle.c();
            int i3 = a0.f7016l;
            String hexString = Integer.toHexString(i0.o(jC));
            if (hexString.length() > 2) {
                strSubstring = hexString.substring(2);
            }
        }
        String str6 = strSubstring;
        i iVar = textStyle != null ? textStyle.f8379a.f8637f : null;
        if (Intrinsics.e(iVar, i.f8431c)) {
            str = ComposeSessionReplayConstants.CSS.SERIF;
        } else if (Intrinsics.e(iVar, i.f8432d)) {
            str = ComposeSessionReplayConstants.CSS.MONOSPACE;
        } else {
            str = Intrinsics.e(iVar, i.f8433e) ? ComposeSessionReplayConstants.CSS.CURSIVE : ComposeSessionReplayConstants.CSS.SANS_SERIF;
        }
        androidx.compose.ui.text.font.t tVar = textStyle != null ? textStyle.f8379a.f8634c : null;
        String str7 = "normal";
        if (Intrinsics.e(tVar, androidx.compose.ui.text.font.t.f8456j)) {
            str3 = "bold";
        } else if (Intrinsics.e(tVar, androidx.compose.ui.text.font.t.f8452f)) {
            str3 = ComposeSessionReplayConstants.CSS.WEIGHT_LIGHT;
        } else if (Intrinsics.e(tVar, androidx.compose.ui.text.font.t.f8454h)) {
            str3 = ComposeSessionReplayConstants.CSS.WEIGHT_MEDIUM;
        } else if (Intrinsics.e(tVar, androidx.compose.ui.text.font.t.f8455i)) {
            str3 = ComposeSessionReplayConstants.CSS.WEIGHT_SEMI_BOLD;
        } else {
            if (!Intrinsics.e(tVar, androidx.compose.ui.text.font.t.f8457k)) {
                if (Intrinsics.e(tVar, androidx.compose.ui.text.font.t.f8458l)) {
                    str3 = ComposeSessionReplayConstants.CSS.WEIGHT_BLACK;
                } else {
                    str2 = "normal";
                }
                pVar = textStyle != null ? textStyle.f8379a.f8635d : null;
                if (pVar != null && pVar.f8446a == 1) {
                    str7 = "italic";
                }
                return new TextStyling(f2, str, str6, str5, str7, str2);
            }
            str3 = ComposeSessionReplayConstants.CSS.WEIGHT_EXTRA_BOLD;
        }
        str2 = str3;
        if (textStyle != null) {
        }
        if (pVar != null) {
            str7 = "italic";
        }
        return new TextStyling(f2, str, str6, str5, str7, str2);
    }

    private final void generateTextCss(StringBuilder cssBuilder) {
        if (this.isSingleLine) {
            cssBuilder.append("white-space: nowrap;overflow: hidden;text-overflow: ellipsis;");
        } else {
            cssBuilder.append("white-space: pre-wrap;overflow: hidden;text-overflow: ellipsis;");
        }
        cssBuilder.append(" ");
        cssBuilder.append("font-size: ");
        a1.B(cssBuilder, getFormattedFontSize(), "px; ", "color: #");
        a1.B(cssBuilder, this.textColor, ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, "text-align: ");
        a1.B(cssBuilder, this.textAlign, ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, "font-family: ");
        a1.B(cssBuilder, this.fontFamily, ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, "font-style: ");
        a1.B(cssBuilder, this.fontStyle, ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE, "font-weight: ");
        cssBuilder.append(this.fontWeight);
        cssBuilder.append(ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
    }

    private final String getFormattedFontSize() {
        return (String) this.formattedFontSize.getF87262a();
    }

    private final boolean shouldMaskComposeText(t node) {
        if (node.k().f8241a.c(w.L)) {
            return true;
        }
        boolean zC = node.k().f8241a.c(w.G);
        SessionReplayConfiguration sessionReplayConfiguration = this.sessionReplayConfiguration;
        return zC ? sessionReplayConfiguration.isMaskUserInputText() : sessionReplayConfiguration.isMaskApplicationText();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int parentId) {
        RRWebElementNode rRWebElementNode = new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
        Map<String, String> map = rRWebElementNode.attributes.metadata;
        map.getClass();
        map.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        return kotlin.collections.a0.j(new RRWebMutationData.AddRecord(parentId, null, rRWebElementNode), new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, new RRWebTextNode(this.labelText, Boolean.FALSE, NewRelicIdGenerator.generateId())));
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        generateTextCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(@NotNull SessionReplayViewThingyInterface other) {
        String str;
        other.getClass();
        if (!(other instanceof ComposeTextViewThingy)) {
            return EmptyList.f87280a;
        }
        if (!hasChanged(other)) {
            return EmptyList.f87280a;
        }
        HashMap map = new HashMap(10);
        ComposeTextViewThingy composeTextViewThingy = (ComposeTextViewThingy) other;
        ComposeViewDetails composeViewDetails = composeTextViewThingy.viewDetails;
        if (!Intrinsics.e(this.viewDetails.frame, composeViewDetails.frame)) {
            map.put("left", composeViewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.TOP, composeViewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.WIDTH, composeViewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.HEIGHT, composeViewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        if (!Intrinsics.e(this.viewDetails.backgroundColor, composeViewDetails.backgroundColor) && (str = composeViewDetails.backgroundColor) != null) {
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, str);
        }
        if (!Intrinsics.e(this.textColor, composeTextViewThingy.textColor)) {
            map.put("color", ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX + composeTextViewThingy.textColor);
        }
        if (!Intrinsics.e(this.fontFamily, composeTextViewThingy.fontFamily)) {
            map.put(ComposeSessionReplayConstants.CSS.FONT_FAMILY, composeTextViewThingy.fontFamily);
        }
        if (!Intrinsics.e(this.fontStyle, composeTextViewThingy.fontStyle)) {
            map.put(ComposeSessionReplayConstants.CSS.FONT_STYLE, composeTextViewThingy.fontStyle);
        }
        if (!Intrinsics.e(this.fontWeight, composeTextViewThingy.fontWeight)) {
            map.put(ComposeSessionReplayConstants.CSS.FONT_WEIGHT, composeTextViewThingy.fontWeight);
        }
        if (!Intrinsics.e(this.textAlign, composeTextViewThingy.textAlign)) {
            map.put(ComposeSessionReplayConstants.CSS.TEXT_ALIGN, composeTextViewThingy.textAlign);
        }
        float f2 = this.fontSize;
        float f3 = composeTextViewThingy.fontSize;
        if (f2 != f3) {
            map.put(ComposeSessionReplayConstants.CSS.FONT_SIZE, String.format(Locale.US, ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL_PX, Arrays.copyOf(new Object[]{Float.valueOf(f3)}, 1)));
        }
        if (this.viewDetails.isHidden() != composeTextViewThingy.viewDetails.isHidden()) {
            map.put("visibility", composeTextViewThingy.viewDetails.isHidden() ? "hidden" : "visible");
        }
        ArrayList arrayList = new ArrayList(2);
        Attributes attributes = new Attributes(this.viewDetails.getCssSelector());
        attributes.metadata = map;
        arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        if (!Intrinsics.e(this.labelText, composeTextViewThingy.labelText)) {
            arrayList.add(new RRWebMutationData.TextRecord(this.viewDetails.viewId, composeTextViewThingy.labelText));
        }
        if (map.isEmpty() && Intrinsics.e(this.labelText, composeTextViewThingy.labelText)) {
            return null;
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(" ");
        generateTextCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, kotlin.collections.a0.e(new RRWebTextNode(this.labelText, Boolean.FALSE, NewRelicIdGenerator.generateId())));
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public String getCssSelector() {
        String cssSelector = this.viewDetails.getCssSelector();
        cssSelector.getClass();
        return cssSelector;
    }

    @NotNull
    public final String getMaskedTextIfNeeded(@NotNull t node, @NotNull String text, boolean shouldMask) {
        node.getClass();
        text.getClass();
        if (text.length() != 0) {
            String effectivePrivacyTag = ComposePrivacyUtils.INSTANCE.getEffectivePrivacyTag(node);
            boolean z = this.sessionReplayConfiguration.getMode().equals(ComposeSessionReplayConstants.Modes.CUSTOM) && effectivePrivacyTag.equals(ComposeSessionReplayConstants.PrivacyTags.UNMASK);
            boolean zEquals = effectivePrivacyTag.equals(ComposeSessionReplayConstants.PrivacyTags.MASK);
            if ((shouldMask && !z) || (!shouldMask && zEquals)) {
                return x.s(text.length(), ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
            }
        }
        return text;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @NotNull
    public final SessionReplayConfiguration getSessionReplayConfiguration() {
        return this.sessionReplayConfiguration;
    }

    @NotNull
    public final SessionReplayLocalConfiguration getSessionReplayLocalConfiguration() {
        return this.sessionReplayLocalConfiguration;
    }

    public final boolean getShouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @NotNull
    public List<SessionReplayViewThingyInterface> getSubviews() {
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
    public boolean hasChanged(SessionReplayViewThingyInterface other) {
        if (other != null && (other instanceof ComposeTextViewThingy)) {
            ComposeTextViewThingy composeTextViewThingy = (ComposeTextViewThingy) other;
            if (Intrinsics.e(this.viewDetails, composeTextViewThingy.viewDetails) && Intrinsics.e(this.labelText, composeTextViewThingy.labelText) && this.fontSize == composeTextViewThingy.fontSize && Intrinsics.e(this.textColor, composeTextViewThingy.textColor) && Intrinsics.e(this.textAlign, composeTextViewThingy.textAlign) && Intrinsics.e(this.fontFamily, composeTextViewThingy.fontFamily) && Intrinsics.e(this.fontStyle, composeTextViewThingy.fontStyle) && Intrinsics.e(this.fontWeight, composeTextViewThingy.fontWeight)) {
                return false;
            }
        }
        return true;
    }

    public final boolean isEditableText() {
        n nVarK = this.semanticsNode.k();
        return nVarK.f8241a.c(w.G);
    }

    public final void setShouldRecordSubviews(boolean z) {
        this.shouldRecordSubviews = z;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public void setSubviews(@NotNull List<? extends SessionReplayViewThingyInterface> subviews) {
        subviews.getClass();
        this.subviews = subviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006 "}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/viewMapper/ComposeTextViewThingy$TextStyling;", "", "fontSize", "", "fontFamily", "", "textColor", "textAlign", "fontStyle", "fontWeight", "(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFontFamily", "()Ljava/lang/String;", "getFontSize", "()F", "getFontStyle", "getFontWeight", "getTextAlign", "getTextColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class TextStyling {

        @NotNull
        private final String fontFamily;
        private final float fontSize;

        @NotNull
        private final String fontStyle;

        @NotNull
        private final String fontWeight;

        @NotNull
        private final String textAlign;

        @NotNull
        private final String textColor;

        public TextStyling(float f2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
            this.fontSize = f2;
            this.fontFamily = str;
            this.textColor = str2;
            this.textAlign = str3;
            this.fontStyle = str4;
            this.fontWeight = str5;
        }

        public static /* synthetic */ TextStyling copy$default(TextStyling textStyling, float f2, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                f2 = textStyling.fontSize;
            }
            if ((i2 & 2) != 0) {
                str = textStyling.fontFamily;
            }
            if ((i2 & 4) != 0) {
                str2 = textStyling.textColor;
            }
            if ((i2 & 8) != 0) {
                str3 = textStyling.textAlign;
            }
            if ((i2 & 16) != 0) {
                str4 = textStyling.fontStyle;
            }
            if ((i2 & 32) != 0) {
                str5 = textStyling.fontWeight;
            }
            String str6 = str4;
            String str7 = str5;
            return textStyling.copy(f2, str, str2, str3, str6, str7);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getFontSize() {
            return this.fontSize;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getFontFamily() {
            return this.fontFamily;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getTextColor() {
            return this.textColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTextAlign() {
            return this.textAlign;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getFontStyle() {
            return this.fontStyle;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getFontWeight() {
            return this.fontWeight;
        }

        @NotNull
        public final TextStyling copy(float fontSize, @NotNull String fontFamily, @NotNull String textColor, @NotNull String textAlign, @NotNull String fontStyle, @NotNull String fontWeight) {
            fontFamily.getClass();
            textColor.getClass();
            textAlign.getClass();
            fontStyle.getClass();
            fontWeight.getClass();
            return new TextStyling(fontSize, fontFamily, textColor, textAlign, fontStyle, fontWeight);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextStyling)) {
                return false;
            }
            TextStyling textStyling = (TextStyling) other;
            return Float.valueOf(this.fontSize).equals(Float.valueOf(textStyling.fontSize)) && Intrinsics.e(this.fontFamily, textStyling.fontFamily) && Intrinsics.e(this.textColor, textStyling.textColor) && Intrinsics.e(this.textAlign, textStyling.textAlign) && Intrinsics.e(this.fontStyle, textStyling.fontStyle) && Intrinsics.e(this.fontWeight, textStyling.fontWeight);
        }

        @NotNull
        public final String getFontFamily() {
            return this.fontFamily;
        }

        public final float getFontSize() {
            return this.fontSize;
        }

        @NotNull
        public final String getFontStyle() {
            return this.fontStyle;
        }

        @NotNull
        public final String getFontWeight() {
            return this.fontWeight;
        }

        @NotNull
        public final String getTextAlign() {
            return this.textAlign;
        }

        @NotNull
        public final String getTextColor() {
            return this.textColor;
        }

        public int hashCode() {
            return this.fontWeight.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(Float.hashCode(this.fontSize) * 31, 31, this.fontFamily), 31, this.textColor), 31, this.textAlign), 31, this.fontStyle);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("TextStyling(fontSize=");
            sb.append(this.fontSize);
            sb.append(", fontFamily=");
            sb.append(this.fontFamily);
            sb.append(", textColor=");
            sb.append(this.textColor);
            sb.append(", textAlign=");
            sb.append(this.textAlign);
            sb.append(", fontStyle=");
            sb.append(this.fontStyle);
            sb.append(", fontWeight=");
            return l.t(sb, this.fontWeight, ')');
        }

        public /* synthetic */ TextStyling(float f2, String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f2, str, str2, str3, (i2 & 16) != 0 ? "normal" : str4, (i2 & 32) != 0 ? "normal" : str5);
        }
    }
}
