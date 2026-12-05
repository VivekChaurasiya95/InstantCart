package in.swiggy.dls.do_component_kit.guestanddatedropdown.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.h;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ui.g0;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mndutils.n;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.adapter.e;
import in.swiggy.dls.do_component_kit.databinding.b0;
import in.swiggy.dls.do_component_kit.databinding.f1;
import in.swiggy.dls.do_component_kit.g;
import in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.DropdownType;
import in.swiggy.dls.do_component_kit.j;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u0005B\u001b\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/dls/do_component_kit/guestanddatedropdown/ui/GuestAndDateDropDownWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/do_component_kit/guestanddatedropdown/datamodel/a;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/manager/c;", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/manager/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/date/adapter/e;", "analyticsDelegate", "", "setAnalyticsImpressionDelegate", "(Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/dateSlotWidget/date/adapter/e;)V", "model", "setDataModel", "(Lin/swiggy/dls/do_component_kit/guestanddatedropdown/datamodel/a;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/guestanddatedropdown/datamodel/a;", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GuestAndDateDropDownWidget extends ConstraintLayout implements in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c, in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a f82944a;
    public n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f82945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f82946d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuestAndDateDropDownWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        final int i2 = 1;
        b0 b0Var = (b0) h.d(LayoutInflater.from(context), g.dls_ck_guest_and_date_drop_down_header, this, true, null);
        this.f82945c = b0Var;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82592i.add(this);
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.a(this);
        final int i3 = 0;
        ((ConstraintLayout) b0Var.x.f44984c).setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.a
            public final /* synthetic */ GuestAndDateDropDownWidget b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e eVar;
                int i4 = i3;
                GuestAndDateDropDownWidget guestAndDateDropDownWidget = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar3 = guestAndDateDropDownWidget.f82944a;
                        if ((aVar3 != null ? aVar3.f82942a : null) != null) {
                            e eVar2 = guestAndDateDropDownWidget.f82946d;
                            if (eVar2 != null) {
                                eVar2.a(true);
                            }
                            ConstraintLayout constraintLayout = (ConstraintLayout) guestAndDateDropDownWidget.f82945c.x.f44984c;
                            in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar4 = guestAndDateDropDownWidget.f82944a;
                            if (aVar4 != null && (aVar2 = aVar4.f82942a) != null) {
                                n nVar = guestAndDateDropDownWidget.b;
                                if (nVar != null) {
                                    PopupWindow popupWindow = (PopupWindow) nVar.b;
                                    if (popupWindow != null) {
                                        popupWindow.dismiss();
                                    }
                                    nVar.b = null;
                                }
                                guestAndDateDropDownWidget.b = null;
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a = aVar2;
                                guestAndDateDropDownWidget.l(constraintLayout, new in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a(aVar2, null, DropdownType.GUEST, 2));
                                break;
                            }
                        }
                        break;
                    default:
                        in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar5 = guestAndDateDropDownWidget.f82944a;
                        if ((aVar5 != null ? aVar5.b : null) != null) {
                            e eVar3 = guestAndDateDropDownWidget.f82946d;
                            if (eVar3 != null) {
                                eVar3.a(false);
                            }
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) guestAndDateDropDownWidget.f82945c.w.f44984c;
                            in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar6 = guestAndDateDropDownWidget.f82944a;
                            if (aVar6 != null && (eVar = aVar6.b) != null) {
                                n nVar2 = guestAndDateDropDownWidget.b;
                                if (nVar2 != null) {
                                    PopupWindow popupWindow2 = (PopupWindow) nVar2.b;
                                    if (popupWindow2 != null) {
                                        popupWindow2.dismiss();
                                    }
                                    nVar2.b = null;
                                }
                                guestAndDateDropDownWidget.b = null;
                                guestAndDateDropDownWidget.l(constraintLayout2, new in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a(null, eVar, DropdownType.DATE, 1));
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ((ConstraintLayout) b0Var.w.f44984c).setOnClickListener(new View.OnClickListener(this) { // from class: in.swiggy.dls.do_component_kit.guestanddatedropdown.ui.a
            public final /* synthetic */ GuestAndDateDropDownWidget b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2;
                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e eVar;
                int i4 = i2;
                GuestAndDateDropDownWidget guestAndDateDropDownWidget = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar3 = guestAndDateDropDownWidget.f82944a;
                        if ((aVar3 != null ? aVar3.f82942a : null) != null) {
                            e eVar2 = guestAndDateDropDownWidget.f82946d;
                            if (eVar2 != null) {
                                eVar2.a(true);
                            }
                            ConstraintLayout constraintLayout = (ConstraintLayout) guestAndDateDropDownWidget.f82945c.x.f44984c;
                            in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar4 = guestAndDateDropDownWidget.f82944a;
                            if (aVar4 != null && (aVar2 = aVar4.f82942a) != null) {
                                n nVar = guestAndDateDropDownWidget.b;
                                if (nVar != null) {
                                    PopupWindow popupWindow = (PopupWindow) nVar.b;
                                    if (popupWindow != null) {
                                        popupWindow.dismiss();
                                    }
                                    nVar.b = null;
                                }
                                guestAndDateDropDownWidget.b = null;
                                in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a = aVar2;
                                guestAndDateDropDownWidget.l(constraintLayout, new in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a(aVar2, null, DropdownType.GUEST, 2));
                                break;
                            }
                        }
                        break;
                    default:
                        in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar5 = guestAndDateDropDownWidget.f82944a;
                        if ((aVar5 != null ? aVar5.b : null) != null) {
                            e eVar3 = guestAndDateDropDownWidget.f82946d;
                            if (eVar3 != null) {
                                eVar3.a(false);
                            }
                            ConstraintLayout constraintLayout2 = (ConstraintLayout) guestAndDateDropDownWidget.f82945c.w.f44984c;
                            in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar6 = guestAndDateDropDownWidget.f82944a;
                            if (aVar6 != null && (eVar = aVar6.b) != null) {
                                n nVar2 = guestAndDateDropDownWidget.b;
                                if (nVar2 != null) {
                                    PopupWindow popupWindow2 = (PopupWindow) nVar2.b;
                                    if (popupWindow2 != null) {
                                        popupWindow2.dismiss();
                                    }
                                    nVar2.b = null;
                                }
                                guestAndDateDropDownWidget.b = null;
                                guestAndDateDropDownWidget.l(constraintLayout2, new in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a(null, eVar, DropdownType.DATE, 1));
                                break;
                            }
                        }
                        break;
                }
            }
        });
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.b
    public final void c0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar, Integer num) {
        aVar.getClass();
    }

    public final void l(View view, in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a aVar) {
        Context context = getContext();
        context.getClass();
        n nVar = new n(context, 25);
        f1 f1Var = (f1) nVar.f57224c;
        this.b = nVar;
        g0 g0Var = new g0(aVar, new b(this, 0), new b(this, 1));
        int dimensionPixelSize = aVar.f82942a != null ? getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_246dp) : getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_236dp);
        RecyclerView recyclerView = f1Var.w;
        RecyclerView recyclerView2 = f1Var.w;
        recyclerView.setAdapter(g0Var);
        int i2 = in.swiggy.dls.do_component_kit.d.dls_ck_dimen_12dp;
        CardThemeColor cardThemeColor = CardThemeColor.COLOR_BORDER_SECONDARY;
        int i3 = in.swiggy.dls.do_component_kit.d.dls_ck_dimen_0dp;
        cardThemeColor.getClass();
        f1Var.x.setDataModel(new in.swiggy.android.dls.cardcontainer.a(new k(cardThemeColor, 2.0f), new in.swiggy.android.dls.cardcontainer.d(i2), new in.swiggy.android.dls.cardcontainer.g(i3), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        if (aVar.b != null) {
            recyclerView2.h(new in.swiggy.android.commonsui.view.decorations.a(new in.swiggy.dls.common_component_kit.util.b(Integer.valueOf(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_20dp), Integer.valueOf(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp), Integer.valueOf(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_16dp)), 4));
        }
        int width = view.getWidth();
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_8dp);
        PopupWindow popupWindow = (PopupWindow) nVar.b;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        nVar.b = null;
        PopupWindow popupWindow2 = new PopupWindow(f1Var.f10142e, width, dimensionPixelSize, true);
        nVar.b = popupWindow2;
        in.swiggy.android.nux.fragments.b.e0(popupWindow2, view, -1, dimensionPixelSize2);
        PopupWindow popupWindow3 = (PopupWindow) nVar.b;
        if (popupWindow3 == null || !popupWindow3.isShowing()) {
            nVar.b = null;
        }
        g0Var.f19407e = g0Var.w();
        g0Var.h();
        if (aVar.f82943c == DropdownType.DATE) {
            recyclerView2.l(new in.swiggy.android.widget.clustercard.h(this, 6));
        }
    }

    public final void m(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.e eVar) {
        Object next;
        if (eVar == null) {
            return;
        }
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.b;
        if (aVar == null) {
            Iterator it = eVar.f82552d.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) next).f82514d <= 0);
            aVar = (in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a) next;
        }
        in.swiggy.android.dls.databinding.e eVar2 = this.f82945c.w;
        eVar2.getClass();
        DlsTextView dlsTextView = (DlsTextView) eVar2.f44985d;
        DlsTextView dlsTextView2 = (DlsTextView) eVar2.f44986e;
        dlsTextView.setText(eVar.f82550a);
        dlsTextView.setTextColor(eVar.f82551c);
        if (aVar != null) {
            String str = aVar.f82513c;
            String string = aVar.f82512a;
            String str2 = aVar.b;
            DlsTextView dlsTextView3 = (DlsTextView) eVar2.f44987f;
            if (string.length() > 0 && str2.length() > 0) {
                string = getContext().getString(j.dls_ck_selected_date_display, string, str2);
            } else if (string.length() <= 0) {
                string = str2.length() > 0 ? str2 : "";
            }
            dlsTextView3.setText(string);
            if (str == null || str.length() == 0 || aVar.f82514d <= 0) {
                dlsTextView2.setVisibility(8);
                return;
            }
            dlsTextView2.setVisibility(0);
            dlsTextView2.setText(str);
            dlsTextView2.setBackgroundResource(in.swiggy.dls.do_component_kit.e.dls_ck_gradient_discount_bg);
        }
    }

    public final void n(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar) {
        if (aVar == null) {
            return;
        }
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar2 = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        int iF = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f();
        in.swiggy.android.dls.databinding.e eVar = this.f82945c.x;
        eVar.getClass();
        DlsTextView dlsTextView = (DlsTextView) eVar.f44985d;
        dlsTextView.setText(aVar.f82495a);
        dlsTextView.setTextColor(aVar.b);
        ((DlsTextView) eVar.f44987f).setText(String.valueOf(iF));
    }

    @Override // in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.c
    public final void p0(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar) {
        aVar.getClass();
    }

    public final void setAnalyticsImpressionDelegate(e analyticsDelegate) {
        this.f82946d = analyticsDelegate;
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a model) {
        model.getClass();
        this.f82944a = model;
        n(model.f82942a);
        m(model.b);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.guestanddatedropdown.datamodel.a m442getDataModel() {
        return this.f82944a;
    }

    public /* synthetic */ GuestAndDateDropDownWidget(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
