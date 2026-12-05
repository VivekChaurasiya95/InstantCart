package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JT\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;", "", "id", "", "cornerRadius", "Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", ComposeSessionReplayConstants.CSS.WIDTH, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "strokeWidth", "", "strokeColor", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Ljava/lang/Float;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getCornerRadius", "()Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;", "getWidth", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getHeight", "getStrokeWidth", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getStrokeColor", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/CornerRadius;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Ljava/lang/Float;Ljava/lang/String;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBALiteMediaData;", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NBALiteMediaData {
    private final CornerRadius cornerRadius;
    private final Dimension height;

    @NotNull
    private final String id;
    private final String strokeColor;
    private final Float strokeWidth;
    private final Dimension width;

    public NBALiteMediaData(@NotNull String str, CornerRadius cornerRadius, Dimension dimension, Dimension dimension2, Float f2, String str2) {
        str.getClass();
        this.id = str;
        this.cornerRadius = cornerRadius;
        this.width = dimension;
        this.height = dimension2;
        this.strokeWidth = f2;
        this.strokeColor = str2;
    }

    public static /* synthetic */ NBALiteMediaData copy$default(NBALiteMediaData nBALiteMediaData, String str, CornerRadius cornerRadius, Dimension dimension, Dimension dimension2, Float f2, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nBALiteMediaData.id;
        }
        if ((i2 & 2) != 0) {
            cornerRadius = nBALiteMediaData.cornerRadius;
        }
        if ((i2 & 4) != 0) {
            dimension = nBALiteMediaData.width;
        }
        if ((i2 & 8) != 0) {
            dimension2 = nBALiteMediaData.height;
        }
        if ((i2 & 16) != 0) {
            f2 = nBALiteMediaData.strokeWidth;
        }
        if ((i2 & 32) != 0) {
            str2 = nBALiteMediaData.strokeColor;
        }
        Float f3 = f2;
        String str3 = str2;
        return nBALiteMediaData.copy(str, cornerRadius, dimension, dimension2, f3, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Dimension getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Float getStrokeWidth() {
        return this.strokeWidth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStrokeColor() {
        return this.strokeColor;
    }

    @NotNull
    public final NBALiteMediaData copy(@NotNull String id, CornerRadius cornerRadius, Dimension width, Dimension height, Float strokeWidth, String strokeColor) {
        id.getClass();
        return new NBALiteMediaData(id, cornerRadius, width, height, strokeWidth, strokeColor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NBALiteMediaData)) {
            return false;
        }
        NBALiteMediaData nBALiteMediaData = (NBALiteMediaData) other;
        return Intrinsics.e(this.id, nBALiteMediaData.id) && Intrinsics.e(this.cornerRadius, nBALiteMediaData.cornerRadius) && Intrinsics.e(this.width, nBALiteMediaData.width) && Intrinsics.e(this.height, nBALiteMediaData.height) && Intrinsics.e(this.strokeWidth, nBALiteMediaData.strokeWidth) && Intrinsics.e(this.strokeColor, nBALiteMediaData.strokeColor);
    }

    public final CornerRadius getCornerRadius() {
        return this.cornerRadius;
    }

    public final Dimension getHeight() {
        return this.height;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final String getStrokeColor() {
        return this.strokeColor;
    }

    public final Float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        CornerRadius cornerRadius = this.cornerRadius;
        int iHashCode2 = (iHashCode + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        Dimension dimension = this.width;
        int iHashCode3 = (iHashCode2 + (dimension == null ? 0 : dimension.hashCode())) * 31;
        Dimension dimension2 = this.height;
        int iHashCode4 = (iHashCode3 + (dimension2 == null ? 0 : dimension2.hashCode())) * 31;
        Float f2 = this.strokeWidth;
        int iHashCode5 = (iHashCode4 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str = this.strokeColor;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NBALiteMediaData(id=" + this.id + ", cornerRadius=" + this.cornerRadius + ", width=" + this.width + ", height=" + this.height + ", strokeWidth=" + this.strokeWidth + ", strokeColor=" + this.strokeColor + ")";
    }

    public /* synthetic */ NBALiteMediaData(String str, CornerRadius cornerRadius, Dimension dimension, Dimension dimension2, Float f2, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, cornerRadius, dimension, dimension2, (i2 & 16) != 0 ? null : f2, (i2 & 32) != 0 ? null : str2);
    }
}
