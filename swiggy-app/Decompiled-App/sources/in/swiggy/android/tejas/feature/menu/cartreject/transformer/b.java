package in.swiggy.android.tejas.feature.menu.cartreject.transformer;

import com.swiggy.presentation.food.v2.PopUpMessage;
import com.swiggy.presentation.food.v2.TextMessage;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c textMessageTransformer;

    public b(in.swiggy.android.tejas.feature.menu.orderability.transformer.c cVar) {
        this.textMessageTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PopUpMessage popUpMessage = (PopUpMessage) obj;
        popUpMessage.getClass();
        if (Intrinsics.e(popUpMessage, new PopUpMessage(null, null, null, 7, null))) {
            return null;
        }
        c cVar = this.textMessageTransformer;
        TextMessage primary_message = popUpMessage.getPrimary_message();
        if (primary_message == null) {
            primary_message = new TextMessage(null, null, null, 7, null);
        }
        in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage textMessage = (in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage) cVar.transform(primary_message);
        c cVar2 = this.textMessageTransformer;
        TextMessage secondary_message = popUpMessage.getSecondary_message();
        if (secondary_message == null) {
            secondary_message = new TextMessage(null, null, null, 7, null);
        }
        return new in.swiggy.android.tejas.feature.menu.cartreject.model.c(textMessage, (in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage) cVar2.transform(secondary_message));
    }
}
