package in.swiggy.android.mxn.grid.viewmodels.itemcollection;

import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59619a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f59620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f59621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.b f59622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f59623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f59624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.swiggy.mxn_kit.common.d f59625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Padding f59626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f59627j;

    public a(in.swiggy.android.tejas.feature.discovery.a aVar, GridLayout gridLayout, int i2, int i3, in.swiggy.android.mvvm.e eVar, in.swiggy.android.mxn.grid.basevm.c cVar, String str, String str2, in.swiggy.android.commons.utils.contextservice.c cVar2) {
        GridLayout gridLayout2;
        in.swiggy.swiggy.mxn_kit.common.d dVar;
        gridLayout.getClass();
        eVar.getClass();
        str2.getClass();
        cVar2.getClass();
        this.f59619a = i2;
        this.b = i3;
        this.f59620c = str;
        this.f59621d = str2;
        this.f59624g = new ArrayList();
        ItemStyle itemStyle = aVar.getItemStyle();
        if (itemStyle != null) {
            gridLayout2 = gridLayout;
            dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout2, itemStyle.getWidth(), itemStyle.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        } else {
            gridLayout2 = gridLayout;
            dVar = null;
        }
        this.f59625h = dVar;
        this.f59626i = gridLayout2.getContainerStyle().getContainerPadding();
        this.f59627j = aVar.getInfo();
    }

    public final int a() {
        List list = this.f59627j;
        if (list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            retrofit2.b.a();
            return 0;
        }
        int iF = com.bumptech.glide.f.f((ItemCollectionModel) it.next());
        while (it.hasNext()) {
            int iF2 = com.bumptech.glide.f.f((ItemCollectionModel) it.next());
            if (iF < iF2) {
                iF = iF2;
            }
        }
        return iF;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return a();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f59624g;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final GridLayoutOrientation m() {
        return this.b == 1 ? GridLayoutOrientation.LINEAR : GridLayoutOrientation.DEFAULT;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return this.f59623f;
    }
}
