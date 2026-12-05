package in.swiggy.android.menupage.subpages.badgeinfo.viewmodel;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.contextservice.b;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.menu.header.d;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ImageBadge;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ k[] f56548j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f56549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f56550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableArrayList f56551f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f56552g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f56553h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f56554i;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(a.class, "badges", "getBadges()Ljava/util/ArrayList;", 0);
        q.f87457a.getClass();
        f56548j = new k[]{mutablePropertyReference1Impl};
    }

    public a(in.swiggy.android.analytics.interfaces.a aVar, c cVar) {
        cVar.getClass();
        aVar.getClass();
        this.f56549d = cVar;
        this.f56550e = aVar;
        this.f56551f = new ObservableArrayList();
        this.f56552g = new e(28);
    }

    public final void R3(String str) {
        String str2 = this.f56553h;
        String str3 = str2 == null ? "null" : str2;
        String str4 = this.f56554i;
        HashMap mapE = p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str4 != null ? str4 : "null"));
        in.swiggy.android.analytics.interfaces.a aVar = this.f56550e;
        aVar.d(aVar.i("menu", "click-menu-badge-halfcard-dismissal", str3, "9999", str, mapE));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String imageDesc;
        ObservableArrayList observableArrayList = this.f56551f;
        if (observableArrayList.isEmpty()) {
            ArrayList arrayList = (ArrayList) this.f56552g.getValue(this, f56548j[0]);
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    ImageBadge imageBadge = (ImageBadge) obj;
                    String imageId = imageBadge.getImageId();
                    if (imageId != null && !StringsKt.T(imageId) && (imageDesc = imageBadge.getImageDesc()) != null && !StringsKt.T(imageDesc)) {
                        arrayList2.add(obj);
                    }
                }
                int i2 = 0;
                for (Object obj2 : arrayList2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    ImageBadge imageBadge2 = (ImageBadge) obj2;
                    c cVar = this.f56549d;
                    String strA = ((b) cVar).A(((b) cVar).r(), imageBadge2.getImageId());
                    String imageDesc2 = imageBadge2.getImageDesc();
                    if (imageDesc2 == null) {
                        imageDesc2 = "";
                    }
                    boolean z = true;
                    if (i2 >= arrayList2.size() - 1) {
                        z = false;
                    }
                    observableArrayList.add(new d(strA, imageDesc2, z));
                    i2 = i3;
                }
                String str = this.f56553h;
                String str2 = str == null ? "null" : str;
                String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList2);
                String str3 = this.f56554i;
                HashMap mapE = p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str3 != null ? str3 : "null"));
                in.swiggy.android.analytics.interfaces.a aVar = this.f56550e;
                aVar.a(aVar.i("menu", "impression-menu-badge-halfcard", str2, "9999", strC, mapE));
            }
        }
    }
}
