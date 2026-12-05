package in.swiggy.android.tejas.feature.egregiouscart.transformer;

import com.swiggy.presentation.food.v2.ButtonInfo;
import in.swiggy.android.tejas.feature.egregiouscart.model.ButtonCtaType;
import in.swiggy.android.tejas.feature.egregiouscart.model.ButtonType;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c buttonCtaTypeEnumTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c buttonTypeEnumTransformer;

    public b(a aVar, c cVar) {
        this.buttonCtaTypeEnumTransformer = aVar;
        this.buttonTypeEnumTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List<ButtonInfo> list = (List) obj;
        ArrayList arrayListS = androidx.activity.a.s(list);
        for (ButtonInfo buttonInfo : list) {
            arrayListS.add(new in.swiggy.android.tejas.feature.egregiouscart.model.ButtonInfo(buttonInfo.getText(), (ButtonCtaType) this.buttonCtaTypeEnumTransformer.transform(buttonInfo.getCta_type()), (ButtonType) this.buttonTypeEnumTransformer.transform(buttonInfo.getButton_type())));
        }
        return arrayListS;
    }
}
