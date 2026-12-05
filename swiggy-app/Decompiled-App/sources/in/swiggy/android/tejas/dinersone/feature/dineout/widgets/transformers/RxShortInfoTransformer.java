package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.presentation.dinersone.v1.City;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurantShortInfo;
import com.swiggy.presentation.dinersone.v1.StyleInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.RxShortInfo;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/RxShortInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantShortInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RxShortInfo;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurantShortInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/RxShortInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RxShortInfoTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public RxShortInfo transform(@NotNull DinersoneRestaurantShortInfo t) {
        t.getClass();
        String title = t.getTitle();
        String locality = t.getLocality();
        String name = t.getName();
        StyleInfo style_info = t.getStyle_info();
        String title_color = style_info != null ? style_info.getTitle_color() : null;
        String str = title_color == null ? "" : title_color;
        StyleInfo style_info2 = t.getStyle_info();
        String subtitle_color = style_info2 != null ? style_info2.getSubtitle_color() : null;
        String str2 = subtitle_color == null ? "" : subtitle_color;
        City city = t.getCity();
        String name2 = city != null ? city.getName() : null;
        return new RxShortInfo(name2 != null ? name2 : "", locality, name, title, str, str2);
    }
}
