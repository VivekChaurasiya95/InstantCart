package in.swiggy.android.tejas.feature.listing.fliptext.transformer;

import com.swiggy.gandalf.widgets.v2.CompositeMessage;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FlipTextCommunication;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.home.b;
import in.swiggy.android.tejas.feature.listing.fliptext.model.FlipTextData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        FlipTextCommunication flipTextCommunication = (FlipTextCommunication) obj;
        flipTextCommunication.getClass();
        ArrayList arrayList = new ArrayList();
        int size = flipTextCommunication.getMessage().size();
        if (size > 2) {
            size = 0;
        }
        for (int i2 = 0; i2 < size; i2++) {
            CompositeMessage compositeMessage = flipTextCommunication.getMessage().get(i2);
            Cta cta = compositeMessage.getCta();
            String link = cta != null ? cta.getLink() : null;
            String str = "";
            if (link == null) {
                link = "";
            }
            Cta cta2 = compositeMessage.getCta();
            String text = cta2 != null ? cta2.getText() : null;
            if (text == null) {
                text = "";
            }
            Cta cta3 = compositeMessage.getCta();
            String type = cta3 != null ? cta3.getType() : null;
            if (type != null) {
                str = type;
            }
            arrayList.add(new b(new CTA(link, text, str, null, null, null, null, null, null, null, null, null, 4088, null), compositeMessage.getText()));
        }
        return new in.swiggy.android.tejas.feature.listing.fliptext.model.a(new FlipTextData(flipTextCommunication.getCreative_id(), arrayList));
    }
}
