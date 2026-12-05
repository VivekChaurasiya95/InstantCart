package in.swiggy.android.mxn.gifting.grid.viewmodel.section;

import dagger.b;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.giftStore.ProductCardViewType;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.d;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.giftStore.models.a f59341a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f59342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.mxn.gifting.grid.viewmodel.b f59343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f59344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f59346g;

    public a(in.swiggy.android.tejas.giftStore.models.a aVar, int i2, int i3, GridLayout gridLayout, d dVar, String str, int i4, e eVar) {
        aVar.getClass();
        gridLayout.getClass();
        str.getClass();
        eVar.getClass();
        this.f59341a = aVar;
        this.b = i3;
        this.f59346g = new ArrayList();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f59344e;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f59345f;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f59346g;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final GridLayoutOrientation m() {
        if (this.f59341a.d() == ProductCardViewType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION) {
            return GridLayoutOrientation.HORIZONTAL_VERTICAL;
        }
        return this.b == 1 ? GridLayoutOrientation.LINEAR : GridLayoutOrientation.DEFAULT;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}
