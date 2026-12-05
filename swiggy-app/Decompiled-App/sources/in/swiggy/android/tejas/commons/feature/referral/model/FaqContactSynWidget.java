package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/FaqContactSynWidget;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", "heading", "itemList", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/Items;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Ljava/lang/String;", "getHeading", "getItemList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class FaqContactSynWidget extends ContactSynWidget {

    @SerializedName("heading")
    private final String heading;

    @SerializedName("items_list")
    private final List<Items> itemList;

    @SerializedName("type")
    @NotNull
    private final String type;

    public /* synthetic */ FaqContactSynWidget(String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ContactSynWidget.FAQ : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FaqContactSynWidget copy$default(FaqContactSynWidget faqContactSynWidget, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = faqContactSynWidget.type;
        }
        if ((i2 & 2) != 0) {
            str2 = faqContactSynWidget.heading;
        }
        if ((i2 & 4) != 0) {
            list = faqContactSynWidget.itemList;
        }
        return faqContactSynWidget.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public final List<Items> component3() {
        return this.itemList;
    }

    @NotNull
    public final FaqContactSynWidget copy(@NotNull String type, String heading, List<Items> itemList) {
        type.getClass();
        return new FaqContactSynWidget(type, heading, itemList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FaqContactSynWidget)) {
            return false;
        }
        FaqContactSynWidget faqContactSynWidget = (FaqContactSynWidget) other;
        return Intrinsics.e(this.type, faqContactSynWidget.type) && Intrinsics.e(this.heading, faqContactSynWidget.heading) && Intrinsics.e(this.itemList, faqContactSynWidget.itemList);
    }

    public final String getHeading() {
        return this.heading;
    }

    public final List<Items> getItemList() {
        return this.itemList;
    }

    @Override // in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.heading;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<Items> list = this.itemList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.heading;
        return a1.m(w.w("FaqContactSynWidget(type=", str, ", heading=", str2, ", itemList="), this.itemList, ")");
    }

    public FaqContactSynWidget(@NotNull String str, String str2, List<Items> list) {
        str.getClass();
        this.type = str;
        this.heading = str2;
        this.itemList = list;
    }

    public FaqContactSynWidget() {
        this(null, null, null, 7, null);
    }
}
