package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.ads.a;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/SecondaryCta;", "", EntityTileTextContainer.TITLE, "", "Lin/swiggy/android/tejas/commons/feature/referral/model/HighlightedDescription;", "type", "", "link", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/util/List;", "getType", "()Ljava/lang/String;", "getLink", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SecondaryCta {

    @SerializedName("link")
    @NotNull
    private final String link;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final List<HighlightedDescription> title;

    @SerializedName("type")
    @NotNull
    private final String type;

    public SecondaryCta(@NotNull List<HighlightedDescription> list, @NotNull String str, @NotNull String str2) {
        list.getClass();
        str.getClass();
        str2.getClass();
        this.title = list;
        this.type = str;
        this.link = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SecondaryCta copy$default(SecondaryCta secondaryCta, List list, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = secondaryCta.title;
        }
        if ((i2 & 2) != 0) {
            str = secondaryCta.type;
        }
        if ((i2 & 4) != 0) {
            str2 = secondaryCta.link;
        }
        return secondaryCta.copy(list, str, str2);
    }

    @NotNull
    public final List<HighlightedDescription> component1() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final SecondaryCta copy(@NotNull List<HighlightedDescription> title, @NotNull String type, @NotNull String link) {
        title.getClass();
        type.getClass();
        link.getClass();
        return new SecondaryCta(title, type, link);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecondaryCta)) {
            return false;
        }
        SecondaryCta secondaryCta = (SecondaryCta) other;
        return Intrinsics.e(this.title, secondaryCta.title) && Intrinsics.e(this.type, secondaryCta.type) && Intrinsics.e(this.link, secondaryCta.link);
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final List<HighlightedDescription> getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.link.hashCode() + w.b(this.title.hashCode() * 31, 31, this.type);
    }

    @NotNull
    public String toString() {
        List<HighlightedDescription> list = this.title;
        String str = this.type;
        return l.v(a.k("SecondaryCta(title=", ", type=", str, list, ", link="), this.link, ")");
    }
}
