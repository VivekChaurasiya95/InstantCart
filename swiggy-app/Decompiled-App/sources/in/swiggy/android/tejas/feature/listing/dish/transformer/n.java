package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.gandalf.widgets.v2.Label;
import com.swiggy.presentation.food.v2.NudgeTagInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuNudgeTagInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.label.transformer.b fontTransformer;

    public n(in.swiggy.android.tejas.feature.listing.label.transformer.b bVar) {
        this.fontTransformer = bVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final MenuNudgeTagInfo transform(NudgeTagInfo nudgeTagInfo) {
        nudgeTagInfo.getClass();
        if (nudgeTagInfo.equals(new NudgeTagInfo(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        MenuNudgeTagInfo menuNudgeTagInfo = new MenuNudgeTagInfo(0);
        menuNudgeTagInfo.j(nudgeTagInfo.getTitle());
        menuNudgeTagInfo.i(nudgeTagInfo.getText_color());
        menuNudgeTagInfo.f(nudgeTagInfo.getBackground_color());
        menuNudgeTagInfo.h(nudgeTagInfo.getSeparator_color());
        in.swiggy.android.tejas.feature.listing.label.transformer.b bVar = this.fontTransformer;
        Label.FontName font_name = nudgeTagInfo.getFont_name();
        bVar.getClass();
        menuNudgeTagInfo.g(in.swiggy.android.tejas.feature.listing.label.transformer.b.a(font_name));
        return menuNudgeTagInfo;
    }
}
