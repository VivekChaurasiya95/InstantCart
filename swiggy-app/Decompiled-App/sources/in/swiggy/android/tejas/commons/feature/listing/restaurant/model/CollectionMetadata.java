package in.swiggy.android.tejas.commons.feature.listing.restaurant.model;

import androidx.activity.a;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/restaurant/model/CollectionMetadata;", "", "id", "", "position", "", CollectionLinkProcessor.THEME, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getPosition", "()I", "getTheme", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CollectionMetadata {

    @NotNull
    private final String id;
    private final int position;

    @NotNull
    private final String theme;

    public CollectionMetadata(@NotNull String str, int i2, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.id = str;
        this.position = i2;
        this.theme = str2;
    }

    public static /* synthetic */ CollectionMetadata copy$default(CollectionMetadata collectionMetadata, String str, int i2, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = collectionMetadata.id;
        }
        if ((i3 & 2) != 0) {
            i2 = collectionMetadata.position;
        }
        if ((i3 & 4) != 0) {
            str2 = collectionMetadata.theme;
        }
        return collectionMetadata.copy(str, i2, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final CollectionMetadata copy(@NotNull String id, int position, @NotNull String theme) {
        id.getClass();
        theme.getClass();
        return new CollectionMetadata(id, position, theme);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionMetadata)) {
            return false;
        }
        CollectionMetadata collectionMetadata = (CollectionMetadata) other;
        return Intrinsics.e(this.id, collectionMetadata.id) && this.position == collectionMetadata.position && Intrinsics.e(this.theme, collectionMetadata.theme);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getPosition() {
        return this.position;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    public int hashCode() {
        return this.theme.hashCode() + l.b(this.position, this.id.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        int i2 = this.position;
        return l.v(a.r(i2, "CollectionMetadata(id=", str, ", position=", ", theme="), this.theme, ")");
    }
}
