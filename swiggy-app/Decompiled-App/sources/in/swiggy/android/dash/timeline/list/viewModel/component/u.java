package in.swiggy.android.dash.timeline.list.viewModel.component;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import in.swiggy.android.tejas.feature.timeline.model.Image;
import in.swiggy.android.tejas.feature.timeline.model.ItemInfo;
import in.swiggy.android.tejas.feature.timeline.model.MetaInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends z {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f41111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dash.timeline.k f41113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableArrayList f41114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f41115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f41116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f41117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f41118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f41119k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(TimelineState timelineState, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.dash.timeline.k kVar2) {
        super("view_options");
        timelineState.getClass();
        this.b = str;
        this.f41111c = kVar;
        this.f41112d = cVar;
        this.f41113e = kVar2;
        this.f41114f = new ObservableArrayList();
        this.f41115g = new ArrayList();
        this.f41116h = new ArrayList();
        this.f41117i = new ArrayList();
        this.f41118j = new ArrayList();
        this.f41119k = new ArrayList();
        e(timelineState);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return !this.f41114f.isEmpty();
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        ItemInfo itemInfo;
        List itemList;
        Boolean boolValueOf;
        boolean z;
        timelineState.getClass();
        ObservableArrayList observableArrayList = this.f41114f;
        observableArrayList.clear();
        ArrayList arrayList = this.f41115g;
        arrayList.clear();
        ArrayList arrayList2 = this.f41116h;
        arrayList2.clear();
        ArrayList<DashItem> arrayList3 = this.f41117i;
        arrayList3.clear();
        ArrayList arrayList4 = this.f41119k;
        arrayList4.clear();
        ArrayList arrayList5 = this.f41118j;
        arrayList5.clear();
        MetaInfo meta = timelineState.getMeta();
        if (meta != null && (itemInfo = meta.getItemInfo()) != null && (itemList = itemInfo.getItemList()) != null) {
            int i2 = 0;
            for (Object obj : itemList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                DashItem dashItem = (DashItem) obj;
                Boolean isAvailable = dashItem.getIsAvailable();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.e(isAvailable, bool)) {
                    arrayList.add(dashItem);
                } else {
                    List alternatives = dashItem.getAlternatives();
                    if (Intrinsics.e(alternatives != null ? Boolean.valueOf(!alternatives.isEmpty()) : null, bool)) {
                        List alternatives2 = dashItem.getAlternatives();
                        if (alternatives2 != null) {
                            List list = alternatives2;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (Intrinsics.e(((DashItem) it.next()).getIsSelected(), Boolean.TRUE)) {
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        z = false;
                                        break;
                                    }
                                }
                            } else {
                                z = false;
                                break;
                            }
                            boolValueOf = Boolean.valueOf(z);
                        } else {
                            boolValueOf = null;
                        }
                        Boolean bool2 = Boolean.TRUE;
                        if (Intrinsics.e(boolValueOf, bool2)) {
                            arrayList5.add(dashItem);
                        } else if (Intrinsics.e(dashItem.getIsRejected(), bool2)) {
                            arrayList2.add(dashItem);
                        } else {
                            arrayList3.add(dashItem);
                        }
                    } else {
                        arrayList4.add(dashItem);
                    }
                }
                i2 = i3;
            }
        }
        for (DashItem dashItem2 : arrayList3) {
            in.swiggy.android.dash.timeline.list.viewModel.q qVarF = f(dashItem2, "NEED_CLARITY");
            qVarF.f41169d = new in.swiggy.android.composer.feature.referral.ui.t(10, this, timelineState, dashItem2);
            observableArrayList.add(qVarF);
        }
        Iterator it2 = arrayList5.iterator();
        while (it2.hasNext()) {
            observableArrayList.add(f((DashItem) it2.next(), "CONFIRMED"));
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            observableArrayList.add(f((DashItem) it3.next(), "REJECTED"));
        }
        int i4 = 0;
        for (Object obj2 : observableArrayList) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a0.p();
                throw null;
            }
            ((in.swiggy.android.dash.timeline.list.viewModel.q) obj2).a(i4 == 0, i4 == observableArrayList.size() - 1);
            i4 = i5;
        }
    }

    public final in.swiggy.android.dash.timeline.list.viewModel.q f(DashItem dashItem, String str) {
        DashItem dashItem2;
        List image;
        Image image2;
        Object next;
        List alternatives = dashItem.getAlternatives();
        String id = null;
        if (alternatives != null) {
            Iterator it = alternatives.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((DashItem) next).getIsSelected(), Boolean.TRUE));
            dashItem2 = (DashItem) next;
        } else {
            dashItem2 = null;
        }
        if (dashItem2 == null) {
            List alternatives2 = dashItem.getAlternatives();
            dashItem2 = alternatives2 != null ? (DashItem) com.facebook.appevents.j.K(0, alternatives2) : null;
        }
        if (dashItem2 != null && (image = dashItem2.getImage()) != null && (image2 = (Image) com.facebook.appevents.j.K(0, image)) != null) {
            id = image2.getId();
        }
        return new in.swiggy.android.dash.timeline.list.viewModel.q(id, dashItem.getName(), str, this.f41111c, this.f41112d);
    }
}
