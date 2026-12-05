package in.swiggy.android.mxn.menu;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mxn.j;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CardGrid f60010a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f60011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f60012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableArrayList f60013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f60014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f60015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f60016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f60017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f60018j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f60019k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f60020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f60021m;
    public final ObservableField n;
    public final int o;
    public int p;
    public int q;

    public d(CardGrid cardGrid, in.swiggy.android.commons.utils.contextservice.c cVar, ObservableBoolean observableBoolean, int i2, in.swiggy.android.differentialapps.b bVar, ObservableArrayList observableArrayList, in.swiggy.android.commons.utils.a aVar) {
        cVar.getClass();
        observableBoolean.getClass();
        bVar.getClass();
        this.f60010a = cardGrid;
        this.b = cVar;
        this.f60011c = observableBoolean;
        this.f60012d = i2;
        this.f60013e = observableArrayList;
        this.f60014f = aVar;
        ThemeType themeType = ThemeType.DEFAULT;
        this.f60015g = new ObservableField("");
        this.f60016h = new ObservableInt();
        this.f60017i = new ObservableInt();
        this.f60018j = new ObservableInt();
        this.f60019k = new ObservableBoolean(false);
        this.f60020l = new ObservableBoolean(false);
        this.f60021m = new ObservableBoolean(false);
        this.n = new ObservableField(themeType);
        this.o = themeType == ThemeType.POP ? j.violet_bright_dot : themeType == ThemeType.TOING ? j.green_bright_dot : j.orange_dot;
        this.q = -1;
    }

    public final void a() {
        GridWidgetItem widgetItem;
        if (b()) {
            CardGrid cardGrid = this.f60010a;
            int itemsCount = (cardGrid == null || (widgetItem = cardGrid.getWidgetItem()) == null) ? this.f60012d : widgetItem.getItemsCount();
            this.p = itemsCount;
            this.f60019k.f(itemsCount >= 1);
            this.f60020l.f(this.p >= 2);
            this.f60021m.f(this.p >= 3);
        }
    }

    public boolean b() {
        CardGrid cardGrid = this.f60010a;
        return (cardGrid != null ? cardGrid.getWidgetItem() : null) instanceof in.swiggy.android.tejas.feature.menu.offer.model.a;
    }
}
