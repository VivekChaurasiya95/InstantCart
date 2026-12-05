package in.swiggy.android.tejas.feature.menu.itemcategory.models;

import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R'\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/itemcategory/models/MastheadV2Item;", "Ljava/io/Serializable;", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/feature/menu/itemcategory/models/b;", "Lkotlin/collections/ArrayList;", "mediaCardList", "Ljava/util/ArrayList;", "b", "()Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "containerStyleV2", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "a", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MastheadV2Item implements Serializable {
    private final ContainerStyleV2 containerStyleV2;

    @NotNull
    private final ArrayList<b> mediaCardList;

    public MastheadV2Item(ArrayList arrayList, ContainerStyleV2 containerStyleV2) {
        this.mediaCardList = arrayList;
        this.containerStyleV2 = containerStyleV2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ContainerStyleV2 getContainerStyleV2() {
        return this.containerStyleV2;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ArrayList getMediaCardList() {
        return this.mediaCardList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MastheadV2Item)) {
            return false;
        }
        MastheadV2Item mastheadV2Item = (MastheadV2Item) obj;
        return Intrinsics.e(this.mediaCardList, mastheadV2Item.mediaCardList) && Intrinsics.e(this.containerStyleV2, mastheadV2Item.containerStyleV2);
    }

    public final int hashCode() {
        int iHashCode = this.mediaCardList.hashCode() * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyleV2;
        return iHashCode + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode());
    }

    public final String toString() {
        return "MastheadV2Item(mediaCardList=" + this.mediaCardList + ", containerStyleV2=" + this.containerStyleV2 + ")";
    }
}
