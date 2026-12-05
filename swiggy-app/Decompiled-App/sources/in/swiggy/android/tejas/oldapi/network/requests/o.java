package in.swiggy.android.tejas.oldapi.network.requests;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class o {
    public static final int ENTITY_TYPE_RESTAURANT = 1;

    @SerializedName("entity_id")
    public String entityId;

    @SerializedName("entity_type")
    public int entityType = 1;

    @SerializedName("mark_favorite")
    public boolean markFavourite;

    public o(boolean z, String str) {
        this.markFavourite = z;
        this.entityId = str;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostableMarkFavourite{entityId=");
        sb.append(this.entityId);
        sb.append(", entityType=");
        sb.append(this.entityType);
        sb.append(", markFavourite=");
        return androidx.camera.camera2.internal.l.x(sb, this.markFavourite, '}');
    }
}
