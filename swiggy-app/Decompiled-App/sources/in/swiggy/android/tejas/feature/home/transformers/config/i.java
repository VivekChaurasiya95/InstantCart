package in.swiggy.android.tejas.feature.home.transformers.config;

import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends HomeConfig {

    @NotNull
    private final List<ListingCardEntity<?>> entities;

    public i(ArrayList arrayList) {
        super((String) null, 1, (DefaultConstructorMarker) null);
        this.entities = arrayList;
    }

    public final List b() {
        return this.entities;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.entities, ((i) obj).entities);
    }

    public final int hashCode() {
        return this.entities.hashCode();
    }

    public final String toString() {
        return androidx.activity.a.k("SearchBarConfig(entities=", ")", this.entities);
    }
}
