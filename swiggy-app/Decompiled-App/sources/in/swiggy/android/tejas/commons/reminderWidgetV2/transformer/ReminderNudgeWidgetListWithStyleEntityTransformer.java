package in.swiggy.android.tejas.commons.reminderWidgetV2.transformer;

import com.swiggy.gandalf.widgets.v2.ReminderNudgeWidget;
import com.swiggy.gandalf.widgets.v2.ReminderNudgeWidgetListWithStyle;
import com.swiggy.gandalf.widgets.v2.Style;
import in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites.WidgetV2StyleTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.ReminderWidgetV2Entity;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.e;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B%\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/commons/reminderWidgetV2/transformer/ReminderNudgeWidgetListWithStyleEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidgetListWithStyle;", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/e;", "Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidget;", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/ReminderWidgetV2Entity;", "reminderWidgetV2Transformer", "Lin/swiggy/android/tejas/commons/feature/home/grid/transformers/favourites/WidgetV2StyleTransformer;", "widgetV2StyleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/feature/home/grid/transformers/favourites/WidgetV2StyleTransformer;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/ReminderNudgeWidgetListWithStyle;)Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/e;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/commons/feature/home/grid/transformers/favourites/WidgetV2StyleTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReminderNudgeWidgetListWithStyleEntityTransformer implements c {

    @NotNull
    private final c reminderWidgetV2Transformer;

    @NotNull
    private final WidgetV2StyleTransformer widgetV2StyleTransformer;

    public ReminderNudgeWidgetListWithStyleEntityTransformer(@NotNull c cVar, @NotNull WidgetV2StyleTransformer widgetV2StyleTransformer) {
        cVar.getClass();
        widgetV2StyleTransformer.getClass();
        this.reminderWidgetV2Transformer = cVar;
        this.widgetV2StyleTransformer = widgetV2StyleTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public e transform(@NotNull ReminderNudgeWidgetListWithStyle t) {
        t.getClass();
        if (t.equals(new ReminderNudgeWidgetListWithStyle(null, null, null, 7, null))) {
            return null;
        }
        List<ReminderNudgeWidget> upcoming_bookings = t.getUpcoming_bookings();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = upcoming_bookings.iterator();
        while (it.hasNext()) {
            ReminderWidgetV2Entity reminderWidgetV2Entity = (ReminderWidgetV2Entity) this.reminderWidgetV2Transformer.transform((ReminderNudgeWidget) it.next());
            if (reminderWidgetV2Entity != null) {
                arrayList.add(reminderWidgetV2Entity);
            }
        }
        WidgetV2StyleTransformer widgetV2StyleTransformer = this.widgetV2StyleTransformer;
        Style style = t.getStyle();
        if (style == null) {
            style = new Style(null, null, null, null, null, 31, null);
        }
        FavouriteItemStyle favouriteItemStyleTransform = widgetV2StyleTransformer.transform(style);
        if (favouriteItemStyleTransform == null) {
            return null;
        }
        return new e(arrayList, new ItemStyle(favouriteItemStyleTransform.getWidth(), favouriteItemStyleTransform.getHeight(), null, null, null, null, 60, null));
    }
}
