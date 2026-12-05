package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.Button;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutButton;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutButtonType;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    public g(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.textInfoTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Button button = (Button) obj;
        button.getClass();
        if (button.getLink().length() == 0) {
            return null;
        }
        TextInfo text = button.getText();
        return new DineoutButton(text != null ? (TextInfoV2) this.textInfoTransformer.transform(text) : null, button.getLink(), Intrinsics.e(button.getCta_type(), Button.ButtonType.BUTTON_TYPE_POSITIVE.INSTANCE) ? DineoutButtonType.POSITIVE : DineoutButtonType.INVALID);
    }
}
