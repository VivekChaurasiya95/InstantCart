package in.swiggy.android.tejas.feature.menu.explicitsignals;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/explicitsignals/d;", "", "", "parentId", "Ljava/lang/String;", "getParentId", "()Ljava/lang/String;", "entityId", "a", "", "entityType", "I", "getEntityType", "()I", "", "markDislike", "Z", "b", "()Z", "Lin/swiggy/android/tejas/feature/menu/explicitsignals/a;", "analyticsMeta", "Lin/swiggy/android/tejas/feature/menu/explicitsignals/a;", "getAnalyticsMeta", "()Lin/swiggy/android/tejas/feature/menu/explicitsignals/a;", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class d {
    public static final int ENTITY_TYPE_RESTAURANT = 1;
    public static final boolean dislike = true;
    public static final boolean unHide = false;

    @SerializedName("analytics_meta")
    @NotNull
    private final a analyticsMeta;

    @SerializedName("entity_id")
    @NotNull
    private final String entityId;

    @SerializedName("entity_type")
    private final int entityType;

    @SerializedName("mark_dislike")
    private final boolean markDislike;

    @SerializedName("parent_id")
    @NotNull
    private final String parentId;

    public d(String str, String str2, boolean z, a aVar) {
        str2.getClass();
        this.parentId = str;
        this.entityId = str2;
        this.entityType = 1;
        this.markDislike = z;
        this.analyticsMeta = aVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getMarkDislike() {
        return this.markDislike;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.parentId, dVar.parentId) && Intrinsics.e(this.entityId, dVar.entityId) && this.entityType == dVar.entityType && this.markDislike == dVar.markDislike && Intrinsics.e(this.analyticsMeta, dVar.analyticsMeta);
    }

    public final int hashCode() {
        return this.analyticsMeta.hashCode() + w.c(l.b(this.entityType, w.b(this.parentId.hashCode() * 31, 31, this.entityId), 31), 31, this.markDislike);
    }

    public final String toString() {
        String str = this.parentId;
        String str2 = this.entityId;
        int i2 = this.entityType;
        boolean z = this.markDislike;
        a aVar = this.analyticsMeta;
        StringBuilder sbW = w.w("PostableMarkDislike(parentId=", str, ", entityId=", str2, ", entityType=");
        h.B(sbW, i2, ", markDislike=", z, ", analyticsMeta=");
        sbW.append(aVar);
        sbW.append(")");
        return sbW.toString();
    }
}
