package in.swiggy.android.tejas.feature.listing.sharebutton.transformer;

import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.b iplFloatyWidgetTransformer;

    public a(in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.b bVar) {
        this.iplFloatyWidgetTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        IplFloatyWidget iplFloatyWidget = (IplFloatyWidget) obj;
        iplFloatyWidget.getClass();
        return new in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.b(this.iplFloatyWidgetTransformer.transform(iplFloatyWidget));
    }
}
