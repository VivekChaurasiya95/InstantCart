package in.swiggy.android.tejas.commons.feature.home.model;

import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/ListingCard;", "", "relevance", "Lin/swiggy/android/tejas/commons/feature/listing/relevance/model/Relevance;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/listing/relevance/model/Relevance;)V", "getRelevance", "()Lin/swiggy/android/tejas/commons/feature/listing/relevance/model/Relevance;", "setRelevance", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ListingCard {
    private Relevance relevance;

    public /* synthetic */ ListingCard(Relevance relevance, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : relevance);
    }

    public final Relevance getRelevance() {
        return this.relevance;
    }

    public final void setRelevance(Relevance relevance) {
        this.relevance = relevance;
    }

    public ListingCard(Relevance relevance) {
        this.relevance = relevance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListingCard() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
