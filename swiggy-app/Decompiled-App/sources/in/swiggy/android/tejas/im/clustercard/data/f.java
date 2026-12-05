package in.swiggy.android.tejas.im.clustercard.data;

import in.swiggy.android.tejas.im.userpass.UserPassWidgetEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends g {

    @NotNull
    private final UserPassWidgetEntity entity;

    public f(UserPassWidgetEntity userPassWidgetEntity) {
        super(0);
        this.entity = userPassWidgetEntity;
    }

    public final UserPassWidgetEntity a() {
        return this.entity;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.entity, ((f) obj).entity);
    }

    public final int hashCode() {
        return this.entity.hashCode();
    }

    public final String toString() {
        return "UserPassItemCard(entity=" + this.entity + ")";
    }
}
