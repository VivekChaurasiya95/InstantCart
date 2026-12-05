package in.swiggy.android.fragments.outletTiming;

import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import com.wibmo.threeds2.sdk.ui.k;
import in.swiggy.android.databinding.c1;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.common_component_kit.model.s;
import in.swiggy.dls.common_component_kit.model.t;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.OutletTextInfo;
import in.swiggy.dls.componentkit.util.ExpandCollapseDlsTextView;
import in.swiggy.dls.do_component_kit.databinding.y0;
import in.swiggy.dls.do_component_kit.offerwidget.model.l;
import in.swiggy.dls.do_component_kit.utils.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f51433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f51434e;

    public a(List list, int i2) {
        this.f51433d = i2;
        switch (i2) {
            case 1:
                list.getClass();
                this.f51434e = list;
                break;
            default:
                this.f51434e = list;
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        int i2 = this.f51433d;
        Object obj = this.f51434e;
        switch (i2) {
            case 0:
                List list = (List) obj;
                if (list != null) {
                    return list.size();
                }
                return 0;
            case 1:
                return ((List) obj).size();
            default:
                return ((List) ((in.swiggy.android.web.intentChooser.a) obj).b).size();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        in.swiggy.dls.do_component_kit.offerwidget.model.a aVar;
        int i3 = this.f51433d;
        boolean z = false;
        Object obj = this.f51434e;
        switch (i3) {
            case 0:
                c cVar = (c) w1Var;
                List list = (List) obj;
                OutletTextInfo outletTextInfo = list != null ? (OutletTextInfo) list.get(i2) : null;
                Integer numValueOf = list != null ? Integer.valueOf(list.size()) : null;
                c1 c1Var = cVar.u;
                if (outletTextInfo != null) {
                    c1Var.a0(new d(outletTextInfo));
                    c1Var.j();
                }
                if (numValueOf != null && numValueOf.intValue() - 1 == i2) {
                    z = true;
                }
                c1Var.Z(Boolean.valueOf(!z));
                break;
            case 1:
                in.swiggy.dls.componentkit.dineout.rdp.datamodel.a aVar2 = (in.swiggy.dls.componentkit.dineout.rdp.datamodel.a) ((List) obj).get(i2);
                aVar2.getClass();
                ExpandCollapseDlsTextView expandCollapseDlsTextView = (ExpandCollapseDlsTextView) ((in.swiggy.dls.do_component_kit.dineout.rdp.ui.d) w1Var).u.f30564c;
                expandCollapseDlsTextView.setMaxLines(aVar2.b);
                g.z(expandCollapseDlsTextView, aVar2.f80870a, true);
                expandCollapseDlsTextView.setExpandOptionEllipsis(aVar2.f80871c);
                expandCollapseDlsTextView.setCollapseOptionEllipsis(aVar2.f80872d);
                break;
            default:
                f fVar = (f) w1Var;
                in.swiggy.dls.do_component_kit.offerwidget.model.c cVar2 = (in.swiggy.dls.do_component_kit.offerwidget.model.c) CollectionsKt.W(i2, (List) ((in.swiggy.android.web.intentChooser.a) obj).b);
                if (cVar2 != null) {
                    e eVar = cVar2.b;
                    y0 y0Var = fVar.u;
                    a aVar3 = fVar.y;
                    String str = cVar2.f82957a;
                    fVar.Q(eVar);
                    CountDownTimer countDownTimer = fVar.x;
                    if (countDownTimer != null) {
                        countDownTimer.cancel();
                    }
                    fVar.x = null;
                    in.swiggy.android.web.intentChooser.a aVar4 = (in.swiggy.android.web.intentChooser.a) aVar3.f51434e;
                    aVar4.getClass();
                    t tVar = cVar2.f82960e;
                    s sVar = tVar.f79686d;
                    Long l2 = tVar.b;
                    long jLongValue = ((l2 != null ? l2.longValue() : 0L) * 1000) - System.currentTimeMillis();
                    boolean z2 = tVar.f79684a;
                    boolean z3 = jLongValue <= 0;
                    l lVar = new l(tVar, jLongValue, z2, z3, cVar2);
                    if (str != null && str.length() > 0) {
                        aVar = new in.swiggy.dls.do_component_kit.offerwidget.model.a(str, cVar2.f82958c, cVar2.f82959d, eVar);
                    } else if (z2 && z3) {
                        aVar = in.swiggy.android.web.intentChooser.a.q(tVar);
                    } else {
                        s sVar2 = tVar.f79687e;
                        DoTextInfoV2 doTextInfoV2 = sVar.f79683a;
                        DoTextInfoV2 doTextInfoV3 = sVar2.f79683a;
                        String str2 = doTextInfoV2.f79601a;
                        if (str2 == null || str2.length() <= 0) {
                            String str3 = doTextInfoV3.f79601a;
                            aVar = (str3 == null || str3.length() <= 0) ? new in.swiggy.dls.do_component_kit.offerwidget.model.a(null, null, null, null) : new in.swiggy.dls.do_component_kit.offerwidget.model.a(str3, doTextInfoV3.b, doTextInfoV3.f79602c, sVar2.b);
                        } else {
                            aVar = new in.swiggy.dls.do_component_kit.offerwidget.model.a(str2, doTextInfoV2.b, doTextInfoV2.f79602c, sVar.b);
                        }
                    }
                    fVar.Q(aVar.f82951d);
                    String str4 = aVar.f82949a;
                    if (str4 != null) {
                        DlsTextView dlsTextView = y0Var.x;
                        dlsTextView.setText(str4);
                        TextColor textColor = aVar.b;
                        if (textColor != null) {
                            dlsTextView.setTextColor(textColor);
                        }
                        TextStyleV2 textStyleV2 = aVar.f82950c;
                        if (textStyleV2 != null) {
                            dlsTextView.setTextStyleV2(textStyleV2);
                        }
                    }
                    if (z2 && jLongValue > 0) {
                        CountDownTimer countDownTimer2 = fVar.x;
                        if (countDownTimer2 != null) {
                            countDownTimer2.cancel();
                        }
                        fVar.x = new k(jLongValue, fVar, lVar, 3).start();
                    }
                    if (((List) aVar4.b).size() == i2 + 1) {
                        View view = y0Var.y;
                        view.getClass();
                        view.setVisibility(8);
                    }
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        switch (this.f51433d) {
            case 0:
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                int i3 = c1.C;
                DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
                c1 c1Var = (c1) z.s(layoutInflaterFrom, in.swiggy.android.t.item_outlet_timing, viewGroup, false, null);
                c1Var.getClass();
                return new c(c1Var);
            case 1:
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.do_component_kit.g.dls_ck_item_text_limiter, viewGroup, false);
                if (viewInflate != null) {
                    ExpandCollapseDlsTextView expandCollapseDlsTextView = (ExpandCollapseDlsTextView) viewInflate;
                    return new in.swiggy.dls.do_component_kit.dineout.rdp.ui.d(new in.swiggy.android.blpathways.databinding.h(expandCollapseDlsTextView, expandCollapseDlsTextView, 8));
                }
                com.google.gson.internal.c.s("rootView");
                return null;
            default:
                y0 y0Var = (y0) h.d(LayoutInflater.from(viewGroup.getContext()), in.swiggy.dls.do_component_kit.g.dls_ck_layout_offer_title_images_item, viewGroup, false, null);
                y0Var.getClass();
                return new f(this, y0Var);
        }
    }

    public a(ArrayList arrayList) {
        this.f51433d = 2;
        this.f51434e = new in.swiggy.android.web.intentChooser.a(25, arrayList, new in.swiggy.dls.componentkit.orderitemcard.ui.c(this, 6));
    }
}
