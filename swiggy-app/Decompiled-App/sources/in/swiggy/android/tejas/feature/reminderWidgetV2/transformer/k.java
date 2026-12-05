package in.swiggy.android.tejas.feature.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.WelcomeWidget;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.Timer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final FontTransformer fontTransformer;

    public k(FontTransformer fontTransformer) {
        this.fontTransformer = fontTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        WelcomeWidget.Timer timer = (WelcomeWidget.Timer) obj;
        timer.getClass();
        return new Timer(Boolean.valueOf(timer.getIs_timer_enabled()), timer.getExpires_in_seconds(), timer.getColor(), timer.getPrefix_text(), timer.getBackground_color(), this.fontTransformer.transform(timer.getFont()), timer.getIcon());
    }
}
