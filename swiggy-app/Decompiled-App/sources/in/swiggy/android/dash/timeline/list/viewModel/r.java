package in.swiggy.android.dash.timeline.list.viewModel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.firebase.sessions.settings.RemoteSettings;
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
public final class r extends b {
    public final String D;
    public in.swiggy.android.dash.timeline.k E;
    public final ObservableArrayList F;
    public final ObservableInt G;
    public final in.swiggy.android.compose.cartcrouton.f H;
    public final ObservableField I;
    public final ObservableField J;
    public final ObservableInt K;
    public final ArrayList L;
    public final ArrayList M;
    public final ArrayList N;
    public final ArrayList O;
    public final ArrayList P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(TimelineState timelineState, String str, in.swiggy.android.dash.timeline.g gVar) {
        super(timelineState, gVar);
        timelineState.getClass();
        this.D = str;
        this.F = new ObservableArrayList();
        this.G = new ObservableInt(8);
        this.H = new in.swiggy.android.compose.cartcrouton.f(this, 24);
        this.I = new ObservableField();
        this.J = new ObservableField();
        this.K = new ObservableInt(8);
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.b
    public final void d(in.swiggy.android.composer.feature.referral.ui.pop.a aVar) {
        MetaInfo meta;
        ItemInfo itemInfo;
        List itemList;
        MetaInfo meta2;
        ItemInfo itemInfo2;
        List itemList2;
        Boolean boolValueOf;
        boolean z;
        super.d(aVar);
        ObservableArrayList observableArrayList = this.F;
        observableArrayList.clear();
        ArrayList arrayList = this.L;
        arrayList.clear();
        ArrayList arrayList2 = this.M;
        arrayList2.clear();
        ArrayList<DashItem> arrayList3 = this.N;
        arrayList3.clear();
        ArrayList arrayList4 = this.P;
        arrayList4.clear();
        ArrayList arrayList5 = this.O;
        arrayList5.clear();
        TimelineState timelineState = this.x;
        if (timelineState != null && (meta2 = timelineState.getMeta()) != null && (itemInfo2 = meta2.getItemInfo()) != null && (itemList2 = itemInfo2.getItemList()) != null) {
            int i2 = 0;
            for (Object obj : itemList2) {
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
            q qVarF = f(dashItem2, "NEED_CLARITY");
            qVarF.f41169d = new in.swiggy.android.composer.feature.referral.ui.n(23, this, dashItem2);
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
            ((q) obj2).a(i4 == 0, i4 == observableArrayList.size() - 1);
            i4 = i5;
        }
        this.G.f(!observableArrayList.isEmpty() ? 0 : 8);
        TimelineState timelineState2 = this.x;
        int size = (timelineState2 == null || (meta = timelineState2.getMeta()) == null || (itemInfo = meta.getItemInfo()) == null || (itemList = itemInfo.getItemList()) == null) ? 0 : itemList.size();
        int size2 = arrayList3.size();
        ObservableField observableField = this.J;
        ObservableField observableField2 = this.I;
        if (size2 > 0) {
            observableField2.f(arrayList3.size() + RemoteSettings.FORWARD_SLASH_STRING + size);
            observableField.f(c().getString(in.swiggy.android.dash.l.need_confirmation));
            return;
        }
        observableField2.f((arrayList.size() + arrayList5.size()) + RemoteSettings.FORWARD_SLASH_STRING + size);
        observableField.f(c().getString(in.swiggy.android.dash.l.no_confirmation_needed));
        this.K.f(0);
    }

    public final q f(DashItem dashItem, String str) {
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
        return new q(id, dashItem.getName(), str, c(), a());
    }
}
