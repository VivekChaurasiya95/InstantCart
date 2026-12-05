package in.swiggy.android.tejas.feature.menu.freebieItem.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/freebieItem/model/a;", "", "Lin/swiggy/android/tejas/feature/menu/freebieItem/model/c;", "freebieOffer", "Lin/swiggy/android/tejas/feature/menu/freebieItem/model/c;", "a", "()Lin/swiggy/android/tejas/feature/menu/freebieItem/model/c;", "", "lockedLottie", "Ljava/lang/String;", "c", "()Ljava/lang/String;", EntityTileTextContainer.TITLE, "getTitle", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "item", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "b", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/MenuItemV2Entity;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("freebieOffer")
    private final c freebieOffer;

    @SerializedName("item")
    private final MenuItemV2Entity item;

    @SerializedName("locked_lottie")
    @NotNull
    private final String lockedLottie;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public a(c cVar, String str, String str2, MenuItemV2Entity menuItemV2Entity) {
        str.getClass();
        str2.getClass();
        this.freebieOffer = cVar;
        this.lockedLottie = str;
        this.title = str2;
        this.item = menuItemV2Entity;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getFreebieOffer() {
        return this.freebieOffer;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final MenuItemV2Entity getItem() {
        return this.item;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLockedLottie() {
        return this.lockedLottie;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.freebieOffer, aVar.freebieOffer) && Intrinsics.e(this.lockedLottie, aVar.lockedLottie) && Intrinsics.e(this.title, aVar.title) && Intrinsics.e(this.item, aVar.item);
    }

    public final int hashCode() {
        c cVar = this.freebieOffer;
        int iB = w.b(w.b((cVar == null ? 0 : cVar.hashCode()) * 31, 31, this.lockedLottie), 31, this.title);
        MenuItemV2Entity menuItemV2Entity = this.item;
        return iB + (menuItemV2Entity != null ? menuItemV2Entity.hashCode() : 0);
    }

    public final String toString() {
        return "MenuFreebieItem(freebieOffer=" + this.freebieOffer + ", lockedLottie=" + this.lockedLottie + ", title=" + this.title + ", item=" + this.item + ")";
    }
}
