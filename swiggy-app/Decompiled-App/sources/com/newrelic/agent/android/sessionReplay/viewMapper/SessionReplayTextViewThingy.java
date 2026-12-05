package com.newrelic.agent.android.sessionReplay.viewMapper;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.newrelic.agent.android.AgentConfiguration;
import com.newrelic.agent.android.R;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.sessionReplay.SessionReplayConfiguration;
import com.newrelic.agent.android.sessionReplay.SessionReplayLocalConfiguration;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.sessionReplay.internal.NewRelicIdGenerator;
import com.newrelic.agent.android.sessionReplay.internal.TextViewUtil;
import com.newrelic.agent.android.sessionReplay.models.Attributes;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.MutationRecord;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMutationData;
import com.newrelic.agent.android.sessionReplay.models.RRWebElementNode;
import com.newrelic.agent.android.sessionReplay.models.RRWebTextNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SessionReplayTextViewThingy implements SessionReplayViewThingyInterface {
    private static final AgentLog log = AgentLogManager.getAgentLog();
    private String fontFamily;
    private String fontName;
    private float fontSize;
    private String labelText;
    protected SessionReplayConfiguration sessionReplayConfiguration;
    protected SessionReplayLocalConfiguration sessionReplayLocalConfiguration;
    private String textAlign;
    private String textColor;
    protected final int textNodeId;
    private ViewDetails viewDetails;
    private List<? extends SessionReplayViewThingyInterface> subviews = new ArrayList();
    public boolean shouldRecordSubviews = false;

    /* JADX WARN: Code duplicated, block: B:32:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    public SessionReplayTextViewThingy(ViewDetails viewDetails, TextView textView, AgentConfiguration agentConfiguration) {
        boolean zIsMaskUserInputText;
        this.sessionReplayLocalConfiguration = agentConfiguration.getSessionReplayLocalConfiguration();
        this.sessionReplayConfiguration = agentConfiguration.getSessionReplayConfiguration();
        this.viewDetails = viewDetails;
        this.textNodeId = getStableNodeId(textView, "NewRelicSessionReplayTextNodeId");
        String string = textView.getText() != null ? textView.getText().toString() : "";
        int inputType = textView.getInputType() & 4080;
        if (inputType == 128 || inputType == 144 || inputType == 224 || inputType == 16) {
            zIsMaskUserInputText = true;
        } else {
            boolean z = textView instanceof EditText;
            SessionReplayConfiguration sessionReplayConfiguration = this.sessionReplayConfiguration;
            zIsMaskUserInputText = z ? sessionReplayConfiguration.isMaskUserInputText() : sessionReplayConfiguration.isMaskApplicationText();
        }
        this.labelText = getMaskedTextIfNeeded(textView, string, zIsMaskUserInputText);
        this.fontSize = textView.getTextSize() / textView.getContext().getResources().getDisplayMetrics().density;
        Typeface typeface = textView.getTypeface();
        this.fontName = "default";
        this.fontFamily = getFontFamily(typeface);
        this.textAlign = resolveAlignmentFromGravity(textView);
        int textAlignment = textView.getTextAlignment();
        if (textAlignment == 2) {
            this.textAlign = "left";
        } else if (textAlignment == 3) {
            this.textAlign = ComposeSessionReplayConstants.CSS.RIGHT;
        } else if (textAlignment == 4) {
            this.textAlign = ComposeSessionReplayConstants.CSS.CENTER;
        } else if (textAlignment == 5) {
            this.textAlign = "left";
        } else if (textAlignment == 6) {
            this.textAlign = ComposeSessionReplayConstants.CSS.RIGHT;
        }
        this.textColor = TextViewUtil.colorToRgbHex(TextViewUtil.getTextColor(textView));
    }

    private boolean checkMaskUnMaskViewClass(Set<String> set, TextView textView) {
        for (Class<?> superclass = textView.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (set != null && set.contains(superclass.getName())) {
                return true;
            }
        }
        return false;
    }

    private static String extractFontFamilyValue(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf("font-family:")) < 0) {
            return null;
        }
        int i2 = iIndexOf + 12;
        int iIndexOf2 = str.indexOf(59, i2);
        if (iIndexOf2 < 0) {
            iIndexOf2 = str.length();
        }
        String strTrim = str.substring(i2, iIndexOf2).trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        return strTrim;
    }

    private void generateTextCss(StringBuilder sb) {
        String str;
        String str2;
        if (sb == null) {
            return;
        }
        try {
            str = String.format(Locale.US, ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL, Float.valueOf(this.fontSize));
        } catch (Throwable unused) {
            str = "0.00";
        }
        try {
            if (this.fontFamily != null) {
                str2 = this.fontFamily + " ";
            } else {
                str2 = "";
            }
            String str3 = this.textColor;
            if (str3 == null) {
                str3 = ComposeSessionReplayConstants.Defaults.DEFAULT_TEXT_COLOR;
            }
            String str4 = this.textAlign;
            if (str4 == null) {
                str4 = "left";
            }
            sb.append("white-space: pre-wrap;overflow: hidden;text-overflow: ellipsis;font-size: " + str + "px; " + str2 + "color: #" + str3 + "; text-align: " + str4 + ComposeSessionReplayConstants.Formats.SEMICOLON_SPACE);
        } catch (Throwable th) {
            log.error("Failed to generate text CSS for session replay", th);
        }
    }

    private String getFontFamily(Typeface typeface) {
        if (typeface == null) {
            return "font-weight: normal; font-style: normal;";
        }
        StringBuilder sb = new StringBuilder();
        if (typeface.equals(Typeface.MONOSPACE)) {
            sb.append("font-family: monospace;");
        } else if (typeface.equals(Typeface.SERIF)) {
            sb.append("font-family: serif;");
        } else {
            sb.append("font-family: sans-serif;");
        }
        int style = typeface.getStyle();
        if ((style & 1) != 0) {
            sb.append(" font-weight: bold;");
        }
        if ((style & 2) != 0) {
            sb.append(" font-style: italic;");
        }
        return sb.toString();
    }

    private static int getStableNodeId(View view, String str) {
        int iHashCode = str.hashCode();
        Integer numValueOf = (Integer) view.getTag(iHashCode);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(NewRelicIdGenerator.generateId());
            view.setTag(iHashCode, numValueOf);
        }
        return numValueOf.intValue();
    }

    private String resolveAlignmentFromGravity(TextView textView) {
        int gravity = textView.getGravity() & 7;
        if (gravity == 1) {
            return ComposeSessionReplayConstants.CSS.CENTER;
        }
        if (gravity == 5) {
            return ComposeSessionReplayConstants.CSS.RIGHT;
        }
        if (gravity != 17) {
            return gravity != 8388613 ? "left" : ComposeSessionReplayConstants.CSS.RIGHT;
        }
        return ComposeSessionReplayConstants.CSS.CENTER;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<RRWebMutationData.AddRecord> generateAdditionNodes(int i2) {
        RRWebElementNode rRWebElementNode = new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList());
        rRWebElementNode.attributes.metadata.put(ComposeSessionReplayConstants.CSS.STYLE, generateInlineCss());
        String str = this.labelText;
        if (str == null) {
            str = "";
        }
        RRWebTextNode rRWebTextNode = new RRWebTextNode(str, Boolean.FALSE, this.textNodeId);
        RRWebMutationData.AddRecord addRecord = new RRWebMutationData.AddRecord(i2, null, rRWebElementNode);
        RRWebMutationData.AddRecord addRecord2 = new RRWebMutationData.AddRecord(this.viewDetails.viewId, null, rRWebTextNode);
        ArrayList arrayList = new ArrayList();
        arrayList.add(addRecord);
        arrayList.add(addRecord2);
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    @SuppressLint({"DefaultLocale"})
    public String generateCssDescription() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateCssDescription());
        sb.append("");
        generateTextCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<MutationRecord> generateDifferences(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        String str;
        String str2;
        String fontFamily;
        String strExtractFontFamilyValue;
        String textColor;
        String str3;
        if (!(sessionReplayViewThingyInterface instanceof SessionReplayTextViewThingy)) {
            return Collections.EMPTY_LIST;
        }
        HashMap map = new HashMap();
        if (sessionReplayViewThingyInterface.getViewDetails() == null) {
            return Collections.EMPTY_LIST;
        }
        ViewDetails viewDetails = (ViewDetails) sessionReplayViewThingyInterface.getViewDetails();
        if (viewDetails != null && !this.viewDetails.frame.equals(viewDetails.frame)) {
            map.put("left", viewDetails.frame.left + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.TOP, viewDetails.frame.top + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.WIDTH, viewDetails.frame.width() + ComposeSessionReplayConstants.CSS.PX_UNIT);
            map.put(ComposeSessionReplayConstants.CSS.HEIGHT, viewDetails.frame.height() + ComposeSessionReplayConstants.CSS.PX_UNIT);
        }
        String str4 = this.viewDetails.backgroundColor;
        if (str4 == null || (str3 = viewDetails.backgroundColor) == null) {
            if (viewDetails != null && (str = viewDetails.backgroundColor) != null) {
                map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, str);
            }
        } else if (!str4.equals(str3)) {
            map.put(ComposeSessionReplayConstants.CSS.BACKGROUND_COLOR, viewDetails.backgroundColor);
        }
        if (this.textColor != null && (textColor = ((SessionReplayTextViewThingy) sessionReplayViewThingyInterface).getTextColor()) != null && !this.textColor.equals(textColor)) {
            map.put("color", ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(textColor));
        }
        if (this.fontFamily != null && (fontFamily = ((SessionReplayTextViewThingy) sessionReplayViewThingyInterface).getFontFamily()) != null && !this.fontFamily.equals(fontFamily) && (strExtractFontFamilyValue = extractFontFamilyValue(fontFamily)) != null) {
            map.put(ComposeSessionReplayConstants.CSS.FONT_FAMILY, strExtractFontFamilyValue);
        }
        String str5 = this.textAlign;
        if (str5 != null && (str2 = ((SessionReplayTextViewThingy) sessionReplayViewThingyInterface).textAlign) != null && !str5.equals(str2)) {
            map.put(ComposeSessionReplayConstants.CSS.TEXT_ALIGN, str2);
        }
        SessionReplayTextViewThingy sessionReplayTextViewThingy = (SessionReplayTextViewThingy) sessionReplayViewThingyInterface;
        if (this.fontSize != sessionReplayTextViewThingy.getFontSize()) {
            map.put(ComposeSessionReplayConstants.CSS.FONT_SIZE, String.format(Locale.US, ComposeSessionReplayConstants.Formats.FLOAT_TWO_DECIMAL_PX, Float.valueOf(sessionReplayTextViewThingy.getFontSize())));
        }
        ArrayList arrayList = new ArrayList();
        if (!map.isEmpty()) {
            Attributes attributes = new Attributes(this.viewDetails.getCSSSelector());
            attributes.setMetadata(map);
            arrayList.add(new RRWebMutationData.AttributeRecord(this.viewDetails.viewId, attributes));
        }
        String str6 = this.labelText;
        if (str6 != null && !str6.equals(sessionReplayTextViewThingy.getLabelText())) {
            arrayList.add(new RRWebMutationData.TextRecord(this.textNodeId, sessionReplayTextViewThingy.getLabelText()));
        }
        return arrayList;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String generateInlineCss() {
        StringBuilder sb = new StringBuilder(this.viewDetails.generateInlineCSS());
        sb.append(" ");
        generateTextCss(sb);
        return sb.toString();
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public RRWebElementNode generateRRWebNode() {
        return new RRWebElementNode(new Attributes(this.viewDetails.getCssSelector()), RRWebElementNode.TAG_TYPE_DIV, this.viewDetails.viewId, new ArrayList(Collections.singletonList(new RRWebTextNode(this.labelText, Boolean.FALSE, this.textNodeId))));
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public String getCssSelector() {
        return this.viewDetails.getCssSelector();
    }

    public String getFontName() {
        return this.fontName;
    }

    public float getFontSize() {
        return this.fontSize;
    }

    public String getLabelText() {
        return this.labelText;
    }

    public String getMaskedTextIfNeeded(TextView textView, String str, boolean z) {
        if (!str.isEmpty()) {
            Object tag = textView.getTag();
            Object tag2 = textView.getTag(R.id.newrelic_privacy);
            boolean z2 = true;
            boolean z3 = Objects.equals(this.sessionReplayConfiguration.getMode(), ComposeSessionReplayConstants.Modes.CUSTOM) && (ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag) || ComposeSessionReplayConstants.PrivacyTags.UNMASK.equals(tag2) || ((textView.getTag() != null && (this.sessionReplayConfiguration.shouldUnmaskViewTag(textView.getTag().toString()) || this.sessionReplayLocalConfiguration.shouldUnmaskViewTag(textView.getTag().toString()))) || checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getUnmaskedViewClasses(), textView) || checkMaskUnMaskViewClass(this.sessionReplayLocalConfiguration.getUnmaskedViewClasses(), textView)));
            if (!ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag) && !ComposeSessionReplayConstants.PrivacyTags.MASK.equals(tag2) && ((textView.getTag() == null || (!this.sessionReplayConfiguration.shouldMaskViewTag(textView.getTag().toString()) && !this.sessionReplayLocalConfiguration.shouldMaskViewTag(textView.getTag().toString()))) && !checkMaskUnMaskViewClass(this.sessionReplayConfiguration.getMaskedViewClasses(), textView) && !checkMaskUnMaskViewClass(this.sessionReplayLocalConfiguration.getMaskedViewClasses(), textView))) {
                z2 = false;
            }
            if ((z && !z3) || (!z && z2)) {
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < str.length(); i2++) {
                    sb.append('*');
                }
                return sb.toString();
            }
        }
        return str;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getParentViewId() {
        return this.viewDetails.parentId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public List<? extends SessionReplayViewThingyInterface> getSubviews() {
        return this.subviews;
    }

    public String getTextColor() {
        return this.textColor;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public int getViewId() {
        return this.viewDetails.viewId;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean hasChanged(SessionReplayViewThingyInterface sessionReplayViewThingyInterface) {
        return (sessionReplayViewThingyInterface != null && (sessionReplayViewThingyInterface instanceof SessionReplayTextViewThingy) && hashCode() == sessionReplayViewThingyInterface.hashCode()) ? false : true;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public void setSubviews(List<? extends SessionReplayViewThingyInterface> list) {
        this.subviews = list;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public boolean shouldRecordSubviews() {
        return this.shouldRecordSubviews;
    }

    @Override // com.newrelic.agent.android.sessionReplay.viewMapper.SessionReplayViewThingyInterface
    public ViewDetails getViewDetails() {
        return this.viewDetails;
    }

    public String getFontFamily() {
        return this.fontFamily;
    }
}
