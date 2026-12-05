package in.swiggy.dls.componentkit.addressSelector;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.componentkit.addressSelector.datamodel.i;
import in.swiggy.dls.componentkit.addressSelector.datamodel.o;
import in.swiggy.dls.componentkit.databinding.e0;
import in.swiggy.dls.componentkit.transitioningsearchbar.datamodel.BusinessLineType;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0014\u0010!\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010&R\u0014\u0010+\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0012R\u0014\u0010-\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010&R\u0014\u0010/\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u001aR\u0014\u00101\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u001aR\u0014\u00103\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0012R\u0014\u00105\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0012¨\u00066"}, d2 = {"Lin/swiggy/dls/componentkit/addressSelector/ImAddressSelectorItem;", "Lin/swiggy/dls/componentkit/addressSelector/BaseAddressSelectorItem;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/ViewStub;", "getLottieStub", "()Landroid/view/ViewStub;", "Lin/swiggy/dls/componentkit/addressSelector/datamodel/i;", "slaInfo", "", "setSlaTextStyle", "(Lin/swiggy/dls/componentkit/addressSelector/datamodel/i;)V", "Lin/swiggy/android/dls/icon/DlsIcon;", "getIconIvBinding", "()Lin/swiggy/android/dls/icon/DlsIcon;", "iconIvBinding", "Landroid/widget/LinearLayout;", "getSla", "()Landroid/widget/LinearLayout;", "sla", "Lin/swiggy/android/dls/textview/DlsTextView;", "getTitleTvBinding", "()Lin/swiggy/android/dls/textview/DlsTextView;", "titleTvBinding", "getSubtitleTvBinding", "subtitleTvBinding", "Landroidx/appcompat/widget/AppCompatImageView;", "getSwiggyOneInfoIvBinding", "()Landroidx/appcompat/widget/AppCompatImageView;", "swiggyOneInfoIvBinding", "getProfileInfoIvBinding", "profileInfoIvBinding", "Landroid/view/View;", "getNotificationInfoIvBinding", "()Landroid/view/View;", "notificationInfoIvBinding", "getAddressSelectorArea", "addressSelectorArea", "getDropDownIv", "dropDownIv", "getPulseEffectView", "pulseEffectView", "getSlaTime", "slaTime", "getSlaUnit", "slaUnit", "getAddressIcon", "addressIcon", "getUnserviceableDropDownIv", "unserviceableDropDownIv", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImAddressSelectorItem extends BaseAddressSelectorItem {
    public final e0 q;
    public Boolean r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImAddressSelectorItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, ImAddressSelectorItem$binding$1.b);
        aVarO.getClass();
        this.q = (e0) aVarO;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsIcon getAddressIcon() {
        return this.q.b;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public View getAddressSelectorArea() {
        return this.q.f80445c;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsIcon getDropDownIv() {
        return this.q.f80446d;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsIcon getIconIvBinding() {
        return this.q.f80450h;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public ViewStub getLottieStub() {
        return this.q.n;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public View getNotificationInfoIvBinding() {
        return this.q.f80448f;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public AppCompatImageView getProfileInfoIvBinding() {
        return this.q.f80447e;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public View getPulseEffectView() {
        return this.q.f80449g;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public LinearLayout getSla() {
        return this.q.f80451i;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsTextView getSlaTime() {
        return this.q.f80452j;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsTextView getSlaUnit() {
        return this.q.f80453k;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsTextView getSubtitleTvBinding() {
        return this.q.f80454l;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public AppCompatImageView getSwiggyOneInfoIvBinding() {
        return this.q.f80455m;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsTextView getTitleTvBinding() {
        return this.q.o;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    @NotNull
    public DlsIcon getUnserviceableDropDownIv() {
        return this.q.p;
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    public final void r(String str) {
        str.getClass();
        getSubtitleTvBinding().setText(str);
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    public final void s(in.swiggy.dls.componentkit.addressSelector.datamodel.a aVar) {
        i iVar;
        Boolean bool;
        o oVar = aVar.f79942h;
        String str = aVar.b;
        e0 e0Var = this.q;
        if (oVar != null && (bool = oVar.f79977a) != null && !bool.booleanValue()) {
            androidx.work.impl.utils.a.f(getTitleTvBinding(), false);
            DlsIcon dlsIcon = e0Var.f80446d;
            DlsTextView dlsTextView = e0Var.q;
            dlsIcon.setVisibility(4);
            androidx.work.impl.utils.a.q(e0Var.p, false);
            androidx.work.impl.utils.a.f(e0Var.f80452j, false);
            androidx.work.impl.utils.a.f(e0Var.f80453k, false);
            androidx.work.impl.utils.a.q(dlsTextView, false);
            dlsTextView.setText(str);
            return;
        }
        if (((oVar == null || (iVar = oVar.f79978c) == null) ? null : iVar.f79960a) != null) {
            androidx.work.impl.utils.a.f(e0Var.q, false);
            androidx.work.impl.utils.a.q(e0Var.f80452j, false);
            androidx.work.impl.utils.a.q(e0Var.f80453k, false);
            androidx.work.impl.utils.a.q(getTitleTvBinding(), false);
            androidx.work.impl.utils.a.q(e0Var.f80446d, false);
            androidx.work.impl.utils.a.f(e0Var.p, false);
            return;
        }
        androidx.work.impl.utils.a.f(getTitleTvBinding(), false);
        DlsIcon dlsIcon2 = e0Var.f80446d;
        DlsTextView dlsTextView2 = e0Var.q;
        androidx.work.impl.utils.a.f(dlsIcon2, false);
        androidx.work.impl.utils.a.f(e0Var.f80453k, false);
        androidx.work.impl.utils.a.f(e0Var.f80452j, false);
        androidx.work.impl.utils.a.q(dlsTextView2, false);
        androidx.work.impl.utils.a.f(getTitleTvBinding(), false);
        androidx.work.impl.utils.a.q(e0Var.p, false);
        dlsTextView2.setText(str);
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    public void setSlaTextStyle(i slaInfo) {
        String str;
        DlsTextView slaTime = getSlaTime();
        String lowerCase = null;
        slaTime.setText(slaInfo != null ? slaInfo.f79960a : null);
        TextStyleV2 textStyleV2 = TextStyleV2.HEADER1_NEUTRAL_BLACK;
        slaTime.setTextStyleV2(textStyleV2);
        DlsTextView slaUnit = getSlaUnit();
        if (slaInfo != null && (str = slaInfo.b) != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        slaUnit.setText(lowerCase);
        slaUnit.setTextStyleV2(textStyleV2);
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    public final void t(o oVar, in.swiggy.dls.componentkit.addressSelector.datamodel.b bVar) {
        e0 e0Var = this.q;
        LinearLayout linearLayout = e0Var.f80451i;
        DlsTextView dlsTextView = e0Var.q;
        linearLayout.setVisibility(0);
        e0Var.f80450h.setVisibility(8);
        if (p()) {
            return;
        }
        Boolean bool = oVar.f79977a;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.e(bool, bool2) || oVar.f79978c == null) {
            i iVar = oVar.f79978c;
            if ((iVar != null ? iVar.f79960a : null) == null && bool == null) {
                androidx.work.impl.utils.a.f(getUnserviceableDropDownIv(), false);
                androidx.work.impl.utils.a.f(dlsTextView, false);
                androidx.work.impl.utils.a.f(getSlaUnit(), false);
                androidx.work.impl.utils.a.f(getDropDownIv(), false);
                androidx.work.impl.utils.a.q(getSlaTime(), false);
                androidx.work.impl.utils.a.q(getAddressIcon(), false);
                getAddressIcon().setIcon(BaseAddressSelectorItem.n(bVar));
                y();
            } else {
                getSlaUnit().setVisibility(8);
                getAddressIcon().setVisibility(0);
                getAddressIcon().setIcon(BaseAddressSelectorItem.n(bVar));
                if (Intrinsics.e(this.r, Boolean.FALSE)) {
                    y();
                }
            }
        } else {
            androidx.work.impl.utils.a.f(getAddressIcon(), false);
            androidx.work.impl.utils.a.f(getUnserviceableDropDownIv(), false);
            androidx.work.impl.utils.a.f(dlsTextView, false);
            getSlaTime().setVisibility(0);
            getSlaUnit().setVisibility(0);
            getAddressIcon().setVisibility(8);
            setSlaTextStyle(oVar.f79978c);
            if (Intrinsics.e(oVar.b, bool2) && oVar.f79978c != null) {
                getPulseEffectView().setVisibility(0);
                in.swiggy.dls.componentkit.addressSelector.datamodel.a model = getModel();
                BusinessLineType businessLineType = model != null ? model.o : null;
                BusinessLineType businessLineType2 = BusinessLineType.Instamart;
                if (businessLineType != businessLineType2) {
                    setPulseCircleBackground(oVar.f79978c);
                }
                if (!this.isAnimated) {
                    setAnimated(true);
                    in.swiggy.dls.componentkit.addressSelector.datamodel.a model2 = getModel();
                    if ((model2 != null ? model2.o : null) != businessLineType2) {
                        Handler handler = c.f79935a;
                        c.b(getPulseEffectView(), getSla());
                    }
                }
            }
        }
        in.swiggy.dls.componentkit.addressSelector.datamodel.a model3 = getModel();
        if ((model3 != null ? model3.o : null) != BusinessLineType.Instamart) {
            setSlaBackground(oVar.f79978c);
        }
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    public final void u() {
        DlsTextView slaTime = getSlaTime();
        TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        slaTime.setTextColor(textColor);
        getSlaUnit().setTextColor(textColor);
        DlsIcon unserviceableDropDownIv = getUnserviceableDropDownIv();
        IconColor iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
        unserviceableDropDownIv.setIconTint(iconColor);
        getAddressIcon().setIconTint(iconColor);
        getSubtitleTvBinding().setTextColor(textColor);
        e0 e0Var = this.q;
        e0Var.f80450h.setIconTint(iconColor);
        e0Var.q.setTextColor(textColor);
    }

    @Override // in.swiggy.dls.componentkit.addressSelector.BaseAddressSelectorItem
    public final void v() {
        DlsTextView slaTime = getSlaTime();
        TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        slaTime.setTextColor(textColor);
        getSlaUnit().setTextColor(textColor);
        y();
        this.q.q.setTextColor(textColor);
    }

    public final void y() {
        in.swiggy.dls.componentkit.addressSelector.datamodel.a model = getModel();
        if (model == null) {
            getAddressIcon().setIconTint(IconColor.COLOR_PRIMARY_INSTAMART);
        } else {
            getAddressIcon().setImageTintList(ColorStateList.valueOf(model.f79946l));
        }
    }

    public final void z(String str, boolean z) {
        o oVar;
        o oVar2;
        this.r = Boolean.valueOf(z);
        in.swiggy.dls.componentkit.addressSelector.datamodel.a model = getModel();
        if (((model == null || (oVar2 = model.f79942h) == null) ? false : Intrinsics.e(oVar2.f79977a, Boolean.TRUE)) && str != null) {
            in.swiggy.dls.componentkit.addressSelector.datamodel.a model2 = getModel();
            if (((model2 == null || (oVar = model2.f79942h) == null) ? null : oVar.f79978c) != null) {
                int iN = in.swiggy.android.foodcartcommons.services.c.N(str, 0);
                DlsTextView titleTvBinding = getTitleTvBinding();
                titleTvBinding.getClass();
                titleTvBinding.setTextColor(iN);
                DlsTextView subtitleTvBinding = getSubtitleTvBinding();
                subtitleTvBinding.getClass();
                subtitleTvBinding.setTextColor(iN);
                e0 e0Var = this.q;
                e0Var.f80450h.setImageTintList(ColorStateList.valueOf(iN));
                e0Var.f80446d.setImageTintList(ColorStateList.valueOf(iN));
                DlsTextView slaTime = getSlaTime();
                slaTime.getClass();
                slaTime.setTextColor(iN);
                DlsTextView slaUnit = getSlaUnit();
                slaUnit.getClass();
                slaUnit.setTextColor(iN);
                return;
            }
        }
        BaseAddressSelectorItem.x(this, z, null, 6);
    }
}
