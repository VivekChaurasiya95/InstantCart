package in.swiggy.android.tejas.commons.feature.menu.reviews.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/reviews/model/ReadReviewsCta;", "Ljava/io/Serializable;", "type", "", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getLink", "setLink", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ReadReviewsCta implements Serializable {

    @SerializedName("link")
    @NotNull
    private String link;

    @SerializedName("type")
    @NotNull
    private String type;

    public /* synthetic */ ReadReviewsCta(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2);
    }

    public static /* synthetic */ ReadReviewsCta copy$default(ReadReviewsCta readReviewsCta, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = readReviewsCta.type;
        }
        if ((i2 & 2) != 0) {
            str2 = readReviewsCta.link;
        }
        return readReviewsCta.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final ReadReviewsCta copy(@NotNull String type, @NotNull String link) {
        type.getClass();
        link.getClass();
        return new ReadReviewsCta(type, link);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReadReviewsCta)) {
            return false;
        }
        ReadReviewsCta readReviewsCta = (ReadReviewsCta) other;
        return Intrinsics.e(this.type, readReviewsCta.type) && Intrinsics.e(this.link, readReviewsCta.link);
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.link.hashCode() + (this.type.hashCode() * 31);
    }

    public final void setLink(@NotNull String str) {
        str.getClass();
        this.link = str;
    }

    public final void setType(@NotNull String str) {
        str.getClass();
        this.type = str;
    }

    @NotNull
    public String toString() {
        return l.q("ReadReviewsCta(type=", this.type, ", link=", this.link, ")");
    }

    public ReadReviewsCta(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.type = str;
        this.link = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReadReviewsCta() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
