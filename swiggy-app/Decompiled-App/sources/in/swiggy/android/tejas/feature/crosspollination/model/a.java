package in.swiggy.android.tejas.feature.crosspollination.model;

import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.EngagementStatus;
import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final b engagement;

    @NotNull
    private final String entityId;

    @NotNull
    private final EngagementStatus status;

    public a(String str, b bVar, EngagementStatus engagementStatus) {
        str.getClass();
        engagementStatus.getClass();
        this.entityId = str;
        this.engagement = bVar;
        this.status = engagementStatus;
    }

    public final b a() {
        return this.engagement;
    }

    public final String b() {
        return this.entityId;
    }

    public final EngagementStatus c() {
        return this.status;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.entityId, aVar.entityId) && Intrinsics.e(this.engagement, aVar.engagement) && this.status == aVar.status;
    }

    public final int hashCode() {
        return this.status.hashCode() + ((this.engagement.hashCode() + (this.entityId.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "UpdateEngagementParams(entityId=" + this.entityId + ", engagement=" + this.engagement + ", status=" + this.status + ")";
    }
}
