package in.swiggy.android.tejas.commons.feature.menu.health.model;

import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/health/model/MenuSpecialItemCategoryTags;", "Ljava/io/Serializable;", "id", "", "backgroundColor", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "textColor", "font", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/model/LabelFont;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getBackgroundColor", "getText", "getTextColor", "getFont", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MenuSpecialItemCategoryTags implements Serializable {

    @SerializedName("backgroundColor")
    @NotNull
    private final String backgroundColor;

    @SerializedName("font")
    private final LabelFont font;

    @SerializedName("id")
    private String id;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private final String text;

    @SerializedName("textColor")
    @NotNull
    private final String textColor;

    public MenuSpecialItemCategoryTags(String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, LabelFont labelFont) {
        a.u(str2, str3, str4);
        this.id = str;
        this.backgroundColor = str2;
        this.text = str3;
        this.textColor = str4;
        this.font = labelFont;
    }

    public static /* synthetic */ MenuSpecialItemCategoryTags copy$default(MenuSpecialItemCategoryTags menuSpecialItemCategoryTags, String str, String str2, String str3, String str4, LabelFont labelFont, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = menuSpecialItemCategoryTags.id;
        }
        if ((i2 & 2) != 0) {
            str2 = menuSpecialItemCategoryTags.backgroundColor;
        }
        if ((i2 & 4) != 0) {
            str3 = menuSpecialItemCategoryTags.text;
        }
        if ((i2 & 8) != 0) {
            str4 = menuSpecialItemCategoryTags.textColor;
        }
        if ((i2 & 16) != 0) {
            labelFont = menuSpecialItemCategoryTags.font;
        }
        LabelFont labelFont2 = labelFont;
        String str5 = str3;
        return menuSpecialItemCategoryTags.copy(str, str2, str5, str4, labelFont2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final LabelFont getFont() {
        return this.font;
    }

    @NotNull
    public final MenuSpecialItemCategoryTags copy(String id, @NotNull String backgroundColor, @NotNull String text, @NotNull String textColor, LabelFont font) {
        backgroundColor.getClass();
        text.getClass();
        textColor.getClass();
        return new MenuSpecialItemCategoryTags(id, backgroundColor, text, textColor, font);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuSpecialItemCategoryTags)) {
            return false;
        }
        MenuSpecialItemCategoryTags menuSpecialItemCategoryTags = (MenuSpecialItemCategoryTags) other;
        return Intrinsics.e(this.id, menuSpecialItemCategoryTags.id) && Intrinsics.e(this.backgroundColor, menuSpecialItemCategoryTags.backgroundColor) && Intrinsics.e(this.text, menuSpecialItemCategoryTags.text) && Intrinsics.e(this.textColor, menuSpecialItemCategoryTags.textColor) && this.font == menuSpecialItemCategoryTags.font;
    }

    @NotNull
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final LabelFont getFont() {
        return this.font;
    }

    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        String str = this.id;
        int iB = w.b(w.b(w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.backgroundColor), 31, this.text), 31, this.textColor);
        LabelFont labelFont = this.font;
        return iB + (labelFont != null ? labelFont.hashCode() : 0);
    }

    public final void setId(String str) {
        this.id = str;
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.backgroundColor;
        String str3 = this.text;
        String str4 = this.textColor;
        LabelFont labelFont = this.font;
        StringBuilder sbW = w.w("MenuSpecialItemCategoryTags(id=", str, ", backgroundColor=", str2, ", text=");
        a.z(sbW, str3, ", textColor=", str4, ", font=");
        sbW.append(labelFont);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ MenuSpecialItemCategoryTags(String str, String str2, String str3, String str4, LabelFont labelFont, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, str2, str3, str4, (i2 & 16) != 0 ? null : labelFont);
    }
}
