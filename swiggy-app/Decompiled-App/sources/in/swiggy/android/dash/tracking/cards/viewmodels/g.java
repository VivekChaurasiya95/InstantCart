package in.swiggy.android.dash.tracking.cards.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.Card;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.ExtraLargeCard;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ExtraLargeCard f41234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f41235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f41236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f41237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f41238i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ExtraLargeCard extraLargeCard, in.swiggy.android.dash.tracking.cards.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar2, int i2, SharedPreferences sharedPreferences) {
        super(extraLargeCard, aVar, aVar2, i2, sharedPreferences);
        aVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        this.f41234e = extraLargeCard;
        HashMap mapE = p0.e(new Pair("id", extraLargeCard.getId()));
        String icon = extraLargeCard.getIcon();
        this.f41235f = icon != null ? in.swiggy.android.commons.utils.contextservice.c.a(cVar, icon, mapE) : null;
        String image = extraLargeCard.getImage();
        this.f41236g = image != null ? in.swiggy.android.commons.utils.contextservice.c.a(cVar, image, mapE) : null;
        this.f41237h = new ObservableInt(0);
        this.f41238i = new ObservableArrayList();
        d(extraLargeCard.getId());
        List<ExtraLargeCard.ImageWithMessage> subMessage = extraLargeCard.getSubMessage();
        if (subMessage != null) {
            for (ExtraLargeCard.ImageWithMessage imageWithMessage : subMessage) {
                String text = imageWithMessage.getText();
                String image2 = imageWithMessage.getImage();
                if (text != null && text.length() > 0 && image2 != null && image2.length() > 0) {
                    this.f41238i.add(new in.swiggy.android.dash.tracking.cards.subviewmodels.a(text, image2, cVar));
                }
            }
        }
    }

    @Override // in.swiggy.android.dash.tracking.cards.viewmodels.d
    public final Card a() {
        return this.f41234e;
    }
}
