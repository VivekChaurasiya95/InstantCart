package in.swiggy.android.tejas.feature.bot.transformers;

import androidx.work.impl.model.p;
import com.swiggy.gandalf.widgets.v2.BotSummary;
import com.swiggy.gandalf.widgets.v2.Label;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.feature.bot.SummaryType;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c labelTransformer;

    public a(in.swiggy.android.tejas.feature.listing.label.transformer.d dVar) {
        this.labelTransformer = dVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        SummaryType summaryType;
        BotSummary botSummary = (BotSummary) obj;
        botSummary.getClass();
        if (botSummary.equals(new BotSummary(null, null, null, null, null, null, 63, null))) {
            return null;
        }
        String id = botSummary.getId();
        String source_image_id = botSummary.getSource_image_id();
        BotSummary.Type type = botSummary.getType();
        if (Intrinsics.e(type, BotSummary.Type.TYPE_INVALID.INSTANCE)) {
            summaryType = SummaryType.FOOTER;
        } else if (Intrinsics.e(type, BotSummary.Type.TYPE_SUMMARY.INSTANCE)) {
            summaryType = SummaryType.HEADER;
        } else {
            if (!Intrinsics.e(type, BotSummary.Type.TYPE_FOLLOWUP_QUESTION.INSTANCE) && !(type instanceof BotSummary.Type.Unrecognized)) {
                p.j();
                return null;
            }
            summaryType = SummaryType.FOOTER;
        }
        SummaryType summaryType2 = summaryType;
        in.swiggy.android.tejas.commons.transformers.c cVar = this.labelTransformer;
        Label label = botSummary.getLabel();
        if (label == null) {
            label = new Label(null, null, 0, null, null, 0, null, 0, 0, null, null, null, null, null, 0, null, null, null, null, false, null, null, false, null, null, false, null, false, null, 536870911, null);
        }
        return new in.swiggy.android.tejas.feature.bot.b(new in.swiggy.android.tejas.feature.bot.a(id, source_image_id, summaryType2, (LabelEntity) cVar.transform(label), CollectionsKt.E0(botSummary.getSource_images())));
    }
}
