package com.newrelic.agent.android.sessionReplay;

import androidx.camera.camera2.internal.l;
import com.newrelic.com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SessionReplayConfiguration {
    static Double sampleSeed = Double.valueOf(100.0d);
    private Set<String> maskedViewClasses;
    private Set<String> maskedViewTags;
    private Set<String> unmaskedViewClasses;
    private Set<String> unmaskedViewTags;

    @SerializedName("enabled")
    private boolean enabled = false;

    @SerializedName("sampling_rate")
    private double samplingRate = 10.0d;

    @SerializedName("error_sampling_rate")
    private double errorSamplingRate = 100.0d;

    @SerializedName("mode")
    private String mode = "default";

    @SerializedName("mask_application_text")
    private boolean maskApplicationText = true;

    @SerializedName("mask_user_input_text")
    private boolean maskUserInputText = true;

    @SerializedName("mask_all_user_touches")
    private boolean maskAllUserTouches = false;

    @SerializedName("mask_all_images")
    private boolean maskAllImages = true;

    @SerializedName("custom_masking_rules")
    private List<CustomMaskingRule> customMaskingRules = new ArrayList();
    private TextMaskingStrategy textMaskingStrategy = TextMaskingStrategy.MASK_ALL_TEXT;

    public static class CustomMaskingRule {

        @SerializedName("identifier")
        private String identifier;

        @SerializedName("name")
        private List<String> name = new ArrayList();

        @SerializedName("operator")
        private String operator;

        @SerializedName("type")
        private String type;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                CustomMaskingRule customMaskingRule = (CustomMaskingRule) obj;
                if (Objects.equals(this.identifier, customMaskingRule.identifier) && Objects.equals(this.name, customMaskingRule.name) && Objects.equals(this.operator, customMaskingRule.operator) && Objects.equals(this.type, customMaskingRule.type)) {
                    return true;
                }
            }
            return false;
        }

        public String getIdentifier() {
            return this.identifier;
        }

        public List<String> getName() {
            return this.name;
        }

        public String getOperator() {
            return this.operator;
        }

        public String getType() {
            return this.type;
        }

        public int hashCode() {
            return Objects.hash(this.identifier, this.name, this.operator, this.type);
        }

        public void setIdentifier(String str) {
            this.identifier = str;
        }

        public void setName(List<String> list) {
            this.name = list;
        }

        public void setOperator(String str) {
            this.operator = str;
        }

        public void setType(String str) {
            this.type = str;
        }

        public String toString() {
            String str = this.identifier;
            String strValueOf = String.valueOf(this.name);
            return l.w(w.w("CustomMaskingRule{identifier='", str, "', name=", strValueOf, ", operator='"), this.operator, "', type='", this.type, "'}");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processCustomMaskingRules$0(CustomMaskingRule customMaskingRule) {
        if (customMaskingRule == null || customMaskingRule.getOperator() == null || customMaskingRule.getType() == null || customMaskingRule.getIdentifier() == null) {
            return;
        }
        if (customMaskingRule.getOperator().equals("equals") && customMaskingRule.getType().equals("mask") && customMaskingRule.getIdentifier().equals("tag")) {
            if (customMaskingRule.getName() != null) {
                this.maskedViewTags.addAll(customMaskingRule.getName());
                return;
            }
            return;
        }
        if (customMaskingRule.getOperator().equals("equals") && customMaskingRule.getType().equals("unmask") && customMaskingRule.getIdentifier().equals("tag")) {
            if (customMaskingRule.getName() != null) {
                this.unmaskedViewTags.addAll(customMaskingRule.getName());
            }
        } else if (customMaskingRule.getOperator().equals("equals") && customMaskingRule.getType().equals("mask") && customMaskingRule.getIdentifier().equals("class")) {
            if (customMaskingRule.getName() != null) {
                this.maskedViewClasses.addAll(customMaskingRule.getName());
            }
        } else if (customMaskingRule.getOperator().equals("equals") && customMaskingRule.getType().equals("unmask") && customMaskingRule.getIdentifier().equals("class") && customMaskingRule.getName() != null) {
            this.unmaskedViewClasses.addAll(customMaskingRule.getName());
        }
    }

    public static Double reseed() {
        Double dValueOf = Double.valueOf(Math.round((Math.random() * 100.0d) * 1000000.0d) / 1000000.0d);
        sampleSeed = dValueOf;
        return dValueOf;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            SessionReplayConfiguration sessionReplayConfiguration = (SessionReplayConfiguration) obj;
            if (this.enabled == sessionReplayConfiguration.enabled && Double.compare(sessionReplayConfiguration.samplingRate, this.samplingRate) == 0 && Double.compare(sessionReplayConfiguration.errorSamplingRate, this.errorSamplingRate) == 0 && this.maskApplicationText == sessionReplayConfiguration.maskApplicationText && this.maskUserInputText == sessionReplayConfiguration.maskUserInputText && this.maskAllUserTouches == sessionReplayConfiguration.maskAllUserTouches && this.maskAllImages == sessionReplayConfiguration.maskAllImages && Objects.equals(this.mode, sessionReplayConfiguration.mode) && Objects.equals(this.customMaskingRules, sessionReplayConfiguration.customMaskingRules) && this.textMaskingStrategy == sessionReplayConfiguration.textMaskingStrategy) {
                return true;
            }
        }
        return false;
    }

    public List<CustomMaskingRule> getCustomMaskingRules() {
        return this.customMaskingRules;
    }

    public double getErrorSamplingRate() {
        return this.errorSamplingRate;
    }

    public Set<String> getMaskedViewClasses() {
        return this.maskedViewClasses;
    }

    public Set<String> getMaskedViewTags() {
        return this.maskedViewTags;
    }

    public String getMode() {
        return this.mode;
    }

    public double getSamplingRate() {
        return this.samplingRate;
    }

    public TextMaskingStrategy getTextMaskingStrategy() {
        return this.textMaskingStrategy;
    }

    public Set<String> getUnmaskedViewClasses() {
        return this.unmaskedViewClasses;
    }

    public Set<String> getUnmaskedViewTags() {
        return this.unmaskedViewTags;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.enabled), Double.valueOf(this.samplingRate), Double.valueOf(this.errorSamplingRate), this.mode, Boolean.valueOf(this.maskApplicationText), Boolean.valueOf(this.maskUserInputText), Boolean.valueOf(this.maskAllUserTouches), Boolean.valueOf(this.maskAllImages), this.customMaskingRules, this.textMaskingStrategy);
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public boolean isErrorSampled() {
        return sampleSeed.doubleValue() <= this.errorSamplingRate;
    }

    public boolean isMaskAllImages() {
        return this.maskAllImages;
    }

    public boolean isMaskAllUserTouches() {
        return this.maskAllUserTouches;
    }

    public boolean isMaskApplicationText() {
        return this.maskApplicationText;
    }

    public boolean isMaskUserInputText() {
        return this.maskUserInputText;
    }

    public boolean isSampled() {
        return sampleSeed.doubleValue() <= this.samplingRate;
    }

    public boolean isSessionReplayEnabled() {
        return this.enabled;
    }

    public void processCustomMaskingRules() {
        Set<String> set = this.maskedViewTags;
        if (set == null) {
            this.maskedViewTags = new HashSet();
        } else {
            set.clear();
        }
        Set<String> set2 = this.unmaskedViewTags;
        if (set2 == null) {
            this.unmaskedViewTags = new HashSet();
        } else {
            set2.clear();
        }
        Set<String> set3 = this.maskedViewClasses;
        if (set3 == null) {
            this.maskedViewClasses = new HashSet();
        } else {
            set3.clear();
        }
        Set<String> set4 = this.unmaskedViewClasses;
        if (set4 == null) {
            this.unmaskedViewClasses = new HashSet();
        } else {
            set4.clear();
        }
        List<CustomMaskingRule> list = this.customMaskingRules;
        if (list != null) {
            list.forEach(new com.newrelic.agent.android.aei.b(this, 1));
        }
    }

    public void setConfiguration(SessionReplayConfiguration sessionReplayConfiguration) {
        if (sessionReplayConfiguration.equals(this)) {
            return;
        }
        this.enabled = sessionReplayConfiguration.enabled;
        this.samplingRate = sessionReplayConfiguration.samplingRate;
        this.errorSamplingRate = sessionReplayConfiguration.errorSamplingRate;
        this.mode = sessionReplayConfiguration.mode;
        this.maskApplicationText = sessionReplayConfiguration.maskApplicationText;
        this.maskUserInputText = sessionReplayConfiguration.maskUserInputText;
        this.maskAllUserTouches = sessionReplayConfiguration.maskAllUserTouches;
        this.maskAllImages = sessionReplayConfiguration.maskAllImages;
        this.customMaskingRules = new ArrayList(sessionReplayConfiguration.customMaskingRules);
        this.textMaskingStrategy = sessionReplayConfiguration.textMaskingStrategy;
    }

    public void setCustomMaskingRules(List<CustomMaskingRule> list) {
        this.customMaskingRules = list;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public void setErrorSamplingRate(double d2) {
        this.errorSamplingRate = d2;
    }

    public void setMaskAllImages(boolean z) {
        this.maskAllImages = z;
    }

    public void setMaskAllUserTouches(boolean z) {
        this.maskAllUserTouches = z;
    }

    public void setMaskApplicationText(boolean z) {
        this.maskApplicationText = z;
        if (z) {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_ALL_TEXT;
        } else if (this.maskUserInputText) {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_USER_INPUT_TEXT;
        } else {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_NO_TEXT;
        }
    }

    public void setMaskUserInputText(boolean z) {
        this.maskUserInputText = z;
        if (this.maskApplicationText) {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_ALL_TEXT;
        } else if (z) {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_USER_INPUT_TEXT;
        } else {
            this.textMaskingStrategy = TextMaskingStrategy.MASK_NO_TEXT;
        }
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setSamplingRate(double d2) {
        this.samplingRate = d2;
    }

    public void setTextMaskingStrategy(TextMaskingStrategy textMaskingStrategy) {
        this.textMaskingStrategy = textMaskingStrategy;
    }

    public boolean shouldMaskViewTag(String str) {
        Set<String> set = this.maskedViewTags;
        return set != null && set.contains(str);
    }

    public boolean shouldUnmaskViewTag(String str) {
        Set<String> set = this.unmaskedViewTags;
        return set != null && set.contains(str);
    }

    public String toString() {
        boolean z = this.enabled;
        double d2 = this.samplingRate;
        double d3 = this.errorSamplingRate;
        String str = this.mode;
        boolean z2 = this.maskApplicationText;
        boolean z3 = this.maskUserInputText;
        boolean z4 = this.maskAllUserTouches;
        boolean z5 = this.maskAllImages;
        String strValueOf = String.valueOf(this.textMaskingStrategy);
        String strValueOf2 = String.valueOf(this.customMaskingRules);
        String strValueOf3 = String.valueOf(this.maskedViewClasses);
        String strValueOf4 = String.valueOf(this.unmaskedViewClasses);
        String strValueOf5 = String.valueOf(this.maskedViewTags);
        String strValueOf6 = String.valueOf(this.unmaskedViewTags);
        StringBuilder sb = new StringBuilder("MobileSessionReplayConfiguration{enabled=");
        sb.append(z);
        sb.append(", samplingRate=");
        sb.append(d2);
        com.google.android.gms.internal.mlkit_genai_prompt.a.p(sb, ", errorSamplingRate=", d3, ", mode='");
        androidx.compose.ui.unit.a.A(sb, str, "', maskApplicationText=", z2, ", maskUserInputText=");
        com.airbnb.lottie.compose.a.A(sb, z3, ", maskAllUserTouches=", z4, ", maskAllImages=");
        androidx.compose.ui.unit.a.B(sb, z5, ", textMaskingStrategy=", strValueOf, ", customMaskingRules=");
        androidx.compose.ui.unit.a.z(sb, strValueOf2, ", maskedViewClasses=", strValueOf3, ", unmaskedViewClasses=");
        androidx.compose.ui.unit.a.z(sb, strValueOf4, ", maskedViewTags=", strValueOf5, ", unmaskedViewTags=");
        return l.v(sb, strValueOf6, "}");
    }
}
