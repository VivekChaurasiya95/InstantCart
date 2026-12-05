package in.swiggy.android.instamart_widgets.imagevariant;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.imCart.listeners.k;
import in.swiggy.android.tejas.commons.feature.InventoryStatus;
import in.swiggy.android.tejas.commons.feature.g;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mvvm.base.a, in.swiggy.android.imCart.listeners.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f54607a;
    public final j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f54608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f54610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.food.feature.offers.bottomsheet.a f54611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f54612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f54613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f54614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.dls.imageloading.e f54615j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f54616k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f54617l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f54618m;
    public final ObservableField n;
    public final int o;

    public e(g gVar, j jVar, i iVar, int i2, k kVar, in.swiggy.android.food.feature.offers.bottomsheet.a aVar) {
        gVar.getClass();
        jVar.getClass();
        iVar.getClass();
        this.f54607a = gVar;
        this.b = jVar;
        this.f54608c = iVar;
        this.f54609d = i2;
        this.f54610e = kVar;
        this.f54611f = aVar;
        this.f54612g = new ObservableBoolean(false);
        this.f54613h = new ObservableField("");
        this.f54614i = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        InventoryStatus inventoryStatus = gVar.getInventoryStatus();
        InventoryStatus inventoryStatus2 = InventoryStatus.INVENTORY_STATUS_IN_STOCK;
        this.f54616k = inventoryStatus == inventoryStatus2 ? 1.0f : 0.5f;
        this.f54617l = new ObservableField(Float.valueOf(gVar.getInventoryStatus() == inventoryStatus2 ? 1.0f : 0.5f));
        this.f54618m = gVar.getInventoryStatus() == InventoryStatus.INVENTORY_STATUS_SOLD_OUT;
        this.n = new ObservableField(Integer.valueOf(in.swiggy.android.instamart_widgets.d.multivariant_unselected));
        String imageUri = gVar.getImageUri();
        this.o = (imageUri == null || imageUri.length() == 0) ? 8 : 0;
    }

    public final void a() {
        List spinIds = this.f54607a.getSpinIds();
        int iS = in.swiggy.android.commonapp.navigator.a.s(this.f54610e, spinIds != null ? CollectionsKt.I0(spinIds) : null);
        this.f54613h.f(iS < 1 ? "" : String.valueOf(iS));
    }

    public final void b() {
        boolean z = this.f54612g.b;
        ObservableField observableField = this.f54617l;
        ObservableField observableField2 = this.f54614i;
        ObservableField observableField3 = this.n;
        if (z) {
            observableField3.f(Integer.valueOf(in.swiggy.android.instamart_widgets.d.multivariant_selected));
            observableField2.f(TextColor.COLOR_PRIMARY);
            observableField.f(Float.valueOf(1.0f));
        } else {
            g gVar = this.f54607a;
            observableField3.f(Integer.valueOf(d.f54606a[gVar.getInventoryStatus().ordinal()] == 1 ? in.swiggy.android.instamart_widgets.d.multivariant_oos_dash_background : in.swiggy.android.instamart_widgets.d.multivariant_unselected));
            observableField2.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            observableField.f(Float.valueOf(gVar.getInventoryStatus() != InventoryStatus.INVENTORY_STATUS_IN_STOCK ? 0.5f : 1.0f));
        }
        a();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.dls.imageloading.e eVar;
        b();
        String imageUri = this.f54607a.getImageUri();
        if (imageUri != null) {
            BusinessLine businessLine = BusinessLine.Instamart;
            int i2 = this.f54609d;
            in.swiggy.android.commonsui.utils.dls.a aVarA = j.a(this.b, businessLine, Integer.valueOf(i2), Integer.valueOf(i2), false, false, 1010);
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.MODERATE_HIGH;
            eVar = new in.swiggy.android.dls.imageloading.e(imageUri, aVarA, i.c(this.f54608c, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, bucketKey$BucketKeyValue, false, 24));
        } else {
            eVar = null;
        }
        this.f54615j = eVar;
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        a();
    }
}
