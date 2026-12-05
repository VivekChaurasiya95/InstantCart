package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.offer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.w;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.componentkit.basecrouton.ui.o;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.adapter.f;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.c;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.e;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d;
import in.swiggy.dls.do_component_kit.databinding.n;
import in.swiggy.dls.do_component_kit.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u000f¨\u0006\u001b"}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/offer/BuyDealOfferWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/e;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/manager/d;", "", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/c;", "dealOfferList", "", "setDealOffersItemRecycler", "(Ljava/util/List;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/e;", "model", "setDataModel", "(Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/e;)V", "", "visibility", "setVisibility", "(I)V", "Lin/swiggy/android/dls/cardcontainer/a;", "getCardContainerDataModel", "()Lin/swiggy/android/dls/cardcontainer/a;", "value", "b", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/datamodels/offer/e;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BuyDealOfferWidget extends ConstraintLayout implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f82638a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public e model;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f82639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o f82640d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyDealOfferWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82595l.add(this);
        this.f82639c = (n) h.d(LayoutInflater.from(context), g.dls_ck_deal_offer_widget, this, true, null);
    }

    private final void setDealOffersItemRecycler(List<c> dealOfferList) {
        if (this.f82640d == null) {
            this.f82640d = new o(f.f82494c, 1);
            RecyclerView recyclerView = this.f82639c.x;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            if (recyclerView.getItemDecorationCount() == 0) {
                recyclerView.h(new in.swiggy.dls.common_component_kit.util.a(((BuyDealOfferWidgetV2) this).getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_8dp), 14));
            }
            recyclerView.setAdapter(this.f82640d);
        }
        o oVar = this.f82640d;
        if (oVar != null) {
            dealOfferList.getClass();
            oVar.f11495d.b(dealOfferList, null);
        }
    }

    private final void setModel(e eVar) {
        this.model = eVar;
        if (eVar != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                setLayoutParams(marginLayoutParams);
            }
            n nVar = this.f82639c;
            CardContainer cardContainer = nVar.w;
            DlsTextView dlsTextView = nVar.y;
            cardContainer.setDataModel(getCardContainerDataModel());
            this.f82638a = eVar.f82581a;
            nVar.z.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
            dlsTextView.setText(eVar.b);
            dlsTextView.setTextColor(eVar.f82582c);
            setDealOffersItemRecycler(eVar.f82583d);
        }
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d
    public final void J() {
        o oVar = this.f82640d;
        if (oVar != null) {
            oVar.h();
        }
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d
    public final void P(in.swiggy.dls.common_component_kit.model.e eVar, Integer num) {
        eVar.getClass();
        this.f82639c.x.post(new in.swiggy.android.widget.multisizemxn.item.e(this, 19));
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.d
    public final void e0(List list) {
    }

    @NotNull
    public in.swiggy.android.dls.cardcontainer.a getCardContainerDataModel() {
        return new in.swiggy.android.dls.cardcontainer.a(new k(CardThemeColor.COLOR_BACKGROUND_BUTTON_TERTIARY_LOW), new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp), new in.swiggy.android.dls.cardcontainer.g(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_0dp), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
    }

    public final void l(boolean z) {
        List listE0;
        List<c> listE1;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h hVar;
        e eVar;
        List list;
        if (z) {
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
            String str = cVar != null ? cVar.b : null;
            n nVar = this.f82639c;
            if (str != null) {
                Map mapQ = androidx.compose.ui.unit.a.q("slotTime", str);
                String strT = this.f82638a;
                if (strT != null) {
                    mapQ.getClass();
                    for (Map.Entry entry : mapQ.entrySet()) {
                        strT = x.t(strT, w.D("{", (String) entry.getKey(), "}"), (String) entry.getValue(), false);
                    }
                    nVar.z.setText(strT);
                }
            }
            ViewGroup.LayoutParams layoutParams = nVar.z.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = ((BuyDealOfferWidgetV2) this).getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp);
                nVar.z.setLayoutParams(marginLayoutParams);
            }
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
            Set setKeySet = cVar2 != null ? cVar2.f82536g.keySet() : null;
            e eVar2 = this.model;
            if (eVar2 == null || (list = eVar2.f82583d) == null) {
                listE0 = null;
            } else {
                List<c> list2 = list;
                ArrayList arrayList = new ArrayList(b0.q(list2, 10));
                for (c cVar3 : list2) {
                    List list3 = cVar3.f82576c;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list3) {
                        in.swiggy.dls.common_component_kit.model.e eVar3 = (in.swiggy.dls.common_component_kit.model.e) obj;
                        if (setKeySet != null && setKeySet.contains(eVar3.f79623a)) {
                            arrayList2.add(obj);
                        }
                    }
                    List listE2 = CollectionsKt.E0(arrayList2);
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.d dVar = cVar3.f82575a;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.d dVar2 = cVar3.b;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.offer.b bVar = cVar3.f82577d;
                    in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.f fVar = cVar3.f82578e;
                    listE2.getClass();
                    arrayList.add(new c(dVar, dVar2, listE2, bVar, fVar));
                }
                listE0 = CollectionsKt.E0(arrayList);
            }
            if (listE0 != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : listE0) {
                    if (!((c) obj2).f82576c.isEmpty()) {
                        arrayList3.add(obj2);
                    }
                }
                listE1 = CollectionsKt.E0(arrayList3);
            } else {
                listE1 = null;
            }
            if (listE1 != null && listE1.isEmpty() && in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c != null && (eVar = this.model) != null) {
                eVar.f82584e.invoke();
            }
            if (listE1 != null) {
                Iterator<T> it = listE1.iterator();
                while (it.hasNext()) {
                    for (in.swiggy.dls.common_component_kit.model.e eVar4 : ((c) it.next()).f82576c) {
                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                        int iF = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar4 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82586c;
                        Boolean boolValueOf = (cVar4 == null || (hVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h) cVar4.f82536g.get(eVar4.f79623a)) == null) ? null : Boolean.valueOf(hVar.f82567j);
                        eVar4.p = boolValueOf != null ? boolValueOf.booleanValue() : false;
                        eVar4.o = iF <= in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.d(eVar4.f79623a) && iF >= eVar4.f79634m && iF <= eVar4.n;
                    }
                }
            }
            Iterator<c> it2 = (listE1 == null ? EmptyList.f87280a : listE1).iterator();
            loop6: while (it2.hasNext()) {
                int i2 = 0;
                for (in.swiggy.dls.common_component_kit.model.e eVar5 : it2.next().f82576c) {
                    int i3 = i2 + 1;
                    if (eVar5.o) {
                        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
                        if (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.r) {
                            int iF2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
                            int i4 = eVar5.f79634m;
                            if (iF2 <= eVar5.n && i4 <= iF2) {
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.j(eVar5, Integer.valueOf(i2));
                                break loop6;
                            }
                        } else {
                            continue;
                        }
                    }
                    i2 = i3;
                }
            }
            if (listE1 != null) {
                setDealOffersItemRecycler(listE1);
                Iterator it3 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82595l.iterator();
                while (it3.hasNext()) {
                    ((d) it3.next()).e0(listE1);
                }
            }
        }
    }

    public final void m(e eVar) {
        if (eVar != null) {
            setModel(eVar);
            l(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82595l.remove(this);
    }

    public void setDataModel(@NotNull e model) {
        model.getClass();
        setModel(model);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility == 8) {
            getLayoutParams().height = 0;
        } else {
            getLayoutParams().height = -2;
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public e m431getDataModel() {
        return this.model;
    }
}
