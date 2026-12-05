package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.RestAttributeDescription;
import com.swiggy.presentation.food.v2.RestAttributes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restAttributeDescriptionTransformer;

    public k0(j0 j0Var) {
        this.restAttributeDescriptionTransformer = j0Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        RestAttributes restAttributes = (RestAttributes) obj;
        restAttributes.getClass();
        if (restAttributes.equals(new RestAttributes(null, null, null, null, 15, null))) {
            return null;
        }
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestAttributes restAttributes2 = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestAttributes(0);
        restAttributes2.d(restAttributes.getIcon_img());
        restAttributes2.e(restAttributes.getType());
        ArrayList arrayList = new ArrayList();
        List<RestAttributeDescription> attribute_description = restAttributes.getAttribute_description();
        if (attribute_description != null) {
            Iterator<T> it = attribute_description.iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestAttributeDescription restAttributeDescription = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestAttributeDescription) this.restAttributeDescriptionTransformer.transform((RestAttributeDescription) it.next());
                if (restAttributeDescription != null) {
                    arrayList.add(restAttributeDescription);
                }
            }
        }
        restAttributes2.c(arrayList);
        return restAttributes2;
    }
}
