package in.swiggy.android.tejas.feature.listing.help;

import com.swiggy.gandalf.widgets.v2.HelpCard;
import in.swiggy.android.tejas.commons.feature.listing.help.HelpCardWidget;
import in.swiggy.android.tejas.commons.transformers.c;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        HelpCard helpCard = (HelpCard) obj;
        helpCard.getClass();
        if (helpCard.equals(new HelpCard(null, null, null, null, null, null, null, 127, null)) || helpCard.getTitle().length() == 0 || helpCard.getPhone_no().isEmpty()) {
            return null;
        }
        return new HelpCardWidget(helpCard.getTitle(), helpCard.getSubtitle(), helpCard.getHelp_image(), helpCard.getPhone_no(), helpCard.getCall_image());
    }
}
