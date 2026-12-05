package in.swiggy.android.tejas.commons.feature.dineout.restaurant.model;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip.DynamicTooltipV2Entity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003Ja\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\tHÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/model/RestaurantRibbon;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "textColour", "bgColour", "gradientColors", "", "gradientAngle", "", "imageId", "toolTipV2", "Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;)V", "getText", "()Ljava/lang/String;", "getTextColour", "getBgColour", "getGradientColors", "()Ljava/util/List;", "getGradientAngle", "()I", "getImageId", "getToolTipV2", "()Lin/swiggy/android/tejas/commons/feature/dineout/dynamictooltip/DynamicTooltipV2Entity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestaurantRibbon {
    private final String bgColour;
    private final int gradientAngle;
    private final List<String> gradientColors;
    private final String imageId;
    private final String text;
    private final String textColour;
    private final DynamicTooltipV2Entity toolTipV2;

    public /* synthetic */ RestaurantRibbon(String str, String str2, String str3, List list, int i2, String str4, DynamicTooltipV2Entity dynamicTooltipV2Entity, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, list, i2, (i3 & 32) != 0 ? null : str4, dynamicTooltipV2Entity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RestaurantRibbon copy$default(RestaurantRibbon restaurantRibbon, String str, String str2, String str3, List list, int i2, String str4, DynamicTooltipV2Entity dynamicTooltipV2Entity, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = restaurantRibbon.text;
        }
        if ((i3 & 2) != 0) {
            str2 = restaurantRibbon.textColour;
        }
        if ((i3 & 4) != 0) {
            str3 = restaurantRibbon.bgColour;
        }
        if ((i3 & 8) != 0) {
            list = restaurantRibbon.gradientColors;
        }
        if ((i3 & 16) != 0) {
            i2 = restaurantRibbon.gradientAngle;
        }
        if ((i3 & 32) != 0) {
            str4 = restaurantRibbon.imageId;
        }
        if ((i3 & 64) != 0) {
            dynamicTooltipV2Entity = restaurantRibbon.toolTipV2;
        }
        String str5 = str4;
        DynamicTooltipV2Entity dynamicTooltipV2Entity2 = dynamicTooltipV2Entity;
        int i4 = i2;
        String str6 = str3;
        return restaurantRibbon.copy(str, str2, str6, list, i4, str5, dynamicTooltipV2Entity2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTextColour() {
        return this.textColour;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBgColour() {
        return this.bgColour;
    }

    public final List<String> component4() {
        return this.gradientColors;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getGradientAngle() {
        return this.gradientAngle;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DynamicTooltipV2Entity getToolTipV2() {
        return this.toolTipV2;
    }

    @NotNull
    public final RestaurantRibbon copy(String text, String textColour, String bgColour, List<String> gradientColors, int gradientAngle, String imageId, DynamicTooltipV2Entity toolTipV2) {
        return new RestaurantRibbon(text, textColour, bgColour, gradientColors, gradientAngle, imageId, toolTipV2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantRibbon)) {
            return false;
        }
        RestaurantRibbon restaurantRibbon = (RestaurantRibbon) other;
        return Intrinsics.e(this.text, restaurantRibbon.text) && Intrinsics.e(this.textColour, restaurantRibbon.textColour) && Intrinsics.e(this.bgColour, restaurantRibbon.bgColour) && Intrinsics.e(this.gradientColors, restaurantRibbon.gradientColors) && this.gradientAngle == restaurantRibbon.gradientAngle && Intrinsics.e(this.imageId, restaurantRibbon.imageId) && Intrinsics.e(this.toolTipV2, restaurantRibbon.toolTipV2);
    }

    public final String getBgColour() {
        return this.bgColour;
    }

    public final int getGradientAngle() {
        return this.gradientAngle;
    }

    public final List<String> getGradientColors() {
        return this.gradientColors;
    }

    public final String getImageId() {
        return this.imageId;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColour() {
        return this.textColour;
    }

    public final DynamicTooltipV2Entity getToolTipV2() {
        return this.toolTipV2;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColour;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bgColour;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.gradientColors;
        int iB = l.b(this.gradientAngle, (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31, 31);
        String str4 = this.imageId;
        int iHashCode4 = (iB + (str4 == null ? 0 : str4.hashCode())) * 31;
        DynamicTooltipV2Entity dynamicTooltipV2Entity = this.toolTipV2;
        return iHashCode4 + (dynamicTooltipV2Entity != null ? dynamicTooltipV2Entity.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        String str2 = this.textColour;
        String str3 = this.bgColour;
        List<String> list = this.gradientColors;
        int i2 = this.gradientAngle;
        String str4 = this.imageId;
        DynamicTooltipV2Entity dynamicTooltipV2Entity = this.toolTipV2;
        StringBuilder sbW = w.w("RestaurantRibbon(text=", str, ", textColour=", str2, ", bgColour=");
        a.A(sbW, str3, ", gradientColors=", list, ", gradientAngle=");
        androidx.compose.ui.unit.a.x(sbW, i2, ", imageId=", str4, ", toolTipV2=");
        sbW.append(dynamicTooltipV2Entity);
        sbW.append(")");
        return sbW.toString();
    }

    public RestaurantRibbon(String str, String str2, String str3, List<String> list, int i2, String str4, DynamicTooltipV2Entity dynamicTooltipV2Entity) {
        this.text = str;
        this.textColour = str2;
        this.bgColour = str3;
        this.gradientColors = list;
        this.gradientAngle = i2;
        this.imageId = str4;
        this.toolTipV2 = dynamicTooltipV2Entity;
    }
}
