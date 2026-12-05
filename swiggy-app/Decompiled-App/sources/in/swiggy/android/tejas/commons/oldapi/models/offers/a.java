package in.swiggy.android.tejas.commons.oldapi.models.offers;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/offers/a;", "", "<init>", "()V", "", "pages", "Ljava/lang/Long;", "getPages", "()Ljava/lang/Long;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/listing/cards/a;", "widgetList", "Ljava/util/List;", "a", "()Ljava/util/List;", "setWidgetList", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    @SerializedName("pages")
    private final Long pages = 0L;

    @SerializedName("cards")
    private List<? extends in.swiggy.android.tejas.commons.oldapi.models.listing.cards.a> widgetList;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getWidgetList() {
        return this.widgetList;
    }
}
