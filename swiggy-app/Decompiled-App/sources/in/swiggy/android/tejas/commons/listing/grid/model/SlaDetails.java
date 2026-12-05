package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/SlaDetails;", "", "blockPosition", "Lin/swiggy/android/tejas/commons/listing/grid/model/BlockPosition;", "backgroundColor", "", "textColor", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/BlockPosition;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBlockPosition", "()Lin/swiggy/android/tejas/commons/listing/grid/model/BlockPosition;", "getBackgroundColor", "()Ljava/lang/String;", "getTextColor", "getText", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SlaDetails {
    private final String backgroundColor;

    @NotNull
    private final BlockPosition blockPosition;
    private final String text;
    private final String textColor;

    public /* synthetic */ SlaDetails(BlockPosition blockPosition, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? BlockPosition.INVALID : blockPosition, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : str3);
    }

    public static /* synthetic */ SlaDetails copy$default(SlaDetails slaDetails, BlockPosition blockPosition, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            blockPosition = slaDetails.blockPosition;
        }
        if ((i2 & 2) != 0) {
            str = slaDetails.backgroundColor;
        }
        if ((i2 & 4) != 0) {
            str2 = slaDetails.textColor;
        }
        if ((i2 & 8) != 0) {
            str3 = slaDetails.text;
        }
        return slaDetails.copy(blockPosition, str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final BlockPosition getBlockPosition() {
        return this.blockPosition;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final SlaDetails copy(@NotNull BlockPosition blockPosition, String backgroundColor, String textColor, String text) {
        blockPosition.getClass();
        return new SlaDetails(blockPosition, backgroundColor, textColor, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlaDetails)) {
            return false;
        }
        SlaDetails slaDetails = (SlaDetails) other;
        return this.blockPosition == slaDetails.blockPosition && Intrinsics.e(this.backgroundColor, slaDetails.backgroundColor) && Intrinsics.e(this.textColor, slaDetails.textColor) && Intrinsics.e(this.text, slaDetails.text);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @NotNull
    public final BlockPosition getBlockPosition() {
        return this.blockPosition;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        int iHashCode = this.blockPosition.hashCode() * 31;
        String str = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.textColor;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        BlockPosition blockPosition = this.blockPosition;
        String str = this.backgroundColor;
        String str2 = this.textColor;
        String str3 = this.text;
        StringBuilder sb = new StringBuilder("SlaDetails(blockPosition=");
        sb.append(blockPosition);
        sb.append(", backgroundColor=");
        sb.append(str);
        sb.append(", textColor=");
        return l.w(sb, str2, ", text=", str3, ")");
    }

    public SlaDetails(@NotNull BlockPosition blockPosition, String str, String str2, String str3) {
        blockPosition.getClass();
        this.blockPosition = blockPosition;
        this.backgroundColor = str;
        this.textColor = str2;
        this.text = str3;
    }

    public SlaDetails() {
        this(null, null, null, null, 15, null);
    }
}
