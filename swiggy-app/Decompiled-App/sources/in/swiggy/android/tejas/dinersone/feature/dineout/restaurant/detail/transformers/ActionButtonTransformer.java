package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.presentation.dinersone.v1.ActionButton;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.ActionButtonData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/ActionButtonTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/ActionButton;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ActionButtonData;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "ctaTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/ActionButton;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/ActionButtonData;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ActionButtonTransformer implements c {

    @NotNull
    private final c ctaTransformer;

    public ActionButtonTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public ActionButtonData transform(@NotNull ActionButton t) {
        Layout.CornerRadius corner_radius;
        Layout.CornerRadius corner_radius2;
        Layout.CornerRadius corner_radius3;
        Layout.CornerRadius corner_radius4;
        t.getClass();
        if (Intrinsics.e(t, new ActionButton(null, null, null, null, null, 31, null))) {
            return null;
        }
        List<Cta> actions = t.getActions();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = actions.iterator();
        while (it.hasNext()) {
            CTA cta = (CTA) this.ctaTransformer.transform((Cta) it.next());
            if (cta != null) {
                arrayList.add(cta);
            }
        }
        ActionButton.Style style = t.getStyle();
        float bottom_right = b.DEFAULT_ASPECT_RATIO;
        float top_left = (style == null || (corner_radius4 = style.getCorner_radius()) == null) ? 0.0f : corner_radius4.getTop_left();
        ActionButton.Style style2 = t.getStyle();
        float top_left2 = (style2 == null || (corner_radius3 = style2.getCorner_radius()) == null) ? 0.0f : corner_radius3.getTop_left();
        ActionButton.Style style3 = t.getStyle();
        float bottom_left = (style3 == null || (corner_radius2 = style3.getCorner_radius()) == null) ? 0.0f : corner_radius2.getBottom_left();
        ActionButton.Style style4 = t.getStyle();
        if (style4 != null && (corner_radius = style4.getCorner_radius()) != null) {
            bottom_right = corner_radius.getBottom_right();
        }
        CornerRadius cornerRadius = new CornerRadius(top_left, top_left2, bottom_left, bottom_right);
        String title = t.getTitle();
        ActionButton.Style style5 = t.getStyle();
        String background_colour = style5 != null ? style5.getBackground_colour() : null;
        if (background_colour == null) {
            background_colour = "";
        }
        return new ActionButtonData(title, cornerRadius, background_colour, arrayList);
    }
}
