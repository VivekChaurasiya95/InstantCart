package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.PopUpEntity;
import com.swiggy.presentation.dinersone.v1.DineoutOffer;
import com.swiggy.presentation.dinersone.v1.Extremum;
import com.swiggy.presentation.dinersone.v1.StyleInfo;
import com.swiggy.presentation.dinersone.v1.TicketDetail;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GuestTicketDetail;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.MinMaxCover;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.PopUpDialog;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/TicketDetailTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GuestTicketDetail;", "Lcom/swiggy/gandalf/widgets/v2/PopUpEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/PopUpDialog;", "popUpDialogTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/GuestDisplayTypeTransformer;", "guestDisplayTypeTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/GuestDisplayTypeTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/TicketDetail;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GuestTicketDetail;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/GuestDisplayTypeTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketDetailTransformer implements c {

    @NotNull
    private final GuestDisplayTypeTransformer guestDisplayTypeTransformer;

    @NotNull
    private final c popUpDialogTransformer;

    public TicketDetailTransformer(@NotNull c cVar, @NotNull GuestDisplayTypeTransformer guestDisplayTypeTransformer) {
        cVar.getClass();
        guestDisplayTypeTransformer.getClass();
        this.popUpDialogTransformer = cVar;
        this.guestDisplayTypeTransformer = guestDisplayTypeTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public GuestTicketDetail transform(@NotNull TicketDetail t) {
        StyleInfo style_info;
        t.getClass();
        DineoutOffer offer = t.getOffer();
        String title_color = null;
        String title = offer != null ? offer.getTitle() : null;
        if (title == null) {
            title = "";
        }
        DineoutOffer offer2 = t.getOffer();
        if (offer2 != null && (style_info = offer2.getStyle_info()) != null) {
            title_color = style_info.getTitle_color();
        }
        if (title_color == null) {
            title_color = "";
        }
        Extremum min_max_cover = t.getMin_max_cover();
        int min = min_max_cover != null ? min_max_cover.getMin() : 0;
        Extremum min_max_cover2 = t.getMin_max_cover();
        MinMaxCover minMaxCover = new MinMaxCover(min, min_max_cover2 != null ? min_max_cover2.getMax() : 0);
        String deal_category = t.getDeal_category();
        c cVar = this.popUpDialogTransformer;
        PopUpEntity pop_up = t.getPop_up();
        if (pop_up == null) {
            pop_up = new PopUpEntity(null, null, null, 7, null);
        }
        return new GuestTicketDetail(title, title_color, minMaxCover, deal_category, (PopUpDialog) cVar.transform(pop_up), Integer.valueOf(t.getDefault_selection()), this.guestDisplayTypeTransformer.transform(t.getDisplay_type()));
    }
}
