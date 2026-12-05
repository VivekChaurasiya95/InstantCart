package in.swiggy.android.tejas.commons.feature.tracking.cards.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/MediaCollectionCard;", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/IconCard;", "subtitle", "", "cards", "", "Lin/swiggy/android/tejas/commons/feature/tracking/cards/model/CardContainer;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getSubtitle", "()Ljava/lang/String;", "setSubtitle", "(Ljava/lang/String;)V", "getCards", "()Ljava/util/List;", "setCards", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaCollectionCard extends IconCard {

    @SerializedName("cards")
    private List<CardContainer> cards;

    @SerializedName("subtitle")
    private String subtitle;

    public /* synthetic */ MediaCollectionCard(String str, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : list);
    }

    public final List<CardContainer> getCards() {
        return this.cards;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final void setCards(List<CardContainer> list) {
        this.cards = list;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public MediaCollectionCard(String str, List<CardContainer> list) {
        super(null, 1, null);
        this.subtitle = str;
        this.cards = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaCollectionCard() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
