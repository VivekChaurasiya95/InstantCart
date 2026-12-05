package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutButton;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "link", "", "ctaType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutButtonType;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutButtonType;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getLink", "()Ljava/lang/String;", "getCtaType", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineoutButtonType;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DineoutButton {

    @NotNull
    private final DineoutButtonType ctaType;

    @NotNull
    private final String link;
    private final TextInfoV2 text;

    public /* synthetic */ DineoutButton(TextInfoV2 textInfoV2, String str, DineoutButtonType dineoutButtonType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfoV2, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? DineoutButtonType.INVALID : dineoutButtonType);
    }

    public static /* synthetic */ DineoutButton copy$default(DineoutButton dineoutButton, TextInfoV2 textInfoV2, String str, DineoutButtonType dineoutButtonType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = dineoutButton.text;
        }
        if ((i2 & 2) != 0) {
            str = dineoutButton.link;
        }
        if ((i2 & 4) != 0) {
            dineoutButtonType = dineoutButton.ctaType;
        }
        return dineoutButton.copy(textInfoV2, str, dineoutButtonType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DineoutButtonType getCtaType() {
        return this.ctaType;
    }

    @NotNull
    public final DineoutButton copy(TextInfoV2 text, @NotNull String link, @NotNull DineoutButtonType ctaType) {
        link.getClass();
        ctaType.getClass();
        return new DineoutButton(text, link, ctaType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DineoutButton)) {
            return false;
        }
        DineoutButton dineoutButton = (DineoutButton) other;
        return Intrinsics.e(this.text, dineoutButton.text) && Intrinsics.e(this.link, dineoutButton.link) && this.ctaType == dineoutButton.ctaType;
    }

    @NotNull
    public final DineoutButtonType getCtaType() {
        return this.ctaType;
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.text;
        return this.ctaType.hashCode() + w.b((textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31, 31, this.link);
    }

    @NotNull
    public String toString() {
        return "DineoutButton(text=" + this.text + ", link=" + this.link + ", ctaType=" + this.ctaType + ")";
    }

    public DineoutButton(TextInfoV2 textInfoV2, @NotNull String str, @NotNull DineoutButtonType dineoutButtonType) {
        str.getClass();
        dineoutButtonType.getClass();
        this.text = textInfoV2;
        this.link = str;
        this.ctaType = dineoutButtonType;
    }

    public DineoutButton() {
        this(null, null, null, 7, null);
    }
}
