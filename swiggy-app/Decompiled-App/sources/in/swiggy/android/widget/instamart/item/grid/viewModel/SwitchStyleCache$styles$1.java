package in.swiggy.android.widget.instamart.item.grid.viewModel;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\"\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003`\u0004¨\u0006\u0005"}, d2 = {"in/swiggy/android/widget/instamart/item/grid/viewModel/SwitchStyleCache$styles$1", "Ljava/util/LinkedHashMap;", "Lin/swiggy/android/widget/instamart/item/grid/viewModel/j2;", "Lin/swiggy/dls/im/componentkit/items/a1;", "Lkotlin/collections/LinkedHashMap;", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SwitchStyleCache$styles$1 extends LinkedHashMap<j2, in.swiggy.dls.im.componentkit.items.a1> {
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof j2) {
            return super.containsKey((j2) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj == null ? true : obj instanceof in.swiggy.dls.im.componentkit.items.a1) {
            return super.containsValue((in.swiggy.dls.im.componentkit.items.a1) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof j2) {
            return (in.swiggy.dls.im.componentkit.items.a1) super.get((j2) obj);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof j2) ? obj2 : (in.swiggy.dls.im.componentkit.items.a1) super.getOrDefault((j2) obj, (in.swiggy.dls.im.componentkit.items.a1) obj2);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof j2)) {
            return false;
        }
        if (obj2 == null ? true : obj2 instanceof in.swiggy.dls.im.componentkit.items.a1) {
            return super.remove((j2) obj, (in.swiggy.dls.im.componentkit.items.a1) obj2);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry<j2, in.swiggy.dls.im.componentkit.items.a1> entry) {
        entry.getClass();
        return super.size() > 16;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof j2) {
            return (in.swiggy.dls.im.componentkit.items.a1) super.remove((j2) obj);
        }
        return null;
    }
}
