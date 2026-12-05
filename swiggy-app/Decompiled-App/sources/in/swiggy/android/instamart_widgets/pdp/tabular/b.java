package in.swiggy.android.instamart_widgets.pdp.tabular;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.im.pdp.data.TabularCardEntity;
import in.swiggy.android.tejas.im.pdp.data.e;
import in.swiggy.android.tejas.im.pdp.data.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.instamart_widgets_kit.pdp.b, in.swiggy.android.imCart.listeners.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f54845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f54846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.b f54847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f54848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f54849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e f54850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f54851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f54852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableArrayList f54853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f54854m;
    public final ObservableBoolean n;
    public final HashMap o;
    public final ObservableInt p;
    public final ObservableInt q;

    public b(TabularCardEntity tabularCardEntity, BusinessLine businessLine, String str, Function0 function0, HashMap map) {
        Set setKeySet;
        tabularCardEntity.getClass();
        businessLine.getClass();
        str.getClass();
        this.f54845d = function0;
        this.f54846e = map;
        this.f54849h = LazyKt.lazy(new d(this, 2));
        e data = tabularCardEntity.getData();
        this.f54850i = data;
        String title = data.getTitle();
        this.f54851j = new ObservableField(title == null ? "" : title);
        Map content = data.getContent();
        f fVar = null;
        str = null;
        String str2 = null;
        if (content != null) {
            Map content2 = data.getContent();
            if (content2 != null && (setKeySet = content2.keySet()) != null) {
                str2 = (String) CollectionsKt.T(setKeySet);
            }
            fVar = (f) content.get(str2);
        }
        this.f54852k = fVar;
        this.f54853l = new ObservableArrayList();
        boolean z = true;
        this.f54854m = new ObservableBoolean(!R3());
        Boolean expand = data.getExpand();
        if (!(expand != null ? expand.booleanValue() : false) && !R3()) {
            z = false;
        }
        this.n = new ObservableBoolean(z);
        this.o = p0.e(new Pair(a.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, in.swiggy.android.instamart_widgets.f.table_row_item)));
        this.p = new ObservableInt(0);
        this.q = new ObservableInt(0);
    }

    @Override // in.swiggy.android.instamart_widgets_kit.pdp.b
    public final boolean D0() {
        Boolean expand = this.f54850i.getExpand();
        if (expand != null) {
            return expand.booleanValue();
        }
        return false;
    }

    @Override // in.swiggy.android.instamart_widgets_kit.pdp.b
    public final void M0() {
        this.n.f(true);
    }

    public final boolean R3() {
        return ((Boolean) this.f54849h.getF87262a()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    public final void S3(f fVar) {
        Object obj;
        a aVar;
        ObservableBoolean observableBoolean;
        in.swiggy.android.mvvm.base.a aVar2;
        if (fVar == null) {
            return;
        }
        ObservableArrayList observableArrayList = this.f54853l;
        observableArrayList.clear();
        List lineItems = fVar.getLineItems();
        if (lineItems != null) {
            List<in.swiggy.android.tejas.im.pdp.data.d> list = lineItems;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            for (in.swiggy.android.tejas.im.pdp.data.d dVar : list) {
                String title = dVar.getTitle();
                if (title == null) {
                    title = "";
                }
                String description = dVar.getDescription();
                a aVar3 = new a(new in.swiggy.android.instamart_widgets_kit.pdp.tabular.a(title, description != null ? description : ""), R3());
                dagger.b bVar = this.f54847f;
                if (bVar == null) {
                    Intrinsics.l("tableRowItemVmMembersInjector");
                    throw null;
                }
                bVar.injectMembers(aVar3);
                String str = aVar3.f54837d.b;
                ObservableArrayList observableArrayList2 = aVar3.f54843j;
                observableArrayList2.clear();
                Set set = aVar3.f54839f;
                if (set == null) {
                    Intrinsics.l("descriptionTextViewModelFactories");
                    throw null;
                }
                in.swiggy.android.instamart_widgets.pdp.content.d dVar2 = (in.swiggy.android.instamart_widgets.pdp.content.d) CollectionsKt.V(set);
                if (dVar2 != null) {
                    Set set2 = aVar3.f54840g;
                    if (set2 == null) {
                        Intrinsics.l("descriptionImageViewModelFactories");
                        throw null;
                    }
                    in.swiggy.android.instamart_widgets.pdp.content.b bVar2 = (in.swiggy.android.instamart_widgets.pdp.content.b) CollectionsKt.V(set2);
                    if (bVar2 != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList<in.swiggy.android.instamart_widgets_kit.pdp.content.d> arrayList3 = new ArrayList();
                        kotlin.sequences.k kVar = new kotlin.sequences.k(Regex.c(new Regex("<a[^>]*>([^<]*\\.(?:png|jpg|jpeg|gif|webp))</a>|<img[^>]*src=\"([^\"]*)\"[^>]*>"), str));
                        int i2 = 0;
                        while (kVar.hasNext()) {
                            MatchResult matchResult = (MatchResult) kVar.next();
                            String strSubstring = str.substring(i2, matchResult.b().f87487a);
                            if (strSubstring.length() > 0) {
                                arrayList3.add(a.R3(strSubstring));
                            }
                            Object obj2 = matchResult.a().get(1);
                            if (((String) obj2).length() <= 0) {
                                obj2 = null;
                            }
                            String str2 = (String) obj2;
                            if (str2 == null) {
                                str2 = (String) matchResult.a().get(2);
                            }
                            arrayList3.add(new in.swiggy.android.instamart_widgets_kit.pdp.content.a(str2));
                            i2 = matchResult.b().b + 1;
                        }
                        String strSubstring2 = str.substring(i2);
                        if (strSubstring2.length() > 0) {
                            arrayList3.add(a.R3(strSubstring2));
                        }
                        for (in.swiggy.android.instamart_widgets_kit.pdp.content.d dVar3 : arrayList3) {
                            if (dVar3 instanceof in.swiggy.android.instamart_widgets_kit.pdp.content.c) {
                                aVar2 = in.swiggy.android.instamart_widgets.pdp.content.d.a(dVar2, (in.swiggy.android.instamart_widgets_kit.pdp.content.c) dVar3, null, true, null, aVar3.f54838e, null, 42);
                                arrayList2 = arrayList2;
                            } else {
                                aVar2 = dVar3 instanceof in.swiggy.android.instamart_widgets_kit.pdp.content.a ? new in.swiggy.android.instamart_widgets.pdp.content.a((in.swiggy.android.instamart_widgets_kit.pdp.content.a) dVar3, bVar2.f54757a, bVar2.b) : null;
                            }
                            if (aVar2 != null) {
                                arrayList2.add(aVar2);
                            }
                        }
                        observableArrayList2.addAll(arrayList2);
                    }
                }
                arrayList.add(aVar3);
            }
            obj = arrayList;
        } else {
            obj = null;
        }
        if (obj == null) {
            obj = EmptyList.f87280a;
        }
        observableArrayList.addAll((Collection) obj);
        if (!R3() || (aVar = (a) CollectionsKt.d0(observableArrayList)) == null || (observableBoolean = aVar.f54841h) == null) {
            return;
        }
        observableBoolean.f(false);
    }

    public final void T3(String str) {
        if (str != null) {
            Map content = this.f54850i.getContent();
            f fVar = content != null ? (f) content.get(str) : null;
            this.f54852k = fVar;
            S3(fVar);
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(i iVar) {
        Map content;
        iVar.getClass();
        if ((iVar instanceof in.swiggy.android.imCart.operations.f) && (content = this.f54850i.getContent()) != null && content.containsKey(((in.swiggy.android.imCart.operations.f) iVar).b.f52274c.getItemId())) {
            T3(((in.swiggy.android.imCart.operations.f) iVar).b.f52274c.getItemId());
        }
    }

    @Override // in.swiggy.android.instamart_widgets_kit.pdp.b
    public final void u(boolean z) {
        this.f54854m.f(false);
    }
}
