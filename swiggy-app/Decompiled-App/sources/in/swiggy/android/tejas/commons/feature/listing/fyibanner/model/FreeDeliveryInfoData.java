package in.swiggy.android.tejas.commons.feature.listing.fyibanner.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/fyibanner/model/FreeDeliveryInfoData;", "", "color", "", "bgcolor", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "count", "", "ImageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getColor", "()Ljava/lang/String;", "getBgcolor", "getText", "getCount", "()I", "getImageId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FreeDeliveryInfoData {

    @NotNull
    private final String ImageId;

    @NotNull
    private final String bgcolor;

    @NotNull
    private final String color;
    private final int count;

    @NotNull
    private final String text;

    public FreeDeliveryInfoData(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull String str4) {
        a.D(str, str2, str3, str4);
        this.color = str;
        this.bgcolor = str2;
        this.text = str3;
        this.count = i2;
        this.ImageId = str4;
    }

    public static /* synthetic */ FreeDeliveryInfoData copy$default(FreeDeliveryInfoData freeDeliveryInfoData, String str, String str2, String str3, int i2, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = freeDeliveryInfoData.color;
        }
        if ((i3 & 2) != 0) {
            str2 = freeDeliveryInfoData.bgcolor;
        }
        if ((i3 & 4) != 0) {
            str3 = freeDeliveryInfoData.text;
        }
        if ((i3 & 8) != 0) {
            i2 = freeDeliveryInfoData.count;
        }
        if ((i3 & 16) != 0) {
            str4 = freeDeliveryInfoData.ImageId;
        }
        String str5 = str4;
        String str6 = str3;
        return freeDeliveryInfoData.copy(str, str2, str6, i2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBgcolor() {
        return this.bgcolor;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageId() {
        return this.ImageId;
    }

    @NotNull
    public final FreeDeliveryInfoData copy(@NotNull String color, @NotNull String bgcolor, @NotNull String text, int count, @NotNull String ImageId) {
        color.getClass();
        bgcolor.getClass();
        text.getClass();
        ImageId.getClass();
        return new FreeDeliveryInfoData(color, bgcolor, text, count, ImageId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FreeDeliveryInfoData)) {
            return false;
        }
        FreeDeliveryInfoData freeDeliveryInfoData = (FreeDeliveryInfoData) other;
        return Intrinsics.e(this.color, freeDeliveryInfoData.color) && Intrinsics.e(this.bgcolor, freeDeliveryInfoData.bgcolor) && Intrinsics.e(this.text, freeDeliveryInfoData.text) && this.count == freeDeliveryInfoData.count && Intrinsics.e(this.ImageId, freeDeliveryInfoData.ImageId);
    }

    @NotNull
    public final String getBgcolor() {
        return this.bgcolor;
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getImageId() {
        return this.ImageId;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return this.ImageId.hashCode() + l.b(this.count, w.b(w.b(this.color.hashCode() * 31, 31, this.bgcolor), 31, this.text), 31);
    }

    @NotNull
    public String toString() {
        String str = this.color;
        String str2 = this.bgcolor;
        String str3 = this.text;
        int i2 = this.count;
        String str4 = this.ImageId;
        StringBuilder sbW = w.w("FreeDeliveryInfoData(color=", str, ", bgcolor=", str2, ", text=");
        a.y(sbW, str3, ", count=", i2, ", ImageId=");
        return l.v(sbW, str4, ")");
    }
}
