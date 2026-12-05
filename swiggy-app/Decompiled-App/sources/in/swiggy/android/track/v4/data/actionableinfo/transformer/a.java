package in.swiggy.android.track.v4.data.actionableinfo.transformer;

import com.swiggy.gandalf.widgets.v2.ActionableInfoItem;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f66431a;
    public final c b;

    public a(c cVar, c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.f66431a = cVar;
        this.b = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List<ActionableInfoItem> list = (List) obj;
        ArrayList arrayListS = androidx.activity.a.s(list);
        for (ActionableInfoItem actionableInfoItem : list) {
            String start_image_id = actionableInfoItem.getStart_image_id();
            String text = actionableInfoItem.getText();
            String sub_text = actionableInfoItem.getSub_text();
            StylizedText stylized_text = actionableInfoItem.getStylized_text();
            StylizedText stylized_sub_text = actionableInfoItem.getStylized_sub_text();
            Cta cta = actionableInfoItem.getCta();
            if (cta == null) {
                cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
            }
            CTA cta2 = (CTA) this.f66431a.transform(cta);
            String cta_image_id = actionableInfoItem.getCta_image_id();
            boolean show_loader = actionableInfoItem.getShow_loader();
            Analytics analytics = actionableInfoItem.getAnalytics();
            if (analytics == null) {
                analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
            }
            arrayListS.add(new in.swiggy.android.track.v4.data.actionableinfo.model.a(start_image_id, text, sub_text, cta2, cta_image_id, show_loader, (AnalyticsData) this.b.transform(analytics), actionableInfoItem.getText_color(), actionableInfoItem.getEnd_image_text(), actionableInfoItem.getEnd_image_id(), stylized_text, stylized_sub_text));
        }
        return arrayListS;
    }
}
