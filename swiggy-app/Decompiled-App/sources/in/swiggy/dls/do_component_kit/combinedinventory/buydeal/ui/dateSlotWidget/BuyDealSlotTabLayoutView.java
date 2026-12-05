package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.recyclerview.widget.v0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.d;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.r;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e;
import in.swiggy.dls.do_component_kit.databinding.g;
import in.swiggy.dls.do_component_kit.offerwidget.model.i;
import in.swiggy.dls.do_component_kit.offerwidget.model.k;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferTabLayoutV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u00020\u0005B\u0019\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0010J\u0019\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u0010R4\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0010¨\u0006\u001e"}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/BuyDealSlotTabLayoutView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/b;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/manager/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/g;", "styling", "", "setOfferTabStyling", "(Ljava/util/List;)V", "getDataModel", "()Ljava/util/List;", "model", "setDataModel", "slotGroup", "setupSingleSlotLabel", "(Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/dateSlots/b;)V", "slotGroups", "setupMealTimeTabs", "value", "a", "Ljava/util/List;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BuyDealSlotTabLayoutView extends ConstraintLayout implements e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f82609g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public List model;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f82611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f82612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f82613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f82614f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyDealSlotTabLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f82611c = new LinkedHashMap();
        this.f82612d = new LinkedHashMap();
        this.f82613e = EmptyList.f87280a;
        this.f82614f = (g) h.d(LayoutInflater.from(context), in.swiggy.dls.do_component_kit.g.dls_ck_buy_deal_slot_tab_layout_view, this, true, null);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82594k.add(this);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    private final void setModel(List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b> list) {
        int i2;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar;
        Object next;
        boolean z;
        this.model = list;
        if (list == null) {
            return;
        }
        g gVar = this.f82614f;
        gVar.C.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, new d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_24dp), in.swiggy.android.dls.cardcontainer.h.f44054a, CardThemeColor.COLOR_BACKGROUND_PRIMARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
        if (list.isEmpty()) {
            in.swiggy.android.nux.fragments.b.P(this, false);
            return;
        }
        in.swiggy.android.nux.fragments.b.n0(this, false);
        Iterator<T> it = list.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                if (list.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b> it2 = list.iterator();
                    i2 = 0;
                    loop3: while (true) {
                        if (!it2.hasNext()) {
                            i2 = -1;
                            break;
                        }
                        ArrayList<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c> arrayList = it2.next().f82529h;
                        if (!arrayList.isEmpty()) {
                            for (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar : arrayList) {
                                if (cVar.f82542m && cVar.f82534e > 0 && !cVar.n) {
                                    break loop3;
                                }
                            }
                        }
                        i2++;
                    }
                    if (i2 == -1) {
                        Iterator<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b> it3 = list.iterator();
                        i2 = 0;
                        loop5: while (true) {
                            if (!it3.hasNext()) {
                                i2 = -1;
                                break;
                            }
                            ArrayList<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c> arrayList2 = it3.next().f82529h;
                            if (!arrayList2.isEmpty()) {
                                for (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar2 : arrayList2) {
                                    if (cVar2.f82534e > 0 && !cVar2.n) {
                                        break loop5;
                                    }
                                }
                            }
                            i2++;
                        }
                        if (i2 == -1) {
                            i2 = 0;
                        }
                    }
                }
                this.b = i2;
                int size = list.size();
                OfferTabLayoutV2 offerTabLayoutV2 = gVar.z;
                if (size > 1) {
                    offerTabLayoutV2.getClass();
                    in.swiggy.android.nux.fragments.b.n0(offerTabLayoutV2, false);
                    DlsTextView dlsTextView = gVar.A;
                    dlsTextView.getClass();
                    in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
                    View view = gVar.B;
                    view.getClass();
                    in.swiggy.android.nux.fragments.b.P(view, false);
                    setupMealTimeTabs(list);
                } else {
                    offerTabLayoutV2.getClass();
                    in.swiggy.android.nux.fragments.b.P(offerTabLayoutV2, false);
                    this.b = 0;
                    setupSingleSlotLabel((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b) CollectionsKt.firstOrNull(list));
                }
                o(this.b);
                int i4 = this.b;
                List list2 = this.model;
                if (list2 == null || (bVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b) CollectionsKt.W(i4, list2)) == null) {
                    return;
                }
                Iterator it4 = bVar.f82529h.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar3 = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c) next;
                    if (cVar3.f82542m && cVar3.f82534e > 0 && !cVar3.n) {
                        break;
                    }
                }
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar4 = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c) next;
                if (cVar4 != null) {
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.k(cVar4, null);
                    List list3 = this.model;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar2 = list3 != null ? (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b) CollectionsKt.W(i4, list3) : null;
                    if (bVar2 != null) {
                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.l(bVar2, true);
                        return;
                    }
                    return;
                }
                return;
            }
            Object next2 = it.next();
            int i5 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar3 = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b) next2;
            Integer numValueOf = Integer.valueOf(i3);
            LinkedHashMap linkedHashMap = this.f82611c;
            if (!linkedHashMap.containsKey(numValueOf)) {
                linkedHashMap.put(Integer.valueOf(i3), Boolean.valueOf(bVar3.f82525d));
            }
            ArrayList arrayList3 = bVar3.f82529h;
            if (arrayList3.isEmpty()) {
                z = false;
                break;
            }
            Iterator it5 = arrayList3.iterator();
            while (true) {
                if (it5.hasNext()) {
                    if (((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c) it5.next()).f82534e > 0) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                    break;
                }
            }
            this.f82612d.put(Integer.valueOf(i3), Boolean.valueOf(!z));
            i3 = i5;
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.b] */
    private final void setupMealTimeTabs(List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b> slotGroups) {
        in.swiggy.android.dls.imageloading.e eVar;
        k kVar;
        Float fValueOf = Float.valueOf(30.0f);
        List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b> list = slotGroups;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        int i2 = 0;
        for (Iterator it = list.iterator(); it.hasNext(); it = it) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b) next;
            boolean zE = Intrinsics.e(this.f82612d.get(Integer.valueOf(i2)), Boolean.TRUE);
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.g gVarL = l(bVar.f82523a);
            if (gVarL != null) {
                k kVar2 = gVarL.b;
                eVar = null;
                kVar = new k(kVar2.f83020a, kVar2.b, kVar2.f83021c, kVar2.f83022d, kVar2.f83023e, kVar2.f83024f, kVar2.f83025g, kVar2.f83026h, null, null, null, kVar2.f83030l, kVar2.f83031m, 3840);
            } else {
                eVar = null;
                kVar = null;
            }
            arrayList.add(new in.swiggy.dls.do_component_kit.offerwidget.model.h(String.valueOf(i2), bVar.f82523a, kVar, gVarL != null ? gVarL.b.f83028j : eVar, gVarL != null ? gVarL.b.f83029k : eVar, gVarL != null ? gVarL.b.f83027i : eVar, zE));
            i2 = i3;
        }
        CornerRadius cornerRadius = new CornerRadius(fValueOf, fValueOf, fValueOf, fValueOf);
        TextColor textColor = TextColor.COLOR_BACKGROUND_TERTIARY;
        q0 q0Var = new q0(11, arrayList, this);
        final int i4 = 0;
        Function1 function1 = new Function1(this) { // from class: in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.b
            public final /* synthetic */ BuyDealSlotTabLayoutView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context;
                int i5 = i4;
                BuyDealSlotTabLayoutView buyDealSlotTabLayoutView = this.b;
                switch (i5) {
                    case 0:
                        return Boolean.valueOf(Intrinsics.e((String) obj, String.valueOf(buyDealSlotTabLayoutView.b)));
                    default:
                        ((Integer) obj).getClass();
                        OfferTabLayoutV2 offerTabLayoutV2 = buyDealSlotTabLayoutView.f82614f.z;
                        new j(offerTabLayoutV2, new in.swiggy.dls.common_component_kit.model.l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P((offerTabLayoutV2 == null || (context = offerTabLayoutV2.getContext()) == null) ? null : context.getString(in.swiggy.dls.do_component_kit.j.dls_ck_buy_deal_slot_full_msg));
                        return Unit.f87273a;
                }
            }
        };
        final int i5 = 1;
        this.f82614f.z.setDataModel(new i(arrayList, null, cornerRadius, textColor, q0Var, function1, false, new Function1(this) { // from class: in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.b
            public final /* synthetic */ BuyDealSlotTabLayoutView b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Context context;
                int i6 = i5;
                BuyDealSlotTabLayoutView buyDealSlotTabLayoutView = this.b;
                switch (i6) {
                    case 0:
                        return Boolean.valueOf(Intrinsics.e((String) obj, String.valueOf(buyDealSlotTabLayoutView.b)));
                    default:
                        ((Integer) obj).getClass();
                        OfferTabLayoutV2 offerTabLayoutV2 = buyDealSlotTabLayoutView.f82614f.z;
                        new j(offerTabLayoutV2, new in.swiggy.dls.common_component_kit.model.l(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 200.0f), -1).P((offerTabLayoutV2 == null || (context = offerTabLayoutV2.getContext()) == null) ? null : context.getString(in.swiggy.dls.do_component_kit.j.dls_ck_buy_deal_slot_full_msg));
                        return Unit.f87273a;
                }
            }
        }, 64));
    }

    private final void setupSingleSlotLabel(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b slotGroup) {
        in.swiggy.android.dls.imageloading.h hVar;
        g gVar = this.f82614f;
        if (slotGroup == null) {
            DlsTextView dlsTextView = gVar.A;
            dlsTextView.getClass();
            in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
            View view = gVar.B;
            view.getClass();
            in.swiggy.android.nux.fragments.b.P(view, false);
            return;
        }
        String str = slotGroup.f82523a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.g gVarL = l(str);
        String strB = null;
        in.swiggy.android.dls.imageloading.e eVar = gVarL != null ? gVarL.b.f83029k : null;
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp);
        if (eVar != null && (hVar = eVar.b) != null) {
            strB = hVar.b(dimensionPixelSize, dimensionPixelSize, eVar.f45173a);
        }
        DlsTextView dlsTextView2 = gVar.A;
        dlsTextView2.getClass();
        androidx.compose.ui.contentcapture.b.k(dlsTextView2, strB, str);
        DlsTextView dlsTextView3 = gVar.A;
        dlsTextView3.getClass();
        in.swiggy.android.nux.fragments.b.n0(dlsTextView3, false);
        View view2 = gVar.B;
        view2.getClass();
        in.swiggy.android.nux.fragments.b.n0(view2, false);
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e
    public final void g(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar, Integer num) {
        v0 adapter = this.f82614f.D.getAdapter();
        if (adapter != null) {
            adapter.h();
        }
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.e
    public final void i() {
        this.f82614f.D.i();
    }

    public final in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.g l(String str) {
        Object next;
        Iterator it = this.f82613e.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!x.q(((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.g) next).f82558a, str, true));
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.g gVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.g) next;
        return gVar == null ? (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.g) CollectionsKt.firstOrNull(this.f82613e) : gVar;
    }

    public final void m(int i2) {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar;
        g gVar = this.f82614f;
        gVar.y.setOnClickListener(null);
        DlsTextView dlsTextView = gVar.w;
        dlsTextView.setOnClickListener(null);
        AppCompatImageView appCompatImageView = gVar.x;
        appCompatImageView.setOnClickListener(null);
        List list = this.model;
        if (list == null || (bVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b) CollectionsKt.W(i2, list)) == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(i2);
        LinkedHashMap linkedHashMap = this.f82611c;
        Boolean bool = (Boolean) linkedHashMap.get(numValueOf);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : bVar.f82525d;
        linkedHashMap.put(Integer.valueOf(i2), Boolean.valueOf(!zBooleanValue));
        f fVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.o;
        if (fVar != null) {
            in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.a.K0(fVar, "", 0, "view-all-slot", "slot-selection", 2);
        }
        BuyDealSlotsWidget buyDealSlotsWidget = gVar.D;
        buyDealSlotsWidget.getClass();
        r rVar = bVar.f82530i;
        int i3 = rVar.b;
        ArrayList arrayList = bVar.f82529h;
        List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c> listW0 = CollectionsKt.w0(arrayList, i3);
        if (zBooleanValue) {
            v0 adapter = buyDealSlotsWidget.getAdapter();
            if ((adapter instanceof in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.c ? (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.c) adapter : null) == null) {
                buyDealSlotsWidget.setDataModel(listW0);
            } else {
                buyDealSlotsWidget.setDataModel(listW0);
            }
        } else {
            v0 adapter2 = buyDealSlotsWidget.getAdapter();
            if ((adapter2 instanceof in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.c ? (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.c) adapter2 : null) == null) {
                buyDealSlotsWidget.setDataModel((List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c>) arrayList);
            } else {
                buyDealSlotsWidget.setDataModel((List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c>) arrayList);
            }
        }
        dlsTextView.setText(!zBooleanValue ? rVar.f79682d.f79601a : rVar.f79681c.f79601a);
        int iN = n(listW0);
        int iN2 = n(arrayList);
        int i4 = !zBooleanValue ? iN : iN2;
        if (!zBooleanValue) {
            iN = iN2;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i4, iN);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(buyDealSlotsWidget, 11));
        valueAnimatorOfInt.addListener(new c(buyDealSlotsWidget, this, i2));
        appCompatImageView.animate().rotation(!zBooleanValue ? 180.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
        valueAnimatorOfInt.start();
    }

    public final int n(List list) {
        BuyDealSlotsWidget buyDealSlotsWidget = this.f82614f.D;
        buyDealSlotsWidget.getClass();
        List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c> dataModel = buyDealSlotsWidget.getDataModel();
        buyDealSlotsWidget.setDataModel((List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c>) list);
        buyDealSlotsWidget.measure(View.MeasureSpec.makeMeasureSpec(buyDealSlotsWidget.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = buyDealSlotsWidget.getMeasuredHeight();
        if (dataModel != null) {
            buyDealSlotsWidget.setDataModel(dataModel);
        }
        return measuredHeight;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void o(int i2) {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar;
        String str;
        boolean z;
        List list = this.model;
        if (list == null || (bVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b) CollectionsKt.W(i2, list)) == null) {
            return;
        }
        ArrayList arrayList = bVar.f82529h;
        r rVar = bVar.f82530i;
        DoTextInfoV2 doTextInfoV2 = rVar.f79682d;
        DoTextInfoV2 doTextInfoV3 = rVar.f79681c;
        String str2 = doTextInfoV3.f79601a;
        g gVar = this.f82614f;
        if (str2 == null || str2.length() == 0 || (str = doTextInfoV2.f79601a) == null || str.length() == 0) {
            ConstraintLayout constraintLayout = gVar.y;
            constraintLayout.getClass();
            in.swiggy.android.nux.fragments.b.P(constraintLayout, false);
            DlsTextView dlsTextView = gVar.w;
            dlsTextView.getClass();
            in.swiggy.android.nux.fragments.b.P(dlsTextView, false);
            AppCompatImageView appCompatImageView = gVar.x;
            appCompatImageView.getClass();
            in.swiggy.android.nux.fragments.b.P(appCompatImageView, false);
            gVar.D.setDataModel((List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c>) arrayList);
        } else {
            int i3 = rVar.b;
            Integer numValueOf = Integer.valueOf(i2);
            LinkedHashMap linkedHashMap = this.f82611c;
            Iterator it = arrayList.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                }
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c) it.next();
                if (cVar.f82542m && cVar.f82534e > 0 && !cVar.n) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 >= i3) {
                linkedHashMap.put(Integer.valueOf(i2), Boolean.TRUE);
                z = true;
            } else {
                linkedHashMap.put(Integer.valueOf(i2), Boolean.FALSE);
                z = false;
            }
            bVar.f82525d = z;
            List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c> listW0 = arrayList;
            if (!z) {
                listW0 = CollectionsKt.w0(arrayList, i3);
            }
            BuyDealSlotsWidget buyDealSlotsWidget = gVar.D;
            ConstraintLayout constraintLayout2 = gVar.y;
            buyDealSlotsWidget.setDataModel(listW0);
            AppCompatImageView appCompatImageView2 = gVar.x;
            DlsTextView dlsTextView2 = gVar.w;
            constraintLayout2.getClass();
            in.swiggy.android.nux.fragments.b.n0(constraintLayout2, false);
            dlsTextView2.getClass();
            in.swiggy.android.nux.fragments.b.n0(dlsTextView2, false);
            appCompatImageView2.getClass();
            in.swiggy.android.nux.fragments.b.n0(appCompatImageView2, false);
            dlsTextView2.setText(z ? doTextInfoV2.f79601a : doTextInfoV3.f79601a);
            appCompatImageView2.setRotation(z ? 180.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            a aVar = new a(this, i2, 0);
            constraintLayout2.setOnClickListener(aVar);
            dlsTextView2.setOnClickListener(aVar);
            appCompatImageView2.setOnClickListener(aVar);
        }
        BuyDealSlotsWidget buyDealSlotsWidget2 = gVar.D;
        buyDealSlotsWidget2.getClass();
        in.swiggy.android.nux.fragments.b.n0(buyDealSlotsWidget2, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82594k.remove(this);
    }

    public void setDataModel(@NotNull List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b> model) {
        model.getClass();
        setModel(model);
    }

    public final void setOfferTabStyling(@NotNull List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.g> styling) {
        styling.getClass();
        this.f82613e = styling;
    }

    public List<in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b> getDataModel() {
        return this.model;
    }
}
