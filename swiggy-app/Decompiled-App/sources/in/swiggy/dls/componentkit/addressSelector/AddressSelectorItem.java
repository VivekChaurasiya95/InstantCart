package in.swiggy.dls.componentkit.addressSelector;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.e;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.addressSelector.datamodel.i;
import in.swiggy.dls.componentkit.addressSelector.datamodel.o;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010&R\u0014\u0010+\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0012R\u0014\u0010-\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010&R\u0014\u0010/\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u001aR\u0014\u00101\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u001aR\u0014\u00103\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0012R\u001c\u00104\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u0012¨\u00067"}, d2 = {"Lin/swiggy/dls/componentkit/addressSelector/AddressSelectorItem;", "Lin/swiggy/dls/componentkit/addressSelector/BaseAddressSelectorItem;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/ViewStub;", "getLottieStub", "()Landroid/view/ViewStub;", "Lin/swiggy/dls/componentkit/addressSelector/datamodel/i;", "slaInfo", "", "setSlaTextStyle", "(Lin/swiggy/dls/componentkit/addressSelector/datamodel/i;)V", "Lin/swiggy/android/dls/icon/DlsIcon;", "getIconIvBinding", "()Lin/swiggy/android/dls/icon/DlsIcon;", "iconIvBinding", "Landroid/widget/LinearLayout;", "getSla", "()Landroid/widget/LinearLayout;", "sla", "Lin/swiggy/android/dls/textview/DlsTextView;", "getTitleTvBinding", "()Lin/swiggy/android/dls/textview/DlsTextView;", "titleTvBinding", "getSubtitleTvBinding", "subtitleTvBinding", "Landroidx/appcompat/widget/AppCompatImageView;", "getSwiggyOneInfoIvBinding", "()Landroidx/appcompat/widget/AppCompatImageView;", "swiggyOneInfoIvBinding", "getProfileInfoIvBinding", "profileInfoIvBinding", "Landroid/view/View;", "getNotificationInfoIvBinding", "()Landroid/view/View;", "notificationInfoIvBinding", "getAddressSelectorArea", "addressSelectorArea", "getDropDownIv", "dropDownIv", "getPulseEffectView", "pulseEffectView", "getSlaTime", "slaTime", "getSlaUnit", "slaUnit", "getAddressIcon", "addressIcon", "unserviceableDropDownIv", "Lin/swiggy/android/dls/icon/DlsIcon;", "getUnserviceableDropDownIv", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressSelectorItem extends BaseAddressSelectorItem {
    public final in.swiggy.dls.componentkit.databinding.c q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressSelectorItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, AddressSelectorItem$binding$1.b);
        aVarO.getClass();
        this.q = (in.swiggy.dls.componentkit.databinding.c) aVarO;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsIcon getAddressIcon() {
        return this.q.b;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public View getAddressSelectorArea() {
        return this.q.f80362c;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsIcon getDropDownIv() {
        return this.q.f80363d;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsIcon getIconIvBinding() {
        return this.q.f80367h;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public ViewStub getLottieStub() {
        return this.q.n;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public View getNotificationInfoIvBinding() {
        return this.q.f80365f;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public AppCompatImageView getProfileInfoIvBinding() {
        return this.q.f80364e;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public View getPulseEffectView() {
        return this.q.f80366g;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public LinearLayout getSla() {
        return this.q.f80368i;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsTextView getSlaTime() {
        return this.q.f80369j;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsTextView getSlaUnit() {
        return this.q.f80370k;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsTextView getSubtitleTvBinding() {
        return this.q.f80371l;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public AppCompatImageView getSwiggyOneInfoIvBinding() {
        return this.q.f80372m;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsTextView getTitleTvBinding() {
        return this.q.o;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    public DlsIcon getUnserviceableDropDownIv() {
        return null;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    public final void s(in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar) {
        in.swiggy.dls.componentkit.databinding.c cVar = this.q;
        cVar.f80370k.C(aVar.k());
        cVar.f80369j.C(aVar.k());
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    public void setSlaTextStyle(i slaInfo) {
        TextColor textColorB;
        TextColor textColorB2;
        TextStyleV2 textStyleV2D;
        TextStyleV2 textStyleV2F;
        DlsTextView slaTime = getSlaTime();
        slaTime.setText(slaInfo != null ? slaInfo.e() : null);
        if (slaInfo != null && (textStyleV2F = slaInfo.f()) != null) {
            slaTime.setTextStyleV2(textStyleV2F);
        }
        if (slaInfo == null || (textColorB = slaInfo.b()) == null) {
            textColorB = TextColor.COLOR_BACKGROUND_PRIMARY;
        }
        slaTime.setTextColor(textColorB);
        DlsTextView slaUnit = getSlaUnit();
        slaUnit.setText(slaInfo != null ? slaInfo.c() : null);
        if (slaInfo != null && (textStyleV2D = slaInfo.d()) != null) {
            slaUnit.setTextStyleV2(textStyleV2D);
        }
        if (slaInfo == null || (textColorB2 = slaInfo.b()) == null) {
            textColorB2 = TextColor.COLOR_BACKGROUND_PRIMARY;
        }
        slaUnit.setTextColor(textColorB2);
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    public final void t(o oVar, in.swiggy.dls.componentkit.addressSelector.datamodel.b bVar) {
        IconColor iconColorF;
        in.swiggy.dls.componentkit.databinding.c cVar = this.q;
        DlsTextView dlsTextView = cVar.o;
        LinearLayout linearLayout = cVar.f80368i;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        e eVar = (e) layoutParams;
        eVar.s = linearLayout.getId();
        eVar.setMarginStart(getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_8dp));
        dlsTextView.setLayoutParams(eVar);
        DlsTextView dlsTextView2 = cVar.f80371l;
        ViewGroup.LayoutParams layoutParams2 = dlsTextView2.getLayoutParams();
        if (layoutParams2 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        e eVar2 = (e) layoutParams2;
        eVar2.t = cVar.o.getId();
        dlsTextView2.setLayoutParams(eVar2);
        linearLayout.setVisibility(0);
        cVar.f80367h.setVisibility(8);
        setSlaBackground(oVar.a());
        if (p()) {
            return;
        }
        Boolean boolC = oVar.c();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.e(boolC, bool) || oVar.a() == null) {
            getSlaTime().setVisibility(8);
            getSlaUnit().setVisibility(8);
            getAddressIcon().setVisibility(0);
            getAddressIcon().setIcon(BaseAddressSelectorItem.n(bVar));
            DlsIcon addressIcon = getAddressIcon();
            in.swiggy.dls.componentkit.addressSelector.datamodel.a model = getModel();
            if (model == null || (iconColorF = model.f()) == null) {
                iconColorF = IconColor.COLOR_BACKGROUND_PRIMARY;
            }
            addressIcon.setIconTint(iconColorF);
            return;
        }
        getSlaTime().setVisibility(0);
        getSlaUnit().setVisibility(0);
        getAddressIcon().setVisibility(8);
        setSlaTextStyle(oVar.a());
        if (!Intrinsics.e(oVar.b(), bool) || oVar.a() == null) {
            return;
        }
        getPulseEffectView().setVisibility(0);
        setPulseCircleBackground(oVar.a());
        if (this.isAnimated) {
            return;
        }
        this.isAnimated = true;
        Handler handler = c.f79935a;
        c.b(getPulseEffectView(), getSla());
    }
}
