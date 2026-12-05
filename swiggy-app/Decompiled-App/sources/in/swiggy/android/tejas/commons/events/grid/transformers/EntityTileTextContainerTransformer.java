package in.swiggy.android.tejas.commons.events.grid.transformers;

import com.swiggy.gandalf.widgets.v2.TextContainer;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.events.grid.model.TextContainerV2;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u0001¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u0004\u0018\u00010\u0006*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\u00052\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/transformers/EntityTileTextContainerTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "", "", "Lcom/swiggy/gandalf/widgets/v2/TextContainer;", "Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileTextContainer;", "Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;", "textContainerV2Transformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "transformToTextContainerV2", "(Lcom/swiggy/gandalf/widgets/v2/TextContainer;)Lin/swiggy/android/tejas/commons/events/grid/model/TextContainerV2;", "t", "transform", "(Ljava/util/Map;)Lin/swiggy/android/tejas/commons/events/grid/model/EntityTileTextContainer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EntityTileTextContainerTransformer implements c {

    @NotNull
    private final c textContainerV2Transformer;

    public EntityTileTextContainerTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.textContainerV2Transformer = cVar;
    }

    private final TextContainerV2 transformToTextContainerV2(TextContainer textContainer) {
        if (textContainer != null) {
            return (TextContainerV2) this.textContainerV2Transformer.transform(textContainer);
        }
        return null;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public EntityTileTextContainer transform(@NotNull Map<String, TextContainer> t) {
        t.getClass();
        return new EntityTileTextContainer(transformToTextContainerV2(t.get(EntityTileTextContainer.EVENT_NAME)), transformToTextContainerV2(t.get(EntityTileTextContainer.RX_NAME)), transformToTextContainerV2(t.get(EntityTileTextContainer.AREA)), transformToTextContainerV2(t.get("price")), transformToTextContainerV2(t.get("date")), transformToTextContainerV2(t.get(EntityTileTextContainer.DESCRIPTION1)), transformToTextContainerV2(t.get(EntityTileTextContainer.DESCRIPTION2)), transformToTextContainerV2(t.get(EntityTileTextContainer.TITLE)), transformToTextContainerV2(t.get(EntityTileTextContainer.DATE_OF_THE_MONTH)), transformToTextContainerV2(t.get(EntityTileTextContainer.MONTH)));
    }
}
