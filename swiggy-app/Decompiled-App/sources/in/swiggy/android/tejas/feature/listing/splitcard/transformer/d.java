package in.swiggy.android.tejas.feature.listing.splitcard.transformer;

import android.net.Uri;
import com.squareup.wire.AnyMessage;
import com.swiggy.im.v1.NavigationCard;
import com.swiggy.im.v1.TabStyle;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.tejas.feature.listing.splitcard.model.f;
import in.swiggy.android.tejas.feature.listing.splitcard.model.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    public static final c Companion = new c(0);

    @NotNull
    private static final String ITEM_OFFSET = "itemsOffset";

    @NotNull
    private static final String OFFSET = "offset";

    @NotNull
    private final dagger.a listingEntityFactory;

    public d(dagger.a aVar) {
        aVar.getClass();
        this.listingEntityFactory = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        NavigationCard.Tab tab = (NavigationCard.Tab) obj;
        tab.getClass();
        if (tab.equals(new NavigationCard.Tab(null, null, null, null, null, 0, null, false, false, null, 1023, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tab.getCards().iterator();
        while (it.hasNext()) {
            List list = (List) ((in.swiggy.android.tejas.commons.transformers.c) this.listingEntityFactory.get()).transform((AnyMessage) it.next());
            if (list != null) {
                arrayList.addAll(list);
            }
        }
        Uri uriBuild = Uri.parse(tab.getDeep_link());
        String queryParameter = uriBuild.getQueryParameter(OFFSET);
        if (queryParameter == null) {
            queryParameter = "0";
        }
        if (Integer.parseInt(queryParameter) > 0) {
            Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
            Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
            queryParameterNames.getClass();
            for (String str : queryParameterNames) {
                if (OFFSET.equals(str) || ITEM_OFFSET.equals(str)) {
                    builderClearQuery.appendQueryParameter(str, "0");
                } else {
                    builderClearQuery.appendQueryParameter(str, uriBuild.getQueryParameter(str));
                }
            }
            uriBuild = builderClearQuery.build();
        }
        TabStyle style = tab.getStyle();
        String name = tab.getName();
        String selected_image = style != null ? style.getSelected_image() : null;
        if (selected_image == null) {
            selected_image = "";
        }
        if (selected_image.length() == 0) {
            selected_image = tab.getImage_id();
        }
        String strF = p.f(tab.getDeep_link());
        String string = uriBuild.toString();
        Integer numValueOf = Integer.valueOf(tab.getEntity_count());
        String selected_bg_color = style != null ? style.getSelected_bg_color() : null;
        String str2 = selected_bg_color == null ? "" : selected_bg_color;
        String unselected_bg_color = style != null ? style.getUnselected_bg_color() : null;
        String str3 = unselected_bg_color == null ? "" : unselected_bg_color;
        String selected_title_color = style != null ? style.getSelected_title_color() : null;
        String str4 = selected_title_color == null ? "" : selected_title_color;
        String unselected_title_color = style != null ? style.getUnselected_title_color() : null;
        String str5 = unselected_title_color == null ? "" : unselected_title_color;
        String selected_border_color = style != null ? style.getSelected_border_color() : null;
        String str6 = selected_border_color == null ? "" : selected_border_color;
        String unselected_border_color = style != null ? style.getUnselected_border_color() : null;
        String str7 = unselected_border_color == null ? "" : unselected_border_color;
        String unselected_image = style != null ? style.getUnselected_image() : null;
        return new f(new g(name, selected_image, strF, string, numValueOf, str2, str3, str4, str5, str6, str7, unselected_image == null ? "" : unselected_image, tab.getSelected(), tab.getIs_fbt_disabled()), arrayList);
    }
}
