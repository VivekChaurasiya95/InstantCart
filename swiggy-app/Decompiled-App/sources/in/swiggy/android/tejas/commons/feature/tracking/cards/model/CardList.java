package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import androidx.activity.a;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardList;", "", "widgets", "", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/Widget;", "<init>", "(Ljava/util/List;)V", "getWidgets", "()Ljava/util/List;", "setWidgets", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CardList {

    @SerializedName("cards")
    private List<Widget> widgets;

    public /* synthetic */ CardList(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CardList copy$default(CardList cardList, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = cardList.widgets;
        }
        return cardList.copy(list);
    }

    public final List<Widget> component1() {
        return this.widgets;
    }

    @NotNull
    public final CardList copy(List<Widget> widgets) {
        return new CardList(widgets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CardList) && Intrinsics.e(this.widgets, ((CardList) other).widgets);
    }

    public final List<Widget> getWidgets() {
        return this.widgets;
    }

    public int hashCode() {
        List<Widget> list = this.widgets;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setWidgets(List<Widget> list) {
        this.widgets = list;
    }

    @NotNull
    public String toString() {
        return a.k("CardList(widgets=", ")", this.widgets);
    }

    public CardList(List<Widget> list) {
        this.widgets = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CardList() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
