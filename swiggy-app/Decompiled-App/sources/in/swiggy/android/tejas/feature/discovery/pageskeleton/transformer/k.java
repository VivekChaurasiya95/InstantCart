package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import java.util.List;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final h listingEntityFactory;

    public k(h hVar) {
        this.listingEntityFactory = hVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List transform(Card card) {
        card.getClass();
        AnyMessage card2 = card.getCard();
        return card2 == null ? EmptyList.f87280a : this.listingEntityFactory.transform(card2);
    }
}
