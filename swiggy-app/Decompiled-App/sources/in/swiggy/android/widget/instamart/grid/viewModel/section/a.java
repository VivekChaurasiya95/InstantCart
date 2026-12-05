package in.swiggy.android.widget.instamart.grid.viewModel.section;

import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f73628a;
    public final in.swiggy.android.listingkit.handlers.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f73629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f73632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f73633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f73634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f73635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final GridItemOrdering f73636j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f73637k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ItemCollectionCard.ViewType f73638l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a f73639m;
    public final ArrayList n;

    public a(List list, in.swiggy.android.listingkit.handlers.c cVar, Map map, in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, int i2, int i3, int i4, GridItemOrdering gridItemOrdering, Function0 function0, ItemCollectionCard.ViewType viewType, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar2) {
        list.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        viewType.getClass();
        aVar2.getClass();
        this.f73628a = list;
        this.b = cVar;
        this.f73629c = map;
        this.f73630d = aVar;
        this.f73631e = str;
        this.f73632f = str2;
        this.f73633g = i2;
        this.f73634h = i3;
        this.f73635i = i4;
        this.f73636j = gridItemOrdering;
        this.f73637k = function0;
        this.f73638l = viewType;
        this.f73639m = aVar2;
        this.n = new ArrayList();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.n;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}
