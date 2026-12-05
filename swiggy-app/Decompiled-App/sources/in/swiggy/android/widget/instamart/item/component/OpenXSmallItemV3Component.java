package in.swiggy.android.widget.instamart.item.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.im.componentkit.items.DiscountRibbon;
import in.swiggy.dls.im.componentkit.items.OfferFlippingView;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0011\u001a\u00020\n2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/widget/instamart/item/component/OpenXSmallItemV3Component;", "Lin/swiggy/android/widget/instamart/item/component/OpenItemV3Component;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/im/componentkit/items/n0;", "model", "", "setDataModel", "(Lin/swiggy/dls/im/componentkit/items/n0;)V", "setUpdatedDataModel", "", "Lin/swiggy/dls/im/componentkit/items/u;", "badges", "setBadge", "(Ljava/util/List;)V", "widget-instamart-item"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OpenXSmallItemV3Component extends OpenItemV3Component {
    public int o;
    public boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenXSmallItemV3Component(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        if (getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().q.getParent() != null) {
            getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().q.inflate();
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.OpenItemV3Component
    public final void m(String str, boolean z) {
        in.swiggy.android.widget_instamart_item.databinding.o oVar = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String();
        boolean z2 = str == null || str.length() == 0;
        DlsTextView dlsTextView = oVar.w;
        DiscountRibbon discountRibbon = oVar.z;
        DlsTextView dlsTextView2 = oVar.C;
        dlsTextView.setVisibility(!z2 ? 0 : 8);
        oVar.f79170j.setVisibility(z2 ? 8 : 0);
        if (dlsTextView2.getVisibility() == 0) {
            dlsTextView2.setVisibility(8);
        }
        if (discountRibbon.getVisibility() == 0) {
            discountRibbon.setVisibility(8);
        }
        if (z2) {
            return;
        }
        oVar.w.setText(str);
    }

    @Override // in.swiggy.android.widget.instamart.item.component.OpenItemV3Component, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o = 0;
    }

    public final void q() {
        View view;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String();
        DlsTextView dlsTextView = oVar.f79168h;
        View view2 = oVar.D;
        DlsTextView dlsTextView2 = oVar.I;
        if (dlsTextView.getVisibility() == 0) {
            oVar.f79168h.setVisibility(8);
        }
        if (dlsTextView2.getVisibility() == 0) {
            dlsTextView2.setVisibility(8);
        }
        if (view2.getVisibility() == 0) {
            view2.setVisibility(8);
        }
        y newBadgeViews = getNewBadgeViews();
        if (newBadgeViews != null && (view = newBadgeViews.f74118a) != null && view.getVisibility() == 0) {
            view.setVisibility(8);
        }
        OfferFlippingView offerFlippingView = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f79173m;
        if (offerFlippingView.getVisibility() == 0) {
            offerFlippingView.setVisibility(8);
        }
    }

    public final void r(String str) {
        in.swiggy.android.widget_instamart_item.databinding.o oVar = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String();
        DlsTextView dlsTextView = oVar.f79168h;
        if (str == null) {
            str = "";
        }
        dlsTextView.setText(str);
        oVar.f79168h.setVisibility(0);
        oVar.D.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // in.swiggy.android.widget.instamart.item.component.OpenItemV3Component
    public void setBadge(List<in.swiggy.dls.im.componentkit.items.u> badges) {
        View view;
        int iHashCode = badges != null ? badges.hashCode() : 0;
        if (iHashCode == this.o) {
            return;
        }
        this.o = iHashCode;
        in.swiggy.android.widget_instamart_item.databinding.o oVar = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String();
        DlsTextView dlsTextView = oVar.f79168h;
        ViewStub viewStub = oVar.q;
        DlsTextView dlsTextView2 = oVar.f79165e;
        View view2 = oVar.D;
        if (dlsTextView.getVisibility() == 0) {
            oVar.f79168h.setVisibility(8);
        }
        if (view2.getVisibility() == 0) {
            view2.setVisibility(8);
        }
        if (dlsTextView2.getVisibility() == 0) {
            dlsTextView2.setVisibility(8);
        }
        if (viewStub.getVisibility() == 0) {
            viewStub.setVisibility(8);
        }
        y newBadgeViews = getNewBadgeViews();
        if (newBadgeViews != null && (view = newBadgeViews.f74118a) != null && view.getVisibility() == 0) {
            view.setVisibility(8);
        }
        List<in.swiggy.dls.im.componentkit.items.u> list = badges;
        if (list == null || list.isEmpty()) {
            return;
        }
        in.swiggy.dls.im.componentkit.items.u uVar = null;
        in.swiggy.dls.im.componentkit.items.u uVar2 = null;
        in.swiggy.dls.im.componentkit.items.u uVar3 = null;
        in.swiggy.dls.im.componentkit.items.u uVar4 = null;
        for (in.swiggy.dls.im.componentkit.items.u uVar5 : badges) {
            switch (j0.f73973a[uVar5.f84162d.ordinal()]) {
                case 1:
                    uVar = uVar5;
                    break;
                case 2:
                    if (uVar2 == null) {
                        uVar2 = uVar5;
                    } else {
                        continue;
                    }
                    break;
                case 3:
                case 4:
                case 5:
                    if (uVar3 == null) {
                        uVar3 = uVar5;
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if (uVar4 == null) {
                        uVar4 = uVar5;
                    } else {
                        continue;
                    }
                    break;
                default:
                    continue;
            }
            if (uVar != null) {
                getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f79165e.setVisibility(0);
                return;
            }
            if (uVar2 != null) {
                r(uVar2.f84160a);
            } else if (uVar3 != null) {
                setTooltipBadge(uVar3);
            } else if (uVar4 != null) {
                r(uVar4.f84160a);
            }
        }
        if (uVar != null) {
            getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f79165e.setVisibility(0);
            return;
        }
        if (uVar2 != null) {
            r(uVar2.f84160a);
        } else if (uVar3 != null) {
            setTooltipBadge(uVar3);
        } else if (uVar4 != null) {
            r(uVar4.f84160a);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.component.OpenItemV3Component
    public void setDataModel(@NotNull in.swiggy.dls.im.componentkit.items.n0 model) {
        model.getClass();
        super.setDataModel(model);
        if (!this.p) {
            in.swiggy.android.widget_instamart_item.databinding.o oVar = getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String();
            oVar.f79169i.setMaxLines(2);
            oVar.f79169i.setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
            this.p = true;
        }
        q();
    }

    @Override // in.swiggy.android.widget.instamart.item.component.OpenItemV3Component
    public void setUpdatedDataModel(in.swiggy.dls.im.componentkit.items.n0 model) {
        super.setUpdatedDataModel(model);
        q();
    }
}
