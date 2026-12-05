package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderIconData;", "", "id", "", "color", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getColor", "getSize", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NBAHeaderIconData {

    @NotNull
    private final String color;

    @NotNull
    private final String id;

    @NotNull
    private final String size;

    public NBAHeaderIconData(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        a.u(str, str2, str3);
        this.id = str;
        this.color = str2;
        this.size = str3;
    }

    public static /* synthetic */ NBAHeaderIconData copy$default(NBAHeaderIconData nBAHeaderIconData, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = nBAHeaderIconData.id;
        }
        if ((i2 & 2) != 0) {
            str2 = nBAHeaderIconData.color;
        }
        if ((i2 & 4) != 0) {
            str3 = nBAHeaderIconData.size;
        }
        return nBAHeaderIconData.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    @NotNull
    public final NBAHeaderIconData copy(@NotNull String id, @NotNull String color, @NotNull String size) {
        id.getClass();
        color.getClass();
        size.getClass();
        return new NBAHeaderIconData(id, color, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NBAHeaderIconData)) {
            return false;
        }
        NBAHeaderIconData nBAHeaderIconData = (NBAHeaderIconData) other;
        return Intrinsics.e(this.id, nBAHeaderIconData.id) && Intrinsics.e(this.color, nBAHeaderIconData.color) && Intrinsics.e(this.size, nBAHeaderIconData.size);
    }

    @NotNull
    public final String getColor() {
        return this.color;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getSize() {
        return this.size;
    }

    public int hashCode() {
        return this.size.hashCode() + w.b(this.id.hashCode() * 31, 31, this.color);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.color;
        return l.v(w.w("NBAHeaderIconData(id=", str, ", color=", str2, ", size="), this.size, ")");
    }
}
