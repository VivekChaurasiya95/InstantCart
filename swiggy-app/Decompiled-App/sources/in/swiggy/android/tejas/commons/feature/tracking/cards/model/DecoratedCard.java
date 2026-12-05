package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0012\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR&\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/DecoratedCard;", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/IconCard;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "", "subtitle", "backgroundColor", "bulletPoints", "", "defaultFontColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getImage", "()Ljava/lang/String;", "setImage", "(Ljava/lang/String;)V", "getSubtitle", "setSubtitle", "getBackgroundColor", "setBackgroundColor", "getBulletPoints", "()Ljava/util/List;", "setBulletPoints", "(Ljava/util/List;)V", "getDefaultFontColor", "setDefaultFontColor", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DecoratedCard extends IconCard {

    @SerializedName("bgColor")
    private String backgroundColor;

    @SerializedName("bulletPoints")
    private List<String> bulletPoints;

    @SerializedName("defaultFontColor")
    private String defaultFontColor;

    @SerializedName("bgImage")
    private String image;

    @SerializedName("subtitle")
    private String subtitle;

    public /* synthetic */ DecoratedCard(String str, String str2, String str3, List list, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : list, (i2 & 16) != 0 ? null : str4);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final List<String> getBulletPoints() {
        return this.bulletPoints;
    }

    public final String getDefaultFontColor() {
        return this.defaultFontColor;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setBulletPoints(List<String> list) {
        this.bulletPoints = list;
    }

    public final void setDefaultFontColor(String str) {
        this.defaultFontColor = str;
    }

    public final void setImage(String str) {
        this.image = str;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public DecoratedCard(String str, String str2, String str3, List<String> list, String str4) {
        super(null, 1, null);
        this.image = str;
        this.subtitle = str2;
        this.backgroundColor = str3;
        this.bulletPoints = list;
        this.defaultFontColor = str4;
    }

    public DecoratedCard() {
        this(null, null, null, null, null, 31, null);
    }
}
