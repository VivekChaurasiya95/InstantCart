package in.swiggy.android.tejas.feature.fyibanner.transformer;

import com.swiggy.gandalf.widgets.v2.FYIBanner;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.TextStyle;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FYIBanner.TextStyle textStyle = (FYIBanner.TextStyle) obj;
        textStyle.getClass();
        return new TextStyle(textStyle.getText_color());
    }
}
