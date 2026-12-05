package in.swiggy.android.web.intentChooser;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.databinding.ObservableArrayList;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.bottomhalfcards.l;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.nativemxn.m;
import in.swiggy.android.track.v4.service.a0;
import in.swiggy.android.web.i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.web.utility.c f68563a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f68564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f68565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f68566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableArrayList f68568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f68569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.decorations.a f68570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m f68571j;

    public d(in.swiggy.android.web.utility.c cVar, b bVar, i iVar, in.swiggy.android.commons.utils.contextservice.c cVar2, k kVar, String str, in.swiggy.android.analytics.interfaces.a aVar) {
        cVar2.getClass();
        kVar.getClass();
        str.getClass();
        aVar.getClass();
        this.f68563a = cVar;
        this.b = bVar;
        this.f68564c = iVar;
        this.f68565d = cVar2;
        this.f68566e = kVar;
        this.f68567f = aVar;
        this.f68568g = new ObservableArrayList();
        this.f68569h = LazyKt.lazy(new a0(11));
        this.f68570i = new in.swiggy.android.commonsui.view.decorations.a(this, 3);
        this.f68571j = new m(this, 4);
    }

    public final LinkedHashMap a(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str2 != null) {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                linkedHashMap.put("conversation_id", str2);
            }
        }
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str != null) {
                linkedHashMap.put("media_source", str);
            }
        }
        HashMap mapD0 = ((in.swiggy.android.web.k) this.b.f68557c).d0();
        Object obj = mapD0 != null ? mapD0.get("available_sources") : null;
        String str3 = obj instanceof String ? (String) obj : null;
        if (str3 != null) {
            String str4 = StringsKt.T(str3) ? null : str3;
            if (str4 != null) {
                linkedHashMap.put("available_sources", str4);
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String str;
        in.swiggy.android.web.utility.c cVar = this.f68563a;
        ObservableArrayList observableArrayList = this.f68568g;
        in.swiggy.android.web.utility.c.e(cVar, null, observableArrayList, 1);
        boolean zIsEmpty = observableArrayList.isEmpty();
        b bVar = this.b;
        if (zIsEmpty) {
            this.f68564c.a(2, -1, null);
            ((CustomIntentChooserBottomSheetFragmentV2) bVar.b).dismiss();
            return;
        }
        HashMap mapD0 = ((in.swiggy.android.web.k) bVar.f68557c).d0();
        Object obj = mapD0 != null ? mapD0.get("conversation_id") : null;
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 == null) {
            str = "select_source";
        } else {
            str = !StringsKt.T(str2) ? str2 : null;
            if (str == null) {
                str = "select_source";
            }
        }
        this.f68567f.a(this.f68567f.v(0, "Chat-Screen", "source-media-select-overall-impression", str, a(null, str2)));
        int i2 = g.dimen_18dp;
        k kVar = this.f68566e;
        int iN = kVar.n(i2) * 2;
        int size = observableArrayList.size();
        int iN2 = (size - 1) * kVar.n(g.dimen_12dp);
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) this.f68565d;
        int iQ = ((DisplayMetrics) bVar2.u().f12685c).widthPixels;
        Context context = ((CustomIntentChooserBottomSheetFragmentV2) bVar.b).getF30397e();
        if (context == null || !com.facebook.appevents.c.E(context)) {
            int iMin = (int) (Math.min(iQ, ((DisplayMetrics) bVar2.u().f12685c).heightPixels) / bVar2.t());
            Context applicationContext = context != null ? context.getApplicationContext() : null;
            if ((applicationContext instanceof l ? (l) applicationContext : null) != null && in.swiggy.android.discovery.viewmodels.l.z(iMin)) {
                iQ = com.google.android.play.core.appupdate.b.Q(640.0f, bVar2.f31949a);
            }
        } else {
            Integer numV = b0.V(context.getResources().getDisplayMetrics().widthPixels);
            if (numV != null) {
                iQ = numV.intValue();
            }
        }
        int i3 = ((iQ - iN) - iN2) / size;
        Iterator<T> it = observableArrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            if (aVar instanceof e) {
                ((e) aVar).f68574d.f(i3);
            }
        }
    }
}
