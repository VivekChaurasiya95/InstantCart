package in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Masthead;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final dagger.a listingEntityFactory;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.listingEntityFactory = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List list;
        Masthead masthead = (Masthead) obj;
        masthead.getClass();
        AnyMessage masthead_widget = masthead.getMasthead_widget();
        if (masthead_widget == null || (list = (List) ((in.swiggy.android.tejas.commons.transformers.c) this.listingEntityFactory.get()).transform(masthead_widget)) == null) {
            return null;
        }
        return new in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a((ListingCardEntity) CollectionsKt.U(list));
    }
}
