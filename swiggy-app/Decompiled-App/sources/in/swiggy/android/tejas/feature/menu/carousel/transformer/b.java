package in.swiggy.android.tejas.feature.menu.carousel.transformer;

import com.swiggy.presentation.food.v2.MenuCarousel;
import com.swiggy.presentation.food.v2.MenuCarouselItem;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.menu.header.model.d;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    @NotNull
    private final c menuCarousalItemTransformer;

    public b(a aVar) {
        this.menuCarousalItemTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MenuCarousel menuCarousel = (MenuCarousel) obj;
        menuCarousel.getClass();
        if (!menuCarousel.equals(new MenuCarousel(null, null, null, null, null, 31, null))) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = menuCarousel.getCarousel().iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.feature.menu.carousel.model.b bVar = (in.swiggy.android.tejas.feature.menu.carousel.model.b) this.menuCarousalItemTransformer.transform((MenuCarouselItem) it.next());
                if (bVar != null) {
                    arrayList.add(bVar);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            String title = menuCarousel.getTitle();
            arrayList2.add(new in.swiggy.android.tejas.feature.menu.carousel.model.c(new in.swiggy.android.tejas.feature.menu.carousel.model.a(arrayList), (title == null || title.length() == 0) ? null : new d(new in.swiggy.android.tejas.feature.menu.header.model.c(StringsKt.u0(menuCarousel.getTitle()).toString(), menuCarousel.getSubtitle(), arrayList.size(), false, null, menuCarousel.getScroll_identifier(), 504), "null"), "null"));
            if (!arrayList.isEmpty()) {
                return arrayList2;
            }
        }
        return null;
    }
}
